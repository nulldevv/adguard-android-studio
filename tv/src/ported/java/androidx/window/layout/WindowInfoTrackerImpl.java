package androidx.window.layout;

/** WindowInfoTrackerImpl.kt */
public final class WindowInfoTrackerImpl implements androidx.window.layout.WindowInfoTracker {
    private static final int BUFFER_CAPACITY = 10;
    public static final androidx.window.layout.WindowInfoTrackerImpl$Companion Companion;
    private final androidx.window.layout.WindowBackend windowBackend;
    private final androidx.window.layout.WindowMetricsCalculator windowMetricsCalculator;

    static {
        androidx.window.layout.WindowInfoTrackerImpl$Companion companion = new androidx.window.layout.WindowInfoTrackerImpl$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public WindowInfoTrackerImpl(androidx.window.layout.WindowMetricsCalculator windowMetricsCalculator, androidx.window.layout.WindowBackend windowBackend) {
        kotlin.jvm.internal.p.f((Object) windowMetricsCalculator, "windowMetricsCalculator");
        kotlin.jvm.internal.p.f((Object) windowBackend, "windowBackend");
        this.windowMetricsCalculator = windowMetricsCalculator;
        this.windowBackend = windowBackend;
    }

    public static final androidx.window.layout.WindowBackend access$getWindowBackend$p(androidx.window.layout.WindowInfoTrackerImpl windowInfoTrackerImpl) {
        return windowInfoTrackerImpl.windowBackend;
    }

    public a8.e windowLayoutInfo(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1 item = new androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1(this, activity, (r6.d) null);
        return a8.g.g((kotlin.jvm.functions.Function2) item);
    }
}
