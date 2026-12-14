package io.sentry.cache;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final io.sentry.cache.q e;
    public final io.sentry.protocol.c i;

    public j(io.sentry.cache.q item, io.sentry.protocol.c item2) {
        this.e = item;
        this.i = item2;
    }

    public final void run() {
        io.sentry.cache.q item = this.e;
        io.sentry.protocol.c item2 = this.i;
        io.sentry.cache.q.p(item, item2);
    }
}
