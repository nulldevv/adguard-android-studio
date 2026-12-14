package io.sentry.cache;

/** R8$$SyntheticClass */
public final class l implements Runnable {
    public final io.sentry.cache.q e;
    public final java.util.Collection i;

    public l(io.sentry.cache.q item, java.util.Collection collection) {
        this.e = item;
        this.i = collection;
    }

    public final void run() {
        io.sentry.cache.q item = this.e;
        java.util.Collection collection = this.i;
        io.sentry.cache.q.r(item, collection);
    }
}
