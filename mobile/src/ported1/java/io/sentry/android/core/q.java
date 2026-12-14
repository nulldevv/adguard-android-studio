package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class q implements io.sentry.f1 {
    public final io.sentry.android.core.ActivityLifecycleIntegration a;
    public final io.sentry.b0 b;

    public q(io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration, io.sentry.b0 item) {
        this.a = activityLifecycleIntegration;
        this.b = item;
    }

    public final void a(io.sentry.V item) {
        io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration = this.a;
        io.sentry.b0 item2 = this.b;
        io.sentry.android.core.ActivityLifecycleIntegration.K(activityLifecycleIntegration, item2, item);
    }
}
