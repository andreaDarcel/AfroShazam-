import React from 'react';

export default function Navbar({ currentPage, hasActiveTrack, onNavigate }) {
  return (
    <header className="topbar">
      <button type="button" className="brand-btn" onClick={() => onNavigate('listen')}>
        <span className="brand-emblem" aria-hidden="true">
          <svg
            viewBox="0 0 24 24"
            width="22"
            height="22"
            fill="none"
            stroke="currentColor"
            strokeWidth="2.1"
            strokeLinecap="round"
            strokeLinejoin="round"
          >
            <path d="M9 18V5l12-2v13" />
            <circle cx="6" cy="18" r="3" />
            <circle cx="18" cy="16" r="3" />
          </svg>
        </span>
        <div>
          <div className="brand-title">AfroShazam</div>
          <div className="brand-sub">Identifiez le rythme &amp; les paroles en direct</div>
        </div>
      </button>

      <nav className="nav-pills" aria-label="Navigation principale">
        <button
          type="button"
          className={`nav-pill ${currentPage === 'listen' ? 'active' : ''}`}
          onClick={() => onNavigate('listen')}
        >
          Écouter
        </button>
        <button
          type="button"
          className={`nav-pill ${currentPage === 'player' ? 'active' : ''}`}
          disabled={!hasActiveTrack}
          onClick={() => onNavigate('player')}
        >
          Résultat &amp; Paroles
        </button>
        <button
          type="button"
          className={`nav-pill ${currentPage === 'catalog' ? 'active' : ''}`}
          onClick={() => onNavigate('catalog')}
        >
          Catalogue
        </button>
        <button
          type="button"
          className={`nav-pill ${currentPage === 'discoveries' ? 'active' : ''}`}
          onClick={() => onNavigate('discoveries')}
        >
          Mes Découvertes
        </button>
      </nav>
    </header>
  );
}
