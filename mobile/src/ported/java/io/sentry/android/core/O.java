package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class O implements Runnable {
    public final io.sentry.android.core.AppComponentsBreadcrumbsIntegration e;
    public final long i;
    public final int j;

    public O(io.sentry.android.core.AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration, long value, int value2) {
        this.e = appComponentsBreadcrumbsIntegration;
        this.i = value;
        this.j = value2;
    }

    public final void run() {
        io.sentry.android.core.AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = this.e;
        long value = this.i;
        int value2 = this.j;
        io.sentry.android.core.AppComponentsBreadcrumbsIntegration.i(appComponentsBreadcrumbsIntegration, value, value2);
    }
}
