package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class r0 implements io.sentry.r1$a {
    public final io.sentry.ILogger a;
    public final android.content.Context b;
    public final io.sentry.r1$a c;

    public r0(io.sentry.ILogger iLogger, android.content.Context context, io.sentry.r1$a item) {
        this.a = iLogger;
        this.b = context;
        this.c = item;
    }

    public final void a(io.sentry.q2 item) {
        io.sentry.ILogger iLogger = this.a;
        android.content.Context context = this.b;
        io.sentry.r1$a item2 = this.c;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = (io.sentry.android.core.SentryAndroidOptions) item;
        io.sentry.android.core.t0.c(iLogger, context, item2, sentryAndroidOptions);
    }
}
