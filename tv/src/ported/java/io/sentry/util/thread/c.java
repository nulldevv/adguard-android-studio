package io.sentry.util.thread;

/** NoOpMainThreadChecker.java */
public final class c implements io.sentry.util.thread.a {
    public static final io.sentry.util.thread.c a;

    static {
        io.sentry.util.thread.c item = new io.sentry.util.thread.c();
        a = item;
    }

    public c() {}

    public static io.sentry.util.thread.c b() {
        return io.sentry.util.thread.c.a;
    }

    public boolean a() {
        return false;
    }
}
