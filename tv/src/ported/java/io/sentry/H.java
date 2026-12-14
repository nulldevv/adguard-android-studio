package io.sentry;

/** R8$$SyntheticClass */
public final class H implements Runnable {
    public final io.sentry.J e;
    public final io.sentry.Y i;

    public H(io.sentry.J item, io.sentry.Y item2) {
        this.e = item;
        this.i = item2;
    }

    public final void run() {
        io.sentry.J item = this.e;
        io.sentry.Y item2 = this.i;
        io.sentry.J.a(item, item2);
    }
}
