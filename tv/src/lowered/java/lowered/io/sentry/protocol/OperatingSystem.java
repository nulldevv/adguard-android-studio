package lowered.io.sentry.protocol;

/** OperatingSystem.java (io.sentry.protocol.l) */
public final class OperatingSystem {
    public String e;
    public String i;
    public String j;
    public String k;
    public String l;
    /** Ljava/lang/Boolean; */
    public Object m;
    /** Ljava/util/Map; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lio/sentry/protocol/l;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.io.sentry.protocol.OperatingSystem) arg1).e;
        ((api.io.sentry.protocol.OperatingSystem) self).e = o0;
        o0 = ((api.io.sentry.protocol.OperatingSystem) arg1).i;
        ((api.io.sentry.protocol.OperatingSystem) self).i = o0;
        o0 = ((api.io.sentry.protocol.OperatingSystem) arg1).j;
        ((api.io.sentry.protocol.OperatingSystem) self).j = o0;
        o0 = ((api.io.sentry.protocol.OperatingSystem) arg1).k;
        ((api.io.sentry.protocol.OperatingSystem) self).k = o0;
        o0 = ((api.io.sentry.protocol.OperatingSystem) arg1).l;
        ((api.io.sentry.protocol.OperatingSystem) self).l = o0;
        o0 = ((api.io.sentry.protocol.OperatingSystem) arg1).m;
        ((api.io.sentry.protocol.OperatingSystem) self).m = o0;
        arg1 = ((api.io.sentry.protocol.OperatingSystem) arg1).n;
        arg1 = api.io.sentry.util.CollectionUtils.d(arg1);
        ((api.io.sentry.protocol.OperatingSystem) self).n = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/l;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/l;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/l;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/l;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/l;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) arg1).l = arg2;
        return arg2;
    }

    /** f(Lio/sentry/protocol/l;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) arg1).m = arg2;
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
                    if (arg1 == null) { block = 14; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.protocol.OperatingSystem.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.OperatingSystem.class);
                    o2 = ((api.io.sentry.protocol.OperatingSystem) self).e;
                    o3 = ((api.io.sentry.protocol.OperatingSystem) arg1).e;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 6:
                    o2 = ((api.io.sentry.protocol.OperatingSystem) self).i;
                    o3 = ((api.io.sentry.protocol.OperatingSystem) arg1).i;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 7:
                    o2 = ((api.io.sentry.protocol.OperatingSystem) self).j;
                    o3 = ((api.io.sentry.protocol.OperatingSystem) arg1).j;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 8:
                    o2 = ((api.io.sentry.protocol.OperatingSystem) self).k;
                    o3 = ((api.io.sentry.protocol.OperatingSystem) arg1).k;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    o2 = ((api.io.sentry.protocol.OperatingSystem) self).l;
                    o3 = ((api.io.sentry.protocol.OperatingSystem) arg1).l;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.io.sentry.protocol.OperatingSystem) self).m;
                    arg1 = ((api.io.sentry.protocol.OperatingSystem) arg1).m;
                    iA1 = api.io.sentry.util.Objects.a(o2, arg1);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i0 = i1;
                case 13:
                    return i0;
                case 14:
                    return i1;
            }
        }
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.OperatingSystem) self).e;
        return o0;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) self).k = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.protocol.OperatingSystem) self).e;
        o1 = ((api.io.sentry.protocol.OperatingSystem) self).i;
        o2 = ((api.io.sentry.protocol.OperatingSystem) self).j;
        o3 = ((api.io.sentry.protocol.OperatingSystem) self).k;
        o4 = ((api.io.sentry.protocol.OperatingSystem) self).l;
        o5 = ((api.io.sentry.protocol.OperatingSystem) self).m;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) self).l = arg1;
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) self).e = arg1;
        return;
    }

    /** k(Ljava/lang/Boolean;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) self).m = arg1;
        return;
    }

    /** l(Ljava/util/Map;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) self).n = arg1;
        return;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.OperatingSystem) self).i = arg1;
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
                    o0 = ((api.io.sentry.protocol.OperatingSystem) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.OperatingSystem) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.OperatingSystem) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "version";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.OperatingSystem) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.OperatingSystem) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "raw_description";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.OperatingSystem) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.OperatingSystem) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "build";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.OperatingSystem) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.OperatingSystem) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "kernel_version";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.OperatingSystem) self).l;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.OperatingSystem) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "rooted";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.OperatingSystem) self).m;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.OperatingSystem) self).n;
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
                    o2 = ((api.io.sentry.protocol.OperatingSystem) self).n;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 14; continue;
                case 16:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
