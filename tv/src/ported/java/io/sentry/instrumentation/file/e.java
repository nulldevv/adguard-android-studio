package io.sentry.instrumentation.file;

/** R8$$SyntheticClass */
public final class e implements io.sentry.instrumentation.file.a$a {
    public final io.sentry.instrumentation.file.h a;
    public final byte[] b;
    public final int c;
    public final int d;

    public e(io.sentry.instrumentation.file.h item, byte[] array, int value, int value2) {
        this.a = item;
        this.b = array;
        this.c = value;
        this.d = value2;
    }

    public final Object call() {
        io.sentry.instrumentation.file.h item = this.a;
        byte[] array = this.b;
        int value = this.c;
        int value2 = this.d;
        Integer integer = io.sentry.instrumentation.file.h.i(item, array, value, value2);
        return integer;
    }
}
