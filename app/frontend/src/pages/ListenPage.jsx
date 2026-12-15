import React, { useEffect, useRef, useState } from 'react';
import AudioVisualizer from '../components/AudioVisualizer';
import { recognizeAudio, subscribeRecognitionEvents } from '../services/api';

const CAPTURE_DURATION_MS = 8000;
const EDA_STEPS = ['AudioCaptured', 'TrackIdentified', 'MediaEnriched', 'LyricsResolved'];

export default function ListenPage({ onRecognized }) {
  const [mode, setMode] = useState('original');
  const [statusMode, setStatusMode] = useState('idle'); // idle | listening | analyzing | ok
  const [statusText, setStatusText] = useState('Prêt à écouter via votre microphone');
  const [orbLabel, setOrbLabel] = useState('Écouter');
  const [mediaStream, setMediaStream] = useState(null);
  const [completedSteps, setCompletedSteps] = useState([]);
  const [missMessage, setMissMessage] = useState('');

  const recorderRef = useRef(null);
  const streamRef = useRef(null);
  const chunksRef = useRef([]);
  const stopTimerRef = useRef(null);
  const tickTimerRef = useRef(null);
  const captureStartRef = useRef(0);
  const unsubSseRef = useRef(null);

  const cleanupMedia = () => {
    clearTimeout(stopTimerRef.current);
    clearInterval(tickTimerRef.current);
    if (streamRef.current) {
      streamRef.current.getTracks().forEach((t) => t.stop());
      streamRef.current = null;
    }
    setMediaStream(null);
  };

  useEffect(() => {
    return () => {
      cleanupMedia();
      if (unsubSseRef.current) unsubSseRef.current();
    };
  }, []);

  const showMiss = (msg) => {
    setStatusMode('idle');
    setOrbLabel('Écouter');
    setStatusText('Prêt à écouter via votre microphone');
    setMissMessage(
      msg ||
        (mode === 'humming'
          ? 'Mélodie non identifiée. Fredonnez un refrain distinct pendant 4 à 8 secondes.'
          : 'Aucun morceau détecté. Rapprochez le micro de la source audio et réessayez.')
    );
  };

  const handleRecognitionPayload = (payload) => {
    if (payload && payload.reconnu && payload.morceau) {
      setStatusMode('ok');
      setOrbLabel('Écouter');
      setStatusText(`Identifié : ${payload.morceau.titre}`);
      onRecognized?.({
        morceau: payload.morceau,
        scoreConfiance: payload.score_confiance,
        positionDepartSecondes: payload.position_depart_secondes,
        mode: payload.mode || mode,
        autoPlay: true,
      });
    } else {
      showMiss(payload?.message);
    }
  };

  const submitAudio = async (blob, filename, captureDurationSec) => {
    setStatusMode('analyzing');
    setOrbLabel('Analyse...');
    setStatusText(
      mode === 'humming'
        ? 'Analyse de votre mélodie fredonnée...'
        : 'Envoi vers AfroShazam...'
    );
    setCompletedSteps([]);
    setMissMessage('');

    try {
      const { status, data } = await recognizeAudio({
        blob,
        filename,
        mode,
        captureDuration: captureDurationSec,
      });

      if (status === 202 && data.events_url) {
        if (unsubSseRef.current) unsubSseRef.current();
        unsubSseRef.current = subscribeRecognitionEvents(data.events_url, data.result_url, {
          onStep: (stepName, payload) => {
            if (EDA_STEPS.includes(stepName)) {
              setCompletedSteps((prev) => (prev.includes(stepName) ? prev : [...prev, stepName]));
            }
            if (stepName === 'AudioCaptured') {
              setStatusText(
                mode === 'humming'
                  ? 'Extraction de la courbe mélodique...'
                  : 'Identification spectrale en cours...'
              );
            } else if (stepName === 'TrackIdentified' && payload?.titre) {
              setStatusText(`Trouvé : ${payload.titre} — récupération des paroles...`);
            }
          },
          onComplete: handleRecognitionPayload,
          onError: (errMsg) => showMiss(errMsg),
        });
      } else {
        handleRecognitionPayload(data);
      }
    } catch (err) {
      showMiss(err?.message || 'Impossible de contacter le serveur Django.');
    }
  };

  const startListening = async () => {
    setMissMessage('');
    setCompletedSteps([]);

    if (!navigator.mediaDevices || !navigator.mediaDevices.getUserMedia) {
      showMiss('Microphone indisponible dans ce navigateur. Utilisez l’import d’extrait audio ci-dessous.');
      return;
    }

    let stream;
    try {
      stream = await navigator.mediaDevices.getUserMedia({ audio: true });
    } catch {
      showMiss("Accès au microphone refusé ou introuvable. Vous pouvez importer un extrait audio ci-dessous.");
      return;
    }

    streamRef.current = stream;
    setMediaStream(stream);

    const candidates = ['audio/webm;codecs=opus', 'audio/webm', 'audio/ogg;codecs=opus'];
    const supportedType =
      candidates.find((t) => window.MediaRecorder && MediaRecorder.isTypeSupported(t)) || '';

    chunksRef.current = [];
    const recorder = supportedType
      ? new MediaRecorder(stream, { mimeType: supportedType })
      : new MediaRecorder(stream);
    recorderRef.current = recorder;

    recorder.ondataavailable = (ev) => {
      if (ev.data && ev.data.size > 0) chunksRef.current.push(ev.data);
    };

    recorder.onstop = () => {
      const mime = recorder.mimeType || supportedType || 'audio/webm';
      const ext = mime.includes('ogg') ? 'ogg' : mime.includes('wav') ? 'wav' : 'webm';
      const blob = new Blob(chunksRef.current, { type: mime });
      const elapsedSec = Math.max(0.5, (Date.now() - captureStartRef.current) / 1000);
      cleanupMedia();
      submitAudio(blob, `micro_capture.${ext}`, elapsedSec);
    };

    captureStartRef.current = Date.now();
    recorder.start(250);
    setStatusMode('listening');
    setOrbLabel("À l'écoute...");
    setStatusText("À l'écoute du rythme... (0s / 8s)");

    tickTimerRef.current = setInterval(() => {
      const elapsed = Math.min(8, Math.ceil((Date.now() - captureStartRef.current) / 1000));
      setStatusText(`À l'écoute du rythme... (${elapsed}s / 8s)`);
    }, 500);

    stopTimerRef.current = setTimeout(() => {
      if (recorderRef.current && recorderRef.current.state === 'recording') {
        recorderRef.current.stop();
      }
    }, CAPTURE_DURATION_MS);
  };

  const handleToggleOrb = () => {
    if (recorderRef.current && recorderRef.current.state === 'recording') {
      recorderRef.current.stop();
      return;
    }
    startListening();
  };

  const handleFileUpload = (ev) => {
    const file = ev.target.files?.[0];
    if (!file) return;
    submitAudio(file, file.name, 5.0);
    ev.target.value = '';
  };

  return (
    <section className="listen-stage">
      <span className="eyebrow">Reconnaissance musicale africaine &amp; paroles synchronisées</span>
      <h1 className="listen-title">Identifiez le rythme</h1>
      <p className="listen-subtitle">
        Écoutez en direct pour retrouver instantanément le morceau, reprendre à la bonne seconde et
        éclairer le passage capté dans les paroles complètes.
      </p>

      <div className="mode-selector" role="group" aria-label="Mode de reconnaissance">
        <button
          type="button"
          className={`mode-option ${mode === 'original' ? 'active' : ''}`}
          onClick={() => setMode('original')}
          disabled={statusMode === 'listening' || statusMode === 'analyzing'}
        >
          <span>Audio original</span>
        </button>
        <button
          type="button"
          className={`mode-option ${mode === 'humming' ? 'active' : ''}`}
          onClick={() => setMode('humming')}
          disabled={statusMode === 'listening' || statusMode === 'analyzing'}
        >
          <span>Fredonner</span>
          <span className="mode-beta-tag">Bêta</span>
        </button>
      </div>

      <AudioVisualizer
        mediaStream={mediaStream}
        statusMode={statusMode}
        label={orbLabel}
        onToggle={handleToggleOrb}
      />

      <div className="listen-secondary-actions">
        {statusMode === 'listening' && (
          <button
            type="button"
            className="btn btn-gold btn-sm"
            onClick={() => recorderRef.current?.stop()}
          >
            Identifier maintenant
          </button>
        )}
        {statusMode !== 'listening' && statusMode !== 'analyzing' && (
          <label className="btn btn-ghost btn-sm upload-trigger">
            Importer un extrait audio
            <input type="file" accept="audio/*" onChange={handleFileUpload} />
          </label>
        )}
      </div>

      <div className="status-banner" aria-live="polite">
        <span className={`status-indicator ${statusMode}`} />
        <span>{statusText}</span>
      </div>

      {completedSteps.length > 0 && (
        <div className="eda-pipeline">
          {EDA_STEPS.map((step, idx) => (
            <span
              key={step}
              className={`eda-node ${completedSteps.includes(step) ? 'done' : ''}`}
            >
              {idx + 1}. {step}
            </span>
          ))}
        </div>
      )}

      {missMessage && (
        <div className="miss-card">
          <h3>Aucun morceau détecté</h3>
          <p className="muted">{missMessage}</p>
          <button type="button" className="btn btn-gold btn-sm" onClick={startListening}>
            Réessayer
          </button>
        </div>
      )}
    </section>
  );
}
