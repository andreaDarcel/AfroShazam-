"""Orchestration de la reconnaissance (Audio original ShazamIO vs Fredonnement Bêta) et synchronisation."""
from pathlib import Path
import time

from django.db import transaction

from catalog.models import Artiste, Morceau, Parole, Plateforme, SessionReconnaissance
from .deezer_client import fetch_deezer_media
from .fingerprint import ShazamMatchData, recognize_with_shazam
from .humming import recognize_humming
from .lrclib_client import fetch_lyrics_from_lrclib
from .validators import validate_morceau_has_interpretes

MODE_ORIGINAL = "original"
MODE_HUMMING = "humming"


def compute_resume_position(
    offset_detecte: float,
    duree_enregistrement: float,
    temps_requete: float,
    duree_secondes: int,
) -> float:
    """Calcule la position exacte de reprise (offset + enregistrement + requête) bornée à duree_secondes - 1."""
    raw = (
        max(0.0, float(offset_detecte or 0.0))
        + max(0.0, float(duree_enregistrement or 0.0))
        + max(0.0, float(temps_requete or 0.0))
    )
    max_pos = max(0.0, float(duree_secondes or 1) - 1.0)
    return round(min(raw, max_pos), 2)


def run_matching_pipeline(
    session_id: int,
    audio_path: Path,
    mode: str = MODE_ORIGINAL,
    capture_duration: float = 0.0,
    emit_fn=None,
    event_cls=None,
    shazam_fn=None,
    humming_fn=None,
    deezer_fn=None,
    lrclib_fn=None,
) -> ShazamMatchData:
    """Exécute la reconnaissance selon le mode choisi et persiste le morceau + paroles complètes."""
    t0 = time.perf_counter()
    selected_mode = MODE_HUMMING if mode == MODE_HUMMING else MODE_ORIGINAL
    session = SessionReconnaissance.objects.get(pk=session_id)

    recognize_orig = shazam_fn or recognize_with_shazam
    recognize_hum = humming_fn or recognize_humming
    get_deezer = deezer_fn or fetch_deezer_media
    get_lyrics = lrclib_fn or fetch_lyrics_from_lrclib

    if selected_mode == MODE_HUMMING:
        match_data = recognize_hum(audio_path)
    else:
        match_data = recognize_orig(audio_path)

    if not match_data.reconnu:
        session.statut = SessionReconnaissance.STATUT_NON_RECONNU
        session.score_confiance = 0.0
        session.morceau_detecte = None
        session.position_depart_secondes = None
        session.mode = selected_mode
        session.save()
        if emit_fn and event_cls:
            emit_fn(
                event_cls(
                    event_type="TrackNotRecognized",
                    session_id=session_id,
                    payload={
                        "statut": SessionReconnaissance.STATUT_NON_RECONNU,
                        "score_confiance": 0.0,
                        "mode": selected_mode,
                    },
                )
            )
        return match_data

    if emit_fn and event_cls:
        emit_fn(
            event_cls(
                event_type="TrackIdentified",
                session_id=session_id,
                payload={
                    "titre": match_data.titre,
                    "artiste": " • ".join(match_data.artistes),
                    "genre": match_data.genre,
                    "cover_url": match_data.cover_url,
                    "offset_seconds": match_data.offset_seconds,
                    "score_confiance": match_data.score_confiance,
                    "mode": selected_mode,
                },
            )
        )

    primary_artist = match_data.artistes[0] if match_data.artistes else ""
    deezer_media = get_deezer(match_data.titre, primary_artist)
    preview_url = match_data.preview_url or deezer_media.preview_url
    if selected_mode == MODE_ORIGINAL and deezer_media.preview_url:
        preview_url = deezer_media.preview_url

    cover_url = match_data.cover_url or deezer_media.cover_url
    duree_secondes = (
        deezer_media.duration_seconds
        if deezer_media.duration_seconds > 0
        else (match_data.duree_secondes if match_data.duree_secondes > 0 else 180)
    )

    if emit_fn and event_cls:
        emit_fn(
            event_cls(
                event_type="MediaEnriched",
                session_id=session_id,
                payload={"has_preview": bool(preview_url), "duree_secondes": duree_secondes},
            )
        )

    synced_lines = list(match_data.lrc_lines or [])
    plain_lyrics = match_data.plain_lyrics or ""
    lyrics_source = match_data.lyrics_source or ""

    if not synced_lines:
        lrclib_res = get_lyrics(
            track_title=match_data.titre,
            artist_name=primary_artist,
            duration_seconds=duree_secondes,
        )
        synced_lines = lrclib_res.synced_lines or synced_lines
        if lrclib_res.plain_lyrics:
            plain_lyrics = lrclib_res.plain_lyrics
        if lrclib_res.source:
            lyrics_source = lrclib_res.source

    if not plain_lyrics and match_data.shazam_lyrics:
        plain_lyrics = "\n".join(match_data.shazam_lyrics)
        lyrics_source = lyrics_source or "shazam"
    elif synced_lines and not lyrics_source:
        lyrics_source = "lrclib"

    temps_requete = time.perf_counter() - t0
    resume_pos = compute_resume_position(
        offset_detecte=match_data.offset_seconds,
        duree_enregistrement=capture_duration,
        temps_requete=temps_requete,
        duree_secondes=duree_secondes,
    )

    track_code = (
        match_data.morceau_code
        or (f"shazam-{match_data.shazam_key}" if match_data.shazam_key else f"track-{session_id}")
    )
    plateforme = Plateforme.get_default()

    with transaction.atomic():
        morceau = (
            Morceau.objects.filter(shazam_key=match_data.shazam_key).first()
            if match_data.shazam_key
            else None
        )
        if morceau is None:
            morceau = Morceau.objects.filter(code=track_code).first()

        if morceau is None:
            morceau = Morceau.objects.create(
                plateforme=plateforme,
                code=track_code,
                shazam_key=match_data.shazam_key,
                titre=match_data.titre,
                duree_secondes=duree_secondes,
                genre=match_data.genre,
                empreinte_audio=f"{selected_mode}:{match_data.shazam_key or track_code}",
                cover_url=cover_url,
                preview_url=preview_url,
                shazam_url=match_data.shazam_url,
                plain_lyrics=plain_lyrics,
                lyrics_source=lyrics_source,
            )
        else:
            morceau.titre = match_data.titre
            morceau.genre = match_data.genre
            morceau.duree_secondes = max(morceau.duree_secondes, duree_secondes)
            if cover_url:
                morceau.cover_url = cover_url
            if preview_url:
                morceau.preview_url = preview_url
            if match_data.shazam_url:
                morceau.shazam_url = match_data.shazam_url
            if plain_lyrics:
                morceau.plain_lyrics = plain_lyrics
                morceau.lyrics_source = lyrics_source
            morceau.save()

        artist_objs = []
        for nom in match_data.artistes or ["Artiste inconnu"]:
            pays = (match_data.artist_countries or {}).get(nom, "")
            artiste_obj, created = Artiste.objects.get_or_create(
                nom=nom,
                defaults={"plateforme": plateforme, "pays_origine": pays},
            )
            if not created and pays and not artiste_obj.pays_origine:
                artiste_obj.pays_origine = pays
                artiste_obj.save()
            artist_objs.append(artiste_obj)

        morceau.interpretes.set(artist_objs)
        validate_morceau_has_interpretes(morceau)

        if synced_lines:
            morceau.paroles.all().delete()
            Parole.objects.bulk_create(
                [
                    Parole(
                        morceau=morceau,
                        texte=line.texte,
                        langue=line.langue,
                        seconde_debut=line.seconde_debut,
                    )
                    for line in synced_lines
                    if 0 <= line.seconde_debut < morceau.duree_secondes
                ]
            )

        session.statut = SessionReconnaissance.STATUT_DETECTE
        session.score_confiance = match_data.score_confiance
        session.morceau_detecte = morceau
        session.position_depart_secondes = resume_pos
        session.mode = selected_mode
        session.save()

    if emit_fn and event_cls:
        emit_fn(
            event_cls(
                event_type="LyricsResolved",
                session_id=session_id,
                payload={
                    "synced_count": len(synced_lines),
                    "has_plain_lyrics": bool(plain_lyrics),
                    "source": lyrics_source or "none",
                    "position_depart_secondes": resume_pos,
                },
            )
        )

    return match_data
