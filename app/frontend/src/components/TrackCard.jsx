import React from 'react';
import { formatGenreLabel, formatTime, getCountryFlag } from '../services/api';

export default function TrackCard({ track, onSelect }) {
  const artistes = track.interpretes || [];

  return (
    <article className="track-card" onClick={() => onSelect?.(track)}>
      {track.cover_url ? (
        <img className="track-thumb" src={track.cover_url} alt={track.titre} loading="lazy" />
      ) : (
        <div className="track-thumb-fallback" aria-hidden="true">
          ♪
        </div>
      )}

      <div className="track-card-body">
        <h3 className="track-card-title">{track.titre}</h3>

        <div className="track-card-artists">
          {artistes.length === 0 ? (
            <span>Artiste inconnu</span>
          ) : (
            artistes.map((art) => {
              const flag = getCountryFlag(art.pays_origine);
              return (
                <span key={art.id || art.nom}>
                  {art.nom}
                  {art.pays_origine ? ` ${flag ? `${flag} ` : ''}${art.pays_origine}` : ''}
                </span>
              );
            })
          )}
        </div>

        <div className="track-card-footer">
          <span className="badge badge-gold">{formatGenreLabel(track.genre)}</span>
          <span className="muted" style={{ fontSize: '0.78rem' }}>
            {formatTime(track.duree_secondes)}
          </span>
        </div>
      </div>
    </article>
  );
}
