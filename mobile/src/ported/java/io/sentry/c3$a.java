package io.sentry;

/** UncaughtExceptionHandler.java */
public final class c3$a implements io.sentry.c3 {
    public static final io.sentry.c3$a a;

    static {
        io.sentry.c3$a item = new io.sentry.c3$a();
        a = item;
    }

    public c3$a() {}

    public static io.sentry.c3 c() {
        io.sentry.c3$a item = io.sentry.c3$a.a;
        return item;
    }

    public void a(java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
    }

    public java.lang.Thread.UncaughtExceptionHandler b() {
        return Thread.getDefaultUncaughtExceptionHandler();
    }
}
