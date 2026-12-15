package lowered.io.sentry.protocol;

/** SentryException.java (io.sentry.protocol.q) */
public final class SentryException {
    public String e;
    public String i;
    public String j;
    /** Ljava/lang/Long; */
    public Object k;
    /** Lio/sentry/protocol/w; */
    public Object l;
    /** Lio/sentry/protocol/i; */
    public Object m;
    /** Ljava/util/Map; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/protocol/q;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryException) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/q;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryException) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/q;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryException) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/q;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryException) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/q;Lio/sentry/protocol/w;)Lio/sentry/protocol/w; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryException) arg1).l = arg2;
        return arg2;
    }

    /** f(Lio/sentry/protocol/q;Lio/sentry/protocol/i;)Lio/sentry/protocol/i; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryException) arg1).m = arg2;
        return arg2;
    }

    /** g()Lio/sentry/protocol/i; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryException) self).m;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryException) self).j;
        return o0;
    }

    /** i()Lio/sentry/protocol/w; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryException) self).l;
        return o0;
    }

    /** j()Ljava/lang/Long; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryException) self).k;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryException) self).e;
        return o0;
    }

    /** l(Lio/sentry/protocol/i;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryException) self).m = arg1;
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryException) self).j = arg1;
        return;
    }

    /** n(Lio/sentry/protocol/w;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryException) self).l = arg1;
        return;
    }

    /** o(Ljava/lang/Long;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryException) self).k = arg1;
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryException) self).e = arg1;
        return;
    }

    /** q(Ljava/util/Map;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryException) self).n = arg1;
        return;
    }

    /** r(Ljava/lang/String;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryException) self).i = arg1;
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
                    o0 = ((api.io.sentry.protocol.SentryException) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryException) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.SentryException) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "value";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryException) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.SentryException) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "module";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryException) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.SentryException) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "thread_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryException) self).k;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.SentryException) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "stacktrace";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryException) self).l;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.SentryException) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "mechanism";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryException) self).m;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.SentryException) self).n;
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.SentryException) self).n;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 14; continue;
                case 16:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
