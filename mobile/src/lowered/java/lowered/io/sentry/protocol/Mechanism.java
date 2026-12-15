package lowered.io.sentry.protocol;

/** Mechanism.java (io.sentry.protocol.i) */
public final class Mechanism {
    /** Ljava/lang/Thread; */
    public transient Object e;
    public String i;
    public String j;
    public String k;
    /** Ljava/lang/Boolean; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;
    /** Ljava/util/Map; */
    public Object n;
    /** Ljava/lang/Boolean; */
    public Object o;
    /** Ljava/util/Map; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.protocol.Mechanism) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/Thread;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.protocol.Mechanism) self).e = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/i;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) arg1).i = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/i;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) arg1).j = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/i;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) arg1).k = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/i;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) arg1).l = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/i;Ljava/util/Map;)Ljava/util/Map; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) arg1).m = arg2;
        return arg2;
    }

    /** f(Lio/sentry/protocol/i;Ljava/util/Map;)Ljava/util/Map; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) arg1).n = arg2;
        return arg2;
    }

    /** g(Lio/sentry/protocol/i;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) arg1).o = arg2;
        return arg2;
    }

    /** h()Ljava/lang/Boolean; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.Mechanism) self).l;
        return o0;
    }

    /** i(Ljava/lang/Boolean;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) self).l = arg1;
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) self).i = arg1;
        return;
    }

    /** k(Ljava/util/Map;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.Mechanism) self).p = arg1;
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
                    o0 = ((api.io.sentry.protocol.Mechanism) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Mechanism) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.Mechanism) self).j;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "description";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Mechanism) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.Mechanism) self).k;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "help_link";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Mechanism) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.Mechanism) self).l;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "handled";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Mechanism) self).l;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.Mechanism) self).m;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "meta";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Mechanism) self).m;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.Mechanism) self).n;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "data";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Mechanism) self).n;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.Mechanism) self).o;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "synthetic";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Mechanism) self).o;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 14:
                    o0 = ((api.io.sentry.protocol.Mechanism) self).p;
                    if (o0 == null) { block = 18; continue; }
                case 15:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 16:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.Mechanism) self).p;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 16; continue;
                case 18:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
