package io.sentry.cache;

/** R8$$SyntheticClass */
public final class p implements Runnable {
    public final io.sentry.cache.q e;
    public final io.sentry.L2 i;
    public final io.sentry.V j;

    public p(io.sentry.cache.q item, io.sentry.L2 item2, io.sentry.V item3) {
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final void run() {
        io.sentry.cache.q item = this.e;
        io.sentry.L2 item2 = this.i;
        io.sentry.V item3 = this.j;
        io.sentry.cache.q.k(item, item2, item3);
    }
}
