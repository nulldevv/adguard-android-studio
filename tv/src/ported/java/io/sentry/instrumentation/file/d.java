package io.sentry.instrumentation.file;

/** R8$$SyntheticClass */
public final class d implements io.sentry.instrumentation.file.a$a {
    public final io.sentry.instrumentation.file.h a;
    public final long b;

    public d(io.sentry.instrumentation.file.h item, long value) {
        this.a = item;
        this.b = value;
    }

    public final Object call() {
        io.sentry.instrumentation.file.h item = this.a;
        long value = this.b;
        Long item2 = io.sentry.instrumentation.file.h.o(item, value);
        return item2;
    }
}
