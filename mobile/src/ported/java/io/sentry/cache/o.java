package io.sentry.cache;

/** R8$$SyntheticClass */
public final class o implements Runnable {
    public final io.sentry.cache.q e;
    public final Runnable i;

    public o(io.sentry.cache.q item, Runnable runnable) {
        this.e = item;
        this.i = runnable;
    }

    public final void run() {
        io.sentry.cache.q item = this.e;
        Runnable runnable = this.i;
        io.sentry.cache.q.j(item, runnable);
    }
}
