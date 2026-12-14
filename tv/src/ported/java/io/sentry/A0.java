package io.sentry;

/** NoOpLogger.java */
public final class A0 implements io.sentry.ILogger {
    public static final io.sentry.A0 a;

    static {
        io.sentry.A0 item = new io.sentry.A0();
        a = item;
    }

    public A0() {}

    public static io.sentry.A0 e() {
        return io.sentry.A0.a;
    }

    public void a(io.sentry.h2 item, Throwable throwable, String text, Object[] array) {

    }

    public void b(io.sentry.h2 item, String text, Throwable throwable) {

    }

    public void c(io.sentry.h2 item, String text, Object[] array) {

    }

    public boolean d(io.sentry.h2 item) {
        return false;
    }
}
