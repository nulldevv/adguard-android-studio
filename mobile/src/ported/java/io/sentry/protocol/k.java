package io.sentry.protocol;

/** MetricSummary.java */
public final class k implements io.sentry.r0 {
    public double e;
    public double i;
    public double j;
    public int k;
    public java.util.Map l;
    public java.util.Map m;

    public k() {}

    public k(double value, double value2, double value3, int value4, java.util.Map map) {
        this.l = map;
        this.e = value;
        this.i = value2;
        this.k = value4;
        this.j = value3;
        this.m = null;
    }

    public static java.util.Map a(io.sentry.protocol.k item, java.util.Map map) {
        item.l = map;
        return map;
    }

    public void b(int value) {
        this.k = value;
    }

    public void c(double value) {
        this.i = value;
    }

    public void d(double value) {
        this.e = value;
    }

    public void e(double value) {
        this.j = value;
    }

    public void f(java.util.Map map) {
        this.m = map;
    }

    public void serialize(io.sentry.N0 item, io.sentry.ILogger iLogger) {
        item.m();
        io.sentry.N0 item2 = item.n("min");
        double value = this.e;
        item2.b(value);
        io.sentry.N0 item3 = item.n("max");
        double value2 = this.i;
        item3.b(value2);
        io.sentry.N0 item4 = item.n("sum");
        double value3 = this.j;
        item4.b(value3);
        io.sentry.N0 item5 = item.n("count");
        int value4 = this.k;
        long value5 = (long) value4;
        item5.a(value5);
        java.util.Map map = this.l;
        if (map == null) {
            item.k();
            return;
        }
        item.n("tags");
        java.util.Map map2 = this.l;
        item.g(iLogger, (Object) map2);
        item.k();
    }
}
