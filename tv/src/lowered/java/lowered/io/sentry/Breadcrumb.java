package lowered.io.sentry;

/** Breadcrumb.java (io.sentry.e) */
public final class Breadcrumb {
    /** Ljava/lang/Long; */
    public Object e;
    /** Ljava/util/Date; */
    public Object i;
    public String j;
    public String k;
    /** Ljava/util/Map; */
    public Object l;
    public String m;
    public String n;
    /** Lio/sentry/h2; */
    public Object o;
    /** Ljava/util/Map; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        long l0 = 0L;
        l0 = api.java.lang.System.currentTimeMillis();
        ((api.io.sentry.Breadcrumb) self).$init(l0);
        return;
    }

    /** <init>(J)V */
    public static void initialize$2(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.io.sentry.Breadcrumb) self).l = o0;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.io.sentry.Breadcrumb) self).e = oA1;
        iA1 = 0;
        oA1 = null;
        ((api.io.sentry.Breadcrumb) self).i = oA1;
        return;
    }

    /** <init>(Lio/sentry/e;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    ((api.io.sentry.Breadcrumb) self).l = o0;
                    o0 = ((api.io.sentry.Breadcrumb) arg1).i;
                    ((api.io.sentry.Breadcrumb) self).i = o0;
                    o0 = ((api.io.sentry.Breadcrumb) arg1).e;
                    ((api.io.sentry.Breadcrumb) self).e = o0;
                    o0 = ((api.io.sentry.Breadcrumb) arg1).j;
                    ((api.io.sentry.Breadcrumb) self).j = o0;
                    o0 = ((api.io.sentry.Breadcrumb) arg1).k;
                    ((api.io.sentry.Breadcrumb) self).k = o0;
                    o0 = ((api.io.sentry.Breadcrumb) arg1).m;
                    ((api.io.sentry.Breadcrumb) self).m = o0;
                    o0 = ((api.io.sentry.Breadcrumb) arg1).n;
                    ((api.io.sentry.Breadcrumb) self).n = o0;
                    o0 = ((api.io.sentry.Breadcrumb) arg1).l;
                    o0 = api.io.sentry.util.CollectionUtils.d(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.io.sentry.Breadcrumb) self).l = o0;
                case 2:
                    o0 = ((api.io.sentry.Breadcrumb) arg1).p;
                    o0 = api.io.sentry.util.CollectionUtils.d(o0);
                    ((api.io.sentry.Breadcrumb) self).p = o0;
                    arg1 = ((api.io.sentry.Breadcrumb) arg1).o;
                    ((api.io.sentry.Breadcrumb) self).o = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/util/Date;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.io.sentry.Breadcrumb) self).l = o0;
        ((api.io.sentry.Breadcrumb) self).i = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.io.sentry.Breadcrumb) self).e = arg1;
        return;
    }

    /** a(Lio/sentry/e;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.Breadcrumb) arg1).j = arg2;
        return arg2;
    }

    /** b(Lio/sentry/e;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.Breadcrumb) arg1).k = arg2;
        return arg2;
    }

    /** c(Lio/sentry/e;Ljava/util/Map;)Ljava/util/Map; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.Breadcrumb) arg1).l = arg2;
        return arg2;
    }

    /** d(Lio/sentry/e;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.Breadcrumb) arg1).m = arg2;
        return arg2;
    }

    /** e(Lio/sentry/e;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.Breadcrumb) arg1).n = arg2;
        return arg2;
    }

    /** f(Lio/sentry/e;Lio/sentry/h2;)Lio/sentry/h2; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.Breadcrumb) arg1).o = arg2;
        return arg2;
    }

    /** s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lio/sentry/e; */
    public static Object s(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.Breadcrumb.$allocate();
                    ((api.io.sentry.Breadcrumb) o0).$init();
                    o1 = "user";
                    ((api.io.sentry.Breadcrumb) o0).q(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "ui.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.io.sentry.Breadcrumb) o0).m(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = "view.id";
                    ((api.io.sentry.Breadcrumb) o0).n(arg1, arg2);
                case 2:
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    arg1 = "view.class";
                    ((api.io.sentry.Breadcrumb) o0).n(arg1, arg3);
                case 4:
                    if (arg4 == null) { block = 6; continue; }
                case 5:
                    arg1 = "view.tag";
                    ((api.io.sentry.Breadcrumb) o0).n(arg1, arg4);
                case 6:
                    arg1 = ((api.java.util.Map) arg5).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 7:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
                    arg3 = ((api.io.sentry.Breadcrumb) o0).h();
                    arg4 = ((api.java.util.Map$Entry) arg2).getKey();
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.String.class);
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    ((api.java.util.Map) arg3).put(arg4, arg2);
                    block = 7; continue;
                case 9:
                    arg1 = api.io.sentry.SentryLevel.INFO;
                    ((api.io.sentry.Breadcrumb) o0).o(arg1);
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L, l4 = 0L;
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
                    o3 = api.io.sentry.Breadcrumb.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.Breadcrumb.class);
                    o2 = ((api.io.sentry.Breadcrumb) self).k();
                    l2 = ((api.java.util.Date) o2).getTime();
                    o4 = ((api.io.sentry.Breadcrumb) arg1).k();
                    l4 = ((api.java.util.Date) o4).getTime();
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 12; continue; }
                case 6:
                    o2 = ((api.io.sentry.Breadcrumb) self).j;
                    o3 = ((api.io.sentry.Breadcrumb) arg1).j;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 7:
                    o2 = ((api.io.sentry.Breadcrumb) self).k;
                    o3 = ((api.io.sentry.Breadcrumb) arg1).k;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 8:
                    o2 = ((api.io.sentry.Breadcrumb) self).m;
                    o3 = ((api.io.sentry.Breadcrumb) arg1).m;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    o2 = ((api.io.sentry.Breadcrumb) self).n;
                    o3 = ((api.io.sentry.Breadcrumb) arg1).n;
                    i2 = api.io.sentry.util.Objects.a(o2, o3);
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.io.sentry.Breadcrumb) self).o;
                    arg1 = ((api.io.sentry.Breadcrumb) arg1).o;
                    if (o2 != arg1) { block = 12; continue; }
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
        o0 = ((api.io.sentry.Breadcrumb) self).m;
        return o0;
    }

    /** h()Ljava/util/Map; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Breadcrumb) self).l;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.Breadcrumb) self).i;
        o1 = ((api.io.sentry.Breadcrumb) self).j;
        o2 = ((api.io.sentry.Breadcrumb) self).k;
        o3 = ((api.io.sentry.Breadcrumb) self).m;
        o4 = ((api.io.sentry.Breadcrumb) self).n;
        o5 = ((api.io.sentry.Breadcrumb) self).o;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** i()Lio/sentry/h2; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Breadcrumb) self).o;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Breadcrumb) self).j;
        return o0;
    }

    /** k()Ljava/util/Date; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Breadcrumb) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.util.Date) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Date.class);
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.Breadcrumb) self).e;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    o0 = api.io.sentry.DateUtils.d(l0);
                    ((api.io.sentry.Breadcrumb) self).i = o0;
                    return o0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "No timestamp set for breadcrumb";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Breadcrumb) self).k;
        return o0;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Breadcrumb) self).m = arg1;
        return;
    }

    /** n(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Breadcrumb) self).l;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return;
    }

    /** o(Lio/sentry/h2;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Breadcrumb) self).o = arg1;
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Breadcrumb) self).j = arg1;
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Breadcrumb) self).k = arg1;
        return;
    }

    /** r(Ljava/util/Map;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Breadcrumb) self).p = arg1;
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
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Breadcrumb) self).k();
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.Breadcrumb) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "message";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Breadcrumb) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.Breadcrumb) self).k;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Breadcrumb) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = "data";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Breadcrumb) self).l;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.Breadcrumb) self).m;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "category";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Breadcrumb) self).m;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.Breadcrumb) self).n;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "origin";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Breadcrumb) self).n;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.Breadcrumb) self).o;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "level";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Breadcrumb) self).o;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 10:
                    o0 = ((api.io.sentry.Breadcrumb) self).p;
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
                    o2 = ((api.io.sentry.Breadcrumb) self).p;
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
