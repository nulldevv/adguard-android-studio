package io.sentry;

/** R8$$SyntheticClass */
public final class P0 implements io.sentry.util.j$a {
    public final io.sentry.R0 a;
    public final java.io.File b;

    public P0(io.sentry.R0 item, java.io.File file) {
        this.a = item;
        this.b = file;
    }

    public final void accept(Object object) {
        io.sentry.R0 item = this.a;
        java.io.File file = this.b;
        io.sentry.hints.k item2 = (io.sentry.hints.k) object;
        io.sentry.R0.g(item, file, item2);
    }
}
