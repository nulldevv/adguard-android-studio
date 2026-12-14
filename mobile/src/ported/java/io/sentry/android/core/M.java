package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class M implements Runnable {
    public final io.sentry.android.core.AppComponentsBreadcrumbsIntegration e;
    public final long i;

    public M(io.sentry.android.core.AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration, long value) {
        this.e = appComponentsBreadcrumbsIntegration;
        this.i = value;
    }

    public final void run() {
        io.sentry.android.core.AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = this.e;
        long value = this.i;
        io.sentry.android.core.AppComponentsBreadcrumbsIntegration.n(appComponentsBreadcrumbsIntegration, value);
    }
}
