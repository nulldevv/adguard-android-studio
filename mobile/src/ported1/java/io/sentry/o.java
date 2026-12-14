package io.sentry;

/** R8$$SyntheticClass */
public final class o implements java.io.FilenameFilter {
    public final io.sentry.p a;

    public o(io.sentry.p item) {
        this.a = item;
    }

    public final boolean accept(java.io.File file, String text) {
        io.sentry.p item = this.a;
        return io.sentry.p.b(item, file, text);
    }
}
