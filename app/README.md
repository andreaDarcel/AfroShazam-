# AfroShazam — Backend Django REST & Frontend React + Vite

Application web séparée en deux couches strictes :
- **`app/backend/`** : API Django REST + SSE (ShazamIO pour *Audio original*, moteur mélodique `humming.py` pour *Fredonner (Bêta)*, Deezer, LRCLIB et invariants OCL).
- **`app/frontend/`** : Application **React + Vite** avec thème afro-moderne (`Space Grotesk` + `Inter`, palette `#0B0D12` / `#E5A93C` / `#C85A32`, texture bogolan discrète), visualiseur réactif `AudioContext` + `AnalyserNode`, paroles complètes synchronisées avec éclairage de l'instant capté et export `.txt`.

---

## Installation & Lancement

### 1. Backend Django REST (`http://127.0.0.1:8000`)
```powershell
cd C:\Users\LENOVO\eclipse-workspace\app\backend
.\.venv\Scripts\Activate.ps1
python manage.py migrate
python manage.py runserver 127.0.0.1:8000
```

### 2. Frontend React + Vite (`http://127.0.0.1:5173`)
```powershell
cd C:\Users\LENOVO\eclipse-workspace\app\frontend
npm install
npm run dev
```

---

## Tests automatisés Backend
```powershell
cd C:\Users\LENOVO\eclipse-workspace\app\backend
.\.venv\Scripts\python.exe manage.py test tests -v 2
```
