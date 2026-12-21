import java.util.HashMap;
import java.util.Map;

import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import org.eclipse.m2m.atl.core.IModel;
import org.eclipse.m2m.atl.core.IReferenceModel;
import org.eclipse.m2m.atl.core.emf.EMFInjector;
import org.eclipse.m2m.atl.core.emf.EMFExtractor;
import org.eclipse.m2m.atl.core.emf.EMFModelFactory;
import org.eclipse.m2m.atl.engine.emfvm.launch.EMFVMLauncher;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.emf.common.util.URI;

public class AtlRunner {

    public static void main(String[] args) throws Exception {

        String pipelineModelPath = "C:/Users/ALARCOS/Desktop/dsl-atl-transformations/uclm.esi.alarcos.greenteam.atl/data/github-pipeline.xmi";
        String measurementModelPath = "C:/Users/ALARCOS/Desktop/dsl-atl-transformations/uclm.esi.alarcos.greenteam.atl/data/github-improvement.xmi";
        String atlASMPath = "C:/Users/ALARCOS/Desktop/dsl-atl-transformations/uclm.esi.alarcos.greenteam.atl/data/GenerateMeasurementPipeline.asm";
        String pipelineMMPath = "C:/Users/ALARCOS/Desktop/dsl-atl-transformations/uclm.esi.alarcos.greenteam.atl/metamodel/PipelineDSL.ecore";
        String measurementMMPath = "C:/Users/ALARCOS/Desktop/dsl-atl-transformations/uclm.esi.alarcos.greenteam.atl/metamodel/MeasurementDSL.ecore";
        String outputModelPath = "C:/Users/ALARCOS/Desktop/dsl-atl-transformations/uclm.esi.alarcos.greenteam.atl/data/output.xmi";

        ResourceSetImpl rSet = new ResourceSetImpl();
        rSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());

        EMFInjector injector = new EMFInjector();
        EMFExtractor extractor = new EMFExtractor();
        EMFModelFactory modelFactory = new EMFModelFactory();

        IReferenceModel pipelineMM = modelFactory.newReferenceModel();
        IReferenceModel measurementMM = modelFactory.newReferenceModel();
        injector.inject(pipelineMM, URI.createFileURI(pipelineMMPath).toString());
        injector.inject(measurementMM, URI.createFileURI(measurementMMPath).toString());

        IModel pipelineModel = modelFactory.newModel(pipelineMM);
        IModel measurementModel = modelFactory.newModel(measurementMM);
        IModel outputModel = modelFactory.newModel(pipelineMM);

        injector.inject(pipelineModel, URI.createFileURI(pipelineModelPath).toString());
        injector.inject(measurementModel, URI.createFileURI(measurementModelPath).toString());

        EMFVMLauncher launcher = new EMFVMLauncher();
        launcher.initialize(new HashMap<>());
        launcher.addInModel(pipelineModel, "PL", "PipelineMM");
        launcher.addInModel(measurementModel, "ML", "MeasurementMM");
        launcher.addOutModel(outputModel, "OUT", "PipelineMM");

        Map<String, Object> options = new HashMap<>();
        options.put("allowInterModelReferences", true);
        options.put("printExecutionTime", true);

        try (java.io.InputStream asmStream = new java.io.FileInputStream(atlASMPath)) {
            launcher.launch(
                EMFVMLauncher.RUN_MODE,
                (IProgressMonitor) null,
                options,
                asmStream
            );
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        extractor.extract(outputModel, URI.createFileURI(outputModelPath).toString());
    }
}
