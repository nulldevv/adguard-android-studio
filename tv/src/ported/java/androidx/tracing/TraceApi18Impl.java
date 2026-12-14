package androidx.tracing;

/** TraceApi18Impl.java */
final class TraceApi18Impl {
    private TraceApi18Impl() {}

    public static void beginSection(String text) {
        android.os.Trace.beginSection(text);
    }

    public static void endSection() {
        android.os.Trace.endSection();
    }
}
