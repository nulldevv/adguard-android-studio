package lowered.io.sentry.metrics;

/** GaugeMetric.java (io.sentry.metrics.b) */
public final class GaugeMetric {
    public double e;
    public double f;
    public double g;
    public double h;
    public int i;

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = 5;
        return i0;
    }

    /** f()Ljava/lang/Iterable; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L;
        l0 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) self).e);
        o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
        l1 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) self).f);
        o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
        l2 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) self).g);
        o2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
        l3 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) self).h);
        o3 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l3));
        i4 = ((api.io.sentry.metrics.GaugeMetric) self).i;
        o4 = api.java.lang.Integer.valueOf(i4);
        i5 = 5;
        o5 = new api.java.lang.Number[i5];
        i6 = 0;
        o6 = null;
        ((Object[]) o5)[i6] = o0;
        i0 = 1;
        ((Object[]) o5)[i0] = o1;
        i0 = 2;
        ((Object[]) o5)[i0] = o2;
        i0 = 3;
        ((Object[]) o5)[i0] = o3;
        i0 = 4;
        ((Object[]) o5)[i0] = o4;
        o0 = api.java.util.Arrays.asList(o5);
        return o0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.metrics.GaugeMetric) self).i;
        return i0;
    }

    /** h()D */
    public static double h(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) self).g);
        return Double.longBitsToDouble(l0);
    }

    /** i()D */
    public static double i(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) self).f);
        return Double.longBitsToDouble(l0);
    }

    /** j()D */
    public static double j(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.io.sentry.metrics.GaugeMetric) self).h);
        return Double.longBitsToDouble(l0);
    }
}
