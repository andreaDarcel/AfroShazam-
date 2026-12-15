"""Modèles Django alignés sur le métamodèle AfroShazam."""
from django.core.exceptions import ValidationError
from django.db import models

from services.validators import (
    validate_confidence_score,
    validate_iso_country_alpha2,
    validate_iso_language_639,
    validate_positive_duration,
    validate_track_code,
)


class Plateforme(models.Model):
    """Racine logique du domaine."""

    nom = models.CharField(max_length=120, unique=True, default="AfroShazam")
    description = models.TextField(blank=True, default="Reconnaissance musicale AfroShazam & Paroles")
    cree_le = models.DateTimeField(auto_now_add=True)

    class Meta:
        verbose_name = "Plateforme"
        verbose_name_plural = "Plateformes"

    @classmethod
    def get_default(cls) -> "Plateforme":
        plateforme, _ = cls.objects.get_or_create(nom="AfroShazam")
        return plateforme

    def __str__(self) -> str:
        return self.nom


class Artiste(models.Model):
    """Artiste identifié via les APIs ou le catalogue."""

    plateforme = models.ForeignKey(
        Plateforme,
        on_delete=models.CASCADE,
        related_name="artistes",
        null=True,
        blank=True,
    )
    nom = models.CharField(max_length=150, unique=True)
    pays_origine = models.CharField(
        max_length=2,
        blank=True,
        default="",
        validators=[validate_iso_country_alpha2],
        help_text="Code pays ISO 3166-1 alpha-2 optionnel (ex: CM, NG, CD, CI)",
    )

    class Meta:
        ordering = ["nom"]
        verbose_name = "Artiste"
        verbose_name_plural = "Artistes"

    def clean(self) -> None:
        super().clean()
        if self.nom:
            self.nom = self.nom.strip()
        if not self.nom:
            raise ValidationError({"nom": "Le nom de l'artiste ne peut pas être vide."})
        self.pays_origine = validate_iso_country_alpha2(self.pays_origine)

    def save(self, *args, **kwargs):
        self.full_clean()
        super().save(*args, **kwargs)

    def __str__(self) -> str:
        return f"{self.nom} ({self.pays_origine})" if self.pays_origine else self.nom


class Morceau(models.Model):
    """Morceau identifié et conservé dans le catalogue AfroShazam."""

    plateforme = models.ForeignKey(
        Plateforme,
        on_delete=models.CASCADE,
        related_name="morceaux",
        null=True,
        blank=True,
    )
    code = models.CharField(max_length=64, unique=True, validators=[validate_track_code])
    shazam_key = models.CharField(max_length=64, blank=True, default="", db_index=True)
    titre = models.CharField(max_length=200)
    duree_secondes = models.PositiveIntegerField(default=30, validators=[validate_positive_duration])
    genre = models.CharField(max_length=50, default="AFROBEATS")
    empreinte_audio = models.CharField(max_length=128, blank=True, default="")
    cover_url = models.URLField(max_length=500, blank=True, default="")
    preview_url = models.CharField(max_length=600, blank=True, default="")
    shazam_url = models.URLField(max_length=500, blank=True, default="")
    plain_lyrics = models.TextField(blank=True, default="")
    lyrics_source = models.CharField(max_length=40, blank=True, default="")
    interpretes = models.ManyToManyField(Artiste, related_name="morceaux")
    cree_le = models.DateTimeField(auto_now_add=True)

    class Meta:
        ordering = ["-cree_le", "code"]
        verbose_name = "Morceau"
        verbose_name_plural = "Morceaux"

    def clean(self) -> None:
        super().clean()
        if self.titre:
            self.titre = self.titre.strip()
        if not self.titre:
            raise ValidationError({"titre": "Le titre du morceau est obligatoire."})
        self.code = validate_track_code(self.code)
        self.duree_secondes = validate_positive_duration(self.duree_secondes)
        self.genre = (self.genre or "AFROBEATS").strip()[:50]

    def save(self, *args, **kwargs):
        self.full_clean()
        super().save(*args, **kwargs)

    @property
    def audio_url(self) -> str:
        return self.preview_url or ""

    def __str__(self) -> str:
        return f"[{self.code}] {self.titre} ({self.genre})"


class Parole(models.Model):
    """Ligne de parole horodatée rattachée à un morceau."""

    morceau = models.ForeignKey(Morceau, on_delete=models.CASCADE, related_name="paroles")
    texte = models.TextField()
    langue = models.CharField(
        max_length=3,
        default="und",
        validators=[validate_iso_language_639],
    )
    seconde_debut = models.PositiveIntegerField()

    class Meta:
        ordering = ["seconde_debut", "id"]
        verbose_name = "Parole"
        verbose_name_plural = "Paroles"

    def clean(self) -> None:
        super().clean()
        if not self.texte or not self.texte.strip():
            raise ValidationError({"texte": "Le texte de la parole ne peut pas être vide."})
        self.texte = self.texte.strip()
        self.langue = validate_iso_language_639(self.langue)
        if self.seconde_debut is None or int(self.seconde_debut) < 0:
            raise ValidationError(
                {"seconde_debut": "Invariant OCL 'secondeDebutValide' violé : seconde_debut doit être >= 0."}
            )
        if self.morceau_id and self.morceau and int(self.seconde_debut) >= self.morceau.duree_secondes:
            raise ValidationError(
                {
                    "seconde_debut": (
                        f"seconde_debut ({self.seconde_debut}s) doit être strictement inférieur "
                        f"à duree_secondes ({self.morceau.duree_secondes}s)."
                    )
                }
            )

    def save(self, *args, **kwargs):
        self.full_clean()
        super().save(*args, **kwargs)

    def __str__(self) -> str:
        return f"[{self.seconde_debut}s | {self.langue}] {self.texte[:40]}"


class SessionReconnaissance(models.Model):
    """Session de capture micro et reconnaissance (Audio original ou Fredonnement Bêta)."""

    STATUT_EN_ATTENTE = "EN_ATTENTE"
    STATUT_DETECTE = "DETECTE"
    STATUT_NON_RECONNU = "NON_RECONNU"

    STATUT_CHOICES = [
        (STATUT_EN_ATTENTE, "En attente / Analyse en cours"),
        (STATUT_DETECTE, "Détecté"),
        (STATUT_NON_RECONNU, "Non reconnu"),
    ]

    MODE_ORIGINAL = "original"
    MODE_HUMMING = "humming"

    MODE_CHOICES = [
        (MODE_ORIGINAL, "Audio original"),
        (MODE_HUMMING, "Fredonner (Bêta)"),
    ]

    plateforme = models.ForeignKey(
        Plateforme,
        on_delete=models.CASCADE,
        related_name="sessions",
        null=True,
        blank=True,
    )
    extrait_audio = models.CharField(max_length=300)
    score_confiance = models.FloatField(default=0.0, validators=[validate_confidence_score])
    statut = models.CharField(max_length=20, choices=STATUT_CHOICES, default=STATUT_EN_ATTENTE)
    mode = models.CharField(max_length=20, choices=MODE_CHOICES, default=MODE_ORIGINAL)
    morceau_detecte = models.ForeignKey(
        Morceau,
        on_delete=models.SET_NULL,
        null=True,
        blank=True,
        related_name="sessions",
    )
    position_depart_secondes = models.FloatField(null=True, blank=True)
    cree_le = models.DateTimeField(auto_now_add=True)

    class Meta:
        ordering = ["-cree_le", "-id"]
        verbose_name = "Session de reconnaissance"
        verbose_name_plural = "Sessions de reconnaissance"

    def clean(self) -> None:
        super().clean()
        self.score_confiance = validate_confidence_score(self.score_confiance)
        if self.statut == self.STATUT_DETECTE and not self.morceau_detecte_id:
            raise ValidationError(
                {"morceau_detecte": "Une session au statut DETECTE doit référencer un morceau_detecte."}
            )
        if self.statut == self.STATUT_NON_RECONNU and self.morceau_detecte_id is not None:
            raise ValidationError(
                {"morceau_detecte": "Une session NON_RECONNU ne doit pas référencer de morceau."}
            )

    def save(self, *args, **kwargs):
        self.full_clean()
        super().save(*args, **kwargs)

    def __str__(self) -> str:
        return f"Session #{self.pk} [{self.statut}|{self.mode}] score={self.score_confiance:.2f}"
