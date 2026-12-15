package lowered.io.sentry.metrics;

/** Metric.java (io.sentry.metrics.e) */
public abstract class Metric {
    /** Lio/sentry/metrics/f; */
    public Object a;
    public String b;
    /** Lio/sentry/u0; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;

    /** e()I */
    public abstract int e();

    /** f()Ljava/lang/Iterable; */
    public abstract Object f();

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.metrics.Metric) self).b;
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.metrics.Metric) self).d;
        return o0;
    }

    /** c()Lio/sentry/metrics/f; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.metrics.Metric) self).a;
        return o0;
    }

    /** d()Lio/sentry/u0; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.metrics.Metric) self).c;
        return o0;
    }
}
