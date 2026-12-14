package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class G implements io.sentry.android.core.c$a {
    public final io.sentry.android.core.AnrIntegration a;
    public final io.sentry.O b;
    public final io.sentry.android.core.SentryAndroidOptions c;

    public G(io.sentry.android.core.AnrIntegration anrIntegration, io.sentry.O item, io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions) {
        this.a = anrIntegration;
        this.b = item;
        this.c = sentryAndroidOptions;
    }

    public final void a(io.sentry.android.core.ApplicationNotResponding applicationNotResponding) {
        io.sentry.android.core.AnrIntegration anrIntegration = this.a;
        io.sentry.O item = this.b;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.c;
        io.sentry.android.core.AnrIntegration.f(anrIntegration, item, sentryAndroidOptions, applicationNotResponding);
    }
}
