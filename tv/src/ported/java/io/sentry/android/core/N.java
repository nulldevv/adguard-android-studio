package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class N implements Runnable {
    public final io.sentry.android.core.AppComponentsBreadcrumbsIntegration e;
    public final long i;
    public final android.content.res.Configuration j;

    public N(io.sentry.android.core.AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration, long value, android.content.res.Configuration configuration) {
        this.e = appComponentsBreadcrumbsIntegration;
        this.i = value;
        this.j = configuration;
    }

    public final void run() {
        io.sentry.android.core.AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = this.e;
        long value = this.i;
        android.content.res.Configuration configuration = this.j;
        io.sentry.android.core.AppComponentsBreadcrumbsIntegration.f(appComponentsBreadcrumbsIntegration, value, configuration);
    }
}
