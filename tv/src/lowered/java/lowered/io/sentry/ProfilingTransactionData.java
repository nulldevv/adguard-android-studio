package lowered.io.sentry;

/** ProfilingTransactionData.java (io.sentry.W0) */
public final class ProfilingTransactionData {
    public String e;
    public String i;
    public String j;
    /** Ljava/lang/Long; */
    public Object k;
    /** Ljava/lang/Long; */
    public Object l;
    /** Ljava/lang/Long; */
    public Object m;
    /** Ljava/lang/Long; */
    public Object n;
    /** Ljava/util/Map; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = api.io.sentry.NoOpTransaction.y();
        l1 = 0L;
        o1 = api.java.lang.Long.valueOf(l1);
        ((api.io.sentry.ProfilingTransactionData) self).$init(o0, o1, o1);
        return;
    }

    /** <init>(Lio/sentry/b0;Ljava/lang/Long;Ljava/lang/Long;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.io.sentry.ITransaction) arg1).n();
                    o0 = ((api.io.sentry.protocol.SentryId) o0).$toString();
                    ((api.io.sentry.ProfilingTransactionData) self).e = o0;
                    o0 = ((api.io.sentry.ISpan) arg1).q();
                    o0 = ((api.io.sentry.SpanContext) o0).k();
                    o0 = ((api.io.sentry.protocol.SentryId) o0).$toString();
                    ((api.io.sentry.ProfilingTransactionData) self).i = o0;
                    o0 = ((api.io.sentry.ITransaction) arg1).getName();
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "unknown";
                    block = 3; continue;
                case 2:
                    arg1 = ((api.io.sentry.ITransaction) arg1).getName();
                case 3:
                    ((api.io.sentry.ProfilingTransactionData) self).j = arg1;
                    ((api.io.sentry.ProfilingTransactionData) self).k = arg2;
                    ((api.io.sentry.ProfilingTransactionData) self).m = arg3;
                    return;
            }
        }
    }

    /** a(Lio/sentry/W0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTransactionData) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/W0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTransactionData) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/W0;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTransactionData) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/W0;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTransactionData) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/W0;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTransactionData) arg1).l = arg2;
        return arg2;
    }

    /** f(Lio/sentry/W0;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTransactionData) arg1).m = arg2;
        return arg2;
    }

    /** g(Lio/sentry/W0;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.ProfilingTransactionData) arg1).n = arg2;
        return arg2;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 16; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.ProfilingTransactionData.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 16; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ProfilingTransactionData.class);
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).e;
                    o3 = ((api.io.sentry.ProfilingTransactionData) arg1).e;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 14; continue; }
                case 6:
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).i;
                    o3 = ((api.io.sentry.ProfilingTransactionData) arg1).i;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 14; continue; }
                case 7:
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).j;
                    o3 = ((api.io.sentry.ProfilingTransactionData) arg1).j;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 == 0) { block = 14; continue; }
                case 8:
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).k;
                    o3 = ((api.io.sentry.ProfilingTransactionData) arg1).k;
                    i2 = ((api.java.lang.Long) o2).$equals(o3);
                    if (i2 == 0) { block = 14; continue; }
                case 9:
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).m;
                    o3 = ((api.io.sentry.ProfilingTransactionData) arg1).m;
                    i2 = ((api.java.lang.Long) o2).$equals(o3);
                    if (i2 == 0) { block = 14; continue; }
                case 10:
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).n;
                    o3 = ((api.io.sentry.ProfilingTransactionData) arg1).n;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 14; continue; }
                case 11:
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).l;
                    o3 = ((api.io.sentry.ProfilingTransactionData) arg1).l;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 14; continue; }
                case 12:
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).o;
                    arg1 = ((api.io.sentry.ProfilingTransactionData) arg1).o;
                    iA1 = api.io.sentry.util.Objects.a(o2, arg1);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = i1;
                case 15:
                    return i0;
                case 16:
                    return i1;
            }
        }
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ProfilingTransactionData) self).e;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.ProfilingTransactionData) self).e;
        o1 = ((api.io.sentry.ProfilingTransactionData) self).i;
        o2 = ((api.io.sentry.ProfilingTransactionData) self).j;
        o3 = ((api.io.sentry.ProfilingTransactionData) self).k;
        o4 = ((api.io.sentry.ProfilingTransactionData) self).l;
        o5 = ((api.io.sentry.ProfilingTransactionData) self).m;
        o6 = ((api.io.sentry.ProfilingTransactionData) self).n;
        o7 = ((api.io.sentry.ProfilingTransactionData) self).o;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o6, (api.java.lang.Object) o7};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ProfilingTransactionData) self).j;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.ProfilingTransactionData) self).i;
        return o0;
    }

    /** k(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l2 = 0L, lA1 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.ProfilingTransactionData) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    l2 = ((api.java.lang.Long) arg2).longValue();
                    l0 = l0 - l2;
                    arg1 = api.java.lang.Long.valueOf(l0);
                    ((api.io.sentry.ProfilingTransactionData) self).l = arg1;
                    arg1 = ((api.io.sentry.ProfilingTransactionData) self).k;
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    lA1 = ((api.java.lang.Long) arg2).longValue();
                    l0 = l0 - lA1;
                    arg1 = api.java.lang.Long.valueOf(l0);
                    ((api.io.sentry.ProfilingTransactionData) self).k = arg1;
                    lA1 = ((api.java.lang.Long) arg3).longValue();
                    l0 = ((api.java.lang.Long) arg4).longValue();
                    lA1 = lA1 - l0;
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    ((api.io.sentry.ProfilingTransactionData) self).n = arg1;
                    arg1 = ((api.io.sentry.ProfilingTransactionData) self).m;
                    lA1 = ((api.java.lang.Long) arg1).longValue();
                    lA3 = ((api.java.lang.Long) arg4).longValue();
                    lA1 = lA1 - lA3;
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    ((api.io.sentry.ProfilingTransactionData) self).m = arg1;
                case 2:
                    return;
            }
        }
    }

    /** l(Ljava/util/Map;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.ProfilingTransactionData) self).o = arg1;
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
                    o0 = "id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTransactionData) self).e;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "trace_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTransactionData) self).i;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTransactionData) self).j;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "relative_start_ns";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTransactionData) self).k;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "relative_end_ns";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTransactionData) self).l;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "relative_cpu_start_ms";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTransactionData) self).m;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "relative_cpu_end_ms";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.ProfilingTransactionData) self).n;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.ProfilingTransactionData) self).o;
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
                    o2 = ((api.io.sentry.ProfilingTransactionData) self).o;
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
}
