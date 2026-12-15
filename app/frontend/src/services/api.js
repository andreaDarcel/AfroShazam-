const API_BASE = '';

const GENRE_LABELS = {
  BIKUTSI: 'Bikutsi',
  MAKOSSA: 'Makossa',
  AFROBEATS: 'Afrobeats',
  AMAPIANO: 'Amapiano',
  NDOMBOLO: 'Ndombolo',
  COUPE_DECALE: 'Coupé-Décalé',
};

const LANGUAGE_LABELS = {
  fr: 'Français',
  en: 'English',
  ewo: 'Ewondo',
  dua: 'Duala',
  lin: 'Lingala',
  ln: 'Lingala',
  bas: 'Bassa',
  bbj: "Ghomálá'",
  bum: 'Bulu',
  pcm: 'Pidgin',
  wo: 'Wolof',
  wol: 'Wolof',
  yo: 'Yorùbá',
  sw: 'Swahili',
  zu: 'isiZulu',
  pt: 'Português',
  es: 'Español',
  ar: 'Arabe',
  und: 'Langue N/A',
};

export function formatTime(totalSeconds) {
  const sec = Math.max(0, Math.floor(Number(totalSeconds) || 0));
  const mm = String(Math.floor(sec / 60)).padStart(2, '0');
  const ss = String(sec % 60).padStart(2, '0');
  return `${mm}:${ss}`;
}

export function formatGenreLabel(rawGenre) {
  if (!rawGenre) return 'Afro';
  const key = String(rawGenre).trim().toUpperCase();
  return GENRE_LABELS[key] || rawGenre;
}

export function getCountryFlag(isoAlpha2) {
  if (!isoAlpha2 || isoAlpha2.length !== 2) return '';
  const code = isoAlpha2.toUpperCase();
  if (!/^[A-Z]{2}$/.test(code)) return '';
  return String.fromCodePoint(
    code.charCodeAt(0) + 127397,
    code.charCodeAt(1) + 127397
  );
}

export function getLanguageDisplay(code, providedLabel) {
  const norm = String(code || 'und').trim().toLowerCase();
  const label = providedLabel || LANGUAGE_LABELS[norm] || norm.toUpperCase();
  return { code: norm, label };
}

export function slugifyFilename(text) {
  return (
    String(text || 'paroles')
      .normalize('NFD')
      .replace(/[\u0300-\u036f]/g, '')
      .toLowerCase()
      .replace(/[^a-z0-9]+/g, '_')
      .replace(/^_+|_+$/g, '') || 'paroles'
  );
}

export function buildLyricsTxtContent(morceau, options = {}) {
  const includeTimestamps = options.includeTimestamps !== false;
  const paroles = [...(morceau?.paroles || [])].sort(
    (a, b) => Number(a.seconde_debut || 0) - Number(b.seconde_debut || 0)
  );
  const artists =
    (morceau?.interpretes || [])
      .map((a) => (a.pays_origine ? `${a.nom} (${a.pays_origine})` : a.nom))
      .join(', ') || 'Artiste inconnu';

  const lines = [
    '========================================',
    'AFROSHAZAM STUDIO - PAROLES COMPLÈTES',
    '========================================',
    `Titre   : ${morceau?.titre || 'Inconnu'}`,
    `Artiste : ${artists}`,
    `Genre   : ${formatGenreLabel(morceau?.genre)}`,
    `Durée   : ${formatTime(morceau?.duree_secondes || 0)}`,
  ];

  if (typeof options.scoreConfiance === 'number') {
    lines.push(`Confiance : ${Math.round(options.scoreConfiance * 100)}%`);
  }
  if (typeof options.capturedPositionSeconds === 'number' && options.capturedPositionSeconds > 0) {
    lines.push(`Instant capté : ${formatTime(options.capturedPositionSeconds)}`);
  }

  lines.push('========================================', '');

  if (paroles.length > 0) {
    paroles.forEach((p) => {
      const lang = getLanguageDisplay(p.langue, p.langue_label);
      if (includeTimestamps) {
        lines.push(`[${formatTime(p.seconde_debut)}] (${lang.label} • ${lang.code}) ${p.texte}`);
      } else {
        lines.push(p.texte);
      }
    });
  } else if (morceau?.plain_lyrics?.trim()) {
    lines.push(morceau.plain_lyrics.trim());
  } else {
    lines.push('(Aucune parole disponible pour ce morceau.)');
  }

  lines.push('');
  return lines.join('\r\n');
}

export function downloadLyricsTxt(morceau, options = {}) {
  if (!morceau) return '';
  const content = buildLyricsTxtContent(morceau, options);
  const filename = `paroles_${slugifyFilename(morceau.titre)}.txt`;
  const blob = new Blob([content], { type: 'text/plain;charset=utf-8' });
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = filename;
  document.body.appendChild(a);
  a.click();
  document.body.removeChild(a);
  setTimeout(() => URL.revokeObjectURL(url), 1000);
  return filename;
}

async function safeJson(resp, fallbackError) {
  const text = await resp.text();
  if (!text) {
    if (resp.status >= 500) {
      throw new Error(
        'Le serveur backend Django (port 8000) ne répond pas. Lancez `python manage.py runserver 127.0.0.1:8000`.'
      );
    }
    throw new Error(fallbackError || `Erreur HTTP ${resp.status}`);
  }
  try {
    return JSON.parse(text);
  } catch {
    if (resp.status >= 500) {
      throw new Error(
        'Le serveur backend Django (port 8000) ne répond pas ou a renvoyé une erreur interne.'
      );
    }
    throw new Error(fallbackError || `Réponse invalide (${resp.status}).`);
  }
}

export async function fetchHealth() {
  const resp = await fetch(`${API_BASE}/api/health/`);
  const data = await safeJson(resp, 'Backend indisponible');
  if (!resp.ok) throw new Error(data.error || 'Backend indisponible');
  return data;
}

export async function fetchCatalog({ genre = '', q = '' } = {}) {
  const params = new URLSearchParams();
  if (genre) params.set('genre', genre);
  if (q) params.set('q', q);
  const query = params.toString();
  const resp = await fetch(`${API_BASE}/api/morceaux/${query ? `?${query}` : ''}`);
  const data = await safeJson(resp, 'Impossible de charger le catalogue.');
  if (!resp.ok) throw new Error(data.error || 'Impossible de charger le catalogue.');
  return data;
}

export async function fetchMorceauDetail(code) {
  const resp = await fetch(`${API_BASE}/api/morceaux/${encodeURIComponent(code)}/`);
  const data = await safeJson(resp, 'Morceau introuvable.');
  if (!resp.ok) throw new Error(data.error || 'Morceau introuvable.');
  return data;
}

export async function fetchSessions() {
  const resp = await fetch(`${API_BASE}/api/sessions/`);
  const data = await safeJson(resp, 'Impossible de charger vos découvertes.');
  if (!resp.ok) throw new Error(data.error || 'Impossible de charger vos découvertes.');
  return data;
}

export async function fetchSessionDetail(sessionId) {
  const resp = await fetch(`${API_BASE}/api/sessions/${sessionId}/`);
  const data = await safeJson(resp, 'Session introuvable.');
  if (!resp.ok) throw new Error(data.error || 'Session introuvable.');
  return data;
}

export async function recognizeAudio({ blob, filename, mode = 'original', captureDuration = 0 }) {
  const formData = new FormData();
  formData.append('audio', blob, filename || 'micro_capture.webm');
  formData.append('mode', mode);
  formData.append('capture_duration', String(captureDuration || 0));

  const resp = await fetch(`${API_BASE}/api/reconnaitre/`, {
    method: 'POST',
    body: formData,
  });

  const data = await safeJson(resp, "Erreur lors de l'envoi audio.");
  if (!resp.ok && resp.status !== 202) {
    throw new Error(data.error || "Erreur lors de l'envoi audio.");
  }
  return { status: resp.status, data };
}

export function subscribeRecognitionEvents(eventsUrl, resultUrl, handlers) {
  if (typeof EventSource === 'undefined') {
    return pollSessionResult(resultUrl, handlers);
  }

  const es = new EventSource(`${API_BASE}${eventsUrl}`);
  let settled = false;

  const finish = () => {
    settled = true;
    es.close();
  };

  ['AudioCaptured', 'TrackIdentified', 'MediaEnriched', 'TrackNotRecognized', 'LyricsResolved'].forEach(
    (evName) => {
      es.addEventListener(evName, (ev) => {
        try {
          const parsed = JSON.parse(ev.data);
          handlers.onStep?.(evName, parsed.payload || {});
        } catch {
          handlers.onStep?.(evName, {});
        }
      });
    }
  );

  es.addEventListener('RecognitionCompleted', (ev) => {
    finish();
    const parsed = JSON.parse(ev.data);
    handlers.onComplete?.(parsed.payload);
  });

  es.addEventListener('RecognitionFailed', (ev) => {
    finish();
    const parsed = JSON.parse(ev.data);
    handlers.onError?.(parsed.payload?.message || 'Reconnaissance impossible.');
  });

  es.onerror = () => {
    if (settled) return;
    finish();
    pollSessionResult(resultUrl, handlers);
  };

  return () => {
    if (!settled) {
      settled = true;
      es.close();
    }
  };
}

async function pollSessionResult(resultUrl, handlers) {
  for (let i = 0; i < 24; i += 1) {
    await new Promise((r) => setTimeout(r, 500));
    try {
      const resp = await fetch(`${API_BASE}${resultUrl}`);
      if (!resp.ok) continue;
      const data = await resp.json();
      if (data.statut !== 'EN_ATTENTE') {
        handlers.onComplete?.(data);
        return;
      }
    } catch {
      // retry
    }
  }
  handlers.onError?.("Délai d'analyse dépassé.");
}
