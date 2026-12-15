"""Configuration Django REST API du projet AfroShazam (CORS React + EDA + Fredonnement)."""
from pathlib import Path
import os

BACKEND_DIR = Path(__file__).resolve().parent.parent
BASE_DIR = BACKEND_DIR
APP_DIR = BACKEND_DIR.parent

SECRET_KEY = os.environ.get(
    "AFROSHAZAM_SECRET_KEY",
    "afroshazam-dev-local-key-change-in-production-2026",
)

DEBUG = os.environ.get("AFROSHAZAM_DEBUG", "1") == "1"

ALLOWED_HOSTS = ["127.0.0.1", "localhost", "*"]

INSTALLED_APPS = [
    "django.contrib.admin",
    "django.contrib.auth",
    "django.contrib.contenttypes",
    "django.contrib.sessions",
    "django.contrib.messages",
    "django.contrib.staticfiles",
    "corsheaders",
    "rest_framework",
    "catalog",
]

MIDDLEWARE = [
    "django.middleware.security.SecurityMiddleware",
    "corsheaders.middleware.CorsMiddleware",
    "django.contrib.sessions.middleware.SessionMiddleware",
    "django.middleware.common.CommonMiddleware",
    "django.middleware.csrf.CsrfViewMiddleware",
    "django.contrib.auth.middleware.AuthenticationMiddleware",
    "django.contrib.messages.middleware.MessageMiddleware",
    "django.middleware.clickjacking.XFrameOptionsMiddleware",
]

CORS_ALLOWED_ORIGINS = [
    "http://localhost:5173",
    "http://127.0.0.1:5173",
    "http://localhost:4173",
    "http://127.0.0.1:4173",
]
CORS_ALLOW_ALL_ORIGINS = False

ROOT_URLCONF = "afroshazam_project.urls"

TEMPLATES = [
    {
        "BACKEND": "django.template.backends.django.DjangoTemplates",
        "DIRS": [],
        "APP_DIRS": True,
        "OPTIONS": {
            "context_processors": [
                "django.template.context_processors.request",
                "django.contrib.auth.context_processors.auth",
                "django.contrib.messages.context_processors.messages",
            ],
        },
    },
]

WSGI_APPLICATION = "afroshazam_project.wsgi.application"
ASGI_APPLICATION = "afroshazam_project.asgi.application"

DATABASES = {
    "default": {
        "ENGINE": "django.db.backends.sqlite3",
        "NAME": BACKEND_DIR / "db.sqlite3",
        "OPTIONS": {
            "timeout": 20,
        },
    }
}

AUTH_PASSWORD_VALIDATORS = []

LANGUAGE_CODE = "fr-fr"
TIME_ZONE = "Africa/Douala"
USE_I18N = True
USE_TZ = True

DEFAULT_CHARSET = "utf-8"

STATIC_URL = "/static/"

MEDIA_URL = "/media/"
MEDIA_ROOT = APP_DIR / "media"
RECORDINGS_DIR = MEDIA_ROOT / "recordings"
TRACKS_DIR = MEDIA_ROOT / "tracks"
DATA_DIR = APP_DIR / "data"

DEFAULT_AUTO_FIELD = "django.db.models.BigAutoField"

REST_FRAMEWORK = {
    "DEFAULT_RENDERER_CLASSES": [
        "rest_framework.renderers.JSONRenderer",
    ],
    "DEFAULT_PARSER_CLASSES": [
        "rest_framework.parsers.JSONParser",
        "rest_framework.parsers.MultiPartParser",
        "rest_framework.parsers.FormParser",
    ],
}

# Configuration APIs externes
AFROSHAZAM_SHAZAM_LANGUAGE = os.environ.get("AFROSHAZAM_SHAZAM_LANGUAGE", "fr-FR")
AFROSHAZAM_SHAZAM_COUNTRY = os.environ.get("AFROSHAZAM_SHAZAM_COUNTRY", "FR")
AFROSHAZAM_ENABLE_LRCLIB = os.environ.get("AFROSHAZAM_ENABLE_LRCLIB", "1") == "1"
AFROSHAZAM_ENABLE_DEEZER = os.environ.get("AFROSHAZAM_ENABLE_DEEZER", "1") == "1"
AFROSHAZAM_API_TIMEOUT = float(os.environ.get("AFROSHAZAM_API_TIMEOUT", "6.0"))
