package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class p0 implements Runnable {
    public final io.sentry.android.core.SendCachedEnvelopeIntegration e;
    public final io.sentry.android.core.SentryAndroidOptions i;
    public final io.sentry.O j;

    public p0(io.sentry.android.core.SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration, io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions, io.sentry.O item) {
        this.e = sendCachedEnvelopeIntegration;
        this.i = sentryAndroidOptions;
        this.j = item;
    }

    public final void run() {
        io.sentry.android.core.SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration = this.e;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.i;
        io.sentry.O item = this.j;
        io.sentry.android.core.SendCachedEnvelopeIntegration.f(sendCachedEnvelopeIntegration, sentryAndroidOptions, item);
    }
}
