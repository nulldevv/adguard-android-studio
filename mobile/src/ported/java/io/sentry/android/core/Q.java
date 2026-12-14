package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class Q implements Runnable {
    public final io.sentry.android.core.AppLifecycleIntegration e;
    public final io.sentry.O i;

    public Q(io.sentry.android.core.AppLifecycleIntegration appLifecycleIntegration, io.sentry.O item) {
        this.e = appLifecycleIntegration;
        this.i = item;
    }

    public final void run() {
        io.sentry.android.core.AppLifecycleIntegration appLifecycleIntegration = this.e;
        io.sentry.O item = this.i;
        io.sentry.android.core.AppLifecycleIntegration.f(appLifecycleIntegration, item);
    }
}
