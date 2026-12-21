package uclm.esi.alarcos.greenteam.pipeline.generator.bitbucket;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.xtext.resource.XtextResourceSet;

import uclm.esi.alarcos.greenteam.pipeline.PipelineDSLStandaloneSetup;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.*;
import com.google.inject.Injector;

public class Xmi2YamlRunner {

    public static void main(String[] args) throws IOException {
        Injector injector = new PipelineDSLStandaloneSetup().createInjectorAndDoEMFRegistration();
        XtextResourceSet resourceSet = injector.getInstance(XtextResourceSet.class);
        resourceSet.getResourceFactoryRegistry()
                   .getExtensionToFactoryMap()
                   .put("xmi", new XMIResourceFactoryImpl());
        Path inputDir = Paths.get(System.getProperty("user.dir"), "tests", "bitbucket", "pipeline");
        Path outputDir = Paths.get(System.getProperty("user.dir"), "tests", "bitbucket", "generated");
        if (!Files.exists(outputDir)) {
            Files.createDirectories(outputDir);
        }
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(inputDir, "*.xmi")) {
            for (Path xmiPath : stream) {
                Resource resource = resourceSet.getResource(URI.createFileURI(xmiPath.toString()), true);
                Pipeline pipeline = (Pipeline) resource.getContents().get(0);
                BitbucketPipeline2Yaml converter = new BitbucketPipeline2Yaml();
                String yaml = converter.generateYaml(pipeline);
                Path outputPath = outputDir.resolve(xmiPath.getFileName().toString().replace(".xmi", ".yml"));
                try (FileWriter writer = new FileWriter(outputPath.toFile())) {
                    writer.write(yaml);
                }
                System.out.println("YAML generated in: " + outputPath);
            }
        }
    }
}