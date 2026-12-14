package io.sentry;

/** R8$$SyntheticClass */
public final class J1 implements java.util.concurrent.Callable {
    public final io.sentry.Z e;
    public final io.sentry.u1 i;

    public J1(io.sentry.Z item, io.sentry.u1 item2) {
        this.e = item;
        this.i = item2;
    }

    public final Object call() {
        io.sentry.Z item = this.e;
        io.sentry.u1 item2 = this.i;
        byte[] array = io.sentry.Y1.k(item, item2);
        return array;
    }
}
