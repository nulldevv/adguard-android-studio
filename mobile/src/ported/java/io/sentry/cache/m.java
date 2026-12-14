package io.sentry.cache;

/** R8$$SyntheticClass */
public final class m implements Runnable {
    public final io.sentry.cache.q e;
    public final io.sentry.protocol.r i;

    public m(io.sentry.cache.q item, io.sentry.protocol.r item2) {
        this.e = item;
        this.i = item2;
    }

    public final void run() {
        io.sentry.cache.q item = this.e;
        io.sentry.protocol.r item2 = this.i;
        io.sentry.cache.q.m(item, item2);
    }
}
