package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class t implements android.view.Window.OnFrameMetricsAvailableListener {
    public final io.sentry.android.core.internal.util.u a;
    public final io.sentry.android.core.T b;

    public t(io.sentry.android.core.internal.util.u item, io.sentry.android.core.T item2) {
        this.a = item;
        this.b = item2;
    }

    public final void onFrameMetricsAvailable(android.view.Window window, android.view.FrameMetrics frameMetrics, int value) {
        io.sentry.android.core.internal.util.u item = this.a;
        io.sentry.android.core.T item2 = this.b;
        io.sentry.android.core.internal.util.u.c(item, item2, window, frameMetrics, value);
    }
}
