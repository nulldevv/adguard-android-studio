package io.sentry;

/** R8$$SyntheticClass */
public final class N1 implements java.util.concurrent.Callable {
    public final io.sentry.Y1$a e;

    public N1(io.sentry.Y1$a item) {
        this.e = item;
    }

    public final Object call() {
        io.sentry.Y1$a item = this.e;
        Integer integer = io.sentry.Y1.f(item);
        return integer;
    }
}
