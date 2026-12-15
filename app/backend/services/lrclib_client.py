"""Client API LRCLIB (gratuit, sans clé API) pour extraire les paroles synchronisées et le texte complet."""
from dataclasses import dataclass, field
import json
from urllib.parse import urlencode
from urllib.request import Request, urlopen

from django.conf import settings

from .lrc_parser import ParsedLyricLine, parse_lrc_content


@dataclass
class LyricsLookupResult:
    synced_lines: list[ParsedLyricLine] = field(default_factory=list)
    plain_lyrics: str = ""
    source: str = ""


def _http_get_json(url: str, timeout: float):
    req = Request(
        url,
        headers={"User-Agent": "AfroShazam-ENSPD/1.0 (https://github.com/andreaDarcel/AfroShazam-)"},
    )
    with urlopen(req, timeout=timeout) as resp:
        if resp.status != 200:
            return None
        return json.loads(resp.read().decode("utf-8"))


def fetch_lyrics_from_lrclib(
    track_title: str,
    artist_name: str,
    duration_seconds: int | None = None,
    default_language: str = "und",
) -> LyricsLookupResult:
    """Interroge lrclib.net (/api/get puis /api/search) pour obtenir paroles synchronisées + texte brut."""
    if not getattr(settings, "AFROSHAZAM_ENABLE_LRCLIB", True):
        return LyricsLookupResult()

    timeout = float(getattr(settings, "AFROSHAZAM_API_TIMEOUT", 6.0))
    candidate_payload = None

    get_params = {"track_name": track_title, "artist_name": artist_name}
    if duration_seconds and duration_seconds > 0:
        get_params["duration"] = int(duration_seconds)
    try:
        candidate_payload = _http_get_json(f"https://lrclib.net/api/get?{urlencode(get_params)}", timeout)
    except Exception:
        candidate_payload = None

    if not candidate_payload or (
        not candidate_payload.get("syncedLyrics") and not candidate_payload.get("plainLyrics")
    ):
        try:
            search_hits = _http_get_json(
                f"https://lrclib.net/api/search?{urlencode({'q': f'{artist_name} {track_title}'})}",
                timeout,
            )
            if isinstance(search_hits, list) and search_hits:
                with_sync = next((h for h in search_hits if h.get("syncedLyrics")), None)
                candidate_payload = with_sync or search_hits[0]
        except Exception:
            candidate_payload = None

    if not isinstance(candidate_payload, dict):
        return LyricsLookupResult()

    synced_raw = (candidate_payload.get("syncedLyrics") or "").strip()
    plain_raw = (candidate_payload.get("plainLyrics") or "").strip()

    synced_lines: list[ParsedLyricLine] = []
    if synced_raw:
        synced_lines = parse_lrc_content(
            synced_raw,
            default_language=default_language,
            duree_secondes=duration_seconds if duration_seconds and duration_seconds > 30 else None,
        )
        if not plain_raw and synced_lines:
            plain_raw = "\n".join(line.texte for line in synced_lines)

    if not synced_lines and not plain_raw:
        return LyricsLookupResult()

    return LyricsLookupResult(
        synced_lines=synced_lines,
        plain_lyrics=plain_raw,
        source="lrclib",
    )
