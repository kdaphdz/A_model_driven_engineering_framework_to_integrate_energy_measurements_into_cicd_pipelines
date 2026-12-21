package uclm.esi.alarcos.greenteam.pipeline.generator;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.xtext.resource.XtextResource;
import org.eclipse.xtext.resource.XtextResourceSet;
import uclm.esi.alarcos.greenteam.pipeline.PipelineDSLStandaloneSetup;

import com.google.inject.Injector;

import java.io.File;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;

public class GenerateXMI {

    public static void main(String[] args) throws Exception {
        Injector injector = new PipelineDSLStandaloneSetup().createInjectorAndDoEMFRegistration();
        XtextResourceSet resourceSet = injector.getInstance(XtextResourceSet.class);
        Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());

        File projectRoot = new File(System.getProperty("user.dir"));
        File examplesFolder = new File(projectRoot, "examples");
        if (!examplesFolder.exists()) {
            System.err.println("Examples folder not found: " + examplesFolder.getAbsolutePath());
            return;
        }

        File outputFolder = examplesFolder;

        AtomicInteger totalFiles = new AtomicInteger();
        AtomicInteger processedFiles = new AtomicInteger();
        AtomicInteger failedFiles = new AtomicInteger();

        processFolder(examplesFolder, outputFolder, resourceSet, totalFiles, processedFiles, failedFiles);

        System.out.printf("Summary: %d files processed, %d succeeded, %d failed%n",
                totalFiles.get(), processedFiles.get(), failedFiles.get());
    }

    private static void processFolder(File folder, File outputFolder, XtextResourceSet resourceSet,
                                      AtomicInteger totalFiles, AtomicInteger processedFiles, AtomicInteger failedFiles) {
        for (File file : folder.listFiles()) {
            if (file.isDirectory()) {
                processFolder(file, file, resourceSet, totalFiles, processedFiles, failedFiles);
            } else if (file.getName().endsWith(".pipeline")) {
                totalFiles.incrementAndGet();
                boolean success = false;
                try {
                    URI fileURI = URI.createFileURI(file.getAbsolutePath());
                    XtextResource resource = (XtextResource) resourceSet.getResource(fileURI, true);

                    if (!resource.getContents().isEmpty()) {
                        EObject model = resource.getContents().get(0);

                        String xmiFileName = file.getName().replace(".pipeline", ".xmi");
                        Resource xmiResource = resourceSet.createResource(
                                URI.createFileURI(new File(outputFolder, xmiFileName).getAbsolutePath()));
                        xmiResource.getContents().add(model);
                        xmiResource.save(Collections.EMPTY_MAP);

                        processedFiles.incrementAndGet();
                        success = true;
                    }
                } catch (Exception e) {
                	System.out.println(e.getMessage());
                }

                if (success) {
                    System.out.println("Processed: " + file.getName() + " → success");
                } else {
                    failedFiles.incrementAndGet();
                    System.out.println("Processed: " + file.getName() + " → failed");
                }
            }
        }
    }
}
