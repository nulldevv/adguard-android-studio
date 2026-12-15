package lowered.io.sentry.protocol;

/** User.java (io.sentry.protocol.B) */
public final class User {
    public String e;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    /** Lio/sentry/protocol/f; */
    public Object n;
    /** Ljava/util/Map; */
    public Object o;
    /** Ljava/util/Map; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lio/sentry/protocol/B;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.io.sentry.protocol.User) arg1).e;
        ((api.io.sentry.protocol.User) self).e = o0;
        o0 = ((api.io.sentry.protocol.User) arg1).j;
        ((api.io.sentry.protocol.User) self).j = o0;
        o0 = ((api.io.sentry.protocol.User) arg1).i;
        ((api.io.sentry.protocol.User) self).i = o0;
        o0 = ((api.io.sentry.protocol.User) arg1).l;
        ((api.io.sentry.protocol.User) self).l = o0;
        o0 = ((api.io.sentry.protocol.User) arg1).k;
        ((api.io.sentry.protocol.User) self).k = o0;
        o0 = ((api.io.sentry.protocol.User) arg1).m;
        ((api.io.sentry.protocol.User) self).m = o0;
        o0 = ((api.io.sentry.protocol.User) arg1).n;
        ((api.io.sentry.protocol.User) self).n = o0;
        o0 = ((api.io.sentry.protocol.User) arg1).o;
        o0 = api.io.sentry.util.CollectionUtils.d(o0);
        ((api.io.sentry.protocol.User) self).o = o0;
        arg1 = ((api.io.sentry.protocol.User) arg1).p;
        arg1 = api.io.sentry.util.CollectionUtils.d(arg1);
        ((api.io.sentry.protocol.User) self).p = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/B;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.User) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/B;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.User) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/B;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.User) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/B;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.User) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/B;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.User) arg1).l = arg2;
        return arg2;
    }

    /** f(Lio/sentry/protocol/B;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.User) arg1).m = arg2;
        return arg2;
    }

    /** g(Lio/sentry/protocol/B;Lio/sentry/protocol/f;)Lio/sentry/protocol/f; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.User) arg1).n = arg2;
        return arg2;
    }

    /** h(Lio/sentry/protocol/B;)Ljava/util/Map; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.protocol.User) arg1).o;
        return arg1;
    }

    /** i(Lio/sentry/protocol/B;Ljava/util/Map;)Ljava/util/Map; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.User) arg1).o = arg2;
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
                    if (arg1 == null) { block = 13; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.protocol.User.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.User.class);
                    o2 = ((api.io.sentry.protocol.User) self).e;
                    o3 = ((api.io.sentry.protocol.User) arg1).e;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 11; continue; }
                case 6:
                    o2 = ((api.io.sentry.protocol.User) self).i;
                    o3 = ((api.io.sentry.protocol.User) arg1).i;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.io.sentry.protocol.User) self).j;
                    o3 = ((api.io.sentry.protocol.User) arg1).j;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 11; continue; }
                case 8:
                    o2 = ((api.io.sentry.protocol.User) self).k;
                    o3 = ((api.io.sentry.protocol.User) arg1).k;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.io.sentry.protocol.User) self).l;
                    arg1 = ((api.io.sentry.protocol.User) arg1).l;
                    iA1 = api.io.sentry.util.Objects.a(o2, arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i1;
                case 12:
                    return i0;
                case 13:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.protocol.User) self).e;
        o1 = ((api.io.sentry.protocol.User) self).i;
        o2 = ((api.io.sentry.protocol.User) self).j;
        o3 = ((api.io.sentry.protocol.User) self).k;
        o4 = ((api.io.sentry.protocol.User) self).l;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** j()Ljava/util/Map; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.User) self).o;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.User) self).i;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.User) self).l;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.User) self).k;
        return o0;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.User) self).i = arg1;
        return;
    }

    /** o(Ljava/lang/String;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.User) self).l = arg1;
        return;
    }

    /** p(Ljava/util/Map;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.User) self).p = arg1;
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
                    o0 = ((api.io.sentry.protocol.User) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "email";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.User) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.User) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.User) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.User) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "username";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.User) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.User) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "segment";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.User) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.User) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "ip_address";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.User) self).l;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.User) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.User) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.User) self).n;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "geo";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o0 = ((api.io.sentry.protocol.User) self).n;
                    ((api.io.sentry.protocol.Geo) o0).serialize(arg1, arg2);
                case 14:
                    o0 = ((api.io.sentry.protocol.User) self).o;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = "data";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.User) self).o;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 16:
                    o0 = ((api.io.sentry.protocol.User) self).p;
                    if (o0 == null) { block = 20; continue; }
                case 17:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 18:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.User) self).p;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 18; continue;
                case 20:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
