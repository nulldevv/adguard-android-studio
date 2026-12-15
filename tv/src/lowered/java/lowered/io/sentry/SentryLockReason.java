package lowered.io.sentry;

/** SentryLockReason.java (io.sentry.i2) */
public final class SentryLockReason {
    public int e;
    public String i;
    public String j;
    public String k;
    /** Ljava/lang/Long; */
    public Object l;
    /** Ljava/util/Map; */
    public Object m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lio/sentry/i2;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.io.sentry.SentryLockReason) arg1).e;
        ((api.io.sentry.SentryLockReason) self).e = i0;
        o0 = ((api.io.sentry.SentryLockReason) arg1).i;
        ((api.io.sentry.SentryLockReason) self).i = o0;
        o0 = ((api.io.sentry.SentryLockReason) arg1).j;
        ((api.io.sentry.SentryLockReason) self).j = o0;
        o0 = ((api.io.sentry.SentryLockReason) arg1).k;
        ((api.io.sentry.SentryLockReason) self).k = o0;
        o0 = ((api.io.sentry.SentryLockReason) arg1).l;
        ((api.io.sentry.SentryLockReason) self).l = o0;
        arg1 = ((api.io.sentry.SentryLockReason) arg1).m;
        arg1 = api.io.sentry.util.CollectionUtils.d(arg1);
        ((api.io.sentry.SentryLockReason) self).m = arg1;
        return;
    }

    /** a(Lio/sentry/i2;I)I */
    public static int a(Object arg1, int arg2) throws Throwable {
        ((api.io.sentry.SentryLockReason) arg1).e = arg2;
        return arg2;
    }

    /** b(Lio/sentry/i2;Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.SentryLockReason) arg1).i = arg2;
        return arg2;
    }

    /** c(Lio/sentry/i2;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.SentryLockReason) arg1).j = arg2;
        return arg2;
    }

    /** d(Lio/sentry/i2;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.SentryLockReason) arg1).k = arg2;
        return arg2;
    }

    /** e(Lio/sentry/i2;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.SentryLockReason) arg1).l = arg2;
        return arg2;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.io.sentry.SentryLockReason.class;
                    if (o1 == o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.SentryLockReason.class);
                    o0 = ((api.io.sentry.SentryLockReason) self).i;
                    arg1 = ((api.io.sentry.SentryLockReason) arg1).i;
                    iA1 = api.io.sentry.util.Objects.a(o0, arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryLockReason) self).i;
        return o0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.SentryLockReason) self).e;
        return i0;
    }

    /** h(Ljava/lang/String;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryLockReason) self).i = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.SentryLockReason) self).i;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        i0 = api.io.sentry.util.Objects.b(o0);
        return i0;
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryLockReason) self).k = arg1;
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryLockReason) self).j = arg1;
        return;
    }

    /** k(Ljava/lang/Long;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryLockReason) self).l = arg1;
        return;
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        ((api.io.sentry.SentryLockReason) self).e = arg1;
        return;
    }

    /** m(Ljava/util/Map;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.SentryLockReason) self).m = arg1;
        return;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    i1 = ((api.io.sentry.SentryLockReason) self).e;
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = ((api.io.sentry.SentryLockReason) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "address";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryLockReason) self).i;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.SentryLockReason) self).j;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "package_name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryLockReason) self).j;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.SentryLockReason) self).k;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "class_name";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryLockReason) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.SentryLockReason) self).l;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "thread_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.SentryLockReason) self).l;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 8:
                    o0 = ((api.io.sentry.SentryLockReason) self).m;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.SentryLockReason) self).m;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 10; continue;
                case 12:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
