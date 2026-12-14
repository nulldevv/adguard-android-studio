package io.sentry.cache;

/** R8$$SyntheticClass */
public final class k implements Runnable {
    public final io.sentry.cache.q e;
    public final java.util.Map i;

    public k(io.sentry.cache.q item, java.util.Map map) {
        this.e = item;
        this.i = map;
    }

    public final void run() {
        io.sentry.cache.q item = this.e;
        java.util.Map map = this.i;
        io.sentry.cache.q.q(item, map);
    }
}
