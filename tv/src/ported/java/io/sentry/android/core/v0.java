package io.sentry.android.core;

/** SentryFrameMetrics.java */
public final class v0 {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;

    public v0() {}

    public void a(long value, long value2, boolean flag, boolean flag2) {
        long value3 = this.e;
        long value4 = (value3 + value);
        this.e = value4;
        if (!flag2) {
            if (!flag) {
                return;
            }
            long value5 = this.c;
            long value6 = (value5 + value2);
            this.c = value6;
            int value7 = this.a;
            int value8 = (value7 + 1);
            this.a = value8;
            return;
        }
        long value9 = this.d;
        long value10 = (value9 + value2);
        this.d = value10;
        int value11 = this.b;
        int value12 = (value11 + 1);
        this.b = value12;
    }

    public int b() {
        return this.b;
    }

    public long c() {
        return this.d;
    }

    public int d() {
        return this.a;
    }

    public long e() {
        return this.c;
    }

    public int f() {
        int value = this.a;
        int value2 = this.b;
        return (value + value2);
    }

    public long g() {
        return this.e;
    }
}
