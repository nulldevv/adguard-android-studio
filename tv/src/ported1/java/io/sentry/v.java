package io.sentry;

/** R8$$SyntheticClass */
public final class v implements io.sentry.util.j$a {
    public final io.sentry.x a;
    public final java.io.File b;

    public v(io.sentry.x item, java.io.File file) {
        this.a = item;
        this.b = file;
    }

    public final void accept(Object object) {
        io.sentry.x item = this.a;
        java.io.File file = this.b;
        io.sentry.hints.k item2 = (io.sentry.hints.k) object;
        io.sentry.x.h(item, file, item2);
    }
}
