package lowered.io.sentry.protocol;

/** Response.java (io.sentry.protocol.n) */
public final class Response {
    public String e;
    /** Ljava/util/Map; */
    public Object i;
    /** Ljava/lang/Integer; */
    public Object j;
    /** Ljava/lang/Long; */
    public Object k;
    /** Ljava/lang/Object; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lio/sentry/protocol/n;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.io.sentry.protocol.Response) arg1).e;
        ((api.io.sentry.protocol.Response) self).e = o0;
        o0 = ((api.io.sentry.protocol.Response) arg1).i;
        o0 = api.io.sentry.util.CollectionUtils.d(o0);
        ((api.io.sentry.protocol.Response) self).i = o0;
        o0 = ((api.io.sentry.protocol.Response) arg1).m;
        o0 = api.io.sentry.util.CollectionUtils.d(o0);
        ((api.io.sentry.protocol.Response) self).m = o0;
        o0 = ((api.io.sentry.protocol.Response) arg1).j;
        ((api.io.sentry.protocol.Response) self).j = o0;
        o0 = ((api.io.sentry.protocol.Response) arg1).k;
        ((api.io.sentry.protocol.Response) self).k = o0;
        arg1 = ((api.io.sentry.protocol.Response) arg1).l;
        ((api.io.sentry.protocol.Response) self).l = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/n;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Response) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/n;Ljava/util/Map;)Ljava/util/Map; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Response) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/n;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Response) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/n;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Response) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/n;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Response) arg1).l = arg2;
        return arg2;
    }

    /** f(Ljava/util/Map;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.Response) self).m = arg1;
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
                    o0 = ((api.io.sentry.protocol.Response) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "cookies";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Response) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.Response) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "headers";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Response) self).i;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.Response) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "status_code";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Response) self).j;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.Response) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "body_size";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Response) self).k;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.Response) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "data";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Response) self).l;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.Response) self).m;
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
                    o2 = ((api.io.sentry.protocol.Response) self).m;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 12; continue;
                case 14:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
