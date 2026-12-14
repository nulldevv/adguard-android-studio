package io.sentry.instrumentation.file;

/** R8$$SyntheticClass */
public final class k implements io.sentry.instrumentation.file.a$a {
    public final io.sentry.instrumentation.file.l a;
    public final byte[] b;

    public k(io.sentry.instrumentation.file.l item, byte[] array) {
        this.a = item;
        this.b = array;
    }

    public final Object call() {
        io.sentry.instrumentation.file.l item = this.a;
        byte[] array = this.b;
        Integer integer = io.sentry.instrumentation.file.l.f(item, array);
        return integer;
    }
}
