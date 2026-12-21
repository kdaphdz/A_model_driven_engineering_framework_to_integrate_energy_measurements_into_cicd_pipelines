# mde_energy-aware_devops

Model-driven engineering (MDE) tooling for defining CI/CD pipelines and their energy measurement configuration, and generating the final pipeline YAML from them.

The core is two Xtext DSLs in Eclipse — **PipelineDSL** (structure of the pipeline) and **MeasurementDSL** (what to measure, with which tool and how) — plus ATL transformations that enrich an existing pipeline model with the measurement configuration. Generators then emit XMI models and YAML for GitHub Actions, GitLab CI, Azure DevOps and Bitbucket Pipelines.

## How it works

```text
PipelineDSL model ──┐
                    ├─ ATL (GenerateMeasurementPipeline / GenerateRefactorPipeline) ──► enriched pipeline model
MeasurementDSL ─────┘                                                                        │
                                                                                            ▼
                                                          Xmi2Yaml → azure/github/gitlab/bitbucket .yml
```

`MeasurementDSL` captures the *What / Which / How* of the measurement: scope, approach (software/hardware), tool (e.g. `perf`), events, interval, repetitions and baseline.

## Project layout

| Folder | Purpose |
| --- | --- |
| `uclm.esi.alarcos.greenteam.pipeline*` | PipelineDSL grammar, editor/UI, IDE support, XMI and YAML generators, and tests. |
| `uclm.esi.alarcos.greenteam.measurement*` | MeasurementDSL grammar, editor/UI, IDE support, XMI generator, and tests. |
| `uclm.esi.alarcos.greenteam.atl/` | `PipelineDSL.ecore`, `MeasurementDSL.ecore`, the ATL transformations and sample data for the demo/evaluation. |
| `java-atl/` | Maven project with `AtlRunner` to execute the compiled `.asm` transformations outside Eclipse. |

## Running it

- Import the bundles into an Eclipse workspace with Xtext, EMF and ATL installed, then use the `Launch Runtime Eclipse` launch configurations and the `Generate ... Language Infrastructure` configs to regenerate the DSL infrastructure.
- To run the ATL transformations, build `java-atl` with Maven and execute `AtlRunner` (measurement) or `AtlRunner2` (refactor). Update the hard-coded paths in those classes first — they currently point to the original author's machine.

## Requirements

- Eclipse with Xtext, EMF and ATL (for editing and generating).
- Java and Maven (for `java-atl`).
- Generated `.asm` files for the ATL transformations.
