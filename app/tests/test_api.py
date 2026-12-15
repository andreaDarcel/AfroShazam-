from pathlib import Path
import tempfile
from unittest.mock import patch
import wave

from django.core.files.uploadedfile import SimpleUploadedFile
from django.test import TestCase, TransactionTestCase, override_settings
import numpy as np

from catalog.models import Morceau, SessionReconnaissance
from services.deezer_client import DeezerTrackMedia
from services.fingerprint import ShazamMatchData, index_catalog
from services.lrc_parser import ParsedLyricLine
from services.lrclib_client import LyricsLookupResult
from services.matching import compute_resume_position


def _fake_shazam_hit():
    return ShazamMatchData(
        reconnu=True,
        shazam_key="620337069",
        titre="Étoile du Wouri",
        artistes=["Coco Argentée", "Petit Pays"],
        genre="MAKOSSA",
        cover_url="https://example.com/cover.jpg",
        preview_url="",
        shazam_url="https://www.shazam.com/track/620337069",
        offset_seconds=54.2,
        score_confiance=0.96,
        shazam_lyrics=["Lumière sur les eaux", "Étoile du Wouri"],
        processing_seconds=0.45,
        mode="original",
    )


def _fake_deezer():
    return DeezerTrackMedia(
        preview_url="https://cdn-preview.example.com/etoile.mp3",
        cover_url="https://cdn-cover.example.com/etoile.jpg",
        duration_seconds=215,
    )


def _fake_lrclib():
    return LyricsLookupResult(
        synced_lines=[
            ParsedLyricLine(seconde_debut=12, langue="dua", texte="O si ma bwa na mba"),
            ParsedLyricLine(seconde_debut=28, langue="fr", texte="Lumière dorée sur l'eau du Wouri"),
        ],
        plain_lyrics="O si ma bwa na mba\nLumière dorée sur l'eau du Wouri",
        source="lrclib",
    )


def _build_melodic_wav_bytes(bpm: float, freqs: list[float], sample_rate: int = 22050) -> bytes:
    beat_sec = 60.0 / bpm
    samples_all = []
    for f in freqs:
        n = int(sample_rate * beat_sec)
        t = np.arange(n, dtype=np.float64) / sample_rate
        env = np.minimum(1.0, t / 0.02) * np.exp(-t * 3.5)
        samples_all.append(0.55 * env * np.sin(2.0 * np.pi * f * t))
    sig = np.concatenate(samples_all)
    pcm = np.clip(sig * 32767.0, -32767, 32767).astype(np.int16)
    with tempfile.NamedTemporaryFile(suffix=".wav", delete=False) as tf:
        tmp_path = Path(tf.name)
    try:
        with wave.open(str(tmp_path), "wb") as wf:
            wf.setnchannels(1)
            wf.setsampwidth(2)
            wf.setframerate(sample_rate)
            wf.writeframes(pcm.tobytes())
        return tmp_path.read_bytes()
    finally:
        tmp_path.unlink(missing_ok=True)


class ApiEndpointsTests(TestCase):
    def setUp(self):
        self.tmp_dir = Path(tempfile.mkdtemp())

    def test_resume_position_formula_and_clamp(self):
        self.assertEqual(compute_resume_position(54.2, 6.0, 0.8, 215), 61.0)
        self.assertEqual(compute_resume_position(210.0, 8.0, 1.5, 215), 214.0)

    def test_reconnaitre_sync_and_history_endpoints(self):
        with (
            override_settings(RECORDINGS_DIR=self.tmp_dir),
            patch("services.events.recognize_with_shazam", return_value=_fake_shazam_hit()),
            patch("services.events.fetch_deezer_media", return_value=_fake_deezer()),
            patch("services.events.fetch_lyrics_from_lrclib", return_value=_fake_lrclib()),
        ):
            upload = SimpleUploadedFile("mic.webm", b"fake-audio-bytes", content_type="audio/webm")
            resp = self.client.post(
                "/api/reconnaitre/?sync=1",
                {"audio": upload, "capture_duration": "6.0", "mode": "original"},
                HTTP_ORIGIN="http://localhost:5173",
            )
            self.assertEqual(resp.status_code, 200)
            self.assertEqual(resp["Access-Control-Allow-Origin"], "http://localhost:5173")
            payload = resp.json()
            self.assertTrue(payload["reconnu"])
            self.assertEqual(payload["statut"], "DETECTE")
            self.assertEqual(payload["mode"], "original")
            self.assertGreaterEqual(payload["position_depart_secondes"], 60.2)
            self.assertLessEqual(payload["position_depart_secondes"], 214.0)
            self.assertEqual(payload["morceau"]["titre"], "Étoile du Wouri")
            self.assertEqual(payload["morceau"]["audio_url"], "https://cdn-preview.example.com/etoile.mp3")
            self.assertEqual(payload["morceau"]["paroles"][0]["langue_label"], "Duala")

            resp_list = self.client.get("/api/morceaux/?genre=MAKOSSA")
            self.assertEqual(resp_list.status_code, 200)
            self.assertEqual(resp_list.json()["count"], 1)

            code = payload["morceau"]["code"]
            resp_txt = self.client.get(f"/api/morceaux/{code}/lyrics.txt")
            self.assertEqual(resp_txt.status_code, 200)
            self.assertIn("text/plain", resp_txt["Content-Type"])
            self.assertIn("O si ma bwa na mba", resp_txt.content.decode("utf-8"))

            resp_sessions = self.client.get("/api/sessions/")
            self.assertEqual(resp_sessions.status_code, 200)
            self.assertEqual(resp_sessions.json()["results"][0]["morceau"]["titre"], "Étoile du Wouri")

            resp_health = self.client.get("/api/health/")
            self.assertEqual(resp_health.status_code, 200)
            self.assertEqual(resp_health.json()["counts"]["morceaux_decouverts"], 1)

        with (
            override_settings(RECORDINGS_DIR=self.tmp_dir),
            patch("services.events.recognize_with_shazam", return_value=ShazamMatchData(reconnu=False)),
        ):
            upload_miss = SimpleUploadedFile("silence.webm", b"silence", content_type="audio/webm")
            resp_miss = self.client.post("/api/reconnaitre/?sync=1", {"audio": upload_miss})
            self.assertEqual(resp_miss.status_code, 200)
            miss_payload = resp_miss.json()
            self.assertFalse(miss_payload["reconnu"])
            self.assertEqual(miss_payload["statut"], "NON_RECONNU")
            self.assertIsNone(miss_payload["morceau"])
            self.assertEqual(SessionReconnaissance.objects.filter(statut="NON_RECONNU").count(), 1)

    def test_humming_beta_mode_and_index_catalog(self):
        idx_res = index_catalog()
        self.assertGreaterEqual(idx_res["indexed_count"], 4)

        wav_bytes = _build_melodic_wav_bytes(
            142.0,
            [220.0, 261.6, 311.1, 349.2, 349.2, 311.1, 293.7, 246.9, 220.0, 293.7, 349.2, 392.0],
        )
        with (
            override_settings(RECORDINGS_DIR=self.tmp_dir, AFROSHAZAM_ENABLE_DEEZER=False, AFROSHAZAM_ENABLE_LRCLIB=False),
        ):
            upload_hum = SimpleUploadedFile("hum.wav", wav_bytes, content_type="audio/wav")
            resp = self.client.post(
                "/api/reconnaitre/?sync=1",
                {"audio": upload_hum, "mode": "humming", "capture_duration": "5.0"},
            )
            self.assertEqual(resp.status_code, 200)
            data = resp.json()
            self.assertTrue(data["reconnu"])
            self.assertEqual(data["mode"], "humming")
            self.assertEqual(data["morceau"]["titre"], "Fallait pas")
            self.assertGreater(len(data["morceau"]["paroles"]), 0)


class ApiAsyncEdaTests(TransactionTestCase):
    def setUp(self):
        self.tmp_dir = Path(tempfile.mkdtemp())

    def test_reconnaitre_async_sse_flow(self):
        with (
            override_settings(RECORDINGS_DIR=self.tmp_dir),
            patch("services.events.recognize_with_shazam", return_value=_fake_shazam_hit()),
            patch("services.events.fetch_deezer_media", return_value=_fake_deezer()),
            patch("services.events.fetch_lyrics_from_lrclib", return_value=_fake_lrclib()),
        ):
            upload = SimpleUploadedFile("mic_async.webm", b"fake-audio-bytes", content_type="audio/webm")
            resp = self.client.post("/api/reconnaitre/", {"audio": upload, "capture_duration": "4.0"})
            self.assertEqual(resp.status_code, 202)
            info = resp.json()

            sse = self.client.get(info["events_url"])
            self.assertEqual(sse.status_code, 200)
            body = b"".join(sse.streaming_content).decode("utf-8")
            self.assertIn("event: AudioCaptured", body)
            self.assertIn("event: TrackIdentified", body)
            self.assertIn("event: MediaEnriched", body)
            self.assertIn("event: LyricsResolved", body)
            self.assertIn("event: RecognitionCompleted", body)
            self.assertEqual(Morceau.objects.count(), 1)
