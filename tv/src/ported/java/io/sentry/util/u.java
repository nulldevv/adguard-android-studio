package io.sentry.util;

/** SentryRandom.java */
public final class u {
    public static final io.sentry.util.u$b a;

    static {
        io.sentry.util.u$b item = new io.sentry.util.u$b((io.sentry.util.u$a) null);
        a = item;
    }

    public u() {}

    public static io.sentry.util.s a() {
        io.sentry.util.u$b item = io.sentry.util.u.a;
        Object object = ((ThreadLocal) item).get();
        return (io.sentry.util.s) object;
    }
}
