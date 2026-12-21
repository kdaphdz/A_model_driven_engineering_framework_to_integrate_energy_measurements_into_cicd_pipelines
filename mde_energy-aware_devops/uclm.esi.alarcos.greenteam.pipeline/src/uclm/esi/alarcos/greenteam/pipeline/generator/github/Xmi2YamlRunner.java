package uclm.esi.alarcos.greenteam.pipeline.generator.github;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.xtext.resource.XtextResourceSet;

import uclm.esi.alarcos.greenteam.pipeline.PipelineDSLStandaloneSetup;
import uclm.esi.alarcos.greenteam.pipeline.pipelineDSL.Pipeline;

import com.google.inject.Injector;

public class Xmi2YamlRunner {

    public static void main(String[] args) throws IOException {
        Injector injector = new PipelineDSLStandaloneSetup().createInjectorAndDoEMFRegistration();
        XtextResourceSet resourceSet = injector.getInstance(XtextResourceSet.class);

        resourceSet.getResourceFactoryRegistry()
                   .getExtensionToFactoryMap()
                   .put("xmi", new XMIResourceFactoryImpl());

        Path inputDir = Paths.get(System.getProperty("user.dir"), "tests", "github", "pipeline");
        Path outputDir = Paths.get(System.getProperty("user.dir"), "tests", "github", "generated");
        if (!Files.exists(outputDir)) {
            Files.createDirectories(outputDir);
        }

        Path githubPipeline = inputDir.resolve("github.pipeline");
        if (Files.exists(githubPipeline)) {
            try {
                Resource resource = resourceSet.getResource(URI.createFileURI(githubPipeline.toString()), true);
                resource.load(null);
            } catch (Exception e) {
                e.printStackTrace();
                System.err.println("Error cargando github.pipeline");
                return;
            }
        }

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(inputDir, "*.xmi")) {
            for (Path xmiPath : stream) {
                URI fileUri = URI.createFileURI(xmiPath.toString());
                Resource resource = resourceSet.getResource(fileUri, true);
                resource.load(null);
            }
        }


        try (DirectoryStream<Path> stream = Files.newDirectoryStream(inputDir, "*.xmi")) {
            for (Path xmiPath : stream) {
                URI fileUri = URI.createFileURI(xmiPath.toString());
                Resource resource = resourceSet.getResource(fileUri, true);

                if (resource.getContents().isEmpty()) continue;

                Pipeline pipeline = (Pipeline) resource.getContents().get(0);
                GitHubPipeline2Yaml converter = new GitHubPipeline2Yaml();
                String yaml = converter.generateYaml(pipeline);

                Path outputPath = outputDir.resolve(xmiPath.getFileName().toString().replace(".xmi", ".yml"));
                try (FileWriter writer = new FileWriter(outputPath.toFile())) {
                    writer.write(yaml);
                }

                System.out.println("YAML generado en: " + outputPath);
            }
        }

    }
}

