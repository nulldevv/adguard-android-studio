package lowered.io.sentry.protocol;

/** SentryRuntime.java (io.sentry.protocol.t) */
public final class SentryRuntime {
    public String e;
    public String i;
    public String j;
    /** Ljava/util/Map; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lio/sentry/protocol/t;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.io.sentry.protocol.SentryRuntime) arg1).e;
        ((api.io.sentry.protocol.SentryRuntime) self).e = o0;
        o0 = ((api.io.sentry.protocol.SentryRuntime) arg1).i;
        ((api.io.sentry.protocol.SentryRuntime) self).i = o0;
        o0 = ((api.io.sentry.protocol.SentryRuntime) arg1).j;
        ((api.io.sentry.protocol.SentryRuntime) self).j = o0;
        arg1 = ((api.io.sentry.protocol.SentryRuntime) arg1).k;
        arg1 = api.io.sentry.util.CollectionUtils.d(arg1);
        ((api.io.sentry.protocol.SentryRuntime) self).k = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/t;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryRuntime) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/t;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryRuntime) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/t;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryRuntime) arg1).j = arg2;
        return arg2;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryRuntime) self).e;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryRuntime) self).i;
        return o0;
    }

    /** f(Ljava/lang/String;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryRuntime) self).e = arg1;
        return;
    }

    /** g(Ljava/util/Map;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryRuntime) self).k = arg1;
        return;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryRuntime) self).i = arg1;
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
                    o0 = ((api.io.sentry.protocol.SentryRuntime) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryRuntime) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.SentryRuntime) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "version";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryRuntime) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.SentryRuntime) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "raw_description";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryRuntime) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.SentryRuntime) self).k;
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
                    o2 = ((api.io.sentry.protocol.SentryRuntime) self).k;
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
