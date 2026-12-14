package io.sentry.android.core.performance;

/** TimeSpan.java */
public class f implements Comparable {
    public String e;
    public long i;
    public long j;
    public long k;
    public long l;

    public f() {}

    public int c(io.sentry.android.core.performance.f item) {
        long value = this.j;
        long value2 = item.j;
        return Long.compare(value, value2);
    }

    public int compareTo(Object object) {
        io.sentry.android.core.performance.f item = (io.sentry.android.core.performance.f) object;
        return this.c(item);
    }

    public String d() {
        return this.e;
    }

    public long e() {
        boolean flag = this.r();
        if (!flag) {
            return 0L;
        }
        long value = this.l;
        long value2 = this.k;
        return (value - value2);
    }

    public io.sentry.z1 f() {
        boolean flag = this.r();
        if (!flag) {
            return null;
        }
        long value = this.i();
        long value2 = io.sentry.j.h(value);
        io.sentry.j2 item = new io.sentry.j2(value2);
        return item;
    }

    public long i() {
        boolean flag = this.q();
        if (!flag) {
            return 0L;
        }
        long value = this.j;
        long value2 = this.e();
        return (value + value2);
    }

    public double j() {
        long value = this.i();
        double value2 = (double) value;
        return io.sentry.j.i(value2);
    }

    public io.sentry.z1 k() {
        boolean flag = this.q();
        if (!flag) {
            return null;
        }
        long value = this.l();
        long value2 = io.sentry.j.h(value);
        io.sentry.j2 item = new io.sentry.j2(value2);
        return item;
    }

    public long l() {
        return this.j;
    }

    public double m() {
        long value = this.j;
        double value2 = (double) value;
        return io.sentry.j.i(value2);
    }

    public long n() {
        return this.k;
    }

    public boolean o() {
        long value = this.k;
        int value2 = Long.compare(value, 0L);
        if (value2 != 0) {
            return false;
        }
        return true;
    }

    public boolean p() {
        long value = this.l;
        int value2 = Long.compare(value, 0L);
        if (value2 != 0) {
            return false;
        }
        return true;
    }

    public boolean q() {
        long value = this.k;
        int value2 = Long.compare(value, 0L);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public boolean r() {
        long value = this.l;
        int value2 = Long.compare(value, 0L);
        if (value2 == 0) {
            return false;
        }
        return true;
    }

    public void s(String text) {
        this.e = text;
    }

    public void t(long value) {
        this.j = value;
    }

    public void u(long value) {
        this.k = value;
        long value2 = android.os.SystemClock.uptimeMillis();
        long value3 = this.k;
        long value4 = (value2 - value3);
        long value5 = System.currentTimeMillis();
        long value6 = (value5 - value4);
        this.j = value6;
        long value7 = System.nanoTime();
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
        long value8 = timeUnit.toNanos(value4);
        long value9 = (value7 - value8);
        this.i = value9;
    }

    public void v(long value) {
        this.l = value;
    }

    public void w() {
        long value = android.os.SystemClock.uptimeMillis();
        this.l = value;
    }
}
