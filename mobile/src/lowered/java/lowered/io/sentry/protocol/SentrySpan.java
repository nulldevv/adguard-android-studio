package lowered.io.sentry.protocol;

/** SentrySpan.java (io.sentry.protocol.u) */
public final class SentrySpan {
    /** Ljava/lang/Double; */
    public Object e;
    /** Ljava/lang/Double; */
    public Object i;
    /** Lio/sentry/protocol/r; */
    public Object j;
    /** Lio/sentry/N2; */
    public Object k;
    /** Lio/sentry/N2; */
    public Object l;
    public String m;
    public String n;
    /** Lio/sentry/P2; */
    public Object o;
    public String p;
    /** Ljava/util/Map; */
    public Object q;
    /** Ljava/util/Map; */
    public Object r;
    /** Ljava/util/Map; */
    public Object s;
    /** Ljava/util/Map; */
    public Object t;
    /** Ljava/util/Map; */
    public Object u;

    /** <init>(Lio/sentry/K2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Span) arg1).z();
        ((api.io.sentry.protocol.SentrySpan) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/K2;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = "span is required";
                    api.io.sentry.util.Objects.c(arg1, o0);
                    o0 = ((api.io.sentry.Span) arg1).getDescription();
                    ((api.io.sentry.protocol.SentrySpan) self).n = o0;
                    o0 = ((api.io.sentry.Span) arg1).D();
                    ((api.io.sentry.protocol.SentrySpan) self).m = o0;
                    o0 = ((api.io.sentry.Span) arg1).I();
                    ((api.io.sentry.protocol.SentrySpan) self).k = o0;
                    o0 = ((api.io.sentry.Span) arg1).F();
                    ((api.io.sentry.protocol.SentrySpan) self).l = o0;
                    o0 = ((api.io.sentry.Span) arg1).K();
                    ((api.io.sentry.protocol.SentrySpan) self).j = o0;
                    o0 = ((api.io.sentry.Span) arg1).r();
                    ((api.io.sentry.protocol.SentrySpan) self).o = o0;
                    o0 = ((api.io.sentry.Span) arg1).q();
                    o0 = ((api.io.sentry.SpanContext) o0).c();
                    ((api.io.sentry.protocol.SentrySpan) self).p = o0;
                    o0 = ((api.io.sentry.Span) arg1).J();
                    o0 = api.io.sentry.util.CollectionUtils.d(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                case 3:
                    ((api.io.sentry.protocol.SentrySpan) self).q = o0;
                    o0 = ((api.io.sentry.Span) arg1).C();
                    o0 = api.io.sentry.util.CollectionUtils.d(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                case 6:
                    ((api.io.sentry.protocol.SentrySpan) self).s = o0;
                    o0 = ((api.io.sentry.Span) arg1).s();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = o1;
                    block = 9; continue;
                case 8:
                    o0 = ((api.io.sentry.Span) arg1).x();
                    o2 = ((api.io.sentry.Span) arg1).s();
                    l2 = ((api.io.sentry.SentryDate) o0).i(o2);
                    l2 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.l(l2));
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                case 9:
                    ((api.io.sentry.protocol.SentrySpan) self).i = o0;
                    o0 = ((api.io.sentry.Span) arg1).x();
                    l2 = ((api.io.sentry.SentryDate) o0).j();
                    l2 = Double.doubleToRawLongBits(api.io.sentry.DateUtils.l(l2));
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l2));
                    ((api.io.sentry.protocol.SentrySpan) self).e = o0;
                    ((api.io.sentry.protocol.SentrySpan) self).r = arg2;
                    arg1 = ((api.io.sentry.Span) arg1).B();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.io.sentry.metrics.LocalMetricsAggregator) arg1).a();
                    ((api.io.sentry.protocol.SentrySpan) self).t = arg1;
                    block = 12; continue;
                case 11:
                    ((api.io.sentry.protocol.SentrySpan) self).t = o1;
                case 12:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Double;Ljava/lang/Double;Lio/sentry/protocol/r;Lio/sentry/N2;Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/P2;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.protocol.SentrySpan) self).e = arg1;
        ((api.io.sentry.protocol.SentrySpan) self).i = arg2;
        ((api.io.sentry.protocol.SentrySpan) self).j = arg3;
        ((api.io.sentry.protocol.SentrySpan) self).k = arg4;
        ((api.io.sentry.protocol.SentrySpan) self).l = arg5;
        ((api.io.sentry.protocol.SentrySpan) self).m = arg6;
        ((api.io.sentry.protocol.SentrySpan) self).n = arg7;
        ((api.io.sentry.protocol.SentrySpan) self).o = arg8;
        ((api.io.sentry.protocol.SentrySpan) self).p = arg9;
        ((api.io.sentry.protocol.SentrySpan) self).q = arg10;
        ((api.io.sentry.protocol.SentrySpan) self).s = arg11;
        ((api.io.sentry.protocol.SentrySpan) self).t = arg12;
        ((api.io.sentry.protocol.SentrySpan) self).r = arg13;
        return;
    }

    /** a(Ljava/lang/Double;)Ljava/math/BigDecimal; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.java.lang.Double) arg1).doubleValue());
        arg1 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l0));
        i0 = 6;
        o1 = api.java.math.RoundingMode.DOWN;
        arg1 = ((api.java.math.BigDecimal) arg1).setScale(i0, o1);
        return arg1;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentrySpan) self).r;
        return o0;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentrySpan) self).s;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentrySpan) self).m;
        return o0;
    }

    /** e()Lio/sentry/N2; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentrySpan) self).k;
        return o0;
    }

    /** f()Ljava/lang/Double; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentrySpan) self).e;
        return o0;
    }

    /** g()Ljava/lang/Double; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentrySpan) self).i;
        return o0;
    }

    /** h(Ljava/util/Map;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentrySpan) self).r = arg1;
        return;
    }

    /** i(Ljava/util/Map;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentrySpan) self).u = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = "start_timestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).e;
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).a(o1);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).i;
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).a(o1);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 2:
                    o0 = "trace_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).j;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "span_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).k;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "parent_span_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).l;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 4:
                    o0 = "op";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).n;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "description";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).n;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).o;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "status";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).o;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).p;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "origin";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).p;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).q;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = "tags";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).q;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).r;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "data";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).r;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 14:
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).s;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = "measurements";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).s;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 16:
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).t;
                    if (o0 == null) { block = 19; continue; }
                case 17:
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    o0 = "_metrics_summary";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentrySpan) self).t;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 19:
                    o0 = ((api.io.sentry.protocol.SentrySpan) self).u;
                    if (o0 == null) { block = 23; continue; }
                case 20:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 21:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.SentrySpan) self).u;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 21; continue;
                case 23:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
