package lowered.io.sentry.rrweb;

/** RRWebBreadcrumbEvent.java (io.sentry.rrweb.a) */
public final class RRWebBreadcrumbEvent {
    public String j;
    public double k;
    public String l;
    public String m;
    public String n;
    /** Lio/sentry/h2; */
    public Object o;
    /** Ljava/util/Map; */
    public Object p;
    /** Ljava/util/Map; */
    public Object q;
    /** Ljava/util/Map; */
    public Object r;
    /** Ljava/util/Map; */
    public Object s;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.RRWebEventType.Custom;
        ((api.io.sentry.rrweb.RRWebEvent) self).$init(o0);
        o0 = "breadcrumb";
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).j = o0;
        return;
    }

    /** g(Lio/sentry/rrweb/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) arg1).j = arg2;
        return arg2;
    }

    /** h(Lio/sentry/rrweb/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) arg1).l = arg2;
        return arg2;
    }

    /** i(Lio/sentry/rrweb/a;D)D */
    public static double i(Object arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) arg1).k = Double.longBitsToDouble(bits1);
        return Double.longBitsToDouble(bits1);
    }

    /** j(Lio/sentry/rrweb/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) arg1).m = arg2;
        return arg2;
    }

    /** k(Lio/sentry/rrweb/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) arg1).n = arg2;
        return arg2;
    }

    /** l(Lio/sentry/rrweb/a;Lio/sentry/h2;)Lio/sentry/h2; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) arg1).o = arg2;
        return arg2;
    }

    /** m(Lio/sentry/rrweb/a;Ljava/util/Map;)Ljava/util/Map; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) arg1).p = arg2;
        return arg2;
    }

    /** n()Ljava/lang/String; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).m;
        return o0;
    }

    /** o()Ljava/util/Map; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).p;
        return o0;
    }

    /** p(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = "tag";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = "payload";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).q(arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).s;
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
                    o2 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).s;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }

    /** q(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).l;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    l1 = Double.doubleToRawLongBits(((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).k);
                    o1 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l1));
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "category";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).n;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "message";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).n;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).o;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "level";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).o;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 8:
                    o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).p;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "data";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).p;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 10:
                    o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).r;
                    if (o0 == null) { block = 14; continue; }
                case 11:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).r;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 12; continue;
                case 14:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }

    /** r(D)V */
    public static void r(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).k = Double.longBitsToDouble(bits1);
        return;
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).l = arg1;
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
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = api.io.sentry.rrweb.RRWebEvent$b.$allocate();
                    ((api.io.sentry.rrweb.RRWebEvent$b) o0).$init();
                    ((api.io.sentry.rrweb.RRWebEvent$b) o0).a(self, arg1, arg2);
                    o0 = "data";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).p(arg1, arg2);
                    o0 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).q;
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
                    o2 = ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).q;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 2; continue;
                case 4:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }

    /** t(Ljava/lang/String;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).m = arg1;
        return;
    }

    /** u(Ljava/util/Map;)V */
    public static void u(Object self, Object arg1) throws Throwable {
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
                    ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).p = arg1;
                    return;
            }
        }
    }

    /** v(Ljava/util/Map;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).s = arg1;
        return;
    }

    /** w(Lio/sentry/h2;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).o = arg1;
        return;
    }

    /** x(Ljava/lang/String;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).n = arg1;
        return;
    }

    /** y(Ljava/util/Map;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).r = arg1;
        return;
    }

    /** z(Ljava/util/Map;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.rrweb.RRWebBreadcrumbEvent) self).q = arg1;
        return;
    }
}
