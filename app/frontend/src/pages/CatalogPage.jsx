import React, { useEffect, useState } from 'react';
import TrackCard from '../components/TrackCard';
import { fetchCatalog, fetchMorceauDetail, formatGenreLabel } from '../services/api';

const GENRES = ['BIKUTSI', 'MAKOSSA', 'AFROBEATS', 'AMAPIANO', 'NDOMBOLO', 'COUPE_DECALE'];

export default function CatalogPage({ onOpenTrack }) {
  const [tracks, setTracks] = useState([]);
  const [activeGenre, setActiveGenre] = useState('');
  const [query, setQuery] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    let cancelled = false;
    const timer = setTimeout(async () => {
      setLoading(true);
      setError('');
      try {
        const data = await fetchCatalog({ genre: activeGenre, q: query.trim() });
        if (!cancelled) setTracks(data.results || []);
      } catch (err) {
        if (!cancelled) setError(err?.message || 'Erreur lors du chargement du catalogue.');
      } finally {
        if (!cancelled) setLoading(false);
      }
    }, 180);

    return () => {
      cancelled = true;
      clearTimeout(timer);
    };
  }, [activeGenre, query]);

  const handleSelectTrack = async (track) => {
    try {
      const detail = await fetchMorceauDetail(track.code);
      onOpenTrack?.(detail, { autoPlay: false });
    } catch {
      onOpenTrack?.(track, { autoPlay: false });
    }
  };

  return (
    <section>
      <div className="page-header">
        <div>
          <span className="eyebrow">Répertoire indexé</span>
          <h2>Catalogue AfroShazam</h2>
        </div>

        <input
          type="search"
          className="search-input"
          placeholder="Rechercher un titre, un artiste..."
          value={query}
          onChange={(e) => setQuery(e.target.value)}
        />
      </div>

      <div className="filter-bar">
        <button
          type="button"
          className={`filter-chip ${activeGenre === '' ? 'active' : ''}`}
          onClick={() => setActiveGenre('')}
        >
          Tous les genres
        </button>
        {GENRES.map((g) => (
          <button
            key={g}
            type="button"
            className={`filter-chip ${activeGenre === g ? 'active' : ''}`}
            onClick={() => setActiveGenre(g)}
          >
            {formatGenreLabel(g)}
          </button>
        ))}
      </div>

      {error && (
        <div className="surface-card">
          <p className="muted">{error}</p>
        </div>
      )}

      {!loading && !error && tracks.length === 0 && (
        <div className="surface-card">
          <p className="muted">
            Aucun morceau trouvé dans cette catégorie. Lancez une écoute pour enrichir votre catalogue.
          </p>
        </div>
      )}

      <div className="cards-grid">
        {tracks.map((tr) => (
          <TrackCard key={tr.code} track={tr} onSelect={handleSelectTrack} />
        ))}
      </div>
    </section>
  );
}
