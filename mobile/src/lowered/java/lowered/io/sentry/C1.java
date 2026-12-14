package lowered.io.sentry;

/** io.sentry.C1 */
public final class C1 {
    /** Lio/sentry/protocol/r; */
    public Object e;
    /** Lio/sentry/protocol/p; */
    public Object i;
    /** Lio/sentry/V2; */
    public Object j;
    /** Ljava/util/Date; */
    public Object k;
    /** Ljava/util/Map; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.protocol.r.$allocate();
        ((api.io.sentry.protocol.r) o0).$init();
        ((api.io.sentry.C1) self).$init(o0);
        return;
    }

    /** <init>(Lio/sentry/protocol/r;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.C1) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/protocol/r;Lio/sentry/protocol/p;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.C1) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lio/sentry/protocol/r;Lio/sentry/protocol/p;Lio/sentry/V2;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.C1) self).e = arg1;
        ((api.io.sentry.C1) self).i = arg2;
        ((api.io.sentry.C1) self).j = arg3;
        return;
    }

    /** a()Lio/sentry/protocol/r; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.C1) self).e;
        return o0;
    }

    /** b()Lio/sentry/protocol/p; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.C1) self).i;
        return o0;
    }

    /** c()Lio/sentry/V2; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.C1) self).j;
        return o0;
    }

    /** d(Ljava/util/Date;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.C1) self).k = arg1;
        return;
    }

    /** e(Ljava/util/Map;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.C1) self).l = arg1;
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
                    ((api.io.sentry.N0) arg1).m();
                    o0 = ((api.io.sentry.C1) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "event_id";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.C1) self).e;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 2:
                    o0 = ((api.io.sentry.C1) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "sdk";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.C1) self).i;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 4:
                    o0 = ((api.io.sentry.C1) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "trace";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.C1) self).j;
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 6:
                    o0 = ((api.io.sentry.C1) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "sent_at";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.C1) self).k;
                    o1 = api.io.sentry.j.g(o1);
                    ((api.io.sentry.N0) o0).g(arg2, o1);
                case 8:
                    o0 = ((api.io.sentry.C1) self).l;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.C1) self).l;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.N0) arg1).n(o1);
                    ((api.io.sentry.N0) arg1).g(arg2, o2);
                    block = 10; continue;
                case 12:
                    ((api.io.sentry.N0) arg1).k();
                    return;
            }
        }
    }
}
