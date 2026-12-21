# Comparative empirical evaluation: MDE-based versus manual configuration

This document describes the experimental design, execution procedure, data analysis and results of the comparative study accompanying *A Model-Driven Engineering Framework to Integrate Energy Measurements into CI/CD Pipelines*. It complements the evaluation of the framework by examining its practical use in Azure DevOps. The study is documented using the experimental process and reporting guidance for empirical software engineering provided by Wohlin et al. (2024).

## 1. Experimental design

### 1.1. Goal and research question

The study aimed to examine the practical implications of using the proposed model-driven engineering (MDE) framework, compared with configuring pipelines in the Azure DevOps YAML editor, to integrate and subsequently evolve energy measurement specifications in CI/CD pipelines. Following the goal definition template described by Wohlin et al. (2024), the scope of the study is defined as follows:

- **Object of study:** The proposed MDE framework and the use of the Azure DevOps YAML editor to configure energy measurements in CI/CD pipelines.
- **Purpose:** To compare these approaches for the initial integration and subsequent evolution of energy measurement specifications.
- **Quality focus:** Task completion time, whether the resulting configurations met the task requirements, and perceived difficulty.
- **Perspective:** Developers responsible for configuring and maintaining energy measurement specifications in CI/CD pipelines.
- **Context:** Final-year undergraduate students with prior DevOps and Azure DevOps experience but no previous experience with MDE or metamodeling, completing two sequential tasks in Azure DevOps.

The study addresses the following research question (RQ3):

> How does the proposed MDE framework compare with manual configuration in terms of time, correctness, and perceived difficulty when integrating and evolving energy measurement specifications in CI/CD pipelines?

The study considers two complementary scenarios: the initial configuration of a pipeline including energy measurement (T1), and the subsequent evolution of that configuration (T2). The aim is to examine both the initial adoption effort and the effort involved in modifying an existing measurement specification.

### 1.2. Participants and group allocation

The study initially involved 36 final-year undergraduate students with previous knowledge of DevOps and Azure DevOps. None had prior knowledge of MDE or metamodeling. This participant profile allowed us to examine the use of the framework by users familiar with the target CI/CD platform but new to the modeling approach.

As part of their final-year studies, the participants worked on an integrated software engineering project shared across four courses taught in the same semester. Rather than completing a separate, smaller project for each course, they addressed a common, more comprehensive case, combining the workload corresponding to the credits of the four courses. Consequently, they were accustomed to working on realistic, multidisciplinary software engineering cases of greater scope than typical single-course assignments. Their advanced stage of training and practical project experience make them a relevant population for studying the adoption of CI/CD tools by prospective or early-career software engineers, while not making them equivalent to experienced industry professionals.

Participants were assigned to two groups of 18 using convenience allocation rather than random assignment. The groups were formed with the intention of balancing participant profiles and academic performance in the course. Group allocation was not randomized, and balance on unmeasured characteristics cannot be assumed.

- **Azure DevOps YAML editor group (n = 18):** Participants configured the pipeline using the native Azure DevOps YAML editor.
- **MDE group (n = 18 initially, n = 17 analyzed):** Participants used the proposed Eclipse-based MDE framework, including its model editor and generation facilities.

One MDE participant recorded time and perceived difficulty for T1 but did not submit the corresponding artifact. The final sample comprises 35 participants (17 MDE and 18 manual), all with time and difficulty observations for both tasks.

### 1.3. Experimental structure and independent variables

The study followed a mixed quasi-experimental design. The configuration approach was a between-subjects factor: each participant was assigned to exactly one treatment and used that treatment throughout the study. The task was a within-subjects factor: each participant was instructed to complete T1 and then T2 sequentially using the assigned approach. Participants did not switch approaches.

The two independent variables were:

- **Configuration approach (between-subjects factor):** MDE-based configuration or configuration using the Azure DevOps YAML editor.
- **Task (within-subjects factor):** Initial integration of energy measurement (T1), followed by evolution of the measurement configuration (T2).

T2 was deliberately based on the artifact produced in T1, rather than a new, independent configuration exercise. The order was fixed for every participant. Consequently, differences between tasks reflect a combination of task characteristics, prior exposure to the approach and the availability of a previously created configuration. They cannot be attributed exclusively to learning.

### 1.4. Dependent variables

Three outcome variables were considered:

#### Task completion time

The total elapsed time required by a participant to perform each task. Participants recorded the starting time, finishing time and total time on a paper-based form, using hours, minutes and seconds and a common projected clock. The analysis uses the recorded durations converted to minutes. This variable measures configuration effort in terms of elapsed time, not the execution time of the configured pipeline or the energy measurement itself.

#### Correctness

Correctness concerns the extent to which submitted artifacts satisfy the functional pipeline requirements and the energy measurement requirements specified in the task descriptions, including the measurement scope, tool configuration, repetition count and baseline option.

The submitted configurations were assessed against the stated requirements, regardless of how the YAML was produced. All assessed pipelines were reported to be syntactically valid. The `Task 1 correctness` and `Task 2 correctness` columns in the final workbook record the observed semantic and requirement-level deviations for individual artifacts, including presentation-related discrepancies, for both tasks. Because the deviations differ in nature and potential impact, we use a qualitative error characterization with descriptive participant counts rather than assigning a numerical correctness grade or performing inferential tests. Correctness is restricted to the configured artifacts, not successful execution of the pipelines or the accuracy of measured energy consumption.

#### Perceived difficulty

After each task, participants rated their perceived difficulty using a five-point ordinal scale:

1. Very easy
2. Easy
3. Neither easy nor difficult
4. Difficult
5. Very difficult

A higher score indicates greater perceived difficulty. Participants could also provide optional free-text observations for each task. These comments complement the quantitative data but were not used as an independently scored outcome in the statistical analysis reported here.

### 1.5. Experimental materials and environment

Both groups used the same target platform, **Azure DevOps**, and the same Python project. The common tutorial instructed participants to create a private Azure DevOps project called `GreenPipeline` and import the repository `MDE_Experiment` (<https://github.com/CarlosPHN/MDE_Experiment>).

The repository contains a simple data-processing function (`process_data.py`), benchmark tests (`test_process_data.py`), dependency specifications (`requirements.txt`) and a project README. The workload consists of 12 benchmark cases combining six input values and two list sizes (one million and ten million elements).

The materials used in the study were:

The materials used in the study were:

- A shared tutorial covering project creation, repository import, and the application under study (`comun.docx`).
- A tutorial for the Azure DevOps YAML editor group, covering measurement commands, their parameters, and the two tasks (`azure_editor.docx`).
- A tutorial for the MDE group, introducing the pipeline and energy measurement metamodels, explaining how to instantiate them, and describing model editing, generation, and transfer to Azure DevOps (`mde.docx`).
- Azure DevOps, including Azure Repos and the pipeline YAML editor.
- The Eclipse distribution containing the framework, the supplied Ecore metamodels, XMI model templates, and generation facilities for the MDE group.
- The paper-based data collection form (`data_collection.docx`).
- The submitted pipeline artifacts and the participant-level data workbook.

The tasks assumed a Linux agent pool named `GTAlarcos`, with Python 3 and `perf` installed and a measurement coordination script (`setup.sh`) available under `~/runner-config/scripts/`. This agent pool was not available during the study. Both tutorials explicitly indicated that Azure DevOps would report that the specified pool could not be found. Therefore, the tasks focused on creating and evolving the configuration, rather than running the actual pipelines.

### 1.6. Treatments

#### Azure DevOps YAML Editor

Participants used the native YAML editor in Azure DevOps. They created a starter pipeline, replaced its example content, and manually specified the repository trigger, stage, job and steps, together with the energy measurement commands.

The manual tutorial introduced the `setup.sh` script for starting and stopping measurements, including the measurement label, baseline option, measurement approach, tool and tool-specific arguments. Participants were expected to translate the task requirements into the appropriate pipeline structure and measurement commands using the information provided in the tutorial.

#### MDE-based configuration

Participants used the proposed framework within Eclipse. The supplied metamodels describe the pipeline structure and the energy measurement specification separately. Participants did not create or modify the Ecore metamodels themselves; they created or modified **XMI model instances conforming to those metamodels** using the hierarchical model editor and its Properties view.

In the pipeline model, they represented the trigger, stage, job and execution steps. In the energy measurement model, they represented the measurement scope and the configuration of the measurement tool using the framework's three dimensions:

- **What:** the pipeline element to be measured (stage, job or step).
- **Which:** the measurement approach, tool and tool-specific parameters.
- **How:** the measurement repetition count and baseline option.

After completing the model instances, participants executed `GreenPipelineGenerator.java` to generate the Azure DevOps YAML artifact. They then transferred the generated configuration to Azure DevOps. For subsequent changes, they modified the energy measurement model and regenerated the YAML instead of manually restructuring the measurement logic.

### 1.7. Experimental tasks

Both groups were asked to meet the same functional and measurement requirements. The approach-specific instructions differed in how participants were to implement those requirements.

#### Task 1 (T1): Initial integration of energy measurement

The objective was to configure a CI/CD pipeline to measure energy consumption during the execution of an entire job, using a single measurement repetition.

The common target requirements were:

- Trigger the pipeline when changes are made to the `master` branch.
- Create a stage called `stage1` with agent pool `GTAlarcos`.
- Create a job called `job1` containing three application execution steps, in the following order:
  1. **Create virtual environment:** `python3 -m venv .venv`.
  2. **Install dependencies:** `.venv/bin/python -m pip install -r requirements.txt`.
  3. **Run tests:** `.venv/bin/python -m pytest --benchmark-max-time=1 --benchmark-min-rounds=1`.
- Measure the entire job, including the three application steps.
- Use the software-based measurement approach and `perf` as the measurement tool.
- Collect the `power/energy-pkg/` and `power/energy-cores/` events.
- Configure a measurement sampling interval of 10 milliseconds.
- Enable baseline measurement and perform one repetition.

Participants in the **Azure DevOps YAML editor** group inserted the start and stop measurement commands before and after the application steps, respectively. The tutorial specified the label `my_measurement` and illustrated the command syntax:

```bash
~/runner-config/scripts/setup.sh start_measurement baseline=true my_measurement software perf interval=10 events=power/energy-pkg/,power/energy-cores/
# Application execution steps
~/runner-config/scripts/setup.sh end_measurement my_measurement
```

In the **MDE treatment**, participants instantiated the pipeline and energy measurement metamodels in Eclipse, set the corresponding properties in the energy model, selected the scope `stage1` / `job1`, and generated the Azure DevOps YAML configuration. They then transferred the generated configuration to Azure DevOps.

#### Task 2 (T2): Evolution of the energy measurement configuration

The objective was to modify the configuration created in T1 to measure only the `Run tests` step instead of the entire job and to repeat the measurement ten times. All remaining pipeline and measurement requirements from T1 were to be retained.

Participants in the **Azure DevOps YAML editor** group edited the same pipeline in Azure DevOps, moved the measurement commands to immediately before and after `Run tests`, and created ten jobs with the corresponding configuration (`job1` to `job10`). The virtual environment and dependency installation steps remained outside the measurement scope.

In the **MDE treatment**, participants retained the pipeline model, updated the energy measurement model by setting `repetitions` to 10 and restricting the scope to the third application step (identifier `3` within `job1`), and regenerated the YAML. They then replaced the previous YAML configuration in Azure DevOps with the generated artifact.

This task represents evolution of an existing energy measurement specification. It examines whether modifying the scope and repetition count at the model level provides practical benefits compared with manually changing the pipeline configuration. It does not constitute a clean repetition of T1 or a separate test of learning.

### 1.8. Execution and data collection procedure

The experimental procedure was as follows:

1. Participants were allocated to the Azure DevOps YAML editor group or MDE group.
2. They received the common project instructions and the tutorial corresponding to their assigned treatment, including the requirements and supporting explanations for both tasks.
3. Each participant performed T1 using the assigned treatment. They recorded the start and finish times, total elapsed time, perceived difficulty and any optional observations on the data collection form.
4. Each participant then proceeded to T2, modifying the configuration produced in T1 without switching treatments. The same variables were recorded.
5. The submitted artifacts were collected for correctness assessment, and the paper-based observations were transcribed into the participant-level spreadsheet.

A common clock was projected in the room to provide participants with a shared time reference. Times were self-recorded rather than automatically instrumented. External online information resources and AI assistants were not permitted during task execution; participants relied on the provided materials and could use Azure DevOps and Eclipse as required by their treatment. Although the manual tutorial contains a general suggestion to consult the official Azure DevOps documentation, the actual experimental restriction on consulting external resources took precedence.

No separate measure of prior tutorial reading, environment preparation, or time spent learning the metamodels is available in the analyzed dataset. The recorded times therefore should not be interpreted as separately measured training or setup costs.

### 1.9. Ethical considerations and informed consent

Following the ethical considerations for empirical software engineering research discussed by Wohlin et al. (2024), participants were informed about the educational purpose of the activity and the potential use of its results for scientific research and publication. Written informed consent was documented using a signed consent form. Participants were informed that authorization for the use of their results was voluntary and revocable and that their decision would not affect their academic grades or bonus marks. Personal identifiers were collected solely for consent management and administration of academic bonus marks. Data were treated confidentially, and results are reported without identifying participants. Only a blank version of the consent form should be included in the replication package; signed forms and identifying information must remain confidential.

### 1.10. Evaluation scope

The study compares the specification and evolution of energy measurement configurations, not the runtime performance of the resulting pipelines. The unavailable agent pool prevented actual pipeline execution. Consequently, neither the experimental configuration times nor artifact correctness results provide evidence about energy measurement accuracy, pipeline execution overhead or successful execution on the intended agents.

### 1.11. Research hypotheses and analysis procedure

#### Research hypotheses

To operationalize RQ3, the following non-directional hypotheses are considered separately for each task (T1 and T2):

- **Completion time:** the null hypothesis (H0) is that the distributions of completion times are the same for the MDE and manual groups; the alternative hypothesis (H1) is that they differ.
- **Perceived difficulty:** H0 is that the distributions of ordinal difficulty ratings are the same for both groups; H1 is that they differ.
Correctness is addressed qualitatively by examining the types of deviations reported for each approach, rather than formulating a statistical hypothesis about a numerical correctness score.

The hypotheses formalize the comparisons reported in this document; they were not preregistered. The additional comparisons of within-participant changes between T1 and T2 are exploratory. For the supplementary Welch tests, the hypotheses concern equality versus inequality of group means on the corresponding scale.

#### Analysis procedure

The analysis is implemented in the accompanying Python/Jupyter notebook, `time_difficulty_correctness.ipynb`, which reads the final workbook `time_difficulty_correctness.xlsx`. The workbook contains the time, difficulty, comments, and correctness annotations for both tasks in one row per retained participant. The analysis checks unique participant IDs (renumbered 1–35), treatment membership, available observations, duration conversion and valid difficulty ratings, and verifies the annotations by participant and task. One originally assigned MDE participant was excluded because no artifact was submitted for T1; the analyzed data contain complete time and difficulty observations. No missing time or difficulty observations were imputed.

Descriptive statistics comprise sample size, mean, standard deviation, median, interquartile range and range. Difficulty ratings are also summarized using category frequencies, recognizing their ordinal nature.

For time, normality was assessed separately for each approach and task using the Shapiro–Wilk test, supplemented by Q–Q plots and boxplots. Shapiro–Wilk was selected because of its suitability for assessing departures from normality in small samples. Failure to reject normality was not interpreted as proof of a normal distribution.

The main between-group comparisons were conducted separately for T1 and T2. Because the comparison within each task involves different participants, independent-sample tests were used. At least one group in each time comparison showed evidence of departure from normality. The two-sided Mann–Whitney U test was therefore used for both time comparisons and, given the ordinal scale, for both perceived-difficulty comparisons. The implementation uses the asymptotic approximation with tie and continuity corrections. Mann–Whitney compares ranks/distributions and is not inherently a test of equal means or medians. To examine sensitivity to the selected test, the notebook also reports two-sided Welch t-tests for completion times, which compare means without requiring equal variances.

For the four main comparisons (two outcomes by two tasks), the significance level was set to 0.05 and Holm's procedure was applied to adjust p-values for multiple comparisons. Cliff's delta was calculated as a measure of effect size, together with approximate 95% percentile bootstrap confidence intervals based on 10,000 resamples within treatment groups and a fixed random seed. Positive values indicate a tendency toward higher values in the MDE group; negative values favor MDE in terms of the direction of time or difficulty. The intervals are not simultaneous multiple-comparison-adjusted intervals.

An additional exploratory analysis preserves the within-subject pairing by calculating participants' individual changes in time (T2 minus T1) for participants with both times available, and compares these changes between groups. A log-transformed time ratio (T2/T1) provides a relative-scale sensitivity analysis. These two exploratory tests are adjusted together using Holm's procedure. Within-subject changes in difficulty are summarized as less difficult, unchanged or more difficult.

The statistical procedure was developed after the data had been collected; the study was not analyzed under a preregistered confirmatory protocol.

#### Qualitative analysis of correctness

The participant-level annotations in the two correctness columns consist of textual descriptions of observed deviations or blank cells. As confirmed by the research team, each blank cell indicates that the submitted artifact was assessed and no deviations from the task requirements were detected; it does not represent a missing assessment. Thus, the correctness assessment covers all 35 retained participants in both tasks (70 artifact assessments). The analysis describes the detected issues for T1 and T2 separately; absence of detected errors does not establish successful pipeline execution. Each annotation was coded into one or more error categories derived from the recorded observations and experimental requirements. The categories distinguish presentation issues, functional pipeline issues, energy measurement issues, and unspecified requirement deviations. Generic statements without specific details are classified as unspecified; generic statements accompanied by concrete descriptions are coded only for the documented deviations. References to the “Run tests stage” in the annotations are interpreted as the Run tests step defined in the task instructions.

The notebook makes the codebook explicit and verifies the assigned categories against the reviewed annotations for each task. Descriptive frequencies count distinct participants with each observed category within a task; a participant may appear in several categories. Counts by dimension therefore use participant-level unions rather than sums of categories. An additional descriptive analysis preserves the within-participant pairing to characterize changes in the presence of recorded issues between T1 and T2. No numerical grade, arbitrary weighting, or correctness significance test is used. The coding is retrospective, and the absence of detected deviations does not independently establish full functional correctness or successful execution.

## 2. Experimental results

### 2.1. Available observations

After excluding the MDE participant who did not submit a T1 artifact, the final sample contains 35 participants: 17 MDE and 18 manual. All retained participants provided time and perceived difficulty values for both tasks. The between-group comparisons and paired exploratory analysis use the same 35 participants

### 2.2. Descriptive statistics for task completion time

All durations are expressed in minutes. Values are rounded for reporting; the notebook uses the original recorded durations for the statistical calculations.

| Task | Approach | n | Mean | SD | Median | Q1 | Q3 | Min | Max |
|---|---|---:|---:|---:|---:|---:|---:|---:|---:|
| T1 | MDE | 17 | 32.15 | 12.36 | 32.33 | 20.00 | 41.00 | 14.00 | 58.00 |
| T1 | Manual | 18 | 9.00 | 5.30 | 6.88 | 5.50 | 12.40 | 2.92 | 20.63 |
| T2 | MDE | 17 | 6.46 | 3.55 | 5.02 | 4.55 | 7.12 | 1.17 | 14.00 |
| T2 | Manual | 18 | 6.73 | 2.52 | 6.08 | 5.14 | 7.44 | 3.03 | 14.00 |

In T1, the MDE group took approximately 23.15 minutes longer on average than the manual group. The median time was also substantially higher (32.33 versus 6.88 minutes). In T2, the group means were much closer (6.46 versus 6.73 minutes), with a descriptive mean difference of −0.27 minutes (MDE minus manual).

### 2.3. Descriptive statistics for perceived difficulty

| Task | Approach | n | Mean | SD | Median | Q1 | Q3 |
|---|---|---:|---:|---:|---:|---:|---:|
| T1 | MDE | 17 | 3.65 | 0.79 | 3 | 3 | 4 |
| T1 | Manual | 18 | 2.50 | 0.71 | 2.5 | 2 | 3 |
| T2 | MDE | 17 | 2.29 | 0.99 | 2 | 2 | 3 |
| T2 | Manual | 18 | 2.61 | 0.61 | 3 | 2 | 3 |

Means and standard deviations are included as complementary descriptive summaries; the ordinal data are also reported as medians and category frequencies and analyzed using rank-based statistics.

| Task | Approach | 1 – Very easy | 2 – Easy | 3 – Neutral | 4 – Difficult | 5 – Very difficult |
|---|---|---:|---:|---:|---:|---:|
| T1 | MDE | 0 | 0 | 9 | 5 | 3 |
| T1 | Manual | 1 | 8 | 8 | 1 | 0 |
| T2 | MDE | 3 | 8 | 5 | 0 | 1 |
| T2 | Manual | 0 | 8 | 9 | 1 | 0 |

In T1, 47.1% of the MDE participants rated the task as difficult or very difficult (8/17), compared with 5.6% of the manual participants (1/18). In T2, 64.7% of the MDE participants rated the task as easy or very easy (11/17), compared with 44.4% of the manual participants (8/18). These latter percentages are descriptive and should not be interpreted as a statistically established benefit of MDE.

### 2.4. Normality assessment for task completion time

| Task | Approach | n | Shapiro–Wilk W | p-value | Normality rejected at 0.05? |
|---|---|---:|---:|---:|---|
| T1 | MDE | 17 | 0.9494 | 0.447779 | No |
| T1 | Manual | 18 | 0.8568 | 0.010863 | Yes |
| T2 | MDE | 17 | 0.8811 | 0.033137 | Yes |
| T2 | Manual | 18 | 0.9061 | 0.073427 | No |

For each task, at least one group exhibited evidence of departure from normality. The Q–Q plots and boxplots generated in the notebook provide complementary distributional diagnostics. The data were accordingly analyzed using Mann–Whitney U tests, with Welch t-tests reported as a sensitivity analysis for time.

### 2.5. Between-group hypothesis tests and effect sizes

| Outcome | Task | Mann–Whitney U | Raw p-value | Holm-adjusted p-value | Cliff's delta | 95% bootstrap CI for delta |
|---|---|---:|---:|---:|---:|---:|
| Completion time | T1 | 295.5 | 0.000002772 | 0.000011088 | 0.931 | [0.801, 1.000] |
| Perceived difficulty | T1 | 258.5 | 0.000200284 | 0.000600853 | 0.690 | [0.458, 0.869] |
| Completion time | T2 | 129.5 | 0.447499 | 0.447499 | −0.154 | [−0.536, 0.248] |
| Perceived difficulty | T2 | 112.5 | 0.149855 | 0.299710 | −0.265 | [−0.588, 0.078] |

The U statistic corresponds to MDE as the first sample. All tests are two-sided. The four p-values are adjusted together using Holm's method. Cliff's delta is the difference between the probabilities of a randomly chosen MDE observation exceeding or falling below a randomly chosen manual observation; ties contribute zero.

**Initial integration (T1).** The results show statistically significant differences in completion time and perceived difficulty after adjustment for multiple comparisons. The positive effect sizes indicate higher times and difficulty ratings in the MDE group. Both effect estimates are substantial, and their bootstrap confidence intervals exclude zero. The results are consistent with a higher initial adoption effort when users have to configure a pipeline through unfamiliar modeling concepts and tools instead of using a platform with which they already have experience.

**Configuration evolution (T2).** Neither outcome shows a statistically significant difference between the approaches. The point estimates favor MDE in both cases, but both effect size confidence intervals include zero. The evidence supports a smaller observed difference between the approaches during evolution, not a statistically established MDE advantage or equivalence.

#### Sensitivity analysis for completion time

| Task | Mean difference, MDE − Manual (min) | Welch t | df | Unadjusted p-value | 95% Welch CI (min) |
|---|---:|---:|---:|---:|---:|
| T1 | 23.15 | 7.131 | 21.43 | 0.0000004390 | [16.41, 29.90] |
| T2 | −0.27 | −0.254 | 28.73 | 0.801287 | [−2.41, 1.88] |

The sensitivity analysis leads to the same qualitative interpretation for time: clear evidence of a difference in T1 but no statistically significant difference in T2. These are supplementary, unadjusted results and do not replace the main rank-based analysis.

### 2.6. Exploratory analysis of evolution between tasks

The following analysis uses complete pairs to account for the fact that the same participants performed both tasks with a single approach. The same 35 participants contribute to the T1 and T2 means, consistently with the main descriptive analysis.

| Measure | MDE (n = 17) | Manual (n = 18) |
|---|---:|---:|
| Mean T1 time (min) | 32.15 | 9.00 |
| Mean T2 time (min) | 6.46 | 6.73 |
| Mean within-subject change, T2 − T1 (min) | −25.69 | −2.27 |
| Reduction in group mean time | 79.9% | 25.2% |
| Mean cumulative time, T1 + T2 (min) | 38.61 | 15.72 |
| Participants with shorter T2 time | 17/17 | 10/18 |
| Participants with unchanged time | 0/17 | 1/18 |
| Participants with longer T2 time | 0/17 | 7/18 |

The group-mean reduction is computed as `(mean T1 − mean T2) / mean T1`; it is not the mean of individual percentage reductions. Although the time gap decreases during T2, the MDE group still has a substantially higher cumulative mean time across the two tasks. The study does not demonstrate that the initial overhead is recovered after one change or establish a break-even point.

Comparing individual time changes between approaches using Mann–Whitney revealed a statistically significant difference (Holm-adjusted p = 0.00000218; Cliff's delta = −0.941, 95% bootstrap CI [−1.000, −0.824]). The difference between the groups' mean changes was −23.42 minutes (95% bootstrap CI [−30.08, −16.74]). A supplementary Welch test comparing individual log time ratios also detected a difference (Holm-adjusted p = 0.000000387). Both tests are exploratory, and the adjustment covers these two tests only.

The transitions in perceived difficulty were:

| Change from T1 to T2 | MDE (n = 17) | Manual (n = 18) |
|---|---:|---:|
| Less difficult | 14 (82.4%) | 4 (22.2%) |
| Unchanged | 3 (17.6%) | 8 (44.4%) |
| More difficult | 0 (0.0%) | 6 (33.3%) |

The results suggest that the higher initial effort and difficulty observed in the MDE group diminish in the configuration evolution scenario. The within-subject change analysis provides evidence that the observed time gap varies across tasks. However, the nature and requirements of T1 and T2 differ, T2 starts from the configuration produced in T1, and all participants completed the tasks in the same order. Accordingly, these results cannot be interpreted as evidence of a learning curve or a causal treatment-by-task interaction independent of the task sequence.

### 2.7. Qualitative correctness results

All assessed pipeline artifacts were reported to be syntactically correct. However, the inspection of the configurations identified deviations from the functional, measurement-specific, or presentation requirements. The final workbook contains separate assessments for each participant and task. A blank assessment cell denotes that no errors were detected, rather than a missing observation.

| Task | Observation status | MDE (n = 17) | Manual (n = 18) |
|---|---|---:|---:|
| T1 | No issue detected | 11 (64.7%) | 14 (77.8%) |
| T1 | At least one issue detected | 6 (35.3%) | 4 (22.2%) |
| T2 | No issue detected | 14 (82.4%) | 11 (61.1%) |
| T2 | At least one issue detected | 3 (17.6%) | 7 (38.9%) |

These counts are descriptive summaries of the annotations, not numerical correctness grades. In particular, deviations in naming conventions and missing energy measurement functionality are not treated as equivalent in severity. The following table characterizes the recorded issues for both tasks:

| Dimension | Observed error category | T1 MDE | T1 Manual | T2 MDE | T2 Manual |
|---|---|---:|---:|---:|---:|
| Presentation | Missing or incorrect visible names / display labels | 0 | 3 | 0 | 2 |
| Functional pipeline | Missing trigger or agent pool | 4 | 0 | 2 | 0 |
| Functional pipeline | Empty or incomplete application commands | 3 | 0 | 2 | 0 |
| Functional pipeline | Incorrect application step order | 2 | 0 | 0 | 0 |
| Functional pipeline | Unexpected extra job | 0 | 0 | 0 | 1 |
| Energy measurement | Missing energy measurement steps | 1 | 0 | 1 | 0 |
| Energy measurement | Incorrect measurement scope | 0 | 0 | 1 | 1 |
| Energy measurement | Insufficient repetitions / jobs | 0 | 0 | 1 | 0 |
| Energy measurement | Incorrect `perf` event | 0 | 1 | 0 | 1 |
| Energy measurement | Missing `perf` sampling interval | 0 | 1 | 0 | 0 |
| Unspecified | Requirement deviation without specific details | 0 | 0 | 0 | 2 |

Counts are numbers of participants with the indicated type of recorded error in each task. Categories overlap when an artifact contains several types of deviations. The following dimension-level counts use the union of participants rather than the sum of category counts:

| Dimension | T1 MDE | T1 Manual | T2 MDE | T2 Manual |
|---|---:|---:|---:|---:|
| Presentation | 0 | 3 | 0 | 2 |
| Functional pipeline | 6 | 0 | 3 | 1 |
| Energy measurement | 1 | 2 | 2 | 2 |
| Unspecified | 0 | 0 | 0 | 2 |

#### Initial integration (T1)

Manual configurations included deviations in display labels and energy-specific parameters, such as a misspelled `perf` event (`power/energypkg/` instead of `power/energy-pkg/`) and the omission of `interval=10`. In the MDE group, the reported deviations primarily concerned the underlying pipeline specification: missing triggers or agent pools, incomplete application commands, and incorrect step order. One MDE submission also lacked the energy measurement steps entirely.

#### Configuration evolution (T2)

The recorded deviations in the MDE group were restricted to three participants, compared with seven in the manual group. In MDE, some functional pipeline issues persisted; one configuration still lacked the measurement steps and contained only one job instead of the required ten repetitions, and another retained the original job-level measurement scope rather than restricting it to the Run tests step. In the manual group, recorded issues included display labels, an unexpected additional job, a measurement-scope error, and an incorrectly specified `perf` event in one of the replicated jobs. Two manual annotations indicated that requirements were not met without specifying the particular deviation, limiting their interpretation.

#### Within-participant evolution of recorded issues

| Transition | MDE (n = 17) | Manual (n = 18) |
|---|---:|---:|
| No issue detected in either task | 11 | 10 |
| Issue detected only in T1 | 3 | 1 |
| Issue detected only in T2 | 0 | 4 |
| Issues detected in both tasks | 3 | 3 |

In the MDE group, no participant without a recorded T1 issue acquired a recorded issue in T2, while three of the six participants with recorded T1 issues had no issue detected in T2. In the manual group, four participants without a recorded T1 issue had at least one issue in T2. This suggests differing patterns during the evolution scenario, but not a causal effect of the approach. A change in the presence of annotations does not establish that each specific defect was resolved, and the tasks have different requirements.

#### Interpretation

The framework's explicit model properties for measurement events and sampling intervals may provide useful guidance when specifying technical parameters: neither of these two error types was recorded in the MDE group across the tasks, while errors in these parameters occurred in the manual group, including an event error in one of the replicated jobs during T2. However, MDE did not prevent omissions of the measurement steps, incorrect measurement scope or an insufficient repetition configuration. The qualitative observations also highlight the initial difficulty of creating the underlying pipeline model for users unfamiliar with MDE. The decrease in recorded issues in MDE and increase in manual configuration during T2 provide complementary descriptive evidence about configuration evolution. These patterns do not establish greater overall correctness or a causal superiority of either approach. Error frequencies are descriptive rather than inferential; the categories are not weighted and not all annotations are equally specific. Future validation could use a common independently reviewed requirement-level assessment and distinguish user errors from possible generation defects.

### 2.8. Interpretation and answer to RQ3

The study reveals a trade-off between initial adoption effort and subsequent configuration evolution. Participants without prior MDE experience required considerably more time and reported greater difficulty in the initial integration task, even though both groups addressed the same target pipeline and energy measurement requirements. The need to become familiar with the supplied metamodels, hierarchical editor and generation workflow is a plausible explanation for part of this overhead; however, the study does not isolate it from other differences between the treatments.

In T2, the MDE group changed the measurement scope and repetition count in the energy model and regenerated the YAML, while the manual group had to reposition measurement commands and replicate job configurations. In this particular evolution scenario, completion times and difficulty ratings became much closer, with no statistically significant differences between the groups. The exploratory paired results support the observation that the gap between approaches narrowed across the two tasks. This does not imply equivalence, recovery of the initial overhead, or superiority of the MDE approach in all maintenance scenarios.

The qualitative correctness assessment highlights distinct error patterns across the two tasks. Manual configurations exhibited errors in technical energy measurement parameters, including an incorrectly specified event in a replicated T2 job, whereas MDE errors mainly concerned the underlying pipeline specification and, in some cases, the presence, scope or repetition of measurements. In T2, fewer MDE participants than manual participants had recorded errors, and no new issue was recorded among MDE participants who had no recorded issue in T1, compared with four such cases for manual configuration. Explicit model properties and automated generation may help guide users and reduce repeated manual adaptations when evolving configurations. Nevertheless, the observed error patterns and descriptive frequencies are not evidence of causal superiority or greater overall correctness.

Overall, the empirical study extends the evaluation of the framework to Azure DevOps and shifts attention toward its practical utility, the effort required for adoption, and its potential for supporting the evolution of energy measurement configurations. It complements rather than replaces the evaluation of the generated pipelines and their energy measurement capabilities.

### 2.9. Limitations and threats to validity

The threats to validity are organized according to the four categories discussed by Wohlin et al. (2024): conclusion, internal, construct, and external validity. Where possible, the measures used to mitigate the threats are distinguished from the remaining limitations.

#### Conclusion validity

The relatively small analyzed sample (17 MDE and 18 manual participants) limits statistical power and the precision of the estimates. To support sound interpretation, the analysis examines the distributions of time, respects the ordinal nature of difficulty, reports rank-based tests and sensitivity analyses, adjusts for multiple comparisons, and provides effect sizes with confidence intervals. The bootstrap intervals remain approximate given the small samples. A non-significant difference in T2 does not establish equivalence between the approaches. The hypotheses and analysis procedure were documented retrospectively rather than preregistered, so the results should be interpreted as comparative, exploratory evidence. The correctness observations are deliberately analyzed qualitatively and do not support statistical conclusions about differences in overall correctness.

#### Internal validity

Participants were assigned to groups non-randomly. To mitigate selection differences, the group allocation considered participant profiles and academic performance in the course. Nevertheless, unobserved differences may have affected the results. Both groups used the same target platform, project and task requirements, and were subject to the same restrictions on external information and AI assistance, while receiving instructions appropriate to their assigned treatment.

Previous familiarity with Azure DevOps, in contrast to the lack of prior knowledge of MDE, may partly explain the additional initial effort observed for MDE. This asymmetry reflects the intended adoption scenario but prevents isolating the inherent effort of the approaches independently of prior experience. Moreover, all participants performed T1 before T2, and T2 depended on the artifacts produced in T1. Task characteristics, increasing familiarity, and the quality or completeness of the starting artifact may therefore influence the observed changes. Because the sequence was not counterbalanced, the results cannot be interpreted as an isolated learning effect or as a causal estimate of the treatment effect. The exclusion of one MDE participant who did not submit a T1 artifact may introduce attrition bias, particularly if non-completion reflects initial adoption difficulty. No value was imputed; the earlier analysis including the available T1 self-reports likewise showed the same qualitative conclusions for time and difficulty.

#### Construct validity

The study operationalizes effort as elapsed task completion time and perceived difficulty as a single five-point ordinal rating. The use of a common projected clock and the same recording form in both groups improves consistency, but times were self-recorded and may be affected by recording errors. Elapsed time does not separately quantify training, preparation, modeling or tool interaction effort. The difficulty ratings represent subjective perceptions and may be influenced by individual expectations or familiarity with the tools.

Both treatments address the same stated requirements, allowing the resulting configurations to be compared against common functional and energy measurement criteria. However, the recorded observations reflect the assessor’s interpretation of task requirements, and qualitative coding was performed retrospectively. The categories and notes are provided for transparency, but no independently assessed inter-rater agreement or comprehensive criterion-level evaluation is available. Some T2 notes do not identify specific deviations. The assessments with no detected errors reflect compliance with the requirements checked during artifact inspection, rather than independent evidence of successful execution. The qualitative findings should be interpreted as observed error types rather than a complete or weighted measure of correctness. The treatment was operationalized using a specific implementation of the MDE framework in Eclipse and a specific manual workflow in Azure DevOps; the outcomes may therefore reflect properties of these tools and tutorials rather than MDE and manual configuration in general. Further, the unavailable agent pool prevented actual execution of the configured pipelines. The experiment evaluates configuration artifacts and effort, not runtime behavior, measurement accuracy or successful deployment.

#### External validity

The use of students rather than professional developers is a potential threat to the generalizability of the results. However, the participants were final-year undergraduate students with prior DevOps and Azure DevOps knowledge and experience working on an integrated, semester-long software engineering project spanning four courses. By combining the workload associated with all four courses in a common, larger and more realistic case, this educational setting provided experience with practical software engineering activities beyond the scope of a typical single-course assignment. These characteristics make the participants a relevant proxy for prospective or early-career practitioners adopting an unfamiliar approach, mitigating to some extent the threat associated with the selection of students as experimental subjects.

Nevertheless, this experience does not establish equivalence with professional developers, particularly those who have extensive industry experience or previous knowledge of MDE. The study also involved a single target CI/CD platform, a specific Python project and two predefined configuration tasks under controlled conditions. The results are therefore most directly applicable to similar adoption and evolution scenarios; generalizing to professional environments, different platforms, larger pipelines or other maintenance tasks requires further empirical evidence.

## 3. Reproducing the analysis

To reproduce the results, place `time_difficulty_correctness.ipynb` and `time_difficulty_correctness.xlsx` in the same directory. The notebook uses the single worksheet `time_difficulty_correctness` for both the quantitative analysis and qualitative artifact analysis. It contains the data transformations, descriptive statistics, distribution diagnostics, comparisons, effect size calculations, figures, exploratory analysis and the qualitative coding and descriptive frequencies of recorded errors. The notebook was evaluated using Python 3.12.16, pandas 2.2.3, NumPy 2.3.5, SciPy 1.17.0 and Matplotlib 3.10.8.

Install the required Python packages if needed:

```bash
python -m pip install pandas numpy scipy matplotlib openpyxl jupyterlab
jupyter lab
```

Open the notebook and run all cells. If the workbook is in a different location, update `DATA_PATH` in the first code cell. Set `EXPORT = True` to export the derived tables and figures. The source workbook is not modified.

The qualitative correctness analysis reads the actual annotations, verifies unique subject and task records, applies an explicit coding scheme reviewed against the final workbook, and exports aggregate frequency and transition tables and a figure for T1 and T2. It does not compute a correctness grade or inferential p-values. If the annotations change, the codebook and corresponding analysis must be reviewed.

## Reference

Wohlin, C., Runeson, P., Höst, M., Ohlsson, M. C., Regnell, B., & Wesslén, A. (2024). *Experimentation in Software Engineering* (2nd ed.). Springer, Berlin, Heidelberg. <https://doi.org/10.1007/978-3-662-69306-3>.
