package androidx.tracing;

/** TraceApi29Impl.java */
final class TraceApi29Impl {
    private TraceApi29Impl() {}

    public static void beginAsyncSection(String text, int value) {
        android.os.Trace.beginAsyncSection(text, value);
    }

    public static void endAsyncSection(String text, int value) {
        android.os.Trace.endAsyncSection(text, value);
    }

    public static void setCounter(String text, int value) {
        long value2 = (long) value;
        android.os.Trace.setCounter(text, value2);
    }
}
