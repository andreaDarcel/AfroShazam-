import React, { useEffect, useState } from 'react';
import {
  fetchMorceauDetail,
  fetchSessions,
  formatGenreLabel,
  formatTime,
  getCountryFlag,
} from '../services/api';

export default function DiscoveriesPage({ onOpenTrack }) {
  const [sessions, setSessions] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    let cancelled = false;
    (async () => {
      setLoading(true);
      try {
        const data = await fetchSessions();
        if (!cancelled) setSessions(data.results || []);
      } catch (err) {
        if (!cancelled) setError(err?.message || 'Impossible de charger vos découvertes.');
      } finally {
        if (!cancelled) setLoading(false);
      }
    })();
    return () => {
      cancelled = true;
    };
  }, []);

  const handleOpenSession = async (session) => {
    if (!session.morceau_code) return;
    try {
      const detail = await fetchMorceauDetail(session.morceau_code);
      onOpenTrack?.(detail, {
        scoreConfiance: session.score_confiance,
        positionDepartSecondes: session.position_depart_secondes,
        mode: session.mode,
        autoPlay: false,
      });
    } catch {
      // ignore
    }
  };

  return (
    <section>
      <div className="page-header">
        <div>
          <span className="eyebrow">Historique réel des écoutes</span>
          <h2>Mes Découvertes</h2>
        </div>
        <span className="badge">{sessions.length} session(s)</span>
      </div>

      {error && (
        <div className="surface-card">
          <p className="muted">{error}</p>
        </div>
      )}

      {!loading && !error && sessions.length === 0 && (
        <div className="surface-card">
          <p className="muted">
            Aucune session d&apos;écoute enregistrée pour le moment. Cliquez sur <strong>Écouter</strong> pour démarrer.
          </p>
        </div>
      )}

      <div className="discoveries-list">
        {sessions.map((s) => {
          const detected = s.statut === 'DETECTE' && s.morceau;
          const artistes = s.morceau?.interpretes || [];
          return (
            <div
              key={s.id}
              className={`discovery-row ${detected ? 'clickable' : ''}`}
              onClick={() => detected && handleOpenSession(s)}
            >
              <div>
                <h3 style={{ fontSize: '1.05rem' }}>
                  {detected ? s.morceau.titre : `Session #${s.id} — Non reconnu`}
                </h3>
                <p className="muted" style={{ fontSize: '0.84rem' }}>
                  {detected && artistes.length > 0
                    ? artistes
                        .map((a) => {
                          const flag = getCountryFlag(a.pays_origine);
                          return `${a.nom}${a.pays_origine ? ` ${flag} ${a.pays_origine}` : ''}`;
                        })
                        .join(' · ')
                    : s.extrait_audio}
                </p>
              </div>

              <div className="discovery-meta">
                {detected && (
                  <span className="badge badge-gold">{formatGenreLabel(s.morceau.genre)}</span>
                )}
                <span className={`badge ${s.mode === 'humming' ? 'badge-terracotta' : ''}`}>
                  {s.mode === 'humming' ? 'Fredonnement' : 'Audio original'}
                </span>
                {detected ? (
                  <>
                    <span className="badge badge-emerald">
                      {Math.round(s.score_confiance * 100)}%
                    </span>
                    {typeof s.position_depart_secondes === 'number' && (
                      <span className="badge">Reprise {formatTime(s.position_depart_secondes)}</span>
                    )}
                  </>
                ) : (
                  <span className="badge">{s.statut}</span>
                )}
              </div>
            </div>
          );
        })}
      </div>
    </section>
  );
}
