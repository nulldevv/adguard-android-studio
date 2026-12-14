package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class p implements Runnable {
    public final io.sentry.android.core.ActivityLifecycleIntegration e;
    public final io.sentry.a0 i;
    public final io.sentry.a0 j;

    public p(io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration, io.sentry.a0 item, io.sentry.a0 item2) {
        this.e = activityLifecycleIntegration;
        this.i = item;
        this.j = item2;
    }

    public final void run() {
        io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration = this.e;
        io.sentry.a0 item = this.i;
        io.sentry.a0 item2 = this.j;
        io.sentry.android.core.ActivityLifecycleIntegration.i(activityLifecycleIntegration, item, item2);
    }
}
