package io.sentry;

/** R8$$SyntheticClass */
public final class U1 implements java.util.concurrent.Callable {
    public final io.sentry.metrics.a e;

    public U1(io.sentry.metrics.a item) {
        this.e = item;
    }

    public final Object call() {
        io.sentry.metrics.a item = this.e;
        byte[] array = io.sentry.Y1.o(item);
        return array;
    }
}
