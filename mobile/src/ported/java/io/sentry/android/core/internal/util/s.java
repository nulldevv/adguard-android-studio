package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class s implements android.view.Window.OnFrameMetricsAvailableListener {
    public final io.sentry.android.core.internal.util.t a;
    public final io.sentry.android.core.T b;

    public s(io.sentry.android.core.internal.util.t item, io.sentry.android.core.T item2) {
        this.a = item;
        this.b = item2;
    }

    public final void onFrameMetricsAvailable(android.view.Window window, android.view.FrameMetrics frameMetrics, int value) {
        io.sentry.android.core.internal.util.t item = this.a;
        io.sentry.android.core.T item2 = this.b;
        io.sentry.android.core.internal.util.t.c(item, item2, window, frameMetrics, value);
    }
}
