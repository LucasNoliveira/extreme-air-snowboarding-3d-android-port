package port.platform;

import android.content.Context;

/** Holds the application context for the platform layer. */
public final class AndroidPlatform {
    private static Context context;
    private AndroidPlatform() {}
    public static void init(Context c) { context = c.getApplicationContext(); }
    public static Context context() {
        if (context == null) throw new IllegalStateException("AndroidPlatform.init() was not called");
        return context;
    }
}
