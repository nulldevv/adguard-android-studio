package lowered.io.sentry.protocol;

/** Message.java (io.sentry.protocol.j) */
public final class Message {
    public String e;
    public String i;
    /** Ljava/util/List; */
    public Object j;
    /** Ljava/util/Map; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/protocol/j;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Message) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/j;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Message) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/j;Ljava/util/List;)Ljava/util/List; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Message) arg1).j = arg2;
        return arg2;
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.Message) self).e = arg1;
        return;
    }

    /** e(Ljava/util/Map;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.Message) self).k = arg1;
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
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = ((api.io.sentry.protocol.Message) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "formatted";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Message) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.Message) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "message";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Message) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.Message) self).j;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = "params";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Message) self).j;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 7:
                    o0 = ((api.io.sentry.protocol.Message) self).k;
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.Message) self).k;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 9; continue;
                case 11:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
