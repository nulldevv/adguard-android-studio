package io.sentry.transport;

/** CurrentDateProvider.java */
public final class n implements io.sentry.transport.p {
    public static final io.sentry.transport.p a;

    static {
        io.sentry.transport.n item = new io.sentry.transport.n();
        a = item;
    }

    public n() {}

    public static io.sentry.transport.p b() {
        return io.sentry.transport.n.a;
    }

    public final long a() {
        return System.currentTimeMillis();
    }
}
