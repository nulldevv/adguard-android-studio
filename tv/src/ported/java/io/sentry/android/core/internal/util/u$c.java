package io.sentry.android.core.internal.util;

/** SentryFrameMetricsCollector.java */
public interface u$c {
    default void a(android.view.Window window, android.view.Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener, android.os.Handler handler) {
        window.addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, handler);
    }

    default void b(android.view.Window window, android.view.Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
        window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
    }
}
