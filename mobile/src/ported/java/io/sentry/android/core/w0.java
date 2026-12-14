package io.sentry.android.core;

/** SentryLogcatAdapter.java */
public final class w0 {
    public w0() {}

    public static void a(String text, io.sentry.h2 item, String text2) {
        io.sentry.android.core.w0.b(text, item, text2, (Throwable) null);
    }

    public static void b(String text, io.sentry.h2 item, String text2, Throwable throwable) {
        io.sentry.e item2 = new io.sentry.e();
        item2.m("Logcat");
        item2.p(text2);
        item2.o(item);
        if (text == null) {
            if (throwable == null) {
                io.sentry.r1.e(item2);
                return;
            }
            String text3 = throwable.getMessage();
            if (text3 == null) {
                io.sentry.r1.e(item2);
                return;
            }
            String text4 = throwable.getMessage();
            item2.n("throwable", (Object) text4);
            io.sentry.r1.e(item2);
            return;
        }
        item2.n("tag", (Object) text);
        if (throwable == null) {
            io.sentry.r1.e(item2);
            return;
        }
        String text5 = throwable.getMessage();
        if (text5 == null) {
            io.sentry.r1.e(item2);
            return;
        }
        String text6 = throwable.getMessage();
        item2.n("throwable", (Object) text6);
        io.sentry.r1.e(item2);
    }

    public static void c(String text, io.sentry.h2 item, Throwable throwable) {
        io.sentry.android.core.w0.b(text, item, (String) null, throwable);
    }

    public static int d(String text, String text2) {
        io.sentry.h2 item = io.sentry.h2.ERROR;
        io.sentry.android.core.w0.a(text, item, text2);
        return android.util.Log.e(text, text2);
    }

    public static int e(String text, String text2, Throwable throwable) {
        io.sentry.h2 item = io.sentry.h2.ERROR;
        io.sentry.android.core.w0.b(text, item, text2, throwable);
        return android.util.Log.e(text, text2, throwable);
    }

    public static int f(String text, String text2) {
        io.sentry.h2 item = io.sentry.h2.WARNING;
        io.sentry.android.core.w0.a(text, item, text2);
        return android.util.Log.w(text, text2);
    }

    public static int g(String text, String text2, Throwable throwable) {
        io.sentry.h2 item = io.sentry.h2.WARNING;
        io.sentry.android.core.w0.b(text, item, text2, throwable);
        return android.util.Log.w(text, text2, throwable);
    }

    public static int h(String text, Throwable throwable) {
        io.sentry.h2 item = io.sentry.h2.WARNING;
        io.sentry.android.core.w0.c(text, item, throwable);
        return android.util.Log.w(text, throwable);
    }

    public static int i(String text, Throwable throwable) {
        io.sentry.h2 item = io.sentry.h2.ERROR;
        io.sentry.android.core.w0.c(text, item, throwable);
        return android.util.Log.wtf(text, throwable);
    }
}
