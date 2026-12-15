package lowered.io.sentry;

/** SpanContext.java (io.sentry.L2) */
public final class SpanContext {
    /** Lio/sentry/protocol/r; */
    public Object e;
    /** Lio/sentry/N2; */
    public Object i;
    /** Lio/sentry/N2; */
    public Object j;
    /** Lio/sentry/X2; */
    public transient Object k;
    public String l;
    public String m;
    /** Lio/sentry/P2; */
    public Object n;
    /** Ljava/util/Map; */
    public Object o;
    public String p;
    /** Ljava/util/Map; */
    public Object q;

    /** <init>(Lio/sentry/L2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.SpanContext) self).o = o0;
                    o0 = "manual";
                    ((api.io.sentry.SpanContext) self).p = o0;
                    o0 = ((api.io.sentry.SpanContext) arg1).e;
                    ((api.io.sentry.SpanContext) self).e = o0;
                    o0 = ((api.io.sentry.SpanContext) arg1).i;
                    ((api.io.sentry.SpanContext) self).i = o0;
                    o0 = ((api.io.sentry.SpanContext) arg1).j;
                    ((api.io.sentry.SpanContext) self).j = o0;
                    o0 = ((api.io.sentry.SpanContext) arg1).k;
                    ((api.io.sentry.SpanContext) self).k = o0;
                    o0 = ((api.io.sentry.SpanContext) arg1).l;
                    ((api.io.sentry.SpanContext) self).l = o0;
                    o0 = ((api.io.sentry.SpanContext) arg1).m;
                    ((api.io.sentry.SpanContext) self).m = o0;
                    o0 = ((api.io.sentry.SpanContext) arg1).n;
                    ((api.io.sentry.SpanContext) self).n = o0;
                    arg1 = ((api.io.sentry.SpanContext) arg1).o;
                    arg1 = api.io.sentry.util.CollectionUtils.d(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.SpanContext) self).o = arg1;
                case 2:
                    return;
            }
        }
    }

    /** <init>(Lio/sentry/protocol/r;Lio/sentry/N2;Lio/sentry/N2;Ljava/lang/String;Ljava/lang/String;Lio/sentry/X2;Lio/sentry/P2;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.io.sentry.SpanContext) self).o = o0;
        o0 = "manual";
        ((api.io.sentry.SpanContext) self).p = o0;
        o0 = "traceId is required";
        arg1 = api.io.sentry.util.Objects.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.SentryId.class);
        ((api.io.sentry.SpanContext) self).e = arg1;
        arg1 = "spanId is required";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SpanId.class);
        ((api.io.sentry.SpanContext) self).i = arg1;
        arg1 = "operation is required";
        arg1 = api.io.sentry.util.Objects.c(arg4, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.io.sentry.SpanContext) self).l = arg1;
        ((api.io.sentry.SpanContext) self).j = arg3;
        ((api.io.sentry.SpanContext) self).k = arg6;
        ((api.io.sentry.SpanContext) self).m = arg5;
        ((api.io.sentry.SpanContext) self).n = arg7;
        ((api.io.sentry.SpanContext) self).p = arg8;
        return;
    }

    /** <init>(Lio/sentry/protocol/r;Lio/sentry/N2;Ljava/lang/String;Lio/sentry/N2;Lio/sentry/X2;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0, i7 = 0;
        i7 = 0;
        o7 = null;
        o8 = "manual";
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg4;
        o4 = arg3;
        o6 = arg5;
        ((api.io.sentry.SpanContext) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0, i5 = 0;
        o1 = api.io.sentry.protocol.SentryId.$allocate();
        ((api.io.sentry.protocol.SentryId) o1).$init();
        o2 = api.io.sentry.SpanId.$allocate();
        ((api.io.sentry.SpanId) o2).$init();
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = self;
        o3 = arg1;
        ((api.io.sentry.SpanContext) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).m;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).l;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).p;
        return o0;
    }

    /** d()Lio/sentry/N2; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).j;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SpanContext) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.TracesSamplingDecision) o0).b();
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.io.sentry.SpanContext ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SpanContext.class);
                    o1 = ((api.io.sentry.SpanContext) self).e;
                    o3 = ((api.io.sentry.SpanContext) arg1).e;
                    i1 = ((api.io.sentry.protocol.SentryId) o1).$equals(o3);
                    if (i1 == 0) { block = 11; continue; }
                case 5:
                    o1 = ((api.io.sentry.SpanContext) self).i;
                    o3 = ((api.io.sentry.SpanContext) arg1).i;
                    i1 = ((api.io.sentry.SpanId) o1).$equals(o3);
                    if (i1 == 0) { block = 11; continue; }
                case 6:
                    o1 = ((api.io.sentry.SpanContext) self).j;
                    o3 = ((api.io.sentry.SpanContext) arg1).j;
                    i1 = api.io.sentry.util.Objects.a(o1, o3);
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    o1 = ((api.io.sentry.SpanContext) self).l;
                    o3 = ((api.io.sentry.SpanContext) arg1).l;
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    o1 = ((api.io.sentry.SpanContext) self).m;
                    o3 = ((api.io.sentry.SpanContext) arg1).m;
                    i1 = api.io.sentry.util.Objects.a(o1, o3);
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.io.sentry.SpanContext) self).n;
                    arg1 = ((api.io.sentry.SpanContext) arg1).n;
                    if (o1 != arg1) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i2;
                case 12:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/Boolean; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SpanContext) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.TracesSamplingDecision) o0).d();
                    return o0;
            }
        }
    }

    /** g()Lio/sentry/X2; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).k;
        return o0;
    }

    /** h()Lio/sentry/N2; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).i;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.SpanContext) self).e;
        o1 = ((api.io.sentry.SpanContext) self).i;
        o2 = ((api.io.sentry.SpanContext) self).j;
        o3 = ((api.io.sentry.SpanContext) self).l;
        o4 = ((api.io.sentry.SpanContext) self).m;
        o5 = ((api.io.sentry.SpanContext) self).n;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** i()Lio/sentry/P2; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).n;
        return o0;
    }

    /** j()Ljava/util/Map; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).o;
        return o0;
    }

    /** k()Lio/sentry/protocol/r; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SpanContext) self).e;
        return o0;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SpanContext) self).m = arg1;
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SpanContext) self).p = arg1;
        return;
    }

    /** n(Lio/sentry/X2;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SpanContext) self).k = arg1;
        return;
    }

    /** o(Lio/sentry/P2;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SpanContext) self).n = arg1;
        return;
    }

    /** p(Ljava/util/Map;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SpanContext) self).q = arg1;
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
                    o0 = "trace_id";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o0 = ((api.io.sentry.SpanContext) self).e;
                    ((api.io.sentry.protocol.SentryId) o0).serialize(arg1, arg2);
                    o0 = "span_id";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o0 = ((api.io.sentry.SpanContext) self).i;
                    ((api.io.sentry.SpanId) o0).serialize(arg1, arg2);
                    o0 = ((api.io.sentry.SpanContext) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "parent_span_id";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o0 = ((api.io.sentry.SpanContext) self).j;
                    ((api.io.sentry.SpanId) o0).serialize(arg1, arg2);
                case 2:
                    o0 = "op";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SpanContext) self).l;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                    o0 = ((api.io.sentry.SpanContext) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "description";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SpanContext) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.SpanContext) self).n;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "status";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SpanContext) self).n;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 6:
                    o0 = ((api.io.sentry.SpanContext) self).p;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "origin";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SpanContext) self).p;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 8:
                    o0 = ((api.io.sentry.SpanContext) self).o;
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o0 = "tags";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SpanContext) self).o;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 10:
                    o0 = ((api.io.sentry.SpanContext) self).q;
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
                    o2 = ((api.io.sentry.SpanContext) self).q;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 12; continue;
                case 14:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
