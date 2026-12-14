package io.sentry.android.core;

/** R8$$SyntheticClass */
public final class Y implements java.util.concurrent.Callable {
    public final io.sentry.android.core.Z e;
    public final io.sentry.android.core.SentryAndroidOptions i;

    public Y(io.sentry.android.core.Z item, io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions) {
        this.e = item;
        this.i = sentryAndroidOptions;
    }

    public final Object call() {
        io.sentry.android.core.Z item = this.e;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.i;
        io.sentry.android.core.a0 item2 = io.sentry.android.core.Z.a(item, sentryAndroidOptions);
        return item2;
    }
}
