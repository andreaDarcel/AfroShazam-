"""Moteur isolé de reconnaissance par fredonnement (Mode Bêta) basé sur pitch F0, chromagramme et DTW."""
from dataclasses import dataclass, field
import json
from pathlib import Path
import tempfile
import time

from django.conf import settings
import numpy as np
from scipy.fft import rfft, rfftfreq
from scipy.ndimage import median_filter

from .fingerprint import ShazamMatchData, index_catalog, prepare_pcm_wav, read_wav_mono
from .lrc_parser import parse_lrc_file


@dataclass
class MelodicFeatures:
    contour: list[float] = field(default_factory=list)
    mean_chroma: list[float] = field(default_factory=list)
    bpm: float | None = None
    voiced_frames: int = 0
    rms_peak: float = 0.0
    duration_seconds: float = 0.0


def _estimate_frame_pitch_hz(frame: np.ndarray, sample_rate: int) -> tuple[float | None, float]:
    """Estime la fréquence fondamentale F0 (75..900 Hz) via autocorrélation normalisée + premier pic."""
    rms = float(np.sqrt(np.mean(frame * frame))) if len(frame) else 0.0
    if rms < 0.008:
        return None, rms

    min_lag = max(8, int(sample_rate / 900))
    max_lag = min(len(frame) // 2, int(sample_rate / 75))
    if max_lag <= min_lag + 2:
        return None, rms

    corrs = np.zeros(max_lag + 1, dtype=np.float64)
    n = len(frame)
    for lag in range(min_lag, max_lag + 1):
        a = frame[: n - lag]
        b = frame[lag:]
        denom = float(np.sqrt(np.dot(a, a) * np.dot(b, b)))
        if denom > 1e-8:
            corrs[lag] = float(np.dot(a, b) / denom)

    global_max = float(np.max(corrs[min_lag : max_lag + 1]))
    if global_max <= 0.52:
        return None, rms

    threshold = max(0.52, global_max * 0.90)
    best_lag = -1
    for lag in range(min_lag + 1, max_lag):
        c = corrs[lag]
        if c >= threshold and c >= corrs[lag - 1] and c >= corrs[lag + 1]:
            best_lag = lag
            break

    if best_lag < 0:
        best_lag = int(min_lag + np.argmax(corrs[min_lag : max_lag + 1]))

    lag_float = float(best_lag)
    if min_lag < best_lag < max_lag:
        y1, y2, y3 = corrs[best_lag - 1], corrs[best_lag], corrs[best_lag + 1]
        denom = y1 - 2.0 * y2 + y3
        if abs(denom) > 1e-6:
            shift = 0.5 * (y1 - y3) / denom
            if abs(shift) < 1.0:
                lag_float += float(shift)

    return float(sample_rate / lag_float), rms


def _frame_chroma(frame: np.ndarray, freqs: np.ndarray) -> np.ndarray:
    """Calcule un vecteur chroma normalisé sur 12 demi-tons pour une fenêtre audio."""
    windowed = frame * np.hanning(len(frame))
    mag = np.abs(rfft(windowed))
    chroma = np.zeros(12, dtype=np.float64)

    mask = (freqs >= 70.0) & (freqs <= 1800.0)
    valid_freqs = freqs[mask]
    valid_mag = mag[mask]
    if len(valid_freqs) == 0:
        return chroma

    midi_bins = np.round(69.0 + 12.0 * np.log2(valid_freqs / 440.0)).astype(int) % 12
    np.add.at(chroma, midi_bins, valid_mag)
    norm = float(np.linalg.norm(chroma))
    if norm > 1e-8:
        chroma /= norm
    return chroma


def _resample_contour(values: np.ndarray, target_len: int = 24) -> list[float]:
    if len(values) == 0:
        return []
    if len(values) == 1:
        return [0.0] * target_len
    x_old = np.linspace(0.0, 1.0, num=len(values))
    x_new = np.linspace(0.0, 1.0, num=target_len)
    resampled = np.interp(x_new, x_old, values)
    centered = resampled - float(np.mean(resampled))
    return [round(float(v), 3) for v in centered]


def extract_melodic_features(audio_path: Path) -> MelodicFeatures:
    """Extrait la courbe mélodique relative (F0), le chromagramme moyen et le tempo BPM."""
    sample_rate = 22050
    with tempfile.TemporaryDirectory() as tmp:
        wav_path = prepare_pcm_wav(audio_path, Path(tmp), sample_rate=sample_rate, max_seconds=15)
        signal, sr = read_wav_mono(wav_path)

    if len(signal) < 2048:
        return MelodicFeatures()

    win_size = 2048
    hop_size = 1024
    freqs = rfftfreq(win_size, d=1.0 / sr)

    midi_notes: list[float] = []
    chromas: list[np.ndarray] = []
    onset_times_ms: list[float] = []
    avg_energy = 0.015
    last_onset_ms = -500.0
    rms_peak = 0.0

    for offset in range(0, len(signal) - win_size + 1, hop_size):
        frame = signal[offset : offset + win_size]
        elapsed_ms = (offset / sr) * 1000.0
        freq, rms = _estimate_frame_pitch_hz(frame, sr)
        rms_peak = max(rms_peak, rms)

        if rms > max(0.016, avg_energy * 1.45) and (elapsed_ms - last_onset_ms) > 165.0:
            onset_times_ms.append(elapsed_ms)
            last_onset_ms = elapsed_ms
        avg_energy = avg_energy * 0.88 + rms * 0.12

        if freq is not None:
            midi_notes.append(float(69.0 + 12.0 * np.log2(freq / 440.0)))
            chromas.append(_frame_chroma(frame, freqs))

    bpm: float | None = None
    if len(onset_times_ms) >= 2:
        iois = [
            onset_times_ms[i] - onset_times_ms[i - 1]
            for i in range(1, len(onset_times_ms))
            if 220.0 <= (onset_times_ms[i] - onset_times_ms[i - 1]) <= 1600.0
        ]
        if iois:
            median_ioi = float(np.median(iois))
            raw_bpm = 60000.0 / median_ioi
            while raw_bpm < 72.0:
                raw_bpm *= 2.0
            while raw_bpm > 168.0:
                raw_bpm /= 2.0
            bpm = round(raw_bpm, 1)

    contour: list[float] = []
    if len(midi_notes) >= 3:
        smoothed = median_filter(np.array(midi_notes, dtype=np.float64), size=3)
        contour = _resample_contour(smoothed, target_len=24)

    mean_chroma = (
        [round(float(v), 4) for v in np.mean(np.vstack(chromas), axis=0)]
        if chromas
        else []
    )

    return MelodicFeatures(
        contour=contour,
        mean_chroma=mean_chroma,
        bpm=bpm,
        voiced_frames=len(midi_notes),
        rms_peak=round(rms_peak, 4),
        duration_seconds=round(len(signal) / sr, 2),
    )


def dtw_contour_similarity(seq_a: list[float], seq_b: list[float]) -> float:
    """Calcule une similarité [0..1] par Dynamic Time Warping entre deux contours mélodiques centrés."""
    if len(seq_a) < 3 or len(seq_b) < 3:
        return 0.45

    a = np.array(seq_a, dtype=np.float64)
    b = np.array(seq_b, dtype=np.float64)
    a = a - np.mean(a)
    b = b - np.mean(b)

    n, m = len(a), len(b)
    dp = np.full((n + 1, m + 1), np.inf, dtype=np.float64)
    dp[0, 0] = 0.0

    for i in range(1, n + 1):
        for j in range(1, m + 1):
            cost = abs(a[i - 1] - b[j - 1])
            dp[i, j] = cost + min(dp[i - 1, j], dp[i, j - 1], dp[i - 1, j - 1])

    avg_dist = float(dp[n, m] / max(n, m))
    return float(np.exp(-avg_dist / 3.8))


def _chroma_similarity(c1: list[float], c2: list[float]) -> float:
    if len(c1) != 12 or len(c2) != 12:
        return 0.5
    v1 = np.array(c1, dtype=np.float64)
    v2 = np.array(c2, dtype=np.float64)
    denom = float(np.linalg.norm(v1) * np.linalg.norm(v2))
    if denom < 1e-8:
        return 0.5
    # Tolérance de transposition circulaire (meilleur décalage sur 12 demi-tons)
    best = 0.0
    for shift in range(12):
        sim = float(np.dot(v1, np.roll(v2, shift)) / denom)
        if sim > best:
            best = sim
    return max(0.0, min(1.0, best))


def _tempo_similarity(bpm_in: float | None, bpm_ref: float | None) -> float:
    if not bpm_in or not bpm_ref:
        return 0.55
    diffs = [
        abs(bpm_in - bpm_ref),
        abs(bpm_in * 2.0 - bpm_ref) + 7.0,
        abs(bpm_in / 2.0 - bpm_ref) + 7.0,
    ]
    best = min(diffs)
    return float(np.exp(-(best * best) / (2.0 * 22.0 * 22.0)))


def _load_indexed_signatures() -> list[dict]:
    app_dir = Path(getattr(settings, "APP_DIR", Path(settings.BASE_DIR).parent))
    data_dir = app_dir / "data"
    index_path = data_dir / "melodic_index.json"

    if not index_path.exists():
        res = index_catalog()
        return res.get("tracks", [])

    payload = json.loads(index_path.read_text(encoding="utf-8"))
    tracks = payload.get("tracks") or []
    if not tracks:
        res = index_catalog()
        tracks = res.get("tracks", [])
    return tracks


def recognize_humming(audio_path: Path) -> ShazamMatchData:
    """Identifie un morceau à partir d'un fredonnement en comparant F0/DTW, chroma et tempo."""
    start_ts = time.perf_counter()
    features = extract_melodic_features(audio_path)

    if features.rms_peak < 0.008 or (features.voiced_frames < 3 and not features.bpm):
        return ShazamMatchData(
            reconnu=False,
            score_confiance=0.0,
            processing_seconds=time.perf_counter() - start_ts,
            mode="humming",
        )

    candidates = _load_indexed_signatures()
    if not candidates:
        return ShazamMatchData(
            reconnu=False,
            score_confiance=0.0,
            processing_seconds=time.perf_counter() - start_ts,
            mode="humming",
        )

    best_entry = None
    best_score = 0.0

    for entry in candidates:
        sig = entry.get("signature") or {}
        ref_contour = sig.get("contour") or []
        ref_chroma = sig.get("chroma") or []
        ref_bpm = sig.get("bpm")

        dtw_sim = dtw_contour_similarity(features.contour, ref_contour) if len(features.contour) >= 3 else 0.45
        chroma_sim = _chroma_similarity(features.mean_chroma, ref_chroma)
        tempo_sim = _tempo_similarity(features.bpm, ref_bpm)

        score = 0.50 * dtw_sim + 0.25 * chroma_sim + 0.25 * tempo_sim
        if score > best_score:
            best_score = score
            best_entry = entry

    if best_entry is None or best_score < 0.38:
        return ShazamMatchData(
            reconnu=False,
            score_confiance=round(best_score, 4),
            processing_seconds=time.perf_counter() - start_ts,
            mode="humming",
        )

    app_dir = Path(getattr(settings, "APP_DIR", Path(settings.BASE_DIR).parent))
    data_dir = app_dir / "data"
    lrc_file = best_entry.get("lrc_file") or ""
    lrc_lines = []
    plain_lyrics = ""
    if lrc_file and (data_dir / lrc_file).exists():
        lrc_lines = parse_lrc_file(
            data_dir / lrc_file,
            default_language=str(best_entry.get("default_language") or "fr"),
            duree_secondes=int(best_entry.get("duree_secondes") or 180),
        )
        plain_lyrics = "\n".join(ln.texte for ln in lrc_lines)

    return ShazamMatchData(
        reconnu=True,
        morceau_code=str(best_entry.get("code") or ""),
        titre=str(best_entry.get("titre") or ""),
        artistes=list(best_entry.get("artistes") or []),
        artist_countries=dict(best_entry.get("artist_countries") or {}),
        genre=str(best_entry.get("genre") or "AFROBEATS"),
        preview_url=str(best_entry.get("audio_url") or ""),
        duree_secondes=int(best_entry.get("duree_secondes") or 180),
        offset_seconds=0.0,
        score_confiance=round(min(0.98, max(0.40, best_score)), 4),
        lrc_lines=lrc_lines,
        plain_lyrics=plain_lyrics,
        lyrics_source="lrc" if lrc_lines else "",
        processing_seconds=time.perf_counter() - start_ts,
        mode="humming",
    )
