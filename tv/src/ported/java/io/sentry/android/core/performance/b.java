package io.sentry.android.core.performance;

/** ActivityLifecycleTimeSpan.java */
public class b implements Comparable {
    public final io.sentry.android.core.performance.f e;
    public final io.sentry.android.core.performance.f i;

    public b() {
        io.sentry.android.core.performance.f item = new io.sentry.android.core.performance.f();
        this.e = item;
        io.sentry.android.core.performance.f item2 = new io.sentry.android.core.performance.f();
        this.i = item2;
    }

    public int compareTo(Object object) {
        io.sentry.android.core.performance.b item = (io.sentry.android.core.performance.b) object;
        return this.d(item);
    }

    public int d(io.sentry.android.core.performance.b item) {
        io.sentry.android.core.performance.f item2 = this.e;
        long value = item2.n();
        io.sentry.android.core.performance.f item3 = item.e;
        long value2 = item3.n();
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return value3;
        }
        io.sentry.android.core.performance.f item4 = this.i;
        long value4 = item4.n();
        io.sentry.android.core.performance.f item5 = item.i;
        long value5 = item5.n();
        return Long.compare(value4, value5);
    }

    public final io.sentry.android.core.performance.f e() {
        return this.e;
    }

    public final io.sentry.android.core.performance.f f() {
        return this.i;
    }
}
