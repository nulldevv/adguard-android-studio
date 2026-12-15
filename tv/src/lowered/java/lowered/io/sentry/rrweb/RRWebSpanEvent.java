package lowered.io.sentry.rrweb;

/** RRWebSpanEvent.java (io.sentry.rrweb.h) */
public final class RRWebSpanEvent {
    public String j;
    public String k;
    public String l;
    public double m;
    public double n;
    /** Ljava/util/Map; */
    public Object o;
    /** Ljava/util/Map; */
    public Object p;
    /** Ljava/util/Map; */
    public Object q;
    /** Ljava/util/Map; */
    public Object r;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebEventType.Custom;
        ((api.io.sentry.rrweb.RRWebEvent) self).$init(o0);
        o0 = "performanceSpan";
        ((api.io.sentry.rrweb.RRWebSpanEvent) self).j = o0;
        return;
    }

    /** g(Lio/sentry/rrweb/h;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) arg1).j = arg2;
        return arg2;
    }

    /** h(Lio/sentry/rrweb/h;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) arg1).k = arg2;
        return arg2;
    }

    /** i(Lio/sentry/rrweb/h;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) arg1).l = arg2;
        return arg2;
    }

    /** j(Lio/sentry/rrweb/h;D)D */
    public static double j(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        ((api.io.sentry.rrweb.RRWebSpanEvent) arg1).m = Double.longBitsToDouble(bits1);
        return Double.longBitsToDouble(bits1);
    }

    /** k(Lio/sentry/rrweb/h;D)D */
    public static double k(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        ((api.io.sentry.rrweb.RRWebSpanEvent) arg1).n = Double.longBitsToDouble(bits1);
        return Double.longBitsToDouble(bits1);
    }

    /** l(Lio/sentry/rrweb/h;Ljava/util/Map;)Ljava/util/Map; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) arg1).o = arg2;
        return arg2;
    }

    /** m(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "tag";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "payload";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.rrweb.RRWebSpanEvent) self).n(arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).r;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).r;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }

    /** n(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "op";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).l;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "description";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).l;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = "startTimestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    l1 = Double.doubleToRawLongBits(((api.io.sentry.rrweb.RRWebSpanEvent) self).m);
                    o1 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "endTimestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    l1 = Double.doubleToRawLongBits(((api.io.sentry.rrweb.RRWebSpanEvent) self).n);
                    o1 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).o;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "data";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).o;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 6:
                    o0 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).q;
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).q;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 8; continue;
                case 10:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }

    /** o(Ljava/util/Map;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    ((api.io.sentry.rrweb.RRWebSpanEvent) self).o = arg1;
                    return;
            }
        }
    }

    /** p(Ljava/util/Map;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) self).r = arg1;
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) self).l = arg1;
        return;
    }

    /** r(D)V */
    public static void r(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.io.sentry.rrweb.RRWebSpanEvent) self).n = Double.longBitsToDouble(bits1);
        return;
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) self).k = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = api.io.sentry.rrweb.RRWebEvent$b.$allocate();
                    ((api.io.sentry.rrweb.RRWebEvent$b) o0).$init();
                    ((api.io.sentry.rrweb.RRWebEvent$b) o0).a(self, arg1, arg2);
                    o0 = "data";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.rrweb.RRWebSpanEvent) self).m(arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).p;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.rrweb.RRWebSpanEvent) self).p;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }

    /** t(Ljava/util/Map;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) self).q = arg1;
        return;
    }

    /** u(D)V */
    public static void u(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.io.sentry.rrweb.RRWebSpanEvent) self).m = Double.longBitsToDouble(bits1);
        return;
    }

    /** v(Ljava/util/Map;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebSpanEvent) self).p = arg1;
        return;
    }
}
