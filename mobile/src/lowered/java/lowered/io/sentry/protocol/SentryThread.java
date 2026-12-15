package lowered.io.sentry.protocol;

/** SentryThread.java (io.sentry.protocol.x) */
public final class SentryThread {
    /** Ljava/lang/Long; */
    public Object e;
    /** Ljava/lang/Integer; */
    public Object i;
    public String j;
    public String k;
    /** Ljava/lang/Boolean; */
    public Object l;
    /** Ljava/lang/Boolean; */
    public Object m;
    /** Ljava/lang/Boolean; */
    public Object n;
    /** Ljava/lang/Boolean; */
    public Object o;
    /** Lio/sentry/protocol/w; */
    public Object p;
    /** Ljava/util/Map; */
    public Object q;
    /** Ljava/util/Map; */
    public Object r;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lio/sentry/protocol/x;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/x;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/x;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/x;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/x;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).l = arg2;
        return arg2;
    }

    /** f(Lio/sentry/protocol/x;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).m = arg2;
        return arg2;
    }

    /** g(Lio/sentry/protocol/x;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).n = arg2;
        return arg2;
    }

    /** h(Lio/sentry/protocol/x;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).o = arg2;
        return arg2;
    }

    /** i(Lio/sentry/protocol/x;Lio/sentry/protocol/w;)Lio/sentry/protocol/w; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).p = arg2;
        return arg2;
    }

    /** j(Lio/sentry/protocol/x;Ljava/util/Map;)Ljava/util/Map; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) arg1).q = arg2;
        return arg2;
    }

    /** A(Ljava/util/Map;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).r = arg1;
        return;
    }

    /** k()Ljava/util/Map; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryThread) self).q;
        return o0;
    }

    /** l()Ljava/lang/Long; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryThread) self).e;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryThread) self).j;
        return o0;
    }

    /** n()Lio/sentry/protocol/w; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryThread) self).p;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryThread) self).m;
        return o0;
    }

    /** p()Ljava/lang/Boolean; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.SentryThread) self).o;
        return o0;
    }

    /** q(Ljava/lang/Boolean;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).l = arg1;
        return;
    }

    /** r(Ljava/lang/Boolean;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).m = arg1;
        return;
    }

    /** s(Ljava/lang/Boolean;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).n = arg1;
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
                    o0 = ((api.io.sentry.protocol.SentryThread) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).e;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "priority";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).i;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "state";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "crashed";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).l;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "current";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).m;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).n;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "daemon";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).n;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 14:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).o;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = "main";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).o;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 16:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).p;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = "stacktrace";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).p;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 18:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).q;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o0 = "held_locks";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.SentryThread) self).q;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 20:
                    o0 = ((api.io.sentry.protocol.SentryThread) self).r;
                    if (o0 == null) { block = 24; continue; }
                case 21:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 22:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.SentryThread) self).r;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 22; continue;
                case 24:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }

    /** t(Ljava/util/Map;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).q = arg1;
        return;
    }

    /** u(Ljava/lang/Long;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).e = arg1;
        return;
    }

    /** v(Ljava/lang/Boolean;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).o = arg1;
        return;
    }

    /** w(Ljava/lang/String;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).j = arg1;
        return;
    }

    /** x(Ljava/lang/Integer;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).i = arg1;
        return;
    }

    /** y(Lio/sentry/protocol/w;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).p = arg1;
        return;
    }

    /** z(Ljava/lang/String;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.SentryThread) self).k = arg1;
        return;
    }
}
