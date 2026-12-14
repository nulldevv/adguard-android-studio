package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class s implements Runnable {
    public final io.sentry.android.core.internal.util.u e;
    public final io.sentry.ILogger i;

    public s(io.sentry.android.core.internal.util.u item, io.sentry.ILogger iLogger) {
        this.e = item;
        this.i = iLogger;
    }

    public final void run() {
        io.sentry.android.core.internal.util.u item = this.e;
        io.sentry.ILogger iLogger = this.i;
        io.sentry.android.core.internal.util.u.a(item, iLogger);
    }
}
