package io.sentry.android.core.internal.util;

/** AndroidMainThreadChecker.java */
public final class c implements io.sentry.util.thread.a {
    public static final io.sentry.android.core.internal.util.c a;

    static {
        io.sentry.android.core.internal.util.c item = new io.sentry.android.core.internal.util.c();
        a = item;
    }

    public c() {}

    public static io.sentry.android.core.internal.util.c b() {
        return io.sentry.android.core.internal.util.c.a;
    }

    public boolean a() {
        Thread thread = Thread.currentThread();
        return this.e(thread);
    }

    public boolean c(long value) {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        Thread thread = looper.getThread();
        long value2 = thread.getId();
        int value3 = Long.compare(value2, value);
        if (value3 != 0) {
            return false;
        }
        return true;
    }

    public boolean d(io.sentry.protocol.x item) {
        Long item2 = item.l();
        if (item2 == null) {
            return false;
        }
        long value = item2.longValue();
        boolean flag = this.c(value);
        if (!flag) {
            return false;
        }
        return true;
    }

    public boolean e(Thread thread) {
        long value = thread.getId();
        return this.c(value);
    }
}
