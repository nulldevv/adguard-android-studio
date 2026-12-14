package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class r implements Runnable {
    public final io.sentry.android.core.internal.util.t e;
    public final io.sentry.ILogger i;

    public r(io.sentry.android.core.internal.util.t item, io.sentry.ILogger iLogger) {
        this.e = item;
        this.i = iLogger;
    }

    public final void run() {
        io.sentry.android.core.internal.util.t item = this.e;
        io.sentry.ILogger iLogger = this.i;
        io.sentry.android.core.internal.util.t.a(item, iLogger);
    }
}
