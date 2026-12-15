package lowered.io.sentry.protocol;

/** App.java (io.sentry.protocol.a) */
public final class App {
    public String e;
    /** Ljava/util/Date; */
    public Object i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    /** Ljava/util/Map; */
    public Object o;
    /** Ljava/util/List; */
    public Object p;
    public String q;
    /** Ljava/lang/Boolean; */
    public Object r;
    /** Ljava/util/Map; */
    public Object s;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lio/sentry/protocol/a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.io.sentry.protocol.App) arg1).n;
        ((api.io.sentry.protocol.App) self).n = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).e;
        ((api.io.sentry.protocol.App) self).e = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).l;
        ((api.io.sentry.protocol.App) self).l = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).i;
        ((api.io.sentry.protocol.App) self).i = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).m;
        ((api.io.sentry.protocol.App) self).m = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).k;
        ((api.io.sentry.protocol.App) self).k = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).j;
        ((api.io.sentry.protocol.App) self).j = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).o;
        o0 = api.io.sentry.util.CollectionUtils.d(o0);
        ((api.io.sentry.protocol.App) self).o = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).r;
        ((api.io.sentry.protocol.App) self).r = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).p;
        o0 = api.io.sentry.util.CollectionUtils.c(o0);
        ((api.io.sentry.protocol.App) self).p = o0;
        o0 = ((api.io.sentry.protocol.App) arg1).q;
        ((api.io.sentry.protocol.App) self).q = o0;
        arg1 = ((api.io.sentry.protocol.App) arg1).s;
        arg1 = api.io.sentry.util.CollectionUtils.d(arg1);
        ((api.io.sentry.protocol.App) self).s = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/a;Ljava/util/Date;)Ljava/util/Date; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).l = arg2;
        return arg2;
    }

    /** f(Lio/sentry/protocol/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).m = arg2;
        return arg2;
    }

    /** g(Lio/sentry/protocol/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).n = arg2;
        return arg2;
    }

    /** h(Lio/sentry/protocol/a;Ljava/util/Map;)Ljava/util/Map; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).o = arg2;
        return arg2;
    }

    /** i(Lio/sentry/protocol/a;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).r = arg2;
        return arg2;
    }

    /** j(Lio/sentry/protocol/a;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.App) arg1).q = arg2;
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
                    if (arg1 == null) { block = 19; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.protocol.App.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 19; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.App.class);
                    o2 = ((api.io.sentry.protocol.App) self).e;
                    o3 = ((api.io.sentry.protocol.App) arg1).e;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 6:
                    o2 = ((api.io.sentry.protocol.App) self).i;
                    o3 = ((api.io.sentry.protocol.App) arg1).i;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 7:
                    o2 = ((api.io.sentry.protocol.App) self).j;
                    o3 = ((api.io.sentry.protocol.App) arg1).j;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 8:
                    o2 = ((api.io.sentry.protocol.App) self).k;
                    o3 = ((api.io.sentry.protocol.App) arg1).k;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 9:
                    o2 = ((api.io.sentry.protocol.App) self).l;
                    o3 = ((api.io.sentry.protocol.App) arg1).l;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 10:
                    o2 = ((api.io.sentry.protocol.App) self).m;
                    o3 = ((api.io.sentry.protocol.App) arg1).m;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 11:
                    o2 = ((api.io.sentry.protocol.App) self).n;
                    o3 = ((api.io.sentry.protocol.App) arg1).n;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 12:
                    o2 = ((api.io.sentry.protocol.App) self).o;
                    o3 = ((api.io.sentry.protocol.App) arg1).o;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 13:
                    o2 = ((api.io.sentry.protocol.App) self).r;
                    o3 = ((api.io.sentry.protocol.App) arg1).r;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 14:
                    o2 = ((api.io.sentry.protocol.App) self).p;
                    o3 = ((api.io.sentry.protocol.App) arg1).p;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 17; continue; }
                case 15:
                    o2 = ((api.io.sentry.protocol.App) self).q;
                    arg1 = ((api.io.sentry.protocol.App) arg1).q;
                    iA1 = api.io.sentry.util.Objects.a(o2, arg1);
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i0 = i1;
                case 18:
                    return i0;
                case 19:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.protocol.App) self).e;
        o1 = ((api.io.sentry.protocol.App) self).i;
        o2 = ((api.io.sentry.protocol.App) self).j;
        o3 = ((api.io.sentry.protocol.App) self).k;
        o4 = ((api.io.sentry.protocol.App) self).l;
        o5 = ((api.io.sentry.protocol.App) self).m;
        o6 = ((api.io.sentry.protocol.App) self).n;
        o7 = ((api.io.sentry.protocol.App) self).o;
        o8 = ((api.io.sentry.protocol.App) self).r;
        o9 = ((api.io.sentry.protocol.App) self).p;
        o10 = ((api.io.sentry.protocol.App) self).q;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o6, (api.java.lang.Object) o7, (api.java.lang.Object) o8, (api.java.lang.Object) o9, (api.java.lang.Object) o10};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.App) self).r;
        return o0;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).n = arg1;
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).e = arg1;
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).l = arg1;
        return;
    }

    /** o(Ljava/util/Date;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).i = arg1;
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).m = arg1;
        return;
    }

    /** q(Ljava/lang/Boolean;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).r = arg1;
        return;
    }

    /** r(Ljava/util/Map;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).o = arg1;
        return;
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).q = arg1;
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
                    o0 = ((api.io.sentry.protocol.App) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "app_identifier";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.App) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "app_start_time";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).i;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.App) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "device_app_hash";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.App) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "build_type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.App) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "app_name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).l;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.App) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "app_version";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.App) self).n;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "app_build";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).n;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 14:
                    o0 = ((api.io.sentry.protocol.App) self).o;
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o0 = "permissions";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).o;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 17:
                    o0 = ((api.io.sentry.protocol.App) self).r;
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    o0 = "in_foreground";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).r;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 19:
                    o0 = ((api.io.sentry.protocol.App) self).p;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o0 = "view_names";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).p;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 21:
                    o0 = ((api.io.sentry.protocol.App) self).q;
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    o0 = "start_type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.App) self).q;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 23:
                    o0 = ((api.io.sentry.protocol.App) self).s;
                    if (o0 == null) { block = 27; continue; }
                case 24:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 25:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.App) self).s;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 25; continue;
                case 27:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }

    /** t(Ljava/util/Map;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).s = arg1;
        return;
    }

    /** u(Ljava/util/List;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.App) self).p = arg1;
        return;
    }
}
