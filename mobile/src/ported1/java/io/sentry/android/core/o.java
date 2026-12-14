package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class o implements io.sentry.Z2 {
    public final io.sentry.android.core.ActivityLifecycleIntegration a;
    public final java.lang.ref.WeakReference b;
    public final String c;

    public o(io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration, java.lang.ref.WeakReference weakReference, String text) {
        this.a = activityLifecycleIntegration;
        this.b = weakReference;
        this.c = text;
    }

    public final void a(io.sentry.b0 item) {
        io.sentry.android.core.ActivityLifecycleIntegration activityLifecycleIntegration = this.a;
        java.lang.ref.WeakReference weakReference = this.b;
        String text = this.c;
        io.sentry.android.core.ActivityLifecycleIntegration.N(activityLifecycleIntegration, weakReference, text, item);
    }
}
