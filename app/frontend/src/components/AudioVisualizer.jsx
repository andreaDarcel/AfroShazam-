import React, { useEffect, useRef } from 'react';

export default function AudioVisualizer({ mediaStream, statusMode, label, onToggle }) {
  const canvasRef = useRef(null);

  useEffect(() => {
    const canvas = canvasRef.current;
    if (!canvas) return undefined;
    const ctx = canvas.getContext('2d');
    const size = 280;
    const cx = size / 2;
    const cy = size / 2;

    let audioCtx = null;
    let analyser = null;
    let source = null;
    let dataArray = null;
    let rafId = null;
    let phase = 0;
    let smoothedLevel = 0;

    if (mediaStream && statusMode === 'listening') {
      const AudioCtx = window.AudioContext || window.webkitAudioContext;
      if (AudioCtx) {
        try {
          audioCtx = new AudioCtx();
          analyser = audioCtx.createAnalyser();
          analyser.fftSize = 256;
          source = audioCtx.createMediaStreamSource(mediaStream);
          source.connect(analyser);
          dataArray = new Uint8Array(analyser.frequencyBinCount);
        } catch {
          analyser = null;
        }
      }
    }

    const drawFrame = () => {
      phase += 0.045;
      let instantLevel = 0;

      if (analyser && dataArray && statusMode === 'listening') {
        analyser.getByteTimeDomainData(dataArray);
        let sumSq = 0;
        for (let i = 0; i < dataArray.length; i += 1) {
          const centered = (dataArray[i] - 128) / 128;
          sumSq += centered * centered;
        }
        const rms = Math.sqrt(sumSq / dataArray.length);
        instantLevel = Math.min(1, rms * 4.5);
      } else if (statusMode === 'analyzing') {
        instantLevel = 0.35 + 0.12 * Math.sin(phase * 2.2);
      } else {
        instantLevel = 0.05 + 0.03 * Math.sin(phase * 0.8);
      }

      smoothedLevel = smoothedLevel * 0.78 + instantLevel * 0.22;

      ctx.clearRect(0, 0, size, size);

      // Halo lumineux dynamique réactif au volume capté
      const haloRadius = 92 + smoothedLevel * 44;
      const haloGrad = ctx.createRadialGradient(cx, cy, 52, cx, cy, haloRadius);
      if (statusMode === 'analyzing') {
        haloGrad.addColorStop(0, 'rgba(200, 90, 50, 0.32)');
        haloGrad.addColorStop(1, 'rgba(200, 90, 50, 0)');
      } else {
        haloGrad.addColorStop(0, `rgba(229, 169, 60, ${0.14 + smoothedLevel * 0.34})`);
        haloGrad.addColorStop(1, 'rgba(229, 169, 60, 0)');
      }
      ctx.fillStyle = haloGrad;
      ctx.beginPath();
      ctx.arc(cx, cy, haloRadius, 0, Math.PI * 2);
      ctx.fill();

      // Ondes circulaires réactives
      const ringCount = 3;
      for (let r = 0; r < ringCount; r += 1) {
        const wave = ((phase * 0.55 + r / ringCount) % 1);
        const radius = 88 + wave * (34 + smoothedLevel * 22);
        const alpha = (1 - wave) * (statusMode === 'listening' ? 0.25 + smoothedLevel * 0.45 : 0.16);

        ctx.strokeStyle =
          statusMode === 'analyzing'
            ? `rgba(200, 90, 50, ${alpha.toFixed(3)})`
            : `rgba(229, 169, 60, ${alpha.toFixed(3)})`;
        ctx.lineWidth = statusMode === 'listening' ? 1.8 + smoothedLevel * 1.4 : 1.2;
        ctx.beginPath();
        ctx.arc(cx, cy, radius, 0, Math.PI * 2);
        ctx.stroke();
      }

      rafId = requestAnimationFrame(drawFrame);
    };

    drawFrame();

    return () => {
      if (rafId) cancelAnimationFrame(rafId);
      if (source) {
        try {
          source.disconnect();
        } catch {
          // ignore
        }
      }
      if (audioCtx) {
        try {
          audioCtx.close();
        } catch {
          // ignore
        }
      }
    };
  }, [mediaStream, statusMode]);

  return (
    <div className="visualizer-stage">
      <canvas ref={canvasRef} width={280} height={280} className="visualizer-canvas" aria-hidden="true" />
      <button
        type="button"
        className={`listen-orb-btn ${statusMode}`}
        onClick={onToggle}
        disabled={statusMode === 'analyzing'}
        aria-label={label}
      >
        <span className="listen-orb-icon" aria-hidden="true">
          <svg
            viewBox="0 0 24 24"
            width="38"
            height="38"
            fill="none"
            stroke="currentColor"
            strokeWidth="1.9"
            strokeLinecap="round"
            strokeLinejoin="round"
          >
            <path d="M12 2a3 3 0 0 0-3 3v7a3 3 0 0 0 6 0V5a3 3 0 0 0-3-3Z" />
            <path d="M19 10v2a7 7 0 0 1-14 0v-2" />
            <line x1="12" y1="19" x2="12" y2="22" />
          </svg>
        </span>
        <span className="listen-orb-label">{label}</span>
      </button>
    </div>
  );
}
