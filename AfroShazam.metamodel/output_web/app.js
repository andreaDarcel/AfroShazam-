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
      { id: 3, titre: "Love Me", duree_secondes: 220, empreinte_audio: "fp_loveme_001", genre: "AFROBEATS", artiste_id: 3 }
    );
  }
  if (seed.parole) {
    seed.parole.push(
      { id: 1, texte: "Il ne fallait pas jouer avec mon coeur", langue: "Français", seconde_debut: 18, morceau_id: 1 },
      { id: 2, texte: "O si ma bwa na mba", langue: "Douala", seconde_debut: 22, morceau_id: 2 }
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
let activeTable = SCHEMA.tables.length > 0 ? SCHEMA.tables[0].name : "";
let editingIndex = null;

function loadState() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (raw) return JSON.parse(raw);
  } catch (e) {}
  const fresh = buildSeedData();
  localStorage.setItem(STORAGE_KEY, JSON.stringify(fresh));
  return fresh;
}

function persistState() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(dbState));
}

function resetDemoData() {
  dbState = buildSeedData();
  persistState();
  updateCounts();
  renderActiveTable();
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
    return "<tr>" + cells +
      "<td><div class='row-actions'>" +
      "<button class='btn btn-outline btn-sm' onclick='openEditModal(" + item.idx + ")'>Modifier</button>" +
      "<button class='btn btn-danger btn-sm' onclick='deleteRecord(" + item.idx + ")'>Supprimer</button>" +
      "</div></td></tr>";
  }).join("");
}

function openCreateModal() {
  editingIndex = null;
  openModalWithRow({});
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
  closeFormModal();
}

function deleteRecord(idx) {
  const rows = dbState[activeTable] || [];
  rows.splice(idx, 1);
  persistState();
  updateCounts();
  renderActiveTable();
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
}

function escapeHtml(str) {
  return str
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}

updateCounts();
if (activeTable) selectTable(activeTable);
