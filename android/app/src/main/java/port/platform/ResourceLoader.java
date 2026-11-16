package port.platform;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * Android implementation: the original JAR resources live in assets/game/.
 * Streams are fully buffered on purpose: the game does single read(byte[]) calls and expects them
 * to fill the array, which a compressed asset stream does not guarantee.
 */
public final class ResourceLoader {
    private ResourceLoader() {}

    /** Same contract as Class.getResourceAsStream: null when the resource does not exist. */
    public static InputStream open(String name) {
        byte[] data = readAsset(Config.RESOURCE_DIR + strip(name));
        return data == null ? null : new ByteArrayInputStream(data);
    }

    /** Whole resource as bytes, or null when missing (used by the Micro3D loader). */
    public static byte[] readAll(String name) {
        return readAsset(Config.RESOURCE_DIR + strip(name));
    }

    public static String readAssetAsString(String assetPath) {
        byte[] data = readAsset(assetPath);
        if (data == null) throw new IllegalStateException("Missing asset: " + assetPath);
        return new String(data, java.nio.charset.StandardCharsets.UTF_8);
    }

    private static String strip(String name) {
        return name.startsWith("/") ? name.substring(1) : name;
    }

    private static byte[] readAsset(String path) {
        try (InputStream in = AndroidPlatform.context().getAssets().open(path)) {
            ByteArrayOutputStream out = new ByteArrayOutputStream(Math.max(1024, in.available()));
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            return out.toByteArray();
        } catch (IOException e) {
            return null;
        }
    }
}
