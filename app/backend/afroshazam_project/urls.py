"""URLs de l'API REST AfroShazam (sans mélange HTML/JS/CSS)."""
from django.conf import settings
from django.conf.urls.static import static
from django.contrib import admin
from django.urls import include, path

from catalog.views import api_root_view

urlpatterns = [
    path("", api_root_view, name="api-root"),
    path("admin/", admin.site.urls),
    path("api/", include("catalog.urls")),
]

if settings.DEBUG:
    urlpatterns += static(settings.MEDIA_URL, document_root=settings.MEDIA_ROOT)
