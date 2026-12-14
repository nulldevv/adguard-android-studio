package lowered.io.sentry.protocol;

/** io.sentry.protocol.f */
public final class f {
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

    /** a(Lio/sentry/protocol/f;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.f) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/f;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.f) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/f;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.f) arg1).j = arg2;
        return arg2;
    }

    /** d(Ljava/util/Map;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.f) self).k = arg1;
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
                    ((api.io.sentry.N0) arg1).l();
                    o0 = ((api.io.sentry.protocol.f) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "city";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.f) self).e;
                    ((api.io.sentry.N0) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.f) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "country_code";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.f) self).i;
                    ((api.io.sentry.N0) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.f) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "region";
                    o0 = ((api.io.sentry.N0) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.f) self).j;
                    ((api.io.sentry.N0) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.f) self).k;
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
                    o2 = ((api.io.sentry.protocol.f) self).k;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.N0) arg1).n(o1);
                    ((api.io.sentry.N0) arg1).g(arg2, o2);
                    block = 8; continue;
                case 10:
                    ((api.io.sentry.N0) arg1).j();
                    return;
            }
        }
    }
}
