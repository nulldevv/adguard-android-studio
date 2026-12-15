package lowered.io.sentry.protocol;

/** Gpu.java (io.sentry.protocol.g) */
public final class Gpu {
    public String e;
    /** Ljava/lang/Integer; */
    public Object i;
    public String j;
    public String k;
    /** Ljava/lang/Integer; */
    public Object l;
    public String m;
    /** Ljava/lang/Boolean; */
    public Object n;
    public String o;
    public String p;
    /** Ljava/util/Map; */
    public Object q;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lio/sentry/protocol/g;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.io.sentry.protocol.Gpu) arg1).e;
        ((api.io.sentry.protocol.Gpu) self).e = o0;
        o0 = ((api.io.sentry.protocol.Gpu) arg1).i;
        ((api.io.sentry.protocol.Gpu) self).i = o0;
        o0 = ((api.io.sentry.protocol.Gpu) arg1).j;
        ((api.io.sentry.protocol.Gpu) self).j = o0;
        o0 = ((api.io.sentry.protocol.Gpu) arg1).k;
        ((api.io.sentry.protocol.Gpu) self).k = o0;
        o0 = ((api.io.sentry.protocol.Gpu) arg1).l;
        ((api.io.sentry.protocol.Gpu) self).l = o0;
        o0 = ((api.io.sentry.protocol.Gpu) arg1).m;
        ((api.io.sentry.protocol.Gpu) self).m = o0;
        o0 = ((api.io.sentry.protocol.Gpu) arg1).n;
        ((api.io.sentry.protocol.Gpu) self).n = o0;
        o0 = ((api.io.sentry.protocol.Gpu) arg1).o;
        ((api.io.sentry.protocol.Gpu) self).o = o0;
        o0 = ((api.io.sentry.protocol.Gpu) arg1).p;
        ((api.io.sentry.protocol.Gpu) self).p = o0;
        arg1 = ((api.io.sentry.protocol.Gpu) arg1).q;
        arg1 = api.io.sentry.util.CollectionUtils.d(arg1);
        ((api.io.sentry.protocol.Gpu) self).q = arg1;
        return;
    }

    /** a(Lio/sentry/protocol/g;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/protocol/g;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/protocol/g;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/protocol/g;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/protocol/g;Ljava/lang/Integer;)Ljava/lang/Integer; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).l = arg2;
        return arg2;
    }

    /** f(Lio/sentry/protocol/g;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).m = arg2;
        return arg2;
    }

    /** g(Lio/sentry/protocol/g;Ljava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).n = arg2;
        return arg2;
    }

    /** h(Lio/sentry/protocol/g;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).o = arg2;
        return arg2;
    }

    /** i(Lio/sentry/protocol/g;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.Gpu) arg1).p = arg2;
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
                    if (arg1 == null) { block = 17; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.io.sentry.protocol.Gpu.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 17; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.protocol.Gpu.class);
                    o2 = ((api.io.sentry.protocol.Gpu) self).e;
                    o3 = ((api.io.sentry.protocol.Gpu) arg1).e;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 6:
                    o2 = ((api.io.sentry.protocol.Gpu) self).i;
                    o3 = ((api.io.sentry.protocol.Gpu) arg1).i;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 7:
                    o2 = ((api.io.sentry.protocol.Gpu) self).j;
                    o3 = ((api.io.sentry.protocol.Gpu) arg1).j;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 8:
                    o2 = ((api.io.sentry.protocol.Gpu) self).k;
                    o3 = ((api.io.sentry.protocol.Gpu) arg1).k;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 9:
                    o2 = ((api.io.sentry.protocol.Gpu) self).l;
                    o3 = ((api.io.sentry.protocol.Gpu) arg1).l;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 10:
                    o2 = ((api.io.sentry.protocol.Gpu) self).m;
                    o3 = ((api.io.sentry.protocol.Gpu) arg1).m;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 11:
                    o2 = ((api.io.sentry.protocol.Gpu) self).n;
                    o3 = ((api.io.sentry.protocol.Gpu) arg1).n;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 12:
                    o2 = ((api.io.sentry.protocol.Gpu) self).o;
                    o3 = ((api.io.sentry.protocol.Gpu) arg1).o;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    o2 = ((api.io.sentry.protocol.Gpu) self).p;
                    arg1 = ((api.io.sentry.protocol.Gpu) arg1).p;
                    iA1 = api.io.sentry.util.Objects.a(o2, arg1);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i0 = i1;
                case 16:
                    return i0;
                case 17:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.protocol.Gpu) self).e;
        o1 = ((api.io.sentry.protocol.Gpu) self).i;
        o2 = ((api.io.sentry.protocol.Gpu) self).j;
        o3 = ((api.io.sentry.protocol.Gpu) self).k;
        o4 = ((api.io.sentry.protocol.Gpu) self).l;
        o5 = ((api.io.sentry.protocol.Gpu) self).m;
        o6 = ((api.io.sentry.protocol.Gpu) self).n;
        o7 = ((api.io.sentry.protocol.Gpu) self).o;
        o8 = ((api.io.sentry.protocol.Gpu) self).p;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o6, (api.java.lang.Object) o7, (api.java.lang.Object) o8};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** j(Ljava/util/Map;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.Gpu) self).q = arg1;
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
                    o0 = ((api.io.sentry.protocol.Gpu) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).e;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.Gpu) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).i;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.Gpu) self).j;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "vendor_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.Gpu) self).k;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "vendor_name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.Gpu) self).l;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "memory_size";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).l;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.Gpu) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "api_type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.Gpu) self).n;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "multi_threaded_rendering";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).n;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 14:
                    o0 = ((api.io.sentry.protocol.Gpu) self).o;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = "version";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).o;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 16:
                    o0 = ((api.io.sentry.protocol.Gpu) self).p;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = "npot_support";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.Gpu) self).p;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 18:
                    o0 = ((api.io.sentry.protocol.Gpu) self).q;
                    if (o0 == null) { block = 22; continue; }
                case 19:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 20:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.Gpu) self).q;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 20; continue;
                case 22:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }
}
