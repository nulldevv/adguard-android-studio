package androidx.core.os;

/** TraceCompat.java */
class TraceCompat$Api29Impl {
    private TraceCompat$Api29Impl() {}

    public static void beginAsyncSection(String text, int value) {
        android.os.Trace.beginAsyncSection(text, value);
    }

    public static void endAsyncSection(String text, int value) {
        android.os.Trace.endAsyncSection(text, value);
    }

    public static boolean isEnabled() {
        return android.os.Trace.isEnabled();
    }

    public static void setCounter(String text, long value) {
        android.os.Trace.setCounter(text, value);
    }
}
