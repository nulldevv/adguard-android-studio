package androidx.startup;

/** StartupLogger.java */
public final class StartupLogger {
    static final boolean DEBUG = false;
    private static final String TAG = "StartupLogger";

    private StartupLogger() {}

    public static void e(String text, Throwable throwable) {
        io.sentry.android.core.w0.e("StartupLogger", text, throwable);
    }

    public static void i(String text) {
        android.util.Log.i("StartupLogger", text);
    }

    public static void w(String text) {
        io.sentry.android.core.w0.f("StartupLogger", text);
    }
}
