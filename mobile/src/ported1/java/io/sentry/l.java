package io.sentry;

/** R8$$SyntheticClass */
public final class l implements Runnable {
    public final io.sentry.m e;
    public final io.sentry.b0 i;

    public l(io.sentry.m item, io.sentry.b0 item2) {
        this.e = item;
        this.i = item2;
    }

    public final void run() {
        io.sentry.m item = this.e;
        io.sentry.b0 item2 = this.i;
        io.sentry.m.e(item, item2);
    }
}
