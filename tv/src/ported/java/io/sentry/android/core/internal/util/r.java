package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class r implements java.lang.Thread.UncaughtExceptionHandler {
    public final io.sentry.ILogger e;

    public r(io.sentry.ILogger iLogger) {
        this.e = iLogger;
    }

    public final void uncaughtException(Thread thread, Throwable throwable) {
        io.sentry.ILogger iLogger = this.e;
        io.sentry.android.core.internal.util.u.b(iLogger, thread, throwable);
    }
}
