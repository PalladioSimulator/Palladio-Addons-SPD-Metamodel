package org.palladiosimulator.elasticity.enactment;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;

/**
 * Applies {@code enact.py} to the live resources. A refusal leaves the four
 * resources unchanged. An applied step loads the script's XMI back into the
 * same {@link Resource} objects, so created and removed ids match the oracle.
 * Reloading replaces EObject identity even for elements the rule did not mention.
 */
public class DefaultElasticityEnactment implements ElasticityEnactment {

    @Override
    public EnactmentReport enact(Resource system, Resource allocation, Resource resourceEnvironment, Resource viewpoint,
            EnactmentRequest request) {
        try {
            Path dir = Files.createTempDirectory("elasticity-enact-");
            Path systemPath = dir.resolve("system.xmi");
            Path allocationPath = dir.resolve("allocation.xmi");
            Path environmentPath = dir.resolve("resourceenvironment.xmi");
            Path viewpointPath = dir.resolve("viewpoint.elasticity");
            save(system, systemPath);
            save(allocation, allocationPath);
            save(resourceEnvironment, environmentPath);
            save(viewpoint, viewpointPath);
            Path out = dir.resolve("out");
            EnactmentReport report = EnactmentBridge.run(python(), script(), systemPath, allocationPath, environmentPath,
                    viewpointPath, null, request.getPolicyId(), request.getDelta(), request.getAssembliesPerHost(), out);
            if (report.isApplied()) {
                reload(system, out.resolve(systemPath.getFileName()));
                reload(allocation, out.resolve(allocationPath.getFileName()));
                reload(resourceEnvironment, out.resolve(environmentPath.getFileName()));
            }
            return report;
        } catch (IOException | InterruptedException | URISyntaxException e) {
            throw new IllegalStateException("elasticity enactment failed", e);
        }
    }

    private static void save(Resource resource, Path path) throws IOException {
        URI previous = resource.getURI();
        resource.setURI(URI.createFileURI(path.toAbsolutePath().toString()));
        try {
            resource.save(new HashMap<>());
        } finally {
            resource.setURI(previous);
        }
    }

    private static void reload(Resource resource, Path path) throws IOException {
        URI previous = resource.getURI();
        resource.unload();
        resource.setURI(URI.createFileURI(path.toAbsolutePath().toString()));
        try {
            resource.load(new HashMap<>());
        } finally {
            resource.setURI(previous);
        }
    }

    private static Path python() {
        String override = System.getProperty("org.palladiosimulator.elasticity.python");
        return Path.of(override == null ? "python3" : override);
    }

    private static Path script() throws IOException, URISyntaxException {
        String override = System.getProperty("org.palladiosimulator.elasticity.enact");
        if (override != null) {
            return Path.of(override);
        }
        URL url = DefaultElasticityEnactment.class.getResource("/enactment/enact.py");
        if (url == null) {
            throw new IOException("enact.py is not on the classpath and org.palladiosimulator.elasticity.enact is unset");
        }
        if ("file".equals(url.getProtocol())) {
            return Path.of(url.toURI());
        }
        Path copy = Files.createTempFile("enact", ".py");
        try (InputStream in = url.openStream()) {
            Files.copy(in, copy, StandardCopyOption.REPLACE_EXISTING);
        }
        return copy;
    }
}
