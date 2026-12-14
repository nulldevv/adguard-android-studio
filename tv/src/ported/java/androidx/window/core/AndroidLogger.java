package androidx.window.core;

/** SpecificationComputer.kt */
public final class AndroidLogger implements androidx.window.core.Logger {
    public static final androidx.window.core.AndroidLogger INSTANCE;

    static {
        androidx.window.core.AndroidLogger androidLogger = new androidx.window.core.AndroidLogger();
        INSTANCE = androidLogger;
    }

    private AndroidLogger() {}

    public void debug(String tag, String message) {
        kotlin.jvm.internal.p.f((Object) tag, "tag");
        kotlin.jvm.internal.p.f((Object) message, "message");
        android.util.Log.d(tag, message);
    }
}
