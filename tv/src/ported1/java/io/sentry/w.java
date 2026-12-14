package io.sentry;

/** R8$$SyntheticClass */
public final class w implements io.sentry.util.j$a {
    public final io.sentry.x a;
    public final Throwable b;
    public final java.io.File c;

    public w(io.sentry.x item, Throwable throwable, java.io.File file) {
        this.a = item;
        this.b = throwable;
        this.c = file;
    }

    public final void accept(Object object) {
        io.sentry.x item = this.a;
        Throwable throwable = this.b;
        java.io.File file = this.c;
        io.sentry.hints.k item2 = (io.sentry.hints.k) object;
        io.sentry.x.i(item, throwable, file, item2);
    }
}
