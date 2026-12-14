package io.sentry;

/** R8$$SyntheticClass */
public final class D1 implements java.util.concurrent.Callable {
    public final io.sentry.Z e;
    public final io.sentry.r2 i;
    public final io.sentry.a1 j;
    public final java.io.File k;
    public final io.sentry.ILogger l;
    public final boolean m;

    public D1(io.sentry.Z item, io.sentry.r2 item2, io.sentry.a1 item3, java.io.File file, io.sentry.ILogger iLogger, boolean flag) {
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = file;
        this.l = iLogger;
        this.m = flag;
    }

    public final Object call() {
        io.sentry.Z item = this.e;
        io.sentry.r2 item2 = this.i;
        io.sentry.a1 item3 = this.j;
        java.io.File file = this.k;
        io.sentry.ILogger iLogger = this.l;
        boolean flag = this.m;
        byte[] array = io.sentry.Y1.c(item, item2, item3, file, iLogger, flag);
        return array;
    }
}
