import React, { useEffect, useMemo, useRef } from 'react';
import { formatTime, getLanguageDisplay } from '../services/api';

function findLineIndexAtTime(paroles, sec) {
  if (!paroles || paroles.length === 0 || sec === null || sec === undefined) return -1;
  let active = -1;
  for (let i = 0; i < paroles.length; i += 1) {
    if (sec + 0.35 >= Number(paroles[i].seconde_debut)) {
      active = i;
    } else {
      break;
    }
  }
  return active === -1 ? 0 : active;
}

export default function SyncedLyrics({
  paroles = [],
  plainLyrics = '',
  currentTime = 0,
  isPlaying = false,
  capturedPositionSeconds = null,
  onSeekTo,
}) {
  const rowRefs = useRef([]);

  const sortedParoles = useMemo(
    () => [...paroles].sort((a, b) => Number(a.seconde_debut) - Number(b.seconde_debut)),
    [paroles]
  );

  // Instant de référence pour éclairer les paroles : lecture active si en cours/avancée, sinon instant capté
  const referenceSec =
    isPlaying || currentTime > 0.2
      ? currentTime
      : typeof capturedPositionSeconds === 'number'
      ? capturedPositionSeconds
      : 0;

  const activeIdx = useMemo(
    () => findLineIndexAtTime(sortedParoles, referenceSec),
    [sortedParoles, referenceSec]
  );

  const capturedIdx = useMemo(() => {
    if (typeof capturedPositionSeconds !== 'number' || capturedPositionSeconds <= 0) return -1;
    return findLineIndexAtTime(sortedParoles, capturedPositionSeconds);
  }, [sortedParoles, capturedPositionSeconds]);

  useEffect(() => {
    if (activeIdx >= 0 && rowRefs.current[activeIdx]) {
      rowRefs.current[activeIdx].scrollIntoView({
        behavior: 'smooth',
        block: 'center',
      });
    }
  }, [activeIdx]);

  if (sortedParoles.length === 0) {
    if (plainLyrics && plainLyrics.trim()) {
      return <div className="plain-lyrics-view">{plainLyrics}</div>;
    }
    return (
      <div className="plain-lyrics-view">
        <span className="muted">Aucune parole disponible pour ce morceau.</span>
      </div>
    );
  }

  return (
    <ul className="lyrics-scroll">
      {sortedParoles.map((line, idx) => {
        const isActive = idx === activeIdx;
        const isCapturedAnchor = idx === capturedIdx;
        const langInfo = getLanguageDisplay(line.langue, line.langue_label);

        return (
          <li
            key={line.id || `${line.seconde_debut}-${idx}`}
            ref={(el) => {
              rowRefs.current[idx] = el;
            }}
            className={`lyric-row ${isActive ? 'active' : ''} ${
              isCapturedAnchor ? 'captured-anchor' : ''
            }`}
            onClick={() => onSeekTo?.(Number(line.seconde_debut) || 0)}
            title={`Aller à ${formatTime(line.seconde_debut)}`}
          >
            <span className="lyric-time">{formatTime(line.seconde_debut)}</span>
            <span className="lyric-lang-pill" title={`Code ISO 639 : ${langInfo.code}`}>
              {langInfo.label} · {langInfo.code}
            </span>
            <span className="lyric-text">{line.texte}</span>
            {isCapturedAnchor && <span className="captured-tag">Instant capté</span>}
          </li>
        );
      })}
    </ul>
  );
}
