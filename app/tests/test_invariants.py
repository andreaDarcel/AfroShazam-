from django.core.exceptions import ValidationError
from django.test import TestCase

from catalog.models import Artiste, Morceau, Parole, Plateforme, SessionReconnaissance
from services.validators import normalize_genre, validate_morceau_has_interpretes


class DomainInvariantsTests(TestCase):
    def setUp(self):
        self.plateforme = Plateforme.get_default()
        self.artiste = Artiste.objects.create(
            plateforme=self.plateforme,
            nom="Coco Argentée",
            pays_origine="CM",
        )

    def test_genre_normalization_and_africain_values(self):
        self.assertEqual(normalize_genre("Afro-Beat"), "AFROBEATS")
        self.assertEqual(normalize_genre("Coupé-Décalé"), "COUPE_DECALE")
        self.assertEqual(normalize_genre("Makossa"), "MAKOSSA")
        self.assertEqual(normalize_genre("Pop"), "Pop")

    def test_duree_positive_ocl(self):
        with self.assertRaises(ValidationError):
            Morceau.objects.create(
                code="shazam-zero",
                titre="Durée nulle",
                duree_secondes=0,
                genre="MAKOSSA",
            )

    def test_au_moins_un_interprete_ocl(self):
        m = Morceau.objects.create(
            code="shazam-noart",
            titre="Sans artiste",
            duree_secondes=180,
            genre="BIKUTSI",
        )
        with self.assertRaises(ValidationError):
            validate_morceau_has_interpretes(m)

        m.interpretes.add(self.artiste)
        validate_morceau_has_interpretes(m)

    def test_parole_seconde_debut_valide_et_iso_langue(self):
        m = Morceau.objects.create(
            code="shazam-010",
            titre="Test Paroles",
            duree_secondes=100,
            genre="AFROBEATS",
        )
        m.interpretes.add(self.artiste)

        with self.assertRaises(ValidationError):
            Parole.objects.create(
                morceau=m,
                texte="Hors durée",
                langue="fr",
                seconde_debut=100,
            )

        with self.assertRaises(ValidationError):
            Parole.objects.create(
                morceau=m,
                texte="Langue invalide",
                langue="xyz1",
                seconde_debut=10,
            )

        p = Parole.objects.create(
            morceau=m,
            texte="Parole valide",
            langue="ewo",
            seconde_debut=99,
        )
        self.assertEqual(p.langue, "ewo")

    def test_pays_iso_alpha2_et_score_valide(self):
        with self.assertRaises(ValidationError):
            Artiste.objects.create(nom="Test Pays", pays_origine="CMR")

        art = Artiste.objects.create(nom="Artiste API", pays_origine="")
        self.assertEqual(art.pays_origine, "")

        with self.assertRaises(ValidationError):
            SessionReconnaissance.objects.create(
                extrait_audio="recordings/clip.wav",
                score_confiance=1.25,
                statut=SessionReconnaissance.STATUT_NON_RECONNU,
            )

        with self.assertRaises(ValidationError):
            SessionReconnaissance.objects.create(
                extrait_audio="recordings/clip.wav",
                score_confiance=-0.1,
                statut=SessionReconnaissance.STATUT_NON_RECONNU,
            )
