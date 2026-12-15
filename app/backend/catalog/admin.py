from django.contrib import admin
from .models import Artiste, Morceau, Parole, Plateforme, SessionReconnaissance


@admin.register(Plateforme)
class PlateformeAdmin(admin.ModelAdmin):
    list_display = ("nom", "cree_le")


@admin.register(Artiste)
class ArtisteAdmin(admin.ModelAdmin):
    list_display = ("nom", "pays_origine")
    search_fields = ("nom", "pays_origine")


class ParoleInline(admin.TabularInline):
    model = Parole
    extra = 0


@admin.register(Morceau)
class MorceauAdmin(admin.ModelAdmin):
    list_display = ("code", "titre", "genre", "duree_secondes", "lyrics_source")
    list_filter = ("genre",)
    search_fields = ("code", "titre", "interpretes__nom")
    inlines = [ParoleInline]


@admin.register(Parole)
class ParoleAdmin(admin.ModelAdmin):
    list_display = ("morceau", "seconde_debut", "langue", "texte")


@admin.register(SessionReconnaissance)
class SessionReconnaissanceAdmin(admin.ModelAdmin):
    list_display = ("id", "statut", "score_confiance", "morceau_detecte", "position_depart_secondes", "cree_le")
    list_filter = ("statut",)
