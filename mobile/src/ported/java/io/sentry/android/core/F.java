package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class F implements Runnable {
    public final io.sentry.android.core.AnrIntegration e;
    public final io.sentry.O i;
    public final io.sentry.android.core.SentryAndroidOptions j;

    public F(io.sentry.android.core.AnrIntegration anrIntegration, io.sentry.O item, io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions) {
        this.e = anrIntegration;
        this.i = item;
        this.j = sentryAndroidOptions;
    }

    public final void run() {
        io.sentry.android.core.AnrIntegration anrIntegration = this.e;
        io.sentry.O item = this.i;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.j;
        io.sentry.android.core.AnrIntegration.i(anrIntegration, item, sentryAndroidOptions);
    }
}
