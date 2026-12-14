package io.sentry.cache;

/** R8$$SyntheticClass */
public final class n implements Runnable {
    public final io.sentry.cache.q e;
    public final String i;

    public n(io.sentry.cache.q item, String text) {
        this.e = item;
        this.i = text;
    }

    public final void run() {
        io.sentry.cache.q item = this.e;
        String text = this.i;
        io.sentry.cache.q.o(item, text);
    }
}
