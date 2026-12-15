"""Architecture orientée événements (EDA) + diffusion SSE temps réel pour AfroShazam."""
from collections import defaultdict
from concurrent.futures import ThreadPoolExecutor
from dataclasses import dataclass, field
from datetime import datetime, timezone
from pathlib import Path
import threading
import time
from typing import Any

from django.db import OperationalError, close_old_connections

from catalog.models import SessionReconnaissance
from .deezer_client import fetch_deezer_media
from .fingerprint import ShazamMatchData, recognize_with_shazam
from .humming import recognize_humming
from .lrclib_client import fetch_lyrics_from_lrclib
from .matching import MODE_ORIGINAL, run_matching_pipeline


@dataclass
class DomainEvent:
    event_type: str
    session_id: int
    payload: dict[str, Any]
    timestamp: str = field(default_factory=lambda: datetime.now(timezone.utc).isoformat())


class SessionEventBus:
    """Bus d'événements découplé : AudioCaptured -> TrackIdentified -> MediaEnriched -> LyricsResolved."""

    def __init__(self) -> None:
        self._lock = threading.Lock()
        self._conditions: dict[int, threading.Condition] = {}
        self._history: dict[int, list[DomainEvent]] = defaultdict(list)
        self._done: dict[int, bool] = {}
        self._executor = ThreadPoolExecutor(max_workers=3, thread_name_prefix="afroshazam-eda")

    def _get_condition(self, session_id: int) -> threading.Condition:
        with self._lock:
            if session_id not in self._conditions:
                self._conditions[session_id] = threading.Condition(self._lock)
            return self._conditions[session_id]

    def publish(self, event: DomainEvent, is_terminal: bool = False) -> None:
        cond = self._get_condition(event.session_id)
        with cond:
            self._history[event.session_id].append(event)
            if is_terminal:
                self._done[event.session_id] = True
            cond.notify_all()

    def stream_events(self, session_id: int, timeout: float = 45.0):
        cond = self._get_condition(session_id)
        cursor = 0
        waited = 0
        while True:
            with cond:
                events = self._history.get(session_id, [])
                while cursor >= len(events) and not self._done.get(session_id, False):
                    notified = cond.wait(timeout=1.0)
                    events = self._history.get(session_id, [])
                    waited += 1
                    if not notified and waited >= int(timeout):
                        yield DomainEvent(
                            event_type="Heartbeat",
                            session_id=session_id,
                            payload={"status": "timeout"},
                        )
                        return
                batch = events[cursor:]
                cursor = len(events)
                is_done = self._done.get(session_id, False)

            for ev in batch:
                yield ev

            if is_done and cursor >= len(self._history.get(session_id, [])):
                return

    def dispatch_audio_captured(
        self,
        session_id: int,
        audio_path: Path,
        serializer_fn,
        mode: str = MODE_ORIGINAL,
        capture_duration: float = 0.0,
    ) -> None:
        self.publish(
            DomainEvent(
                event_type="AudioCaptured",
                session_id=session_id,
                payload={
                    "statut": SessionReconnaissance.STATUT_EN_ATTENTE,
                    "mode": mode,
                    "message": "Capture audio reçue",
                },
            )
        )
        self._executor.submit(
            self._handle_audio_captured,
            session_id,
            audio_path,
            serializer_fn,
            mode,
            capture_duration,
        )

    def _handle_audio_captured(
        self,
        session_id: int,
        audio_path: Path,
        serializer_fn,
        mode: str = MODE_ORIGINAL,
        capture_duration: float = 0.0,
    ) -> None:
        close_old_connections()
        try:
            for attempt in range(6):
                try:
                    match_data = process_api_recognition_pipeline(
                        session_id,
                        audio_path,
                        emit_fn=self.publish,
                        mode=mode,
                        capture_duration=capture_duration,
                    )
                    session = (
                        SessionReconnaissance.objects.select_related("morceau_detecte")
                        .prefetch_related("morceau_detecte__interpretes", "morceau_detecte__paroles")
                        .get(pk=session_id)
                    )
                    payload = serializer_fn(session, match_data)
                    self.publish(
                        DomainEvent(
                            event_type="RecognitionCompleted",
                            session_id=session_id,
                            payload=payload,
                        ),
                        is_terminal=True,
                    )
                    break
                except OperationalError as exc:
                    if "locked" not in str(exc).lower() or attempt == 5:
                        raise
                    close_old_connections()
                    time.sleep(0.08 * (attempt + 1))
        except Exception as exc:
            try:
                session = SessionReconnaissance.objects.get(pk=session_id)
                session.statut = SessionReconnaissance.STATUT_NON_RECONNU
                session.score_confiance = 0.0
                session.morceau_detecte = None
                session.position_depart_secondes = None
                session.save()
            except Exception:
                pass
            self.publish(
                DomainEvent(
                    event_type="RecognitionFailed",
                    session_id=session_id,
                    payload={
                        "statut": SessionReconnaissance.STATUT_NON_RECONNU,
                        "reconnu": False,
                        "score_confiance": 0.0,
                        "position_depart_secondes": None,
                        "mode": mode,
                        "message": f"Erreur lors de l'analyse ({exc}).",
                        "morceau": None,
                    },
                ),
                is_terminal=True,
            )
        finally:
            try:
                if audio_path.exists():
                    audio_path.unlink()
            except Exception:
                pass
            close_old_connections()


event_bus = SessionEventBus()


def process_api_recognition_pipeline(
    session_id: int,
    audio_path: Path,
    emit_fn=None,
    mode: str = MODE_ORIGINAL,
    capture_duration: float = 0.0,
) -> ShazamMatchData:
    """Pipeline EDA unifié (Audio original ShazamIO vs Fredonnement Bêta)."""
    return run_matching_pipeline(
        session_id=session_id,
        audio_path=audio_path,
        mode=mode,
        capture_duration=capture_duration,
        emit_fn=emit_fn,
        event_cls=DomainEvent,
        shazam_fn=recognize_with_shazam,
        humming_fn=recognize_humming,
        deezer_fn=fetch_deezer_media,
        lrclib_fn=fetch_lyrics_from_lrclib,
    )
