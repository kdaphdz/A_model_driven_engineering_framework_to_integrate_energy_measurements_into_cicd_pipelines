# wattsure

Server that receives the energy measurements uploaded by `runner-config`, processes them and serves the results.

It is a Flask app. `app.py` registers the blueprints and starts it on `0.0.0.0:5000`.

## How it works

```text
runner-config  ──POST /upload─────────►  wattsure
                                          ├─ saves chunks and timestamps (baseline / main)
                ──POST /reconstruct────►  ├─ rebuilds the files, runs the method processor
                                          └─ stores the result in SQLite

browser / script ──GET /wattsci...────►  wattsure  → results, consumption, comparisons
```

Uploaded chunks are stored per session under `BASE_UPLOAD_DIR/<session_id>/{baseline,main}/`. Results go into a SQLite database (`mydatabase.db`).

## Run it

```bash
pip install -r requirements.txt
python app.py
```

The code also uses `PyYAML`, `flask-cors` and `SQLAlchemy`, so install those too if they are missing.

## Endpoints

| Endpoint | Method | Purpose |
| --- | --- | --- |
| `/upload` | POST | Receives a measurement chunk, its name, type (`baseline`/`main`) and timers. |
| `/reconstruct` | POST | Rebuilds the chunks, processes them and saves the result for a `session_id`. |
| `/wattsci` | GET | Raw results. |
| `/wattsci/subtracted` | GET | Results with the baseline subtracted. |
| `/wattsci/consumption` | GET | Consumption data. |
| `/wattsci/compare` | POST | Compares results. |

## Project layout

| Folder | Purpose |
| --- | --- |
| `controllers/` | Flask routes (upload, results, consumption, compare). |
| `services/` | File/chunk handling. |
| `methods/` | Processing for each measurement method. |
| `models/` | Result model. |
| `db/` | SQLAlchemy session over SQLite. |
| `frontend/` | Web UI. |
| `config/` | Logging configuration. |

## Requirements

- Python 3 with Flask, PyYAML, flask-cors and SQLAlchemy.
- Write access for uploads, logs and the SQLite database.
- Port 5000 available.
