package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class m implements io.sentry.f1 {
    public final io.sentry.android.core.ActivityLifecycleIntegration a;
    public final io.sentry.b0 b;

    public m(io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration, io.sentry.b0 item) {
        this.a = activityLifecycleIntegration;
        this.b = item;
    }

    public final void a(io.sentry.V item) {
        io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration = this.a;
        io.sentry.b0 item2 = this.b;
        io.sentry.android.core.ActivityLifecycleIntegration.n(activityLifecycleIntegration, item2, item);
    }
}
