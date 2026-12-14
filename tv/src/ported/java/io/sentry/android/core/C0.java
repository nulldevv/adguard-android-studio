package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class C0 implements Runnable {
    public final io.sentry.android.core.TempSensorBreadcrumbsIntegration e;
    public final io.sentry.q2 i;

    public C0(io.sentry.android.core.TempSensorBreadcrumbsIntegration tempSensorBreadcrumbsIntegration, io.sentry.q2 item) {
        this.e = tempSensorBreadcrumbsIntegration;
        this.i = item;
    }

    public final void run() {
        io.sentry.android.core.TempSensorBreadcrumbsIntegration tempSensorBreadcrumbsIntegration = this.e;
        io.sentry.q2 item = this.i;
        io.sentry.android.core.TempSensorBreadcrumbsIntegration.f(tempSensorBreadcrumbsIntegration, item);
    }
}
