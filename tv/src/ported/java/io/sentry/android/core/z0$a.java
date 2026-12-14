package io.sentry.android.core;

/** SpanFrameMetricsCollector.java */
public class z0$a implements Comparable {
    public final long e;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final long n;

    public z0$a(long value) {
        this(value, value, 0L, 0L, false, false, 0L);
    }

    public z0$a(long value, long value2, long value3, long value4, boolean flag, boolean flag2, long value5) {
        this.e = value;
        this.i = value2;
        this.j = value3;
        this.k = value4;
        this.l = flag;
        this.m = flag2;
        this.n = value5;
    }

    public static long d(io.sentry.android.core.z0$a item) {
        return item.e;
    }

    public static long e(io.sentry.android.core.z0$a item) {
        return item.i;
    }

    public static long f(io.sentry.android.core.z0$a item) {
        return item.j;
    }

    public static long g(io.sentry.android.core.z0$a item) {
        return item.k;
    }

    public static boolean i(io.sentry.android.core.z0$a item) {
        return item.l;
    }

    public static boolean j(io.sentry.android.core.z0$a item) {
        return item.m;
    }

    public static long k(io.sentry.android.core.z0$a item) {
        return item.n;
    }

    public int compareTo(Object object) {
        io.sentry.android.core.z0$a item = (io.sentry.android.core.z0$a) object;
        return this.l(item);
    }

    public int l(io.sentry.android.core.z0$a item) {
        long value = this.i;
        long value2 = item.i;
        return Long.compare(value, value2);
    }
}
