package io.sentry;

/** SentryTracer.java */
public final class D2$c {
    public static final io.sentry.D2$c c;
    public final boolean a;
    public final io.sentry.P2 b;

    static {
        io.sentry.D2$c item = io.sentry.D2$c.d();
        c = item;
    }

    public D2$c(boolean flag, io.sentry.P2 item) {
        this.a = flag;
        this.b = item;
    }

    public static io.sentry.P2 a(io.sentry.D2$c item) {
        return item.b;
    }

    public static boolean b(io.sentry.D2$c item) {
        return item.a;
    }

    public static io.sentry.D2$c c(io.sentry.P2 item) {
        return new io.sentry.D2$c(true, item);
    }

    public static io.sentry.D2$c d() {
        return new io.sentry.D2$c(false, (io.sentry.P2) null);
    }
}
