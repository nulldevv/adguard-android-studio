package io.sentry;

/** R8$$SyntheticClass */
public final class T1 implements java.util.concurrent.Callable {
    public final io.sentry.Y1$a e;

    public T1(io.sentry.Y1$a item) {
        this.e = item;
    }

    public final Object call() {
        io.sentry.Y1$a item = this.e;
        byte[] array = io.sentry.Y1.b(item);
        return array;
    }
}
