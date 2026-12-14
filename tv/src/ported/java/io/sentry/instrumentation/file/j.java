package io.sentry.instrumentation.file;

/** R8$$SyntheticClass */
public final class j implements io.sentry.instrumentation.file.a$a {
    public final io.sentry.instrumentation.file.l a;
    public final int b;

    public j(io.sentry.instrumentation.file.l item, int value) {
        this.a = item;
        this.b = value;
    }

    public final Object call() {
        io.sentry.instrumentation.file.l item = this.a;
        int value = this.b;
        Integer integer = io.sentry.instrumentation.file.l.m(item, value);
        return integer;
    }
}
