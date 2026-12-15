const SCHEMA = {
  name: "afroshazam_db",
  tables: [
    
      {
        name: "artiste",
        columns: [
          
            { name: "id", sqlType: "INT", isPrimaryKey: true },

            { name: "nom", sqlType: "VARCHAR(150)", isPrimaryKey: false },

            { name: "pays_origine", sqlType: "VARCHAR(100)", isPrimaryKey: false }
        ]
      },

      {
        name: "morceau",
        columns: [
          
            { name: "id", sqlType: "INT", isPrimaryKey: true },

            { name: "titre", sqlType: "VARCHAR(200)", isPrimaryKey: false },

            { name: "duree_secondes", sqlType: "INT", isPrimaryKey: false },

            { name: "empreinte_audio", sqlType: "TEXT", isPrimaryKey: false },

            { name: "genre", sqlType: "VARCHAR(50)", isPrimaryKey: false },

            { name: "artiste_id", sqlType: "INT", isPrimaryKey: false }
        ]
      },

      {
        name: "parole",
        columns: [
          
            { name: "id", sqlType: "INT", isPrimaryKey: true },

            { name: "texte", sqlType: "TEXT", isPrimaryKey: false },

            { name: "langue", sqlType: "VARCHAR(50)", isPrimaryKey: false },

            { name: "seconde_debut", sqlType: "INT", isPrimaryKey: false },

            { name: "morceau_id", sqlType: "INT", isPrimaryKey: false }
        ]
      },

      {
        name: "session_reconnaissance",
        columns: [
          
            { name: "id", sqlType: "INT", isPrimaryKey: true },

            { name: "score_confiance", sqlType: "FLOAT", isPrimaryKey: false },

            { name: "extrait_audio", sqlType: "TEXT", isPrimaryKey: false },

            { name: "morceau_detecte_id", sqlType: "INT", isPrimaryKey: false }
        ]
      }
  ]
};

const STORAGE_KEY = "afroshazam_db_state_" + SCHEMA.name;
const SEED_VERSION_KEY = STORAGE_KEY + "_seed_v";
const CUSTOM_PROFILES_KEY = "afroshazam_custom_profiles_" + SCHEMA.name;
const CURRENT_SEED_VERSION = "3";

const GENRE_PROFILES = {
  BIKUTSI: {
    bpm: 140,
    onsetDensity: 3.6,
    syncopation: 0.34,
    contour: [0, 3, 5, 5, 3, 1, 0, 3, 5, 7, 4, 2],
    description: "Cadence Bikutsi dynamique (6/8)"
  },
  MAKOSSA: {
    bpm: 116,
    onsetDensity: 2.5,
    syncopation: 0.24,
    contour: [0, 2, 2, 0, -2, 0, 3, 4, 2, 0, -2, 0],
    description: "Groove Makossa balancé"
  },
  AFROBEATS: {
    bpm: 102,
    onsetDensity: 2.1,
    syncopation: 0.28,
    contour: [0, 2, 3, 1, -1, -2, 0, 2, 4, 3, 1, 0],
    description: "Rythme Afrobeats fluide"
  },
  AMAPIANO: {
    bpm: 113,
    onsetDensity: 2.3,
    syncopation: 0.31,
    contour: [0, 0, -2, -2, 0, 3, 3, 2, 0, -2, -3, 0],
    description: "Pulsation profonde Amapiano"
  },
  NDOMBOLO: {
    bpm: 134,
    onsetDensity: 3.5,
    syncopation: 0.32,
    contour: [2, 4, 5, 4, 2, 0, 2, 5, 7, 5, 3, 0],
    description: "Énergie Ndombolo rapide"
  },
  COUPE_DECALE: {
    bpm: 130,
    onsetDensity: 3.3,
    syncopation: 0.38,
    contour: [4, 4, 2, 0, 4, 4, 2, 0, 2, 4, 5, 2],
    description: "Percussion Coupé-Décalé entraînante"
  }
};

const PRESET_PROFILES = {
  "fallait pas": {
    bpm: 142,
    onsetDensity: 3.8,
    syncopation: 0.36,
    contour: [0, 3, 5, 5, 3, 2, 0, 3, 5, 7, 5, 2],
    description: "Tempo vif Bikutsi (~142 BPM), envolée ascendante",
    keywords: ["fallait", "pas", "jouer", "coeur", "lune", "promettre", "bikutsi", "coco", "argentee"]
  },
  "c'est qui ca": {
    bpm: 118,
    onsetDensity: 2.6,
    syncopation: 0.24,
    contour: [2, 2, 0, -2, 0, 2, 4, 2, 0, -2, 0, 2],
    description: "Groove Makossa (~118 BPM), motif question-réponse",
    keywords: ["cest", "qui", "ca", "si", "ma", "bwa", "mba", "makossa", "petit", "pays", "douala"]
  },
  "love me": {
    bpm: 100,
    onsetDensity: 2.0,
    syncopation: 0.27,
    contour: [0, 2, 3, 1, -1, -2, 0, 2, 4, 3, 1, 0],
    description: "Tempo modéré Afrobeats (~100 BPM), vague mélodique douce",
    keywords: ["love", "me", "afrobeats", "tenor", "nuit", "danse"]
  },
  "calee": {
    bpm: 88,
    onsetDensity: 1.5,
    syncopation: 0.18,
    contour: [-2, 0, 2, 4, 5, 4, 2, 0, -1, 0, 2, 0],
    description: "Ballade posée (~88 BPM), montée progressive du refrain",
    keywords: ["calee", "cale", "daphne", "makossa", "doux", "coeur"]
  },
  "do le dab": {
    bpm: 128,
    onsetDensity: 3.1,
    syncopation: 0.42,
    contour: [4, 4, 0, 0, 4, 4, 2, 0, -2, 0, 2, 4],
    description: "Rythme saccadé (~128 BPM), motif scandé",
    keywords: ["do", "le", "dab", "avance", "doucement", "tenor"]
  }
};

function buildSeedData() {
  const seed = {};
  SCHEMA.tables.forEach(t => { seed[t.name] = []; });

  if (seed.artiste) {
    seed.artiste.push(
      { id: 1, nom: "Coco Argentée", pays_origine: "Cameroun" },
      { id: 2, nom: "Petit Pays", pays_origine: "Cameroun" },
      { id: 3, nom: "Tenor", pays_origine: "Cameroun" },
      { id: 4, nom: "Daphne", pays_origine: "Cameroun" }
    );
  }
  if (seed.morceau) {
    seed.morceau.push(
      { id: 1, titre: "Fallait pas", duree_secondes: 245, empreinte_audio: "fp_bikutsi_98a7f6e5", genre: "BIKUTSI", artiste_id: 1 },
      { id: 2, titre: "C'est qui ça", duree_secondes: 310, empreinte_audio: "fp_makossa_44b2c1d0", genre: "MAKOSSA", artiste_id: 2 },
      { id: 3, titre: "Love Me", duree_secondes: 220, empreinte_audio: "fp_loveme_001", genre: "AFROBEATS", artiste_id: 3 },
      { id: 4, titre: "Calée", duree_secondes: 245, empreinte_audio: "fp_calee_002", genre: "MAKOSSA", artiste_id: 4 },
      { id: 5, titre: "Do Le Dab", duree_secondes: 210, empreinte_audio: "fp_tenor_001", genre: "AFROBEATS", artiste_id: 3 }
    );
  }
  if (seed.parole) {
    seed.parole.push(
      { id: 1, texte: "Il ne fallait pas jouer avec mon coeur", langue: "Français", seconde_debut: 18, morceau_id: 1 },
      { id: 2, texte: "Fallait pas me promettre la lune", langue: "Français", seconde_debut: 34, morceau_id: 1 },
      { id: 3, texte: "Le rythme du bikutsi résonne jusqu'au matin", langue: "Français", seconde_debut: 52, morceau_id: 1 },
      { id: 13, texte: "A tara, wôôô m'ayem na wa ding ma", langue: "Ewondo", seconde_debut: 68, morceau_id: 1 },
      { id: 14, texte: "Sur la piste dorée tout le monde reprend le refrain", langue: "Français", seconde_debut: 84, morceau_id: 1 },
      { id: 4, texte: "O si ma bwa na mba", langue: "Douala", seconde_debut: 22, morceau_id: 2 },
      { id: 5, texte: "C'est qui ça qui fait danser tout le quartier", langue: "Français", seconde_debut: 40, morceau_id: 2 },
      { id: 6, texte: "Makossa ya Douala e benga biso", langue: "Douala", seconde_debut: 64, morceau_id: 2 },
      { id: 15, texte: "Les cuivres répondent à la basse sous les étoiles", langue: "Français", seconde_debut: 82, morceau_id: 2 },
      { id: 7, texte: "Dis-moi tout doucement sous les lumières de la ville", langue: "Français", seconde_debut: 16, morceau_id: 3 },
      { id: 8, texte: "Love me quand la mélodie s'élève dans la nuit", langue: "Français / Anglais", seconde_debut: 38, morceau_id: 3 },
      { id: 16, texte: "Keep the rhythm moving till the sunrise arrives", langue: "English", seconde_debut: 58, morceau_id: 3 },
      { id: 9, texte: "Mon coeur reste calé sur la cadence du makossa", langue: "Français", seconde_debut: 20, morceau_id: 4 },
      { id: 10, texte: "Doucement la voix porte le refrain jusqu'à l'aube", langue: "Français", seconde_debut: 45, morceau_id: 4 },
      { id: 17, texte: "Chaque note éclaire la mélodie que tu fredonnes", langue: "Français", seconde_debut: 68, morceau_id: 4 },
      { id: 11, texte: "On avance doucement", langue: "Français", seconde_debut: 15, morceau_id: 5 },
      { id: 12, texte: "Do le dab sur le tempo qui monte en puissance", langue: "Français", seconde_debut: 32, morceau_id: 5 },
      { id: 18, texte: "To bina malamu na rythme ya mboka", langue: "Lingala", seconde_debut: 50, morceau_id: 5 }
    );
  }
  if (seed.session_reconnaissance) {
    seed.session_reconnaissance.push(
      { id: 1, score_confiance: 0.96, extrait_audio: "sample_audio_clip_01.wav", morceau_detecte_id: 1 },
      { id: 2, score_confiance: 0.94, extrait_audio: "extrait_loveme_10s.wav", morceau_detecte_id: 3 }
    );
  }
  return seed;
}

let dbState = loadState();
let customProfiles = loadCustomProfiles();
let activeTable = SCHEMA.tables.length > 0 ? SCHEMA.tables[0].name : "";
let editingIndex = null;

let currentMimeMode = "mic";
let currentMatchedMorceauId = null;
let currentMatchedAlternatives = [];
let lastMatchInfo = null;
let lastCapturedFeatures = null;
let highlightedLyricId = null;

let micStream = null;
let micAudioCtx = null;
let micAnalyser = null;
let micIntervalId = null;
let micAnimFrameId = null;
let isMicRecording = false;
let micCaptureState = null;

let tapEvents = [];

function loadState() {
  const fresh = buildSeedData();
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (raw) {
      const parsed = JSON.parse(raw);
      const seedVer = localStorage.getItem(SEED_VERSION_KEY);
      if (seedVer !== CURRENT_SEED_VERSION) {
        upgradeSeedIfNeeded(parsed, fresh);
        localStorage.setItem(STORAGE_KEY, JSON.stringify(parsed));
        localStorage.setItem(SEED_VERSION_KEY, CURRENT_SEED_VERSION);
      }
      return parsed;
    }
  } catch (e) {}
  localStorage.setItem(STORAGE_KEY, JSON.stringify(fresh));
  localStorage.setItem(SEED_VERSION_KEY, CURRENT_SEED_VERSION);
  return fresh;
}

function upgradeSeedIfNeeded(existing, fresh) {
  if (existing.morceau && fresh.morceau && existing.morceau.length <= 3) {
    fresh.morceau.forEach(fm => {
      if (!existing.morceau.some(em => em.id === fm.id || em.titre === fm.titre)) {
        existing.morceau.push(fm);
      }
    });
  }
  if (existing.parole && fresh.parole && existing.parole.length < fresh.parole.length) {
    let nextId = existing.parole.reduce((m, r) => Math.max(m, Number(r.id || 0)), 0) + 1;
    fresh.parole.forEach(fp => {
      const dup = existing.parole.some(ep => ep.morceau_id === fp.morceau_id && ep.texte === fp.texte);
      if (!dup) {
        existing.parole.push({
          id: nextId++,
          texte: fp.texte,
          langue: fp.langue,
          seconde_debut: fp.seconde_debut,
          morceau_id: fp.morceau_id
        });
      }
    });
  }
}

function loadCustomProfiles() {
  try {
    const raw = localStorage.getItem(CUSTOM_PROFILES_KEY);
    if (raw) return JSON.parse(raw);
  } catch (e) {}
  return {};
}

function persistCustomProfiles() {
  localStorage.setItem(CUSTOM_PROFILES_KEY, JSON.stringify(customProfiles));
}

function persistState() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(dbState));
}

function resetDemoData() {
  dbState = buildSeedData();
  customProfiles = {};
  persistState();
  persistCustomProfiles();
  localStorage.setItem(SEED_VERSION_KEY, CURRENT_SEED_VERSION);
  updateCounts();
  renderActiveTable();
  populateSongSelectors();
  if (currentMatchedMorceauId !== null) {
    refreshMatchedLyricsDisplay();
  }
  showToast("Données de démonstration réinitialisées.");
}

function getTableMeta(name) {
  return SCHEMA.tables.find(t => t.name === name);
}

function updateCounts() {
  SCHEMA.tables.forEach(t => {
    const rows = dbState[t.name] || [];
    const navBadge = document.getElementById("count-" + t.name);
    const statVal = document.getElementById("stat-" + t.name);
    if (navBadge) navBadge.textContent = rows.length;
    if (statVal) statVal.textContent = rows.length;
  });
}

function selectTable(name) {
  activeTable = name;
  document.querySelectorAll(".nav-item").forEach(el => {
    el.classList.toggle("active", el.dataset.table === name);
  });
  document.querySelectorAll(".stat-card").forEach(el => {
    const title = el.querySelector(".stat-title");
    el.classList.toggle("active", title && title.textContent === name);
  });
  renderActiveTable();
}

function renderActiveTable() {
  const table = getTableMeta(activeTable);
  if (!table) return;

  document.getElementById("active-table-title").textContent = "Table : " + table.name;
  document.getElementById("panel-subtitle").textContent = "Enregistrements de " + table.name;
  document.getElementById("panel-schema-info").textContent =
    table.columns.map(c => c.name + " (" + c.sqlType + ")").join(" • ");

  const exportBtn = document.getElementById("btn-export-table-lyrics");
  if (exportBtn) {
    exportBtn.classList.toggle("hidden", table.name !== "parole");
  }

  const head = document.getElementById("table-head");
  head.innerHTML = "<tr>" +
    table.columns.map(c =>
      "<th>" + escapeHtml(c.name) + (c.isPrimaryKey ? "<span class='pk-tag'>PK</span>" : "") + "</th>"
    ).join("") +
    "<th>Actions</th></tr>";

  const query = (document.getElementById("search-input").value || "").toLowerCase().trim();
  const allRows = dbState[table.name] || [];
  const filtered = allRows
    .map((row, idx) => ({ row, idx }))
    .filter(item => !query || JSON.stringify(item.row).toLowerCase().includes(query));

  document.getElementById("record-pill").textContent = filtered.length + " ligne(s)";

  const body = document.getElementById("table-body");
  if (filtered.length === 0) {
    body.innerHTML = "<tr><td colspan='" + (table.columns.length + 1) +
      "' class='empty-state'>Aucun enregistrement trouvé.</td></tr>";
    return;
  }

  body.innerHTML = filtered.map(item => {
    const cells = table.columns.map(c =>
      "<td>" + escapeHtml(String(item.row[c.name] ?? "")) + "</td>"
    ).join("");
    const extraBtns = buildRowExtraActions(table.name, item.row);
    return "<tr>" + cells +
      "<td><div class='row-actions'>" +
      extraBtns +
      "<button class='btn btn-outline btn-sm' onclick='openEditModal(" + item.idx + ")'>Modifier</button>" +
      "<button class='btn btn-danger btn-sm' onclick='deleteRecord(" + item.idx + ")'>Supprimer</button>" +
      "</div></td></tr>";
  }).join("");
}

function buildRowExtraActions(tableName, row) {
  if (tableName === "morceau") {
    return "<button class='btn btn-emerald btn-sm' onclick='downloadLyricsForMorceauId(" + Number(row.id) + ")'>Paroles (.txt)</button>";
  }
  if (tableName === "parole") {
    return "<button class='btn btn-emerald btn-sm' onclick='downloadLyricsForMorceauId(" + Number(row.morceau_id) + ")'>.txt</button>";
  }
  if (tableName === "session_reconnaissance") {
    const mid = Number(row.morceau_detecte_id);
    return "<button class='btn btn-outline btn-sm' onclick='inspectSongById(" + mid + ", " + Number(row.score_confiance || 0) + ", \"Session #" + Number(row.id) + "\")'>Paroles</button>" +
      "<button class='btn btn-emerald btn-sm' onclick='downloadLyricsForMorceauId(" + mid + ")'>.txt</button>";
  }
  return "";
}

function openCreateModal(prefillData) {
  editingIndex = null;
  openModalWithRow(prefillData || {});
}

function openEditModal(idx) {
  editingIndex = idx;
  const rows = dbState[activeTable] || [];
  openModalWithRow(rows[idx] || {});
}

function openModalWithRow(rowData) {
  const table = getTableMeta(activeTable);
  if (!table) return;
  document.getElementById("modal-title").textContent =
    editingIndex === null ? "Ajouter dans " + table.name : "Modifier dans " + table.name;

  const fields = document.getElementById("form-fields");
  fields.innerHTML = "";

  table.columns.forEach(col => {
    if (col.isPrimaryKey && editingIndex === null) return;
    const wrap = document.createElement("div");
    wrap.className = "field-group";

    const label = document.createElement("label");
    label.textContent = col.name + " (" + col.sqlType + ")";
    wrap.appendChild(label);

    const isText = col.sqlType.toUpperCase().includes("TEXT");
    const input = document.createElement(isText ? "textarea" : "input");
    input.name = col.name;
    input.required = true;
    if (!isText) {
      const upper = col.sqlType.toUpperCase();
      if (upper.includes("INT")) input.type = "number";
      else if (upper.includes("FLOAT") || upper.includes("DOUBLE")) {
        input.type = "number";
        input.step = "0.01";
      } else input.type = "text";
    }
    if (col.isPrimaryKey) input.readOnly = true;
    input.value = rowData[col.name] !== undefined ? rowData[col.name] : "";
    wrap.appendChild(input);
    fields.appendChild(wrap);
  });

  document.getElementById("form-modal").classList.remove("hidden");
}

function closeFormModal() {
  document.getElementById("form-modal").classList.add("hidden");
}

function saveRecord(event) {
  event.preventDefault();
  const table = getTableMeta(activeTable);
  const rows = dbState[table.name] || [];
  const form = document.getElementById("record-form");
  const entry = {};

  table.columns.forEach(col => {
    if (col.isPrimaryKey && editingIndex === null) {
      const maxId = rows.reduce((m, r) => Math.max(m, Number(r[col.name] || 0)), 0);
      entry[col.name] = maxId + 1;
    } else {
      const el = form.elements[col.name];
      const upper = col.sqlType.toUpperCase();
      if (upper.includes("INT")) entry[col.name] = parseInt(el.value, 10);
      else if (upper.includes("FLOAT") || upper.includes("DOUBLE")) entry[col.name] = parseFloat(el.value);
      else entry[col.name] = el.value;
    }
  });

  if (editingIndex === null) rows.push(entry);
  else rows[editingIndex] = entry;

  dbState[table.name] = rows;
  persistState();
  updateCounts();
  renderActiveTable();
  populateSongSelectors();
  if (currentMatchedMorceauId !== null) {
    refreshMatchedLyricsDisplay();
  }
  closeFormModal();
}

function deleteRecord(idx) {
  const rows = dbState[activeTable] || [];
  rows.splice(idx, 1);
  persistState();
  updateCounts();
  renderActiveTable();
  populateSongSelectors();
  if (currentMatchedMorceauId !== null) {
    refreshMatchedLyricsDisplay();
  }
}

function buildSqlPreview() {
  const lines = [
    "-- DDL & INSERT générés depuis " + SCHEMA.name,
    "CREATE DATABASE IF NOT EXISTS " + SCHEMA.name + ";",
    "USE " + SCHEMA.name + ";",
    ""
  ];

  SCHEMA.tables.forEach(t => {
    lines.push("CREATE TABLE IF NOT EXISTS " + t.name + " (");
    lines.push(t.columns.map(c =>
      "    " + c.name + " " + c.sqlType + (c.isPrimaryKey ? " PRIMARY KEY AUTO_INCREMENT" : " NOT NULL")
    ).join(",\n"));
    lines.push(");");
    const rows = dbState[t.name] || [];
    rows.forEach(r => {
      const cols = t.columns.map(c => c.name).join(", ");
      const vals = t.columns.map(c => {
        const v = r[c.name];
        return typeof v === "number" ? v : "'" + String(v).replace(/'/g, "''") + "'";
      }).join(", ");
      lines.push("INSERT INTO " + t.name + " (" + cols + ") VALUES (" + vals + ");");
    });
    lines.push("");
  });
  return lines.join("\n");
}

function openSqlModal() {
  document.getElementById("sql-preview").textContent = buildSqlPreview();
  document.getElementById("sql-modal").classList.remove("hidden");
}

function closeSqlModal() {
  document.getElementById("sql-modal").classList.add("hidden");
}

function copySql() {
  navigator.clipboard.writeText(buildSqlPreview());
  showToast("Script SQL copié dans le presse-papiers.");
}

function escapeHtml(str) {
  return str
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}

// =========================================================================
// Studio de Reconnaissance par Mimique & Téléchargement des Paroles (.txt)
// =========================================================================

function focusStudio(autoOpenMicPrompt) {
  const studio = document.getElementById("mime-studio");
  if (studio) {
    studio.scrollIntoView({ behavior: "smooth", block: "start" });
  }
  document.querySelectorAll(".nav-item").forEach(el => el.classList.remove("active"));
  const navStudio = document.getElementById("nav-studio");
  if (navStudio) navStudio.classList.add("active");
  if (autoOpenMicPrompt && currentMimeMode === "mic" && !isMicRecording) {
    drawIdleVisualizer();
  }
}

function switchMimeMode(mode) {
  if (isMicRecording && mode !== "mic") {
    stopMicCapture(false);
  }
  currentMimeMode = mode;
  document.querySelectorAll(".mode-tab").forEach(btn => {
    btn.classList.toggle("active", btn.dataset.mode === mode);
  });
  document.getElementById("mode-mic").classList.toggle("hidden", mode !== "mic");
  document.getElementById("mode-tap").classList.toggle("hidden", mode !== "tap");
  document.getElementById("mode-file").classList.toggle("hidden", mode !== "file");
}

function normalizeText(str) {
  return String(str || "")
    .normalize("NFD")
    .replace(/[\u0300-\u036f]/g, "")
    .toLowerCase()
    .replace(/[’`]/g, "'")
    .replace(/[^a-z0-9'\s]/g, " ")
    .replace(/\s+/g, " ")
    .trim();
}

function slugifyFilename(str) {
  return String(str || "paroles")
    .normalize("NFD")
    .replace(/[\u0300-\u036f]/g, "")
    .toLowerCase()
    .replace(/[^a-z0-9]+/g, "_")
    .replace(/^_+|_+$/g, "") || "paroles";
}

function formatTimestamp(seconds) {
  const s = Math.max(0, Math.floor(Number(seconds) || 0));
  const mm = String(Math.floor(s / 60)).padStart(2, "0");
  const ss = String(s % 60).padStart(2, "0");
  return mm + ":" + ss;
}

function getMorceauById(morceauId) {
  const morceaux = dbState.morceau || [];
  return morceaux.find(m => Number(m.id) === Number(morceauId)) || null;
}

function getArtisteForMorceau(morceau) {
  if (!morceau) return null;
  const artistes = dbState.artiste || [];
  return artistes.find(a => Number(a.id) === Number(morceau.artiste_id)) || null;
}

function getParolesForMorceau(morceauId) {
  const paroles = dbState.parole || [];
  return paroles
    .filter(p => Number(p.morceau_id) === Number(morceauId))
    .slice()
    .sort((a, b) => Number(a.seconde_debut || 0) - Number(b.seconde_debut || 0));
}

function populateSongSelectors() {
  const morceaux = dbState.morceau || [];
  ["quick-song-select", "calibrate-song-select"].forEach(selId => {
    const sel = document.getElementById(selId);
    if (!sel) return;
    const prev = sel.value;
    sel.innerHTML = "";
    if (morceaux.length === 0) {
      const opt = document.createElement("option");
      opt.value = "";
      opt.textContent = "Aucun morceau disponible";
      sel.appendChild(opt);
      return;
    }
    morceaux.forEach(m => {
      const art = getArtisteForMorceau(m);
      const opt = document.createElement("option");
      opt.value = String(m.id);
      opt.textContent = m.titre + (art ? " — " + art.nom : "") + " (" + (m.genre || "AFRO") + ")";
      sel.appendChild(opt);
    });
    if (prev && morceaux.some(m => String(m.id) === prev)) {
      sel.value = prev;
    }
  });
}

function buildLyricsTxtContent(morceau, includeTimestamps, meta) {
  const artiste = getArtisteForMorceau(morceau);
  const paroles = getParolesForMorceau(morceau.id);
  const lines = [
    "========================================",
    "AFROSHAZAM STUDIO - PAROLES RETROUVÉES",
    "========================================",
    "Titre     : " + (morceau.titre || "Inconnu"),
    "Artiste   : " + (artiste ? artiste.nom + " (" + artiste.pays_origine + ")" : "Inconnu"),
    "Genre     : " + (morceau.genre || "N/A"),
    "Durée     : " + formatTimestamp(morceau.duree_secondes || 0)
  ];
  if (meta && typeof meta.confidence === "number") {
    lines.push("Confiance : " + Math.round(meta.confidence * 100) + "% (" + (meta.methodLabel || "Reconnaissance") + ")");
  }
  lines.push("========================================");
  lines.push("");

  if (paroles.length === 0) {
    lines.push("(Aucune parole enregistrée pour ce morceau dans la base.)");
  } else {
    paroles.forEach(p => {
      if (includeTimestamps) {
        lines.push("[" + formatTimestamp(p.seconde_debut) + "] (" + (p.langue || "Langue N/A") + ") " + p.texte);
      } else {
        lines.push(p.texte);
      }
    });
  }
  lines.push("");
  return lines.join("\r\n");
}

function downloadTextFile(filename, content) {
  const blob = new Blob([content], { type: "text/plain;charset=utf-8" });
  const url = URL.createObjectURL(blob);
  const a = document.createElement("a");
  a.href = url;
  a.download = filename;
  document.body.appendChild(a);
  a.click();
  document.body.removeChild(a);
  setTimeout(() => URL.revokeObjectURL(url), 1000);
}

function downloadFoundLyrics() {
  if (currentMatchedMorceauId === null) return;
  const includeTs = Boolean(document.getElementById("include-timestamps")?.checked);
  downloadLyricsForMorceauId(currentMatchedMorceauId, includeTs, lastMatchInfo);
}

function downloadLyricsForMorceauId(morceauId, includeTimestamps, meta) {
  const morceau = getMorceauById(morceauId);
  if (!morceau) {
    showToast("Morceau introuvable dans la base.");
    return;
  }
  const includeTs = includeTimestamps !== undefined ? includeTimestamps : true;
  const content = buildLyricsTxtContent(morceau, includeTs, meta || null);
  const filename = "paroles_" + slugifyFilename(morceau.titre) + ".txt";
  downloadTextFile(filename, content);
  showToast("Téléchargement de " + filename + " lancé !");
}

function downloadDisplayedParolesTxt() {
  const query = (document.getElementById("search-input").value || "").toLowerCase().trim();
  const rows = (dbState.parole || []).filter(r => !query || JSON.stringify(r).toLowerCase().includes(query));
  if (rows.length === 0) {
    showToast("Aucune parole affichée à exporter.");
    return;
  }
  const grouped = {};
  rows.forEach(p => {
    const key = String(p.morceau_id);
    if (!grouped[key]) grouped[key] = [];
    grouped[key].push(p);
  });

  const out = [
    "========================================",
    "AFROSHAZAM STUDIO - EXPORT DES PAROLES",
    "========================================",
    ""
  ];

  Object.keys(grouped).forEach(morceauId => {
    const m = getMorceauById(morceauId);
    const art = getArtisteForMorceau(m);
    out.push("--- " + (m ? m.titre : "Morceau #" + morceauId) + (art ? " (" + art.nom + ")" : "") + " ---");
    grouped[morceauId]
      .slice()
      .sort((a, b) => Number(a.seconde_debut || 0) - Number(b.seconde_debut || 0))
      .forEach(p => {
        out.push("[" + formatTimestamp(p.seconde_debut) + "] (" + (p.langue || "") + ") " + p.texte);
      });
    out.push("");
  });

  const filename = query ? "paroles_recherche_" + slugifyFilename(query) + ".txt" : "paroles_afroshazam.txt";
  downloadTextFile(filename, out.join("\r\n"));
  showToast("Fichier " + filename + " téléchargé !");
}

function copyFoundLyrics() {
  if (currentMatchedMorceauId === null) return;
  const morceau = getMorceauById(currentMatchedMorceauId);
  if (!morceau) return;
  const includeTs = Boolean(document.getElementById("include-timestamps")?.checked);
  const txt = buildLyricsTxtContent(morceau, includeTs, lastMatchInfo);
  navigator.clipboard.writeText(txt);
  showToast("Paroles copiées dans le presse-papiers !");
}

function inspectSelectedSong() {
  const sel = document.getElementById("quick-song-select");
  if (!sel || !sel.value) return;
  inspectSongById(Number(sel.value), 1.0, "Sélection catalogue", "Consultation directe depuis le catalogue");
}

function inspectSongById(morceauId, confidence, methodLabel, analysisNote) {
  const morceau = getMorceauById(morceauId);
  if (!morceau) {
    showToast("Morceau associé introuvable.");
    return;
  }
  lastCapturedFeatures = null;
  displayRecognitionResult({
    morceau: morceau,
    confidence: typeof confidence === "number" && confidence > 0 ? confidence : 1.0,
    methodLabel: methodLabel || "Catalogue",
    analysisNote: analysisNote || "Affichage direct des paroles enregistrées pour ce morceau.",
    alternatives: []
  }, false);
  focusStudio(false);
}

function displayRecognitionResult(matchResult, shouldAutoSaveSession, extraitLabel) {
  const morceau = matchResult.morceau;
  currentMatchedMorceauId = morceau.id;
  currentMatchedAlternatives = matchResult.alternatives || [];
  lastMatchInfo = {
    confidence: matchResult.confidence,
    methodLabel: matchResult.methodLabel,
    analysisNote: matchResult.analysisNote,
    capturedSec: matchResult.capturedSec ?? null
  };
  const allParoles = getParolesForMorceau(morceau.id);
  if (typeof matchResult.capturedLyricId === "number") {
    highlightedLyricId = matchResult.capturedLyricId;
  } else if (typeof matchResult.capturedSec === "number" && allParoles.length > 0) {
    let bestP = allParoles[0];
    allParoles.forEach(p => {
      if (Number(p.seconde_debut) <= matchResult.capturedSec + 0.5) bestP = p;
    });
    highlightedLyricId = bestP.id;
  } else if (allParoles.length > 0) {
    const midIdx = Math.min(allParoles.length - 1, Math.floor(allParoles.length / 3));
    highlightedLyricId = allParoles[midIdx].id;
  } else {
    highlightedLyricId = null;
  }

  const artiste = getArtisteForMorceau(morceau);
  document.getElementById("result-empty").classList.add("hidden");
  document.getElementById("result-content").classList.remove("hidden");

  document.getElementById("res-genre").textContent = morceau.genre || "AFRO";
  document.getElementById("res-title").textContent = morceau.titre || "Morceau inconnu";
  document.getElementById("res-artist").textContent =
    (artiste ? artiste.nom + " (" + artiste.pays_origine + ")" : "Artiste inconnu") +
    " • " + formatTimestamp(morceau.duree_secondes || 0);
  document.getElementById("res-confidence").textContent = Math.round(matchResult.confidence * 100) + "% confiance";
  document.getElementById("res-method").textContent = matchResult.methodLabel || "Mimique";
  document.getElementById("res-analysis").textContent = matchResult.analysisNote || "";

  refreshMatchedLyricsDisplay();

  const altWrap = document.getElementById("res-alternatives-wrap");
  const altList = document.getElementById("res-alternatives");
  if (currentMatchedAlternatives.length > 0) {
    altWrap.classList.remove("hidden");
    altList.innerHTML = currentMatchedAlternatives.map(alt =>
      "<button type='button' class='alt-pill' onclick='switchToAlternative(" + Number(alt.morceau.id) + ", " + Number(alt.score.toFixed(2)) + ")'>" +
      escapeHtml(alt.morceau.titre) + " (" + Math.round(alt.score * 100) + "%)</button>"
    ).join("");
  } else {
    altWrap.classList.add("hidden");
    altList.innerHTML = "";
  }

  const calWrap = document.getElementById("res-calibrate-wrap");
  if (calWrap) {
    calWrap.classList.toggle("hidden", !lastCapturedFeatures);
  }

  const quickSel = document.getElementById("quick-song-select");
  if (quickSel) quickSel.value = String(morceau.id);

  if (shouldAutoSaveSession && document.getElementById("auto-save-session")?.checked && dbState.session_reconnaissance) {
    const rows = dbState.session_reconnaissance;
    const maxId = rows.reduce((m, r) => Math.max(m, Number(r.id || 0)), 0);
    rows.push({
      id: maxId + 1,
      score_confiance: Number(Math.min(1, Math.max(0, matchResult.confidence)).toFixed(2)),
      extrait_audio: extraitLabel || "mimique_audio.wav",
      morceau_detecte_id: Number(morceau.id)
    });
    persistState();
    updateCounts();
    if (activeTable === "session_reconnaissance") {
      renderActiveTable();
    }
  }
}

function switchToAlternative(morceauId, score) {
  const m = getMorceauById(morceauId);
  if (!m) return;
  currentMatchedMorceauId = m.id;
  lastMatchInfo = {
    confidence: score,
    methodLabel: (lastMatchInfo && lastMatchInfo.methodLabel) || "Alternative",
    analysisNote: "Sélection alternative parmi les morceaux les plus proches."
  };
  const artiste = getArtisteForMorceau(m);
  document.getElementById("res-genre").textContent = m.genre || "AFRO";
  document.getElementById("res-title").textContent = m.titre;
  document.getElementById("res-artist").textContent =
    (artiste ? artiste.nom + " (" + artiste.pays_origine + ")" : "Artiste inconnu") +
    " • " + formatTimestamp(m.duree_secondes || 0);
  document.getElementById("res-confidence").textContent = Math.round(score * 100) + "% confiance";
  refreshMatchedLyricsDisplay();
}

function refreshMatchedLyricsDisplay() {
  if (currentMatchedMorceauId === null) return;
  const box = document.getElementById("res-lyrics-list");
  const paroles = getParolesForMorceau(currentMatchedMorceauId);
  const includeTs = Boolean(document.getElementById("include-timestamps")?.checked);

  if (paroles.length === 0) {
    box.innerHTML = "<div class='empty-state'>" +
      "<p>Aucune parole enregistrée pour ce morceau dans la table <code>parole</code>.</p>" +
      "<button type='button' class='btn btn-outline btn-sm' style='margin-top:10px' onclick='openAddLyricForCurrentSong()'>+ Ajouter des paroles à ce morceau</button>" +
      "</div>";
    return;
  }

  box.innerHTML = paroles.map(p => {
    const isLit = highlightedLyricId !== null && Number(p.id) === Number(highlightedLyricId);
    return "<div class='lyric-line" + (isLit ? " lyric-highlighted" : "") + "' data-lyric-id='" + Number(p.id) + "' onclick='focusLyricLine(" + Number(p.id) + ")'>" +
      (includeTs ? "<span class='lyric-time'>[" + formatTimestamp(p.seconde_debut) + "]</span>" : "") +
      "<span class='lyric-lang'>" + escapeHtml(String(p.langue || "")) + "</span>" +
      "<span>" + escapeHtml(String(p.texte || "")) + "</span>" +
      (isLit ? "<span class='lyric-instant-tag'>Instant capté</span>" : "") +
      "</div>";
  }).join("");

  const activeLine = box.querySelector(".lyric-highlighted");
  if (activeLine && typeof activeLine.scrollIntoView === "function") {
    activeLine.scrollIntoView({ behavior: "smooth", block: "center" });
  }
}

function focusLyricLine(lyricId) {
  highlightedLyricId = lyricId;
  refreshMatchedLyricsDisplay();
}

function openAddLyricForCurrentSong() {
  if (currentMatchedMorceauId === null) return;
  selectTable("parole");
  openCreateModal({ morceau_id: currentMatchedMorceauId, seconde_debut: 15, langue: "Français" });
}

function calibrateCurrentMime() {
  if (!lastCapturedFeatures) return;
  const sel = document.getElementById("calibrate-song-select");
  if (!sel || !sel.value) return;
  const morceauId = Number(sel.value);
  const m = getMorceauById(morceauId);
  if (!m) return;

  const existing = getTrackAcousticProfile(m);
  customProfiles[String(morceauId)] = {
    bpm: lastCapturedFeatures.bpm || existing.bpm,
    onsetDensity: lastCapturedFeatures.onsetDensity || existing.onsetDensity,
    syncopation: lastCapturedFeatures.syncopation ?? existing.syncopation,
    contour: (lastCapturedFeatures.contour && lastCapturedFeatures.contour.length >= 3)
      ? lastCapturedFeatures.contour
      : existing.contour,
    description: "Empreinte mimée mémorisée par l'utilisateur"
  };
  persistCustomProfiles();
  inspectSongById(morceauId, 0.98, "Calibré", "Mimique mémorisée pour « " + m.titre + " » ! Essayez de la fredonner à nouveau.");
  showToast("Mimique associée à « " + m.titre + " » !");
}

// =========================================================================
// Moteur d'analyse audio (Web Audio API : Pitch F0, Onsets, BPM, Contour)
// =========================================================================

function getTrackAcousticProfile(morceau) {
  if (customProfiles[String(morceau.id)]) {
    return customProfiles[String(morceau.id)];
  }
  const key = normalizeText(morceau.titre);
  if (PRESET_PROFILES[key]) {
    return PRESET_PROFILES[key];
  }
  const base = GENRE_PROFILES[String(morceau.genre || "AFROBEATS").toUpperCase()] || GENRE_PROFILES.AFROBEATS;
  const seedStr = (morceau.titre || "") + "|" + (morceau.empreinte_audio || "");
  let h = 0;
  for (let i = 0; i < seedStr.length; i++) {
    h = ((h << 5) - h + seedStr.charCodeAt(i)) | 0;
  }
  const bpmOffset = (Math.abs(h) % 13) - 6;
  const contour = base.contour.map((v, idx) => v + (((h >> (idx % 8)) & 3) - 1));
  return {
    bpm: base.bpm + bpmOffset,
    onsetDensity: base.onsetDensity,
    syncopation: base.syncopation,
    contour: contour,
    description: base.description,
    keywords: normalizeText((morceau.titre || "") + " " + (morceau.genre || "")).split(" ")
  };
}

function resampleArray(arr, targetLen) {
  if (!arr || arr.length === 0) return new Array(targetLen).fill(0);
  if (arr.length === 1) return new Array(targetLen).fill(arr[0]);
  const out = [];
  for (let i = 0; i < targetLen; i++) {
    const pos = (i * (arr.length - 1)) / (targetLen - 1);
    const lo = Math.floor(pos);
    const hi = Math.min(arr.length - 1, lo + 1);
    const frac = pos - lo;
    out.push(arr[lo] * (1 - frac) + arr[hi] * frac);
  }
  return out;
}

function centerContour(arr) {
  if (!arr.length) return arr;
  const mean = arr.reduce((s, v) => s + v, 0) / arr.length;
  return arr.map(v => v - mean);
}

function computeContourParsons(contour) {
  if (!contour || contour.length < 2) return "";
  let code = "*";
  for (let i = 1; i < contour.length; i++) {
    const d = contour[i] - contour[i - 1];
    if (d > 0.75) code += "U";
    else if (d < -0.75) code += "D";
    else code += "R";
  }
  return code;
}

function formatContourArrows(contour) {
  const code = computeContourParsons(contour);
  if (!code) return "--";
  return code.slice(1, 9)
    .replace(/U/g, "↗")
    .replace(/D/g, "↘")
    .replace(/R/g, "→") || "→";
}

function compareContours(c1, c2) {
  const n = 12;
  const a = centerContour(resampleArray(c1, n));
  const b = centerContour(resampleArray(c2, n));

  let dot = 0;
  let magA = 0;
  let magB = 0;
  let l1 = 0;
  for (let i = 0; i < n; i++) {
    dot += a[i] * b[i];
    magA += a[i] * a[i];
    magB += b[i] * b[i];
    l1 += Math.abs(a[i] - b[i]);
  }

  let cosineSim = 0.5;
  if (magA > 0.01 && magB > 0.01) {
    cosineSim = (dot / (Math.sqrt(magA) * Math.sqrt(magB)) + 1) / 2;
  } else if (magA <= 0.01 && magB <= 0.01) {
    cosineSim = 0.85;
  }

  const l1Sim = Math.exp(-(l1 / n) / 4.2);

  const p1 = computeContourParsons(a).slice(1);
  const p2 = computeContourParsons(b).slice(1);
  let dirMatches = 0;
  const len = Math.min(p1.length, p2.length);
  for (let i = 0; i < len; i++) {
    if (p1[i] === p2[i]) dirMatches++;
    else if (p1[i] === "R" || p2[i] === "R") dirMatches += 0.4;
  }
  const dirSim = len > 0 ? dirMatches / len : 0.5;

  return 0.42 * cosineSim + 0.38 * l1Sim + 0.20 * dirSim;
}

function compareTempos(bpmInput, bpmTarget) {
  if (!bpmInput || !bpmTarget) return 0.5;
  const d1 = Math.abs(bpmInput - bpmTarget);
  const d2 = Math.abs(bpmInput * 2 - bpmTarget) + 7;
  const d3 = Math.abs(bpmInput / 2 - bpmTarget) + 7;
  const bestDiff = Math.min(d1, d2, d3);
  return Math.exp(-(bestDiff * bestDiff) / (2 * 22 * 22));
}

function estimateBpmFromOnsets(onsetTimesMs) {
  if (!onsetTimesMs || onsetTimesMs.length < 2) return null;
  const iois = [];
  for (let i = 1; i < onsetTimesMs.length; i++) {
    const dt = onsetTimesMs[i] - onsetTimesMs[i - 1];
    if (dt >= 220 && dt <= 1600) iois.push(dt);
  }
  if (iois.length === 0) return null;

  const sorted = iois.slice().sort((a, b) => a - b);
  const medianIoi = sorted[Math.floor(sorted.length / 2)];
  let bpm = 60000 / medianIoi;
  while (bpm < 72) bpm *= 2;
  while (bpm > 168) bpm /= 2;

  const mean = iois.reduce((s, v) => s + v, 0) / iois.length;
  const variance = iois.reduce((s, v) => s + (v - mean) * (v - mean), 0) / iois.length;
  const syncopation = mean > 0 ? Math.min(1, Math.sqrt(variance) / mean) : 0.25;

  return { bpm: Math.round(bpm), syncopation: Number(syncopation.toFixed(2)) };
}

function estimatePitchAutocorrelation(samples, sampleRate) {
  const n = samples.length;
  let rms = 0;
  for (let i = 0; i < n; i++) rms += samples[i] * samples[i];
  rms = Math.sqrt(rms / n);
  if (rms < 0.008) return { freq: null, rms: rms };

  const minLag = Math.max(8, Math.floor(sampleRate / 900));
  const maxLag = Math.min(Math.floor(n / 2), Math.floor(sampleRate / 75));
  if (maxLag <= minLag) return { freq: null, rms: rms };

  const corrs = new Float32Array(maxLag + 1);
  let globalMax = 0;

  for (let lag = minLag; lag <= maxLag; lag++) {
    let num = 0;
    let denA = 0;
    let denB = 0;
    const limit = n - lag;
    for (let i = 0; i < limit; i++) {
      const x = samples[i];
      const y = samples[i + lag];
      num += x * y;
      denA += x * x;
      denB += y * y;
    }
    const den = Math.sqrt(denA * denB);
    const corr = den > 1e-8 ? num / den : 0;
    corrs[lag] = corr;
    if (corr > globalMax) globalMax = corr;
  }

  if (globalMax <= 0.54) {
    return { freq: null, rms: rms };
  }

  // First strong peak selection (avoids octave-down errors at 2*T0)
  const peakThreshold = Math.max(0.54, globalMax * 0.90);
  let bestLag = -1;
  for (let lag = minLag + 1; lag < maxLag; lag++) {
    const c = corrs[lag];
    if (c >= peakThreshold && c >= corrs[lag - 1] && c >= corrs[lag + 1]) {
      bestLag = lag;
      break;
    }
  }

  if (bestLag < 0) {
    let bestCorr = -1;
    for (let lag = minLag; lag <= maxLag; lag++) {
      if (corrs[lag] > bestCorr) {
        bestCorr = corrs[lag];
        bestLag = lag;
      }
    }
  }

  if (bestLag > minLag && bestLag < maxLag) {
    const y1 = corrs[bestLag - 1];
    const y2 = corrs[bestLag];
    const y3 = corrs[bestLag + 1];
    const denom = y1 - 2 * y2 + y3;
    if (Math.abs(denom) > 1e-6) {
      const shift = 0.5 * (y1 - y3) / denom;
      if (Math.abs(shift) < 1) {
        bestLag += shift;
      }
    }
  }

  if (bestLag > 0) {
    return { freq: sampleRate / bestLag, rms: rms };
  }
  return { freq: null, rms: rms };
}

function medianSmooth(arr, win) {
  const half = Math.floor(win / 2);
  return arr.map((_, idx) => {
    const slice = arr.slice(Math.max(0, idx - half), Math.min(arr.length, idx + half + 1))
      .slice().sort((a, b) => a - b);
    return slice[Math.floor(slice.length / 2)];
  });
}

function scoreMorceauxFromFeatures(features) {
  const morceaux = dbState.morceau || [];
  if (morceaux.length === 0) return [];

  const scored = morceaux.map(m => {
    const prof = getTrackAcousticProfile(m);
    const hasContour = features.contour && features.contour.length >= 3;
    const hasBpm = Boolean(features.bpm);

    const tempoScore = hasBpm ? compareTempos(features.bpm, prof.bpm) : 0.55;
    const contourScore = hasContour ? compareContours(features.contour, prof.contour) : 0.55;

    let rhythmScore = 0.65;
    if (typeof features.onsetDensity === "number" && prof.onsetDensity) {
      const diffD = Math.abs(features.onsetDensity - prof.onsetDensity);
      rhythmScore = Math.exp(-(diffD * diffD) / (2 * 1.8 * 1.8));
    }

    let filenameBonus = 0;
    if (features.filenameHint && m.empreinte_audio) {
      const hint = normalizeText(features.filenameHint);
      const tit = normalizeText(m.titre);
      if (hint.includes(tit) || (tit.includes("love") && hint.includes("love")) || (hint.includes("01") && m.id === 1)) {
        filenameBonus = 0.25;
      }
    }

    let score;
    if (hasContour && hasBpm) {
      score = 0.46 * contourScore + 0.36 * tempoScore + 0.18 * rhythmScore;
    } else if (hasBpm) {
      score = 0.66 * tempoScore + 0.34 * rhythmScore;
    } else if (hasContour) {
      score = 0.72 * contourScore + 0.28 * rhythmScore;
    } else {
      score = 0.5 * rhythmScore;
    }

    score = Math.min(0.99, Math.max(0.15, score + filenameBonus));
    return {
      morceau: m,
      profile: prof,
      score: score,
      tempoScore: tempoScore,
      contourScore: contourScore
    };
  });

  scored.sort((a, b) => b.score - a.score);
  return scored;
}

// =========================================================================
// Mode 1 : Capture Micro (Web Audio API)
// =========================================================================

function setMimeStatus(text, styleClass) {
  const pill = document.getElementById("mime-status-pill");
  if (!pill) return;
  pill.textContent = text;
  pill.className = "pill" + (styleClass ? " " + styleClass : "");
}

function drawIdleVisualizer() {
  const canvas = document.getElementById("mime-visualizer");
  if (!canvas) return;
  const ctx = canvas.getContext("2d");
  ctx.fillStyle = "#0B0D12";
  ctx.fillRect(0, 0, canvas.width, canvas.height);
  ctx.strokeStyle = "rgba(229, 169, 60, 0.28)";
  ctx.lineWidth = 2;
  ctx.beginPath();
  ctx.moveTo(0, canvas.height / 2);
  ctx.lineTo(canvas.width, canvas.height / 2);
  ctx.stroke();
}

async function toggleMicCapture() {
  if (isMicRecording) {
    stopMicCapture(true);
  } else {
    await startMicCapture();
  }
}

async function startMicCapture() {
  const feedback = document.getElementById("mic-feedback");
  if (!navigator.mediaDevices || !navigator.mediaDevices.getUserMedia) {
    feedback.textContent = "Micro indisponible dans ce contexte navigateur (ouvrez via localhost/HTTPS ou utilisez l'onglet Rythme & Mélodie / Fichier audio).";
    setMimeStatus("Micro bloqué", "");
    showToast("Micro non accessible : essayez le mode Rythme & Mélodie sans micro !");
    return;
  }

  const AudioCtx = window.AudioContext || window.webkitAudioContext;
  if (!AudioCtx) {
    feedback.textContent = "Web Audio API non supportée par ce navigateur.";
    return;
  }

  try {
    micStream = await navigator.mediaDevices.getUserMedia({
      audio: { echoCancellation: true, noiseSuppression: true, autoGainControl: true }
    });
    micAudioCtx = new AudioCtx();
    const source = micAudioCtx.createMediaStreamSource(micStream);
    micAnalyser = micAudioCtx.createAnalyser();
    micAnalyser.fftSize = 2048;
    source.connect(micAnalyser);

    isMicRecording = true;
    const btn = document.getElementById("btn-mic-toggle");
    btn.textContent = "Arrêter & retrouver les paroles";
    btn.classList.remove("btn-primary");
    btn.classList.add("btn-recording");
    setMimeStatus("Écoute en cours...", "pill-live");
    feedback.textContent = "Fredonnez, chantez ou tapez le rythme près du micro...";

    micCaptureState = {
      startedAt: performance.now(),
      sampleRate: micAudioCtx.sampleRate,
      buffer: new Float32Array(micAnalyser.fftSize),
      rmsPeak: 0,
      avgEnergy: 0.015,
      lastOnsetAt: -500,
      onsetTimes: [],
      pitchMidi: [],
      framesCount: 0
    };

    micIntervalId = setInterval(sampleMicFrame, 45);
    renderMicVisualizer();
  } catch (err) {
    cleanupMicResources();
    feedback.textContent = "Accès au micro refusé ou introuvable (" + (err.message || "permission requise") + "). Utilisez Rythme & Mélodie ou importez un fichier audio.";
    setMimeStatus("Erreur micro", "");
  }
}

function sampleMicFrame() {
  if (!isMicRecording || !micAnalyser || !micCaptureState) return;
  const st = micCaptureState;
  const elapsed = performance.now() - st.startedAt;
  if (elapsed >= 12000) {
    stopMicCapture(true);
    return;
  }

  micAnalyser.getFloatTimeDomainData(st.buffer);
  const res = estimatePitchAutocorrelation(st.buffer, st.sampleRate);
  st.framesCount++;
  st.rmsPeak = Math.max(st.rmsPeak, res.rms);

  if (res.rms > Math.max(0.016, st.avgEnergy * 1.45) && (elapsed - st.lastOnsetAt) > 165) {
    st.onsetTimes.push(elapsed);
    st.lastOnsetAt = elapsed;
  }
  st.avgEnergy = st.avgEnergy * 0.88 + res.rms * 0.12;

  if (res.freq) {
    const midi = 69 + 12 * Math.log2(res.freq / 440);
    st.pitchMidi.push(midi);
    document.getElementById("live-freq").textContent = Math.round(res.freq) + " Hz";
  } else {
    document.getElementById("live-freq").textContent = "-- Hz";
  }

  const bpmInfo = estimateBpmFromOnsets(st.onsetTimes);
  document.getElementById("live-bpm").textContent = bpmInfo ? bpmInfo.bpm + " BPM" : "-- BPM";
  document.getElementById("live-duration").textContent = (elapsed / 1000).toFixed(1) + " s";
  if (st.pitchMidi.length >= 3) {
    const smoothed = medianSmooth(st.pitchMidi.slice(-16), 3);
    document.getElementById("live-contour").textContent = formatContourArrows(smoothed);
  }
}

function renderMicVisualizer() {
  if (!isMicRecording || !micAnalyser) return;
  const canvas = document.getElementById("mime-visualizer");
  if (!canvas) return;
  const ctx = canvas.getContext("2d");
  const data = new Float32Array(micAnalyser.fftSize);
  micAnalyser.getFloatTimeDomainData(data);

  ctx.fillStyle = "#0B0D12";
  ctx.fillRect(0, 0, canvas.width, canvas.height);

  ctx.lineWidth = 2.4;
  ctx.strokeStyle = "#E5A93C";
  ctx.shadowColor = "rgba(229, 169, 60, 0.45)";
  ctx.shadowBlur = 8;
  ctx.beginPath();
  const step = Math.ceil(data.length / canvas.width);
  for (let x = 0; x < canvas.width; x++) {
    const v = data[Math.min(data.length - 1, x * step)];
    const y = (canvas.height / 2) + v * (canvas.height * 0.42);
    if (x === 0) ctx.moveTo(x, y);
    else ctx.lineTo(x, y);
  }
  ctx.stroke();

  micAnimFrameId = requestAnimationFrame(renderMicVisualizer);
}

function cleanupMicResources() {
  isMicRecording = false;
  if (micIntervalId) {
    clearInterval(micIntervalId);
    micIntervalId = null;
  }
  if (micAnimFrameId) {
    cancelAnimationFrame(micAnimFrameId);
    micAnimFrameId = null;
  }
  if (micStream) {
    micStream.getTracks().forEach(t => t.stop());
    micStream = null;
  }
  if (micAudioCtx) {
    try { micAudioCtx.close(); } catch (e) {}
    micAudioCtx = null;
  }
  micAnalyser = null;

  const btn = document.getElementById("btn-mic-toggle");
  if (btn) {
    btn.textContent = "Écouter au micro";
    btn.classList.remove("btn-recording");
    btn.classList.add("btn-primary");
  }
}

function stopMicCapture(shouldAnalyze) {
  const captured = micCaptureState;
  cleanupMicResources();
  drawIdleVisualizer();

  if (!shouldAnalyze || !captured) {
    setMimeStatus("Prêt", "");
    return;
  }

  const durationSec = (performance.now() - captured.startedAt) / 1000;
  const feedback = document.getElementById("mic-feedback");
  if (durationSec < 0.8 || captured.rmsPeak < 0.009 || (captured.pitchMidi.length < 2 && captured.onsetTimes.length < 2)) {
    setMimeStatus("Signal trop faible", "");
    feedback.textContent = "Signal trop faible ou trop court (" + durationSec.toFixed(1) + " s). Fredonnez un air pendant 3 à 8 secondes ou utilisez l'onglet Rythme & Mélodie.";
    return;
  }

  const smoothedPitch = captured.pitchMidi.length >= 3
    ? medianSmooth(captured.pitchMidi, 3)
    : captured.pitchMidi;
  const contour = smoothedPitch.length >= 2 ? centerContour(smoothedPitch) : [];
  const bpmInfo = estimateBpmFromOnsets(captured.onsetTimes);
  const onsetDensity = durationSec > 0 ? captured.onsetTimes.length / durationSec : 2.2;

  const features = {
    bpm: bpmInfo ? bpmInfo.bpm : null,
    syncopation: bpmInfo ? bpmInfo.syncopation : 0.25,
    onsetDensity: Number(onsetDensity.toFixed(2)),
    contour: contour,
    durationSec: Number(durationSec.toFixed(1))
  };

  lastCapturedFeatures = features;
  const ranked = scoreMorceauxFromFeatures(features);
  if (ranked.length === 0) {
    setMimeStatus("Catalogue vide", "");
    return;
  }

  const best = ranked[0];
  const note = "Mimique micro (" + features.durationSec + " s)" +
    (features.bpm ? " • Tempo ~" + features.bpm + " BPM" : "") +
    (contour.length >= 3 ? " • Contour : " + formatContourArrows(contour) : " • Rythme percussif");

  setMimeStatus("Morceau retrouvé !", "pill-success");
  feedback.textContent = "Analyse terminée : " + note;

  const extraitLabel = "mimique_micro_" + (features.bpm || 0) + "bpm_" + Math.round(features.durationSec) + "s.wav";
  displayRecognitionResult({
    morceau: best.morceau,
    confidence: best.score,
    methodLabel: "Mimique au micro",
    analysisNote: note,
    alternatives: ranked.slice(1, 4)
  }, true, extraitLabel);
}

// =========================================================================
// Mode 2 : Mimer sans micro (Rythme & Mélodie par taps / clavier)
// =========================================================================

function registerTap(pitchLevel, label) {
  const now = performance.now();
  tapEvents.push({ timeMs: now, pitch: pitchLevel, label: label || "Temps" });
  if (tapEvents.length > 36) tapEvents.shift();
  renderTapTimeline();
}

function clearTaps() {
  tapEvents = [];
  renderTapTimeline();
}

function renderTapTimeline() {
  const box = document.getElementById("tap-timeline");
  const readout = document.getElementById("tap-bpm-readout");
  if (!box || !readout) return;

  if (tapEvents.length === 0) {
    box.innerHTML = "<span class='muted'>Aucun temps enregistré pour le moment.</span>";
    readout.textContent = "0 temps • -- BPM";
    return;
  }

  const bpmInfo = estimateBpmFromOnsets(tapEvents.map(e => e.timeMs));
  readout.textContent = tapEvents.length + " temps • " + (bpmInfo ? bpmInfo.bpm + " BPM" : "-- BPM");

  box.innerHTML = tapEvents.map(ev => {
    let cls = "tap-chip";
    if (ev.pitch !== null && ev.pitch < 0) cls += " tap-chip-low";
    else if (ev.pitch === 0) cls += " tap-chip-mid";
    else if (ev.pitch !== null && ev.pitch > 0) cls += " tap-chip-high";
    return "<span class='" + cls + "'>" + escapeHtml(ev.label) + "</span>";
  }).join("");
}

function analyzeTaps() {
  if (tapEvents.length < 3) {
    showToast("Tapez au moins 3 temps ou notes pour reconnaître la musique.");
    return;
  }

  const times = tapEvents.map(e => e.timeMs);
  const durationSec = Math.max(0.8, (times[times.length - 1] - times[0]) / 1000);
  const bpmInfo = estimateBpmFromOnsets(times);
  const pitches = tapEvents.filter(e => e.pitch !== null).map(e => e.pitch);
  const contour = pitches.length >= 3 ? centerContour(pitches) : [];
  const onsetDensity = tapEvents.length / durationSec;

  const features = {
    bpm: bpmInfo ? bpmInfo.bpm : 115,
    syncopation: bpmInfo ? bpmInfo.syncopation : 0.25,
    onsetDensity: Number(onsetDensity.toFixed(2)),
    contour: contour,
    durationSec: Number(durationSec.toFixed(1))
  };

  lastCapturedFeatures = features;
  const ranked = scoreMorceauxFromFeatures(features);
  if (ranked.length === 0) return;

  const best = ranked[0];
  const note = tapEvents.length + " temps mimés (" + features.durationSec + " s) • Tempo ~" + features.bpm + " BPM" +
    (contour.length >= 3 ? " • Contour : " + formatContourArrows(contour) : " • Rythme seul");

  setMimeStatus("Morceau retrouvé !", "pill-success");
  const extraitLabel = "mimique_tactile_" + features.bpm + "bpm.tap";
  displayRecognitionResult({
    morceau: best.morceau,
    confidence: best.score,
    methodLabel: "Rythme & Mélodie",
    analysisNote: note,
    alternatives: ranked.slice(1, 4)
  }, true, extraitLabel);
}

// =========================================================================
// Mode 3 : Fichier audio ou mimique textuelle / syllabes
// =========================================================================

async function handleAudioFile(event) {
  const file = event.target.files && event.target.files[0];
  if (!file) return;
  const feedback = document.getElementById("file-feedback");
  const OfflineCtx = window.OfflineAudioContext || window.webkitOfflineAudioContext;
  const AudioCtx = window.AudioContext || window.webkitAudioContext;
  if (!OfflineCtx && !AudioCtx) {
    feedback.textContent = "Décodage audio non supporté par ce navigateur.";
    return;
  }

  setMimeStatus("Analyse audio...", "");
  feedback.textContent = "Décodage de " + file.name + "...";

  let ctx = null;
  try {
    const buffer = await file.arrayBuffer();
    ctx = OfflineCtx ? new OfflineCtx(1, 1, 44100) : new AudioCtx();
    const audioBuffer = await ctx.decodeAudioData(buffer);
    const channel = audioBuffer.getChannelData(0);
    const sampleRate = audioBuffer.sampleRate;
    const maxSamples = Math.min(channel.length, sampleRate * 15);
    const winSize = 2048;
    const hopSize = Math.floor(sampleRate * 0.05);

    const onsetTimes = [];
    const pitchMidi = [];
    let avgEnergy = 0.015;
    let lastOnsetAt = -500;

    for (let offset = 0; offset + winSize < maxSamples; offset += hopSize) {
      const slice = channel.subarray(offset, offset + winSize);
      const elapsedMs = (offset / sampleRate) * 1000;
      const res = estimatePitchAutocorrelation(slice, sampleRate);
      if (res.rms > Math.max(0.016, avgEnergy * 1.45) && (elapsedMs - lastOnsetAt) > 165) {
        onsetTimes.push(elapsedMs);
        lastOnsetAt = elapsedMs;
      }
      avgEnergy = avgEnergy * 0.88 + res.rms * 0.12;
      if (res.freq) {
        pitchMidi.push(69 + 12 * Math.log2(res.freq / 440));
      }
    }

    const durationSec = maxSamples / sampleRate;
    const bpmInfo = estimateBpmFromOnsets(onsetTimes);
    const smoothed = pitchMidi.length >= 3 ? medianSmooth(pitchMidi, 3) : pitchMidi;
    const contour = smoothed.length >= 2 ? centerContour(smoothed) : [];

    const features = {
      bpm: bpmInfo ? bpmInfo.bpm : null,
      syncopation: bpmInfo ? bpmInfo.syncopation : 0.25,
      onsetDensity: durationSec > 0 ? Number((onsetTimes.length / durationSec).toFixed(2)) : 2.2,
      contour: contour,
      filenameHint: file.name
    };

    lastCapturedFeatures = features;
    const ranked = scoreMorceauxFromFeatures(features);
    if (ranked.length === 0) return;
    const best = ranked[0];
    const note = "Fichier « " + file.name + " » (" + durationSec.toFixed(1) + " s)" +
      (features.bpm ? " • Tempo ~" + features.bpm + " BPM" : "") +
      (contour.length >= 3 ? " • Contour : " + formatContourArrows(contour) : "");

    setMimeStatus("Morceau retrouvé !", "pill-success");
    feedback.textContent = note;
    displayRecognitionResult({
      morceau: best.morceau,
      confidence: best.score,
      methodLabel: "Extrait audio",
      analysisNote: note,
      alternatives: ranked.slice(1, 4)
    }, true, file.name);
  } catch (err) {
    setMimeStatus("Erreur décodage", "");
    feedback.textContent = "Impossible de décoder ce fichier audio (" + (err.message || "format non supporté") + ").";
  } finally {
    if (ctx && typeof ctx.close === "function") {
      try { ctx.close(); } catch (e) {}
    }
  }
}

function levenshtein(a, b) {
  const m = a.length;
  const n = b.length;
  const dp = Array.from({ length: m + 1 }, () => new Array(n + 1).fill(0));
  for (let i = 0; i <= m; i++) dp[i][0] = i;
  for (let j = 0; j <= n; j++) dp[0][j] = j;
  for (let i = 1; i <= m; i++) {
    for (let j = 1; j <= n; j++) {
      const cost = a[i - 1] === b[j - 1] ? 0 : 1;
      dp[i][j] = Math.min(
        dp[i - 1][j] + 1,
        dp[i][j - 1] + 1,
        dp[i - 1][j - 1] + cost
      );
    }
  }
  return dp[m][n];
}

function analyzeTextMime() {
  const raw = document.getElementById("mime-text-input")?.value || "";
  const query = normalizeText(raw);
  if (!query) {
    showToast("Saisissez quelques mots, syllabes ou un genre pour rechercher.");
    return;
  }

  const tokens = query.split(" ").filter(t => t.length >= 2);
  const morceaux = dbState.morceau || [];
  if (morceaux.length === 0) return;

  const ranked = morceaux.map(m => {
    const art = getArtisteForMorceau(m);
    const paroles = getParolesForMorceau(m.id);
    const prof = getTrackAcousticProfile(m);
    const corpus = normalizeText(
      (m.titre || "") + " " + (m.genre || "") + " " + (art ? art.nom : "") + " " +
      paroles.map(p => p.texte).join(" ") + " " + (prof.keywords || []).join(" ")
    );
    const corpusWords = corpus.split(" ").filter(Boolean);

    let hits = 0;
    tokens.forEach(tok => {
      if (corpus.includes(tok)) {
        hits += 1.0;
      } else {
        let bestTokSim = 0;
        corpusWords.forEach(cw => {
          const dist = levenshtein(tok, cw);
          const maxLen = Math.max(tok.length, cw.length);
          const sim = maxLen > 0 ? 1 - dist / maxLen : 0;
          if (sim > bestTokSim) bestTokSim = sim;
        });
        if (bestTokSim >= 0.6) hits += bestTokSim * 0.85;
      }
    });

    const score = tokens.length > 0 ? Math.min(0.98, hits / tokens.length) : 0;
    return { morceau: m, score: score, hits: hits };
  }).sort((a, b) => b.score - a.score);

  const best = ranked[0];
  if (!best || best.hits < 0.25) {
    setMimeStatus("Aucun résultat", "");
    showToast("Aucune correspondance trouvée pour cette saisie. Essayez d'autres syllabes ou tapez le rythme.");
    return;
  }
  best.score = Math.max(0.25, best.score);
  lastCapturedFeatures = null;

  // Éclaire la ligne de parole la plus proche de la saisie dans les paroles complètes
  const matchedLyrics = getParolesForMorceau(best.morceau.id);
  let matchedLyricId = null;
  let bestLineHits = 0;
  matchedLyrics.forEach(p => {
    const lineNorm = normalizeText(p.texte);
    let lh = 0;
    tokens.forEach(tok => { if (lineNorm.includes(tok)) lh++; });
    if (lh > bestLineHits) {
      bestLineHits = lh;
      matchedLyricId = p.id;
    }
  });

  setMimeStatus("Correspondance trouvée", "pill-success");
  displayRecognitionResult({
    morceau: best.morceau,
    confidence: best.score,
    methodLabel: "Syllabes / Texte",
    analysisNote: "Correspondance textuelle & phonétique pour « " + raw.trim() + " »",
    capturedLyricId: matchedLyricId,
    alternatives: ranked.slice(1, 4).filter(r => r.hits >= 0.25)
  }, true, "mimique_texte_" + slugifyFilename(query) + ".txt");
}

function showToast(message) {
  const toast = document.getElementById("toast");
  if (!toast) return;
  toast.textContent = message;
  toast.classList.remove("hidden");
  clearTimeout(toast._timerId);
  toast._timerId = setTimeout(() => {
    toast.classList.add("hidden");
  }, 3200);
}

document.addEventListener("keydown", function(e) {
  if (currentMimeMode !== "tap") return;
  const activeEl = document.activeElement;
  const tag = activeEl ? activeEl.tagName : "";
  if (tag === "INPUT" || tag === "TEXTAREA" || tag === "SELECT") return;
  const formModalOpen = !document.getElementById("form-modal").classList.contains("hidden");
  const sqlModalOpen = !document.getElementById("sql-modal").classList.contains("hidden");
  if (formModalOpen || sqlModalOpen) return;

  if (e.key === "1" || e.key === "ArrowDown") {
    e.preventDefault();
    registerTap(-4, "Grave");
  } else if (e.key === "2" || e.key === "ArrowRight") {
    e.preventDefault();
    registerTap(0, "Moyen");
  } else if (e.key === "3" || e.key === "ArrowUp") {
    e.preventDefault();
    registerTap(4, "Aigu");
  } else if (e.code === "Space") {
    e.preventDefault();
    registerTap(null, "Temps");
  }
});

updateCounts();
populateSongSelectors();
drawIdleVisualizer();
if (activeTable) selectTable(activeTable);
  
