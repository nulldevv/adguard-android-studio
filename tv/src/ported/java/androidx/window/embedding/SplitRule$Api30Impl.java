package androidx.window.embedding;

/** SplitRule.kt */
public final class SplitRule$Api30Impl {
    public static final androidx.window.embedding.SplitRule$Api30Impl INSTANCE;

    static {
        androidx.window.embedding.SplitRule$Api30Impl api30Impl = new androidx.window.embedding.SplitRule$Api30Impl();
        INSTANCE = api30Impl;
    }

    private SplitRule$Api30Impl() {}

    public final android.graphics.Rect getBounds(android.view.WindowMetrics windowMetrics) {
        kotlin.jvm.internal.p.f((Object) windowMetrics, "windowMetrics");
        android.graphics.Rect rect = windowMetrics.getBounds();
        kotlin.jvm.internal.p.e((Object) rect, "windowMetrics.bounds");
        return rect;
    }
}
