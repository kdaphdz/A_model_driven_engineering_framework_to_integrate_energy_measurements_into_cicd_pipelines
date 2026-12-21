# A Model-Driven Engineering Framework to Integrate Energy Measurements into CI/CD Pipelines

Carlos Pulido, M.ª Ángeles Moraga, Félix García, Fernando Castor

## Abstract

**Context:** The increasing computational demands of modern software systems have made energy efficiency an important concern in software engineering. Improving the energy efficiency of software products requires developers to measure their energy consumption and continuously assess how it changes as the software evolves. As part of the software development process, CI/CD workflows can be used to automatically execute software products under predefined workloads, providing a suitable context for incorporating energy measurement for the software product. However, integrating energy measurement into CI/CD workflows presents two main challenges: (i) energy measurement represents a complementary concern to the core pipeline logic, which defines how the software is built, tested, and deployed, and should therefore be specified separately from it; and (ii) CI/CD platforms rely on different technologies, making it difficult to integrate energy measurement consistently across heterogeneous environments.

**Objectives:** To address these challenges, this paper presents a Model-Driven Engineering (MDE)-based framework that separates CI/CD workflow specification from software energy measurement through two complementary models.

**Methods:** One model captures the core workflow logic, while the other specifies the energy measurement concerns associated with the software product. ATL-based Model-to-Model (M2M) transformations integrate these models into an enriched, platform-independent workflow model, which is subsequently transformed by an Xtend-based Model-to-Text (M2T) generator into executable artifacts for multiple CI/CD platforms.

**Results:** The evaluation using existing software repositories demonstrated the feasibility of automatically generating energy-aware CI/CD workflows while preserving the original workflow logic.

**Conclusion:** The proposed framework facilitates the continuous evaluation of software energy consumption across heterogeneous CI/CD platforms.

## What is this?

This repository contains the MDE framework, the measurement infrastructure and the artifacts used to evaluate it. The framework defines CI/CD pipelines and their energy measurement configuration as **two separate models**:

- a **pipeline model** (structure of the workflow), and
- an **energy measurement model** (*What* to measure, *Which* tool to use and *How* to measure it).

ATL transformations combine both models into an enriched pipeline model, and Xtend generators produce executable pipeline definitions for GitHub Actions, GitLab CI, Azure DevOps and Bitbucket Pipelines. The repository also includes the experiments used to validate the generated workflows and a comparative study against manual configuration in the Azure DevOps YAML editor.

## How is it structured?

| Folder | Contents |
| --- | --- |
| `mde_energy-aware_devops/` | `code`: the two Xtext DSLs (`PipelineDSL`, `MeasurementDSL`), Eclipse editors, Ecore metamodels, ATL transformations and Xtend/M2T generators for the four CI/CD platforms. `results`: example models and generated YAML in `...atl/data/`. |
| `runner-config/` | Scripts installed on the self-hosted runner. `setup.sh` starts/stops measurements, handles the baseline and uploads the data; `perf.sh` runs `perf stat` with RAPL energy events; `ci_vars.sh` normalizes CI-provider variables. |
| `wattsure/` | Dedicated control server. Receives measurement chunks, reconstructs them, processes the energy data, stores results in SQLite and exposes the web UI/API. |
| `technical_evaluation/` | `commitextractor/` replays real commits into instrumented repositories; `evaluation/` holds the full per-project datasets; `demonstration/` holds the smaller demo dataset. |
| `comparative_empirical_evaluation/` | Experimental design, participant materials (`material/`), the analysis notebook `time_difficulty_correctness.ipynb` and its workbook `time_difficulty_correctness.xlsx`. |

Two main entry points in the measurement side:

- `runner-config/scripts/setup.sh`: orchestrates `start_measurement [baseline=true|false] LABEL APPROACH METHOD [TOOL_ARGS ...]` and `end_measurement LABEL`.
- `wattsure/app.py`: starts the server on port 5000 (endpoints `/upload`, `/reconstruct`, `/wattsci`, `/wattsci/subtracted`, `/wattsci/consumption`, `/wattsci/compare`).