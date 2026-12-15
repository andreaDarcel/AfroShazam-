"""Validateurs métier et invariants OCL du domaine AfroShazam."""
import re
from django.core.exceptions import ValidationError

GENRE_AFRICAIN_VALUES = (
    "BIKUTSI",
    "MAKOSSA",
    "AFROBEATS",
    "AMAPIANO",
    "NDOMBOLO",
    "COUPE_DECALE",
)

ISO_3166_ALPHA2_CODES = {
    "AO", "BF", "BI", "BJ", "BW", "CD", "CF", "CG", "CI", "CM", "CV", "DJ",
    "DZ", "EG", "ER", "ET", "GA", "GH", "GM", "GN", "GQ", "GW", "KE", "KM",
    "LR", "LS", "LY", "MA", "MG", "ML", "MR", "MU", "MW", "MZ", "NA", "NE",
    "NG", "RW", "SC", "SD", "SL", "SN", "SO", "SS", "ST", "SZ", "TD", "TG",
    "TN", "TZ", "UG", "ZA", "ZM", "ZW",
    "BE", "CA", "CH", "DE", "ES", "FR", "GB", "IT", "PT", "US",
}

ISO_639_PATTERN = re.compile(r"^[a-z]{2,3}$")
KNOWN_ISO_639_CODES = {
    "fr", "en", "es", "pt", "ar", "sw", "yo", "ig", "ha", "zu", "xh", "wo",
    "am", "om", "so", "rw", "rn", "sn", "st", "tn", "ts", "ve", "ss", "ny",
    "lg", "ln", "kg", "ff", "bm", "ee", "tw", "ak", "ti", "mg",
    "dua", "ewo", "lin", "bas", "bbj", "bum", "byv", "etu", "fmp", "gej",
    "kab", "kcg", "kik", "kmb", "lua", "luo", "men", "mos", "nso", "pcm",
    "srr", "tem", "tiv", "umb", "wol", "yao", "ybb", "zul", "und",
}

LANGUAGE_LABELS = {
    "fr": "Français",
    "en": "English",
    "ewo": "Ewondo",
    "dua": "Duala",
    "lin": "Lingala",
    "ln": "Lingala",
    "bas": "Bassa",
    "bbj": "Ghomálá'",
    "bum": "Bulu",
    "pcm": "Pidgin",
    "wo": "Wolof",
    "wol": "Wolof",
    "yo": "Yorùbá",
    "sw": "Swahili",
    "zu": "isiZulu",
    "zul": "isiZulu",
    "pt": "Português",
    "es": "Español",
    "ar": "Arabe",
    "und": "Langue N/A",
}

TRACK_CODE_PATTERN = re.compile(r"^[a-zA-Z0-9_-]{2,64}$")

GENRE_NORMALIZATION_MAP = {
    "BIKUTSI": "BIKUTSI",
    "MAKOSSA": "MAKOSSA",
    "AFROBEATS": "AFROBEATS",
    "AFRO-BEAT": "AFROBEATS",
    "AFROBEAT": "AFROBEATS",
    "AFRO": "AFROBEATS",
    "AFROPOP": "AFROBEATS",
    "AMAPIANO": "AMAPIANO",
    "NDOMBOLO": "NDOMBOLO",
    "COUPE DECALE": "COUPE_DECALE",
    "COUPE-DECALE": "COUPE_DECALE",
    "COUPÉ-DÉCALÉ": "COUPE_DECALE",
    "COUPE_DECALE": "COUPE_DECALE",
}


def get_language_label(code: str | None) -> str:
    norm = (code or "und").strip().lower()
    return LANGUAGE_LABELS.get(norm, norm.upper())


def normalize_genre(raw_genre: str | None) -> str:
    """Mappe un genre API vers GenreAfricain s'il correspond, sinon garde le libellé retourné par l'API."""
    if not raw_genre or not str(raw_genre).strip():
        return "AFROBEATS"
    cleaned = str(raw_genre).strip()
    upper = cleaned.upper().replace("_", " ")
    if upper in GENRE_NORMALIZATION_MAP:
        return GENRE_NORMALIZATION_MAP[upper]
    underscored = upper.replace(" ", "_").replace("-", "_")
    if underscored in GENRE_AFRICAIN_VALUES:
        return underscored
    for val in GENRE_AFRICAIN_VALUES:
        if val in underscored:
            return val
    return cleaned[:40]


def validate_iso_country_alpha2(value: str | None) -> str:
    if not value:
        return ""
    code = value.strip().upper()
    if len(code) != 2 or not code.isalpha() or code not in ISO_3166_ALPHA2_CODES:
        raise ValidationError(
            f"Code pays '{value}' invalide : un code ISO 3166-1 alpha-2 valide est requis (ex. CM, NG, ZA, CD, CI)."
        )
    return code


def validate_iso_language_639(value: str) -> str:
    if not value or not isinstance(value, str):
        raise ValidationError("Le code langue ISO 639 est obligatoire.")
    code = value.strip().lower()
    if not ISO_639_PATTERN.match(code) or code not in KNOWN_ISO_639_CODES:
        raise ValidationError(
            f"Code langue '{value}' invalide : utilisez un code ISO 639 valide (ex. fr, en, ewo, dua, lin)."
        )
    return code


def validate_positive_duration(value: int) -> int:
    if value is None or int(value) <= 0:
        raise ValidationError("Invariant OCL 'dureePositive' violé : duree_secondes doit être > 0.")
    return int(value)


def validate_confidence_score(value: float) -> float:
    if value is None or float(value) < 0.0 or float(value) > 1.0:
        raise ValidationError("Invariant OCL 'scoreValide' violé : score_confiance doit être compris entre 0.0 et 1.0.")
    return float(value)


def validate_track_code(value: str) -> str:
    if not value or not TRACK_CODE_PATTERN.match(value.strip()):
        raise ValidationError("Le code du morceau doit contenir entre 2 et 64 caractères alphanumériques ('-' ou '_').")
    return value.strip()


def validate_morceau_has_interpretes(morceau) -> None:
    """Vérifie l'invariant OCL 'auMoinsUnInterprete' (1..* interprètes)."""
    if morceau.pk and morceau.interpretes.count() < 1:
        raise ValidationError("Invariant OCL 'auMoinsUnInterprete' violé : un morceau doit avoir au moins un artiste.")
