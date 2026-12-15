"""Empreintes audio (ShazamIO pour audio original) et indexation spectrale/mélodique du catalogue."""
import asyncio
from dataclasses import dataclass, field
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import tempfile
import time
import wave

from django.conf import settings
import numpy as np
from shazamio import Serialize, Shazam

from .validators import normalize_genre

ARTIST_SPLIT_RE = re.compile(r"\s*(?:,|&|\bfeat\.?\b|\bft\.?\b|\bx\b)\s*", re.IGNORECASE)


def configure_ffmpeg_binary() -> str | None:
    """Garantit la présence de ffmpeg dans le PATH."""
    found = shutil.which("ffmpeg")
    if found:
        return found

    try:
        import imageio_ffmpeg

        exe = imageio_ffmpeg.get_ffmpeg_exe()
        if exe and Path(exe).exists():
            bin_dir = str(Path(exe).parent)
            if bin_dir not in os.environ.get("PATH", ""):
                os.environ["PATH"] = bin_dir + os.pathsep + os.environ.get("PATH", "")
            return exe
    except Exception:
        pass
    return None


@dataclass
class ShazamMatchData:
    reconnu: bool
    shazam_key: str = ""
    titre: str = ""
    artistes: list[str] = field(default_factory=list)
    genre: str = "AFROBEATS"
    cover_url: str = ""
    preview_url: str = ""
    shazam_url: str = ""
    offset_seconds: float = 0.0
    score_confiance: float = 0.0
    shazam_lyrics: list[str] = field(default_factory=list)
    processing_seconds: float = 0.0
    mode: str = "original"
    lrc_lines: list = field(default_factory=list)
    plain_lyrics: str = ""
    lyrics_source: str = ""
    morceau_code: str = ""
    duree_secondes: int = 0
    artist_countries: dict[str, str] = field(default_factory=dict)


def _split_artists(raw_subtitle: str | None) -> list[str]:
    if not raw_subtitle:
        return []
    parts = [p.strip() for p in ARTIST_SPLIT_RE.split(raw_subtitle) if p.strip()]
    unique: list[str] = []
    for p in parts:
        if p not in unique:
            unique.append(p)
    return unique or [raw_subtitle.strip()]


def _extract_preview_from_track(track_dict: dict) -> str:
    hub = track_dict.get("hub") or {}
    for action in hub.get("actions") or []:
        if action.get("type") == "uri" and action.get("uri"):
            return str(action["uri"])
    for opt in hub.get("options") or []:
        for action in opt.get("actions") or []:
            uri = action.get("uri") or ""
            if uri.endswith(".m4a") or uri.endswith(".mp3"):
                return str(uri)
    return ""


def _extract_lyrics_from_sections(sections: list[dict] | None) -> list[str]:
    for sec in sections or []:
        if sec.get("type") == "LYRICS" and sec.get("text"):
            return [str(line) for line in sec["text"]]
    return []


def prepare_pcm_wav(
    audio_path: Path,
    tmp_dir: Path,
    sample_rate: int = 44100,
    max_seconds: int = 12,
) -> Path:
    """Normalise tout format audio (.webm/.ogg/.mp3/.wav) en .wav PCM mono."""
    if audio_path.suffix.lower() == ".wav":
        try:
            with wave.open(str(audio_path), "rb") as wf:
                if wf.getnchannels() == 1 and wf.getframerate() == sample_rate and wf.getsampwidth() == 2:
                    return audio_path
        except Exception:
            pass

    ffmpeg_exe = configure_ffmpeg_binary()
    if not ffmpeg_exe:
        if audio_path.suffix.lower() == ".wav":
            return audio_path
        raise RuntimeError("Binaire ffmpeg introuvable pour décoder l'enregistrement audio.")

    wav_path = tmp_dir / "query.wav"
    cmd = [
        ffmpeg_exe,
        "-y",
        "-i",
        str(audio_path),
        "-t",
        str(max_seconds),
        "-ac",
        "1",
        "-ar",
        str(sample_rate),
        "-sample_fmt",
        "s16",
        str(wav_path),
    ]
    proc = subprocess.run(cmd, capture_output=True, text=True, check=False)
    if proc.returncode != 0 or not wav_path.exists():
        raise RuntimeError(f"Échec conversion ffmpeg : {proc.stderr[-300:]}")
    return wav_path


def read_wav_mono(wav_path: Path) -> tuple[np.ndarray, int]:
    """Lit un fichier WAV PCM et retourne un signal float32 normalisé dans [-1, 1] et son sample_rate."""
    with wave.open(str(wav_path), "rb") as wf:
        sr = wf.getframerate()
        channels = wf.getnchannels()
        sampwidth = wf.getsampwidth()
        frames = wf.readframes(wf.getnframes())

    if sampwidth == 2:
        data = np.frombuffer(frames, dtype=np.int16).astype(np.float32) / 32768.0
    elif sampwidth == 4:
        data = np.frombuffer(frames, dtype=np.int32).astype(np.float32) / 2147483648.0
    else:
        data = (np.frombuffer(frames, dtype=np.uint8).astype(np.float32) - 128.0) / 128.0

    if channels > 1:
        data = data.reshape(-1, channels).mean(axis=1)
    return data, sr


async def _recognize_async(audio_path: Path) -> ShazamMatchData:
    start_ts = time.perf_counter()
    lang = getattr(settings, "AFROSHAZAM_SHAZAM_LANGUAGE", "fr-FR")
    country = getattr(settings, "AFROSHAZAM_SHAZAM_COUNTRY", "FR")

    with tempfile.TemporaryDirectory() as tmp:
        wav_path = prepare_pcm_wav(audio_path, Path(tmp), sample_rate=44100, max_seconds=12)
        async with Shazam(language=lang, endpoint_country=country) as shazam:
            raw_res = await shazam.recognize(str(wav_path))
            full_track = Serialize.full_track(raw_res)

            if not full_track.track:
                return ShazamMatchData(
                    reconnu=False,
                    score_confiance=0.0,
                    processing_seconds=time.perf_counter() - start_ts,
                    mode="original",
                )

            track_dict = raw_res.get("track") or {}
            track = full_track.track
            matches = full_track.matches or []

            offset_seconds = max(0.0, float(matches[0].offset)) if matches else 0.0
            skew = abs(float(matches[0].time_skew)) if matches else 0.0
            score = max(0.65, min(0.99, 0.98 - skew * 15.0)) if matches else 0.75

            lyrics_lines = _extract_lyrics_from_sections(track_dict.get("sections"))
            if not lyrics_lines and track.key:
                try:
                    about = await shazam.track_about(int(track.key))
                    lyrics_lines = _extract_lyrics_from_sections(about.get("sections"))
                except Exception:
                    pass

            cover_url = (
                (track_dict.get("images") or {}).get("coverarthq")
                or (track_dict.get("images") or {}).get("coverart")
                or track.photo_url
                or ""
            )
            primary_genre = ((track_dict.get("genres") or {}).get("primary")) or ""
            preview_url = _extract_preview_from_track(track_dict) or (track.ringtone or "")

            return ShazamMatchData(
                reconnu=True,
                shazam_key=str(track.key),
                titre=track.title.strip(),
                artistes=_split_artists(track.subtitle),
                genre=normalize_genre(primary_genre),
                cover_url=cover_url,
                preview_url=preview_url,
                shazam_url=track.shazam_url or f"https://www.shazam.com/track/{track.key}",
                offset_seconds=round(offset_seconds, 2),
                score_confiance=round(score, 4),
                shazam_lyrics=lyrics_lines,
                processing_seconds=time.perf_counter() - start_ts,
                mode="original",
            )


def recognize_with_shazam(audio_path: Path) -> ShazamMatchData:
    """Point d'entrée synchrone appelant ShazamIO dans une boucle asyncio dédiée."""
    return asyncio.run(_recognize_async(audio_path))


def index_catalog() -> dict:
    """Indexe le catalogue local (app/data + app/media/tracks) en base SQLite et génère melodic_index.json."""
    from catalog.models import Artiste, Morceau, Parole, Plateforme
    from .humming import extract_melodic_features
    from .lrc_parser import parse_lrc_file
    from .validators import validate_morceau_has_interpretes

    app_dir = Path(getattr(settings, "APP_DIR", Path(settings.BASE_DIR).parent))
    data_dir = app_dir / "data"
    tracks_dir = Path(getattr(settings, "MEDIA_ROOT", app_dir / "media")) / "tracks"
    meta_path = data_dir / "catalog_metadata.json"
    index_path = data_dir / "melodic_index.json"

    if not meta_path.exists():
        return {"indexed_count": 0, "tracks": []}

    metadata = json.loads(meta_path.read_text(encoding="utf-8"))
    plateforme = Plateforme.get_default()
    indexed_entries: list[dict] = []

    for item in metadata.get("tracks", []):
        code = str(item["code"])
        titre = str(item["titre"])
        genre = normalize_genre(item.get("genre"))
        duree = int(item.get("duree_secondes") or 180)
        audio_file = str(item.get("audio_file") or "")
        lrc_file = str(item.get("lrc_file") or "")
        artistes_info = item.get("artistes") or []

        artist_objs = []
        artist_names = []
        artist_countries = {}
        for art in artistes_info:
            nom = str(art["nom"]).strip()
            pays = str(art.get("pays_origine") or "").strip().upper()
            obj, created = Artiste.objects.get_or_create(
                nom=nom,
                defaults={"plateforme": plateforme, "pays_origine": pays},
            )
            if not created and pays and not obj.pays_origine:
                obj.pays_origine = pays
                obj.save()
            artist_objs.append(obj)
            artist_names.append(obj.nom)
            if obj.pays_origine:
                artist_countries[obj.nom] = obj.pays_origine

        audio_url = f"/media/tracks/{audio_file}" if audio_file and (tracks_dir / audio_file).exists() else ""
        lrc_lines = []
        plain_lyrics = ""
        if lrc_file and (data_dir / lrc_file).exists():
            lrc_lines = parse_lrc_file(
                data_dir / lrc_file,
                default_language=str(item.get("default_language") or "fr"),
                duree_secondes=duree,
            )
            plain_lyrics = "\n".join(ln.texte for ln in lrc_lines)

        morceau = Morceau.objects.filter(code=code).first()
        if morceau is None:
            morceau = Morceau.objects.create(
                plateforme=plateforme,
                code=code,
                titre=titre,
                duree_secondes=duree,
                genre=genre,
                empreinte_audio=f"local:{code}",
                preview_url=audio_url,
                plain_lyrics=plain_lyrics,
                lyrics_source="lrc" if lrc_lines else "",
            )
        else:
            morceau.titre = titre
            morceau.genre = genre
            morceau.duree_secondes = max(morceau.duree_secondes, duree)
            if audio_url and not morceau.preview_url:
                morceau.preview_url = audio_url
            if plain_lyrics and not morceau.plain_lyrics:
                morceau.plain_lyrics = plain_lyrics
                morceau.lyrics_source = "lrc"
            morceau.save()

        if artist_objs:
            morceau.interpretes.set(artist_objs)
            validate_morceau_has_interpretes(morceau)

        if lrc_lines and not morceau.paroles.exists():
            Parole.objects.bulk_create(
                [
                    Parole(
                        morceau=morceau,
                        texte=ln.texte,
                        langue=ln.langue,
                        seconde_debut=ln.seconde_debut,
                    )
                    for ln in lrc_lines
                ]
            )

        signature = {
            "bpm": float(item.get("bpm") or 115.0),
            "contour": [float(v) for v in (item.get("contour") or [])],
            "chroma": [float(v) for v in (item.get("chroma") or [1.0] * 12)],
        }
        track_audio_path = tracks_dir / audio_file if audio_file else None
        if track_audio_path and track_audio_path.exists():
            try:
                feats = extract_melodic_features(track_audio_path)
                if len(feats.contour) >= 4:
                    signature["contour"] = feats.contour
                if feats.bpm:
                    signature["bpm"] = feats.bpm
                if len(feats.mean_chroma) == 12:
                    signature["chroma"] = feats.mean_chroma
            except Exception:
                pass

        indexed_entries.append(
            {
                "code": code,
                "titre": titre,
                "artistes": artist_names,
                "artist_countries": artist_countries,
                "genre": genre,
                "duree_secondes": duree,
                "audio_url": audio_url,
                "lrc_file": lrc_file,
                "default_language": str(item.get("default_language") or "fr"),
                "signature": signature,
            }
        )

    index_path.parent.mkdir(parents=True, exist_ok=True)
    index_path.write_text(
        json.dumps({"tracks": indexed_entries}, ensure_ascii=False, indent=2),
        encoding="utf-8",
    )
    return {"indexed_count": len(indexed_entries), "tracks": indexed_entries}
