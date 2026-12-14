package io.sentry;

/** R8$$SyntheticClass */
public final class X1 implements java.util.concurrent.Callable {
    public final io.sentry.b e;
    public final long i;
    public final io.sentry.Z j;
    public final io.sentry.ILogger k;

    public X1(io.sentry.b item, long value, io.sentry.Z item2, io.sentry.ILogger iLogger) {
        this.e = item;
        this.i = value;
        this.j = item2;
        this.k = iLogger;
    }

    public final Object call() {
        io.sentry.b item = this.e;
        long value = this.i;
        io.sentry.Z item2 = this.j;
        io.sentry.ILogger iLogger = this.k;
        byte[] array = io.sentry.Y1.i(item, value, item2, iLogger);
        return array;
    }
}
