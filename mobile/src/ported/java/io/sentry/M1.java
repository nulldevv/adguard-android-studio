package io.sentry;

/** R8$$SyntheticClass */
public final class M1 implements java.util.concurrent.Callable {
    public final io.sentry.Z e;
    public final io.sentry.clientreport.c i;

    public M1(io.sentry.Z item, io.sentry.clientreport.c item2) {
        this.e = item;
        this.i = item2;
    }

    public final Object call() {
        io.sentry.Z item = this.e;
        io.sentry.clientreport.c item2 = this.i;
        byte[] array = io.sentry.Y1.d(item, item2);
        return array;
    }
}
