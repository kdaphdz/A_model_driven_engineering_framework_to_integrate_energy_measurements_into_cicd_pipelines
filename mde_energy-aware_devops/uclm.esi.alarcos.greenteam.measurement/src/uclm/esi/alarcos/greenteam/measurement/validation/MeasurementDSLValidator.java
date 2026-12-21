package uclm.esi.alarcos.greenteam.measurement.validation;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.eclipse.xtext.validation.Check;

import uclm.esi.alarcos.greenteam.measurement.measurementDSL.*;

public class MeasurementDSLValidator extends AbstractMeasurementDSLValidator {

    public static final String DUPLICATE_STEP = "duplicateStep";
    public static final String UNORDERED_STEPS = "unorderedSteps";
    public static final String INVALID_REPETITIONS = "invalidRepetitions";
    public static final String INVALID_INTERVAL = "invalidInterval";

    @Check
    public void validateSteps(Job jobMeasurement) {
        List<Step> steps = jobMeasurement.getSteps();

        if (steps == null) return;

        Set<Integer> seen = new HashSet<>();
        for (Step step : steps) {
            int idx = step.getIndex();
            if (!seen.add(idx)) {
                error("Duplicate step index: " + idx,
                      jobMeasurement,
                      null,
                      DUPLICATE_STEP);
            }
        }

        for (int i = 1; i < steps.size(); i++) {
            if (steps.get(i).getIndex() <= steps.get(i - 1).getIndex()) {
                error("Steps must be in ascending order",
                      jobMeasurement,
                      null,
                      UNORDERED_STEPS);
            }
        }
    }

    public void validateRepetitions(Measurement measurement) {
        if (measurement.getHow().getRepetitions() <= 0) {
            error(
                "Repetitions must be greater than 0",
                measurement,
                null,
                INVALID_REPETITIONS
            );
        }
    }

    public void validateToolIntervals(Measurement measurement) {
        Approach approach = measurement.getWhich().getApproach();

        if (approach instanceof SoftwareApproach) {
            SoftwareApproach sa = (SoftwareApproach) approach;
            if (sa.getTool() != null) {
                validateInterval(sa.getTool());
            } else if (sa.getOtherTool() != null) {
                validateInterval(sa.getOtherTool());
            }
        } else if (approach instanceof HardwareApproach) {
            HardwareApproach ha = (HardwareApproach) approach;
            if (ha.getTool() != null) {
                validateInterval(ha.getTool());
            } else if (ha.getOtherTool() != null) {
                validateInterval(ha.getOtherTool());
            }
        }
    }

    private void validateInterval(Object tool) {
        if (tool instanceof PerfTool) {
            PerfConfig config = ((PerfTool) tool).getConfig();
            if (config != null && config.getInterval() <= 0) {
                error(
                    "PerfTool interval must be greater than 0",
                    (org.eclipse.emf.ecore.EObject) tool, 
                    null,
                    INVALID_INTERVAL
                );
            }
        } else if (tool instanceof IntelPowerGadgetTool) {
            IPGConfig config = ((IntelPowerGadgetTool) tool).getConfig();
            if (config != null && config.getInterval() <= 0) {
                error(
                    "IPGTool interval must be greater than 0",
                    (org.eclipse.emf.ecore.EObject) tool, 
                    null,
                    INVALID_INTERVAL
                );
            }
        } else if (tool instanceof RAPLTool) {
            RAPLConfig config = ((RAPLTool) tool).getConfig();
            if (config != null && config.getInterval() <= 0) {
                error(
                    "RAPLTool interval must be greater than 0",
                    (org.eclipse.emf.ecore.EObject) tool, 
                    null,
                    INVALID_INTERVAL
                );
            }
        } else if (tool instanceof NvidiaSmiTool) {
            NvidiaConfig config = ((NvidiaSmiTool) tool).getConfig();
            if (config != null && config.getInterval() <= 0) {
                error(
                    "NvidiaSmiTool interval must be greater than 0",
                    (org.eclipse.emf.ecore.EObject) tool, 
                    null,
                    INVALID_INTERVAL
                );
            }
        } else if (tool instanceof LIKWIDTool) {
            LIKWIDConfig config = ((LIKWIDTool) tool).getConfig();
            if (config != null && config.getInterval() <= 0) {
                error(
                    "LIKWIDTool interval must be greater than 0",
                    (org.eclipse.emf.ecore.EObject) tool, 
                    null,
                    INVALID_INTERVAL
                );
            }
        } else if (tool instanceof PCMTool) {
            PCMConfig config = ((PCMTool) tool).getConfig();
            if (config != null && config.getInterval() <= 0) {
                error(
                    "PCMTool interval must be greater than 0",
                    (org.eclipse.emf.ecore.EObject) tool, 
                    null,
                    INVALID_INTERVAL
                );
            }
        }
    }

}
