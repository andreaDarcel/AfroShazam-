"""Client API Deezer (sans clé API) pour récupérer l'extrait audio preview, la pochette et la durée."""
from dataclasses import dataclass
import json
from urllib.parse import urlencode
from urllib.request import Request, urlopen

from django.conf import settings


@dataclass(frozen=True)
class DeezerTrackMedia:
    preview_url: str = ""
    cover_url: str = ""
    duration_seconds: int = 0


def fetch_deezer_media(title: str, artist: str) -> DeezerTrackMedia:
    """Recherche un morceau sur api.deezer.com pour obtenir l'extrait MP3 jouable et la pochette."""
    if not getattr(settings, "AFROSHAZAM_ENABLE_DEEZER", True):
        return DeezerTrackMedia()

    query = f"{artist} {title}".strip()
    if not query:
        return DeezerTrackMedia()

    url = f"https://api.deezer.com/search?{urlencode({'q': query, 'limit': 1})}"
    req = Request(url, headers={"User-Agent": "AfroShazam-ENSPD/1.0"})
    timeout = float(getattr(settings, "AFROSHAZAM_API_TIMEOUT", 6.0))

    try:
        with urlopen(req, timeout=timeout) as resp:
            if resp.status != 200:
                return DeezerTrackMedia()
            payload = json.loads(resp.read().decode("utf-8"))
    except Exception:
        return DeezerTrackMedia()

    items = payload.get("data") or []
    if not items:
        return DeezerTrackMedia()

    item = items[0]
    album = item.get("album") or {}
    cover = album.get("cover_xl") or album.get("cover_big") or album.get("cover_medium") or ""
    preview = item.get("preview") or ""
    duration = int(item.get("duration") or 0)

    return DeezerTrackMedia(
        preview_url=str(preview),
        cover_url=str(cover),
        duration_seconds=max(0, duration),
    )
