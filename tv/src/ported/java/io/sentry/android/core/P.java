package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class P implements Runnable {
    public final io.sentry.android.core.AppLifecycleIntegration e;

    public P(io.sentry.android.core.AppLifecycleIntegration appLifecycleIntegration) {
        this.e = appLifecycleIntegration;
    }

    public final void run() {
        io.sentry.android.core.AppLifecycleIntegration appLifecycleIntegration = this.e;
        io.sentry.android.core.AppLifecycleIntegration.i(appLifecycleIntegration);
    }
}
