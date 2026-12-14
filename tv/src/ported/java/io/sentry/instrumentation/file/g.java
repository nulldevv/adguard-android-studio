package io.sentry.instrumentation.file;

/** R8$$SyntheticClass */
public final class g implements io.sentry.instrumentation.file.a$a {
    public final io.sentry.instrumentation.file.h a;
    public final java.util.concurrent.atomic.AtomicInteger b;

    public g(io.sentry.instrumentation.file.h item, java.util.concurrent.atomic.AtomicInteger atomicInteger) {
        this.a = item;
        this.b = atomicInteger;
    }

    public final Object call() {
        io.sentry.instrumentation.file.h item = this.a;
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.b;
        Integer integer = io.sentry.instrumentation.file.h.m(item, atomicInteger);
        return integer;
    }
}
