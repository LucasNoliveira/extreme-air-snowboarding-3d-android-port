package port.platform;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/** Desktop (test harness) implementation: game resources are read from the classpath root. */
public final class ResourceLoader {
    private ResourceLoader() {}

    /** Same contract as Class.getResourceAsStream: null when the resource does not exist. */
    public static InputStream open(String name) {
        try (InputStream in = ResourceLoader.class.getResourceAsStream("/" + name)) {
            if (in == null) return null;
            return new ByteArrayInputStream(in.readAllBytes());
        } catch (java.io.IOException e) {
            return null;
        }
    }
}
