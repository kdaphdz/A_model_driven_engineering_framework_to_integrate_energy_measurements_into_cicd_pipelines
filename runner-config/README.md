# runner-config

Orchestration configuration installed on the **self-hosted CI runner** to measure the energy consumption of pipeline jobs.

The scripts in this folder wrap `perf` so a pipeline can start and stop an energy measurement around any set of tasks, optionally record an idle baseline, and send the results to the collection server. The same scripts work with GitHub Actions, GitLab CI, Bitbucket Pipelines, Bamboo, CircleCI and Azure DevOps: provider-specific environment variables are normalized into a common set of fields.

## How it works

```text
pipeline step
  ├─ setup.sh start_measurement ...   → starts perf in the background, saves timestamps/variables
  ├─ tasks under measurement          → e.g. install dependencies, run tests
  └─ setup.sh end_measurement LABEL   → stops perf, compresses data and uploads the measurement
```

Measurements and intermediate state are kept in `/tmp/wattsci` (`perf-data.txt`, `perf-baseline.txt`, `vars.sh`, timer files and PID file).

## Usage

```bash
~/runner-config/scripts/setup.sh start_measurement [baseline=true|false] LABEL APPROACH METHOD [TOOL_ARGS ...]
# ... tasks to measure ...
~/runner-config/scripts/setup.sh end_measurement LABEL
```

Example:

```bash
~/runner-config/scripts/setup.sh start_measurement baseline=true my_measurement software perf \
  interval=10 events=power/energy-pkg/,power/energy-cores/

# tasks ...

~/runner-config/scripts/setup.sh end_measurement my_measurement
```

`end_measurement` only stops the measurement when the label matches the one used at the start. With `baseline=true`, a short idle measurement is taken first and reused on subsequent runs (the baseline file is cached in `/tmp/wattsci`).

## Scripts

| Script | Purpose |
| --- | --- |
| `setup.sh` | Main entry point. Starts/stops measurements, manages the baseline, timestamps and upload. |
| `perf.sh` | Runs `perf stat -a -I <interval_ms> -e <events>`; validates that the requested RAPL energy events exist. |
| `vars.sh` | Stores and reads the shared variables in `/tmp/wattsci/vars.sh`. |
| `ci_vars.sh` | Maps CI provider environment variables to `CI`, `RUN_ID`, `REF_NAME`, `REPOSITORY`, `WORKFLOW_ID`, `WORKFLOW_NAME` and `COMMIT_HASH`. |
| `upload.sh` | Sends an existing Java/perf result pair to the collection server. |
| `no-upload.sh` | Processes the same data locally with `process_energy.py` instead of uploading it. |
| `process_energy.py` | Local processing of the energy samples. |

## Requirements

- Linux runner with `perf` installed and RAPL energy events available (`power/energy-pkg/`, `power/energy-cores/`).
- Sufficient permissions for `perf` (`/proc/sys/kernel/perf_event_paranoid` ≤ 1, or root).
- Write access to `/tmp/wattsci`.
- Network access to the configured collection server (`setup.sh` posts to `http://172.24.106.49:5000`).
