"""Routes API REST de l'application catalog."""
from django.urls import path

from . import views

urlpatterns = [
    path("health/", views.health_view, name="api-health"),
    path("index-catalog/", views.index_catalog_view, name="api-index-catalog"),
    path("reconnaitre/", views.reconnaitre_view, name="api-reconnaitre"),
    path("morceaux/", views.morceaux_list_view, name="api-morceaux-list"),
    path("morceaux/<str:code>/", views.morceau_detail_view, name="api-morceau-detail"),
    path("morceaux/<str:code>/lyrics.txt", views.morceau_lyrics_txt_view, name="api-morceau-lyrics-txt"),
    path("artistes/", views.artistes_list_view, name="api-artistes-list"),
    path("sessions/", views.sessions_list_view, name="api-sessions-list"),
    path("sessions/<int:session_id>/", views.session_detail_view, name="api-session-detail"),
    path("sessions/<int:session_id>/events/", views.session_events_sse_view, name="api-session-events"),
]
