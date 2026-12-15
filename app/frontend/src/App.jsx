import React, { useState } from 'react';
import Navbar from './components/Navbar';
import ListenPage from './pages/ListenPage';
import PlayerPage from './pages/PlayerPage';
import CatalogPage from './pages/CatalogPage';
import DiscoveriesPage from './pages/DiscoveriesPage';

export default function App() {
  const [currentPage, setCurrentPage] = useState('listen');
  const [activeTrack, setActiveTrack] = useState(null);
  const [activeMeta, setActiveMeta] = useState(null);

  const openTrackInPlayer = (morceau, meta = {}) => {
    setActiveTrack(morceau);
    setActiveMeta(meta);
    setCurrentPage('player');
  };

  const handleRecognized = ({
    morceau,
    scoreConfiance,
    positionDepartSecondes,
    mode,
    autoPlay,
  }) => {
    openTrackInPlayer(morceau, {
      scoreConfiance,
      positionDepartSecondes,
      mode,
      autoPlay,
    });
  };

  return (
    <>
      <div className="bogolan-backdrop" aria-hidden="true" />
      <div className="ambient-glow" aria-hidden="true" />
      <div className="app-shell">
        <Navbar
          currentPage={currentPage}
          hasActiveTrack={Boolean(activeTrack)}
          onNavigate={setCurrentPage}
        />

        <main>
          {currentPage === 'listen' && <ListenPage onRecognized={handleRecognized} />}
          {currentPage === 'player' && (
            <PlayerPage
              track={activeTrack}
              meta={activeMeta}
              onBackToListen={() => setCurrentPage('listen')}
            />
          )}
          {currentPage === 'catalog' && <CatalogPage onOpenTrack={openTrackInPlayer} />}
          {currentPage === 'discoveries' && <DiscoveriesPage onOpenTrack={openTrackInPlayer} />}
        </main>
      </div>
    </>
  );
}
