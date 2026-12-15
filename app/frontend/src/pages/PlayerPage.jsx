import React, { useEffect, useRef, useState } from 'react';
import SyncedLyrics from '../components/SyncedLyrics';
import {
  downloadLyricsTxt,
  formatGenreLabel,
  formatTime,
  getCountryFlag,
} from '../services/api';

export default function PlayerPage({ track, meta, onBackToListen }) {
  const audioRef = useRef(null);
  const appliedResumeRef = useRef(false);

  const [isPlaying, setIsPlaying] = useState(false);
  const [currentTime, setCurrentTime] = useState(0);
  const [duration, setDuration] = useState(Number(track?.duree_secondes) || 30);
  const [includeTimestamps, setIncludeTimestamps] = useState(true);
  const [copied, setCopied] = useState(false);
  const [previewNotice, setPreviewNotice] = useState('');

  const capturedPos =
    typeof meta?.positionDepartSecondes === 'number' && meta.positionDepartSecondes >= 0
      ? meta.positionDepartSecondes
      : null;

  useEffect(() => {
    appliedResumeRef.current = false;
    setIsPlaying(false);
    setPreviewNotice('');
    setCurrentTime(capturedPos ?? 0);
    setDuration(Number(track?.duree_secondes) || 30);

    const audio = audioRef.current;
    if (audio) {
      audio.pause();
      if (track?.audio_url) {
        audio.src = track.audio_url;
        audio.load();
      } else {
        audio.removeAttribute('src');
      }
    }
  }, [track?.code, track?.audio_url, capturedPos]);

  if (!track) {
    return (
      <div className="surface-card">
        <p className="muted">Aucun morceau sélectionné pour le moment.</p>
      </div>
    );
  }

  const handleLoadedMetadata = () => {
    const audio = audioRef.current;
    if (!audio) return;
    const realDur = Number.isFinite(audio.duration) && audio.duration > 0 ? audio.duration : 30;
    setDuration(realDur);

    if (!appliedResumeRef.current && capturedPos !== null && capturedPos > 0) {
      appliedResumeRef.current = true;
      if (capturedPos < realDur - 1) {
        audio.currentTime = capturedPos;
        setCurrentTime(capturedPos);
      } else {
        // L'extrait audio (ex. preview Deezer 30s) est plus court que l'offset du morceau complet :
        // on garde la ligne éclairée à l'instant capté dans les paroles complètes.
        audio.currentTime = 0;
        setCurrentTime(0);
        setPreviewNotice(
          `Extrait audio de ${formatTime(realDur)} — l'instant capté (${formatTime(
            capturedPos
          )}) reste éclairé dans les paroles complètes.`
        );
      }
    }

    if (meta?.autoPlay) {
      audio.play().catch(() => {});
    }
  };

  const handleTogglePlay = () => {
    const audio = audioRef.current;
    if (!audio || !track.audio_url) return;
    if (audio.paused) audio.play().catch(() => {});
    else audio.pause();
  };

  const handleSeek = (sec) => {
    const audio = audioRef.current;
    const target = Math.max(0, Number(sec) || 0);
    setCurrentTime(target);
    if (audio && track.audio_url && target < duration) {
      audio.currentTime = target;
      if (audio.paused) audio.play().catch(() => {});
    }
  };

  const handleDownloadTxt = () => {
    downloadLyricsTxt(track, {
      includeTimestamps,
      scoreConfiance: meta?.scoreConfiance,
      capturedPositionSeconds: capturedPos,
    });
  };

  const handleCopy = async () => {
    const text =
      (track.paroles || []).length > 0
        ? track.paroles.map((p) => p.texte).join('\n')
        : track.plain_lyrics || '';
    if (!text) return;
    try {
      await navigator.clipboard.writeText(text);
      setCopied(true);
      setTimeout(() => setCopied(false), 1600);
    } catch {
      // ignore
    }
  };

  const artistes = track.interpretes || [];

  return (
    <section className="player-grid">
      <aside className="surface-card player-sidebar">
        <div className="cover-frame">
          {track.cover_url ? (
            <img src={track.cover_url} alt={track.titre} />
          ) : (
            <div className="cover-fallback" aria-hidden="true">
              ♪
            </div>
          )}
        </div>

        <div className="track-badges">
          <span className="badge badge-gold">{formatGenreLabel(track.genre)}</span>
          {typeof meta?.scoreConfiance === 'number' && (
            <span className="badge badge-emerald">
              {Math.round(meta.scoreConfiance * 100)}% confiance
            </span>
          )}
          {meta?.mode === 'humming' && (
            <span className="badge badge-terracotta">Fredonnement (Bêta)</span>
          )}
          {capturedPos !== null && (
            <span className="badge badge-gold">Instant capté · {formatTime(capturedPos)}</span>
          )}
        </div>

        <div>
          <h2 className="player-track-title">{track.titre}</h2>
          <div className="player-artists">
            {artistes.length === 0 ? (
              <span>Artiste inconnu</span>
            ) : (
              artistes.map((a) => {
                const flag = getCountryFlag(a.pays_origine);
                return (
                  <span key={a.id || a.nom}>
                    {a.nom}
                    {a.pays_origine ? ` ${flag ? `${flag} ` : ''}${a.pays_origine}` : ''}
                  </span>
                );
              })
            )}
          </div>
        </div>

        {track.audio_url && (
          <div className="audio-deck">
            <div className="audio-deck-controls">
              <button
                type="button"
                className="play-toggle-btn"
                onClick={handleTogglePlay}
                aria-label={isPlaying ? 'Pause' : 'Lecture'}
              >
                {isPlaying ? '❚❚' : '▶'}
              </button>
              <div className="seek-area">
                <input
                  type="range"
                  className="seek-slider"
                  min={0}
                  max={duration}
                  step={0.1}
                  value={Math.min(currentTime, duration)}
                  onChange={(e) => handleSeek(e.target.value)}
                  aria-label="Position audio"
                />
                <div className="seek-times">
                  <span>{formatTime(currentTime)}</span>
                  <span>{formatTime(duration)}</span>
                </div>
              </div>
            </div>
            {previewNotice && <div className="sync-note">{previewNotice}</div>}
          </div>
        )}

        <audio
          ref={audioRef}
          preload="metadata"
          onLoadedMetadata={handleLoadedMetadata}
          onTimeUpdate={(e) => setCurrentTime(e.currentTarget.currentTime)}
          onPlay={() => setIsPlaying(true)}
          onPause={() => setIsPlaying(false)}
          onEnded={() => setIsPlaying(false)}
        />

        <div className="player-actions">
          <button type="button" className="btn btn-gold" onClick={onBackToListen}>
            Écouter un autre titre
          </button>
          {track.shazam_url && (
            <a
              className="btn btn-ghost"
              href={track.shazam_url}
              target="_blank"
              rel="noopener noreferrer"
            >
              Ouvrir sur Shazam ↗
            </a>
          )}
        </div>
      </aside>

      <div className="surface-card lyrics-stage">
        <div className="lyrics-toolbar">
          <div>
            <span className="eyebrow">
              Source : {(track.lyrics_source || 'LRCLIB').toUpperCase()}
            </span>
            <h3>Paroles complètes &amp; synchronisation</h3>
          </div>

          <div className="lyrics-toolbar-actions">
            <label className="ts-checkbox">
              <input
                type="checkbox"
                checked={includeTimestamps}
                onChange={(e) => setIncludeTimestamps(e.target.checked)}
              />
              <span>Repères [mm:ss]</span>
            </label>
            <button type="button" className="btn btn-gold btn-sm" onClick={handleDownloadTxt}>
              Télécharger .txt
            </button>
            <button type="button" className="btn btn-ghost btn-sm" onClick={handleCopy}>
              {copied ? 'Copié ✓' : 'Copier'}
            </button>
          </div>
        </div>

        <SyncedLyrics
          paroles={track.paroles || []}
          plainLyrics={track.plain_lyrics || ''}
          currentTime={currentTime}
          isPlaying={isPlaying}
          capturedPositionSeconds={capturedPos}
          onSeekTo={handleSeek}
        />
      </div>
    </section>
  );
}
