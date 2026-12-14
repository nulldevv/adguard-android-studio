package io.sentry.util.thread;

/** MainThreadChecker.java */
public final class b implements io.sentry.util.thread.a {
    public static final long a;
    public static final io.sentry.util.thread.b b;

    static {
        Thread thread = Thread.currentThread();
        long value = thread.getId();
        a = value;
        io.sentry.util.thread.b item = new io.sentry.util.thread.b();
        b = item;
    }

    public b() {}

    public static io.sentry.util.thread.b b() {
        return io.sentry.util.thread.b.b;
    }

    public boolean a() {
        Thread thread = Thread.currentThread();
        return this.d(thread);
    }

    public boolean c(long value) {
        long value2 = io.sentry.util.thread.b.a;
        int value3 = Long.compare(value2, value);
        if (value3 != 0) {
            return false;
        }
        return true;
    }

    public boolean d(Thread thread) {
        long value = thread.getId();
        return this.c(value);
    }
}
