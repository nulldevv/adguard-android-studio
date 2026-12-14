package io.sentry;

/** R8$$SyntheticClass */
public final class H2 implements Runnable {
    public final io.sentry.O e;
    public final io.sentry.q2 i;

    public H2(io.sentry.O item, io.sentry.q2 item2) {
        this.e = item;
        this.i = item2;
    }

    public final void run() {
        io.sentry.O item = this.e;
        io.sentry.q2 item2 = this.i;
        io.sentry.ShutdownHookIntegration.m(item, item2);
    }
}
