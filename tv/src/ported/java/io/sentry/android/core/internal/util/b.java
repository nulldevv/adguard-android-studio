package io.sentry.android.core.internal.util;

/** AndroidCurrentDateProvider.java */
public final class b implements io.sentry.transport.p {
    public static final io.sentry.transport.p a;

    static {
        io.sentry.android.core.internal.util.b item = new io.sentry.android.core.internal.util.b();
        a = item;
    }

    public b() {}

    public static io.sentry.transport.p b() {
        return io.sentry.android.core.internal.util.b.a;
    }

    public long a() {
        return android.os.SystemClock.uptimeMillis();
    }
}
