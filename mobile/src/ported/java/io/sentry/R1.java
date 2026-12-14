package io.sentry;

/** R8$$SyntheticClass */
public final class R1 implements java.util.concurrent.Callable {
    public final io.sentry.Z e;
    public final io.sentry.F2 i;

    public R1(io.sentry.Z item, io.sentry.F2 item2) {
        this.e = item;
        this.i = item2;
    }

    public final Object call() {
        io.sentry.Z item = this.e;
        io.sentry.F2 item2 = this.i;
        byte[] array = io.sentry.Y1.q(item, item2);
        return array;
    }
}
