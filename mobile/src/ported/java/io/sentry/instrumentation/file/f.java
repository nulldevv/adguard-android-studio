package io.sentry.instrumentation.file;

/** R8$$SyntheticClass */
public final class f implements io.sentry.instrumentation.file.a$a {
    public final io.sentry.instrumentation.file.h a;
    public final byte[] b;

    public f(io.sentry.instrumentation.file.h item, byte[] array) {
        this.a = item;
        this.b = array;
    }

    public final Object call() {
        io.sentry.instrumentation.file.h item = this.a;
        byte[] array = this.b;
        Integer integer = io.sentry.instrumentation.file.h.f(item, array);
        return integer;
    }
}
