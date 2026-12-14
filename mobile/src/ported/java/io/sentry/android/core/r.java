package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class r implements io.sentry.e1$c {
    public final io.sentry.android.core.ActivityLifecycleIntegration a;
    public final io.sentry.V b;
    public final io.sentry.b0 c;

    public r(io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration, io.sentry.V item, io.sentry.b0 item2) {
        this.a = activityLifecycleIntegration;
        this.b = item;
        this.c = item2;
    }

    public final void a(io.sentry.b0 item) {
        io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration = this.a;
        io.sentry.V item2 = this.b;
        io.sentry.b0 item3 = this.c;
        io.sentry.android.core.ActivityLifecycleIntegration.p(activityLifecycleIntegration, item2, item3, item);
    }
}
