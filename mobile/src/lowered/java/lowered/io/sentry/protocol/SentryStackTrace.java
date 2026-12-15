package lowered.io.sentry.protocol;

/** SentryStackTrace.java (io.sentry.protocol.w) */
public final class SentryStackTrace {
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/Map; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.protocol.SentryStackTrace) self).e = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/w;Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryStackTrace) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/w;Ljava/util/Map;)Ljava/util/Map; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryStackTrace) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/w;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryStackTrace) arg1).j = arg2;
        return arg2;
    }

    /** d()Ljava/util/List; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryStackTrace) self).e;
        return o0;
    }

    /** e(Ljava/lang/Boolean;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryStackTrace) self).j = arg1;
        return;
    }

    /** f(Ljava/util/Map;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryStackTrace) self).k = arg1;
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
                    o0 = ((api.io.sentry.protocol.SentryStackTrace) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "frames";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryStackTrace) self).e;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.SentryStackTrace) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "registers";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryStackTrace) self).i;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.SentryStackTrace) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "snapshot";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryStackTrace) self).j;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.SentryStackTrace) self).k;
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
                    o2 = ((api.io.sentry.protocol.SentryStackTrace) self).k;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 8; continue;
                case 10:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
