package io.sentry;

/** R8$$SyntheticClass */
public final class G1 implements java.util.concurrent.Callable {
    public final java.io.File e;
    public final long i;
    public final io.sentry.V0 j;
    public final io.sentry.Z k;

    public G1(java.io.File file, long value, io.sentry.V0 item, io.sentry.Z item2) {
        this.e = file;
        this.i = value;
        this.j = item;
        this.k = item2;
    }

    public final Object call() {
        java.io.File file = this.e;
        long value = this.i;
        io.sentry.V0 item = this.j;
        io.sentry.Z item2 = this.k;
        byte[] array = io.sentry.Y1.l(file, value, item, item2);
        return array;
    }
}
