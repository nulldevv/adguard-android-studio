package io.sentry.instrumentation.file;

/** R8$$SyntheticClass */
public final class i implements io.sentry.instrumentation.file.a$a {
    public final io.sentry.instrumentation.file.l a;
    public final byte[] b;
    public final int c;
    public final int d;

    public i(io.sentry.instrumentation.file.l item, byte[] array, int value, int value2) {
        this.a = item;
        this.b = array;
        this.c = value;
        this.d = value2;
    }

    public final Object call() {
        io.sentry.instrumentation.file.l item = this.a;
        byte[] array = this.b;
        int value = this.c;
        int value2 = this.d;
        Integer integer = io.sentry.instrumentation.file.l.i(item, array, value, value2);
        return integer;
    }
}
