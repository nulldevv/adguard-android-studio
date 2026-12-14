package io.sentry;

/** NoOpSentryExecutorService.java */
public final class F0 implements io.sentry.Y {
    public static final io.sentry.F0 a;

    static {
        io.sentry.F0 item = new io.sentry.F0();
        a = item;
    }

    public F0() {}

    public static Object c() {
        return io.sentry.F0.g();
    }

    public static Object d() {
        return io.sentry.F0.f();
    }

    public static io.sentry.Y e() {
        io.sentry.F0 item = io.sentry.F0.a;
        return item;
    }

    public static Object f() {
        return null;
    }

    public static Object g() {
        return null;
    }

    public void a(long value) {

    }

    public java.util.concurrent.Future b(Runnable runnable, long value) {
        io.sentry.D0 item = new io.sentry.D0();
        java.util.concurrent.FutureTask futureTask = new java.util.concurrent.FutureTask((java.util.concurrent.Callable) item);
        return futureTask;
    }

    public boolean isClosed() {
        return false;
    }

    public java.util.concurrent.Future submit(Runnable runnable) {
        io.sentry.E0 item = new io.sentry.E0();
        java.util.concurrent.FutureTask futureTask = new java.util.concurrent.FutureTask((java.util.concurrent.Callable) item);
        return futureTask;
    }
}
