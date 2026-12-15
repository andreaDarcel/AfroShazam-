"""Vues HTTP/REST et flux SSE orientés événements pour AfroShazam (API pure)."""
from datetime import datetime, timezone
import json
from pathlib import Path
import uuid

from django.conf import settings
from django.db.models import Count, Q
from django.http import HttpResponse, JsonResponse, StreamingHttpResponse
from django.views.decorators.csrf import csrf_exempt
from rest_framework import status
from rest_framework.decorators import api_view
from rest_framework.response import Response

from services.events import event_bus, process_api_recognition_pipeline
from services.fingerprint import index_catalog
from services.matching import MODE_HUMMING, MODE_ORIGINAL
from services.validators import get_language_label
from .models import Artiste, Morceau, Parole, Plateforme, SessionReconnaissance
from .serializers import (
    serialize_artiste,
    serialize_morceau_detail,
    serialize_morceau_summary,
    serialize_recognition_response,
    serialize_session,
)


@api_view(["GET"])
def api_root_view(request):
    """Point d'entrée de l'API REST Django (le frontend React/Vite tourne séparément)."""
    return Response(
        {
            "service": "AfroShazam REST API",
            "status": "ok",
            "endpoints": {
                "health": "/api/health/",
                "reconnaitre": "/api/reconnaitre/",
                "morceaux": "/api/morceaux/",
                "sessions": "/api/sessions/",
                "artistes": "/api/artistes/",
                "index_catalog": "/api/index-catalog/",
            },
        }
    )


@api_view(["GET"])
def health_view(request):
    return Response(
        {
            "status": "ok",
            "mode": "rest-api-eda",
            "plateforme": Plateforme.get_default().nom,
            "counts": {
                "artistes": Artiste.objects.count(),
                "morceaux_decouverts": Morceau.objects.count(),
                "paroles": Parole.objects.count(),
                "sessions": SessionReconnaissance.objects.count(),
            },
        }
    )


@api_view(["POST"])
def index_catalog_view(request):
    """Indexe manuellement le catalogue local (app/data + app/media/tracks) et ses signatures mélodiques."""
    res = index_catalog()
    return Response(
        {"indexed_count": res["indexed_count"], "codes": [t["code"] for t in res["tracks"]]},
        status=status.HTTP_200_OK,
    )


@api_view(["GET"])
def morceaux_list_view(request):
    """Retourne les morceaux du catalogue."""
    qs = Morceau.objects.prefetch_related("interpretes", "paroles").all()

    genre = (request.query_params.get("genre") or "").strip()
    if genre:
        qs = qs.filter(genre__iexact=genre)

    query = (request.query_params.get("q") or "").strip()
    if query:
        qs = qs.filter(
            Q(titre__icontains=query)
            | Q(code__icontains=query)
            | Q(interpretes__nom__icontains=query)
        ).distinct()

    items = [serialize_morceau_summary(m) for m in qs]
    return Response({"count": len(items), "results": items})


@api_view(["GET"])
def morceau_detail_view(request, code: str):
    morceau = (
        Morceau.objects.prefetch_related("interpretes", "paroles")
        .filter(code=code)
        .first()
    )
    if morceau is None:
        return Response({"error": f"Morceau '{code}' introuvable."}, status=status.HTTP_404_NOT_FOUND)
    return Response(serialize_morceau_detail(morceau))


@api_view(["GET"])
def morceau_lyrics_txt_view(request, code: str):
    """Retourne les paroles complètes d'un morceau au format .txt UTF-8 téléchargeable."""
    morceau = (
        Morceau.objects.prefetch_related("interpretes", "paroles")
        .filter(code=code)
        .first()
    )
    if morceau is None:
        return Response({"error": f"Morceau '{code}' introuvable."}, status=status.HTTP_404_NOT_FOUND)

    include_ts = request.query_params.get("timestamps", "1") != "0"
    artists = ", ".join(
        f"{a.nom} ({a.pays_origine})" if a.pays_origine else a.nom
        for a in morceau.interpretes.all()
    ) or "Artiste inconnu"

    lines = [
        "========================================",
        "AFROSHAZAM STUDIO - PAROLES COMPLÈTES",
        "========================================",
        f"Titre   : {morceau.titre}",
        f"Artiste : {artists}",
        f"Genre   : {morceau.genre}",
        "========================================",
        "",
    ]

    paroles = list(morceau.paroles.order_by("seconde_debut", "id"))
    if paroles:
        for p in paroles:
            mm, ss = divmod(int(p.seconde_debut), 60)
            if include_ts:
                lines.append(f"[{mm:02d}:{ss:02d}] ({get_language_label(p.langue)}) {p.texte}")
            else:
                lines.append(p.texte)
    elif morceau.plain_lyrics.strip():
        lines.append(morceau.plain_lyrics.strip())
    else:
        lines.append("(Aucune parole disponible pour ce morceau.)")

    content = "\r\n".join(lines) + "\r\n"
    resp = HttpResponse(content, content_type="text/plain; charset=utf-8")
    safe_code = "".join(ch if ch.isalnum() or ch in ("-", "_") else "_" for ch in morceau.code)
    resp["Content-Disposition"] = f'attachment; filename="paroles_{safe_code}.txt"'
    return resp


@api_view(["GET"])
def artistes_list_view(request):
    artistes = Artiste.objects.annotate(nb_morceaux=Count("morceaux")).order_by("nom")
    results = []
    for a in artistes:
        data = serialize_artiste(a)
        data["nb_morceaux"] = a.nb_morceaux
        results.append(data)
    return Response({"count": len(results), "results": results})


@api_view(["GET"])
def sessions_list_view(request):
    sessions = (
        SessionReconnaissance.objects.select_related("morceau_detecte")
        .prefetch_related("morceau_detecte__interpretes", "morceau_detecte__paroles")
        .all()[:40]
    )
    return Response({"count": len(sessions), "results": [serialize_session(s) for s in sessions]})


@api_view(["GET"])
def session_detail_view(request, session_id: int):
    session = (
        SessionReconnaissance.objects.select_related("morceau_detecte")
        .prefetch_related("morceau_detecte__interpretes", "morceau_detecte__paroles")
        .filter(pk=session_id)
        .first()
    )
    if session is None:
        return Response({"error": "Session introuvable."}, status=status.HTTP_404_NOT_FOUND)
    return Response(serialize_recognition_response(session))


def session_events_sse_view(request, session_id: int):
    """Flux SSE temps réel : AudioCaptured -> TrackIdentified -> MediaEnriched -> LyricsResolved -> RecognitionCompleted."""
    if not SessionReconnaissance.objects.filter(pk=session_id).exists():
        return JsonResponse({"error": "Session introuvable."}, status=404)

    def event_stream():
        for domain_event in event_bus.stream_events(session_id, timeout=45.0):
            data = json.dumps(
                {
                    "event": domain_event.event_type,
                    "session_id": domain_event.session_id,
                    "timestamp": domain_event.timestamp,
                    "payload": domain_event.payload,
                },
                ensure_ascii=False,
            )
            yield f"event: {domain_event.event_type}\ndata: {data}\n\n"

    response = StreamingHttpResponse(event_stream(), content_type="text/event-stream; charset=utf-8")
    response["Cache-Control"] = "no-cache"
    response["X-Accel-Buffering"] = "no"
    return response


@csrf_exempt
@api_view(["POST"])
def reconnaitre_view(request):
    """Reçoit une capture micro et orchestre la reconnaissance (original ou fredonnement)."""
    uploaded = request.FILES.get("audio")
    if uploaded is None:
        return Response(
            {"error": "Champ 'audio' manquant dans la requête multipart/form-data."},
            status=status.HTTP_400_BAD_REQUEST,
        )

    if uploaded.size == 0:
        return Response(
            {"error": "Le fichier audio capturé est vide."},
            status=status.HTTP_400_BAD_REQUEST,
        )

    raw_mode = (request.data.get("mode") or request.query_params.get("mode") or MODE_ORIGINAL).strip().lower()
    mode = MODE_HUMMING if raw_mode == MODE_HUMMING else MODE_ORIGINAL

    try:
        capture_duration = max(0.0, float(request.data.get("capture_duration") or 0.0))
    except (TypeError, ValueError):
        capture_duration = 0.0

    recordings_dir = Path(settings.RECORDINGS_DIR)
    recordings_dir.mkdir(parents=True, exist_ok=True)

    orig_ext = Path(uploaded.name).suffix.lower() or ".webm"
    if orig_ext not in {".webm", ".ogg", ".wav", ".mp3", ".m4a", ".mp4"}:
        orig_ext = ".webm"

    stamp = datetime.now(timezone.utc).strftime("%Y%m%d_%H%M%S")
    filename = f"capture_{stamp}_{uuid.uuid4().hex[:8]}{orig_ext}"
    saved_path = recordings_dir / filename

    with saved_path.open("wb") as dest:
        for chunk in uploaded.chunks():
            dest.write(chunk)

    session = SessionReconnaissance.objects.create(
        plateforme=Plateforme.get_default(),
        extrait_audio=f"recordings/{filename}",
        score_confiance=0.0,
        statut=SessionReconnaissance.STATUT_EN_ATTENTE,
        mode=mode,
    )

    sync_mode = (
        request.query_params.get("sync") == "1"
        or request.data.get("sync") in ("1", "true", True)
        or request.headers.get("X-AfroShazam-Sync") == "1"
    )

    if sync_mode:
        try:
            match_data = process_api_recognition_pipeline(
                session.id,
                saved_path,
                mode=mode,
                capture_duration=capture_duration,
            )
            session.refresh_from_db()
            return Response(
                serialize_recognition_response(session, match_data),
                status=status.HTTP_200_OK,
            )
        finally:
            if saved_path.exists():
                saved_path.unlink(missing_ok=True)

    event_bus.dispatch_audio_captured(
        session.id,
        saved_path,
        serialize_recognition_response,
        mode=mode,
        capture_duration=capture_duration,
    )
    return Response(
        {
            "statut": SessionReconnaissance.STATUT_EN_ATTENTE,
            "mode": mode,
            "session_id": session.id,
            "events_url": f"/api/sessions/{session.id}/events/",
            "result_url": f"/api/sessions/{session.id}/",
        },
        status=status.HTTP_202_ACCEPTED,
    )
