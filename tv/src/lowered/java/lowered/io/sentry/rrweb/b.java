package lowered.io.sentry.rrweb;

/** io.sentry.rrweb.b */
public final class b {
    /** Lio/sentry/rrweb/c; */
    public Object e;
    public long i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.rrweb.c.Custom;
        ((api.io.sentry.rrweb.b) self).$init(o0);
        return;
    }

    /** <init>(Lio/sentry/rrweb/c;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.rrweb.b) self).e = arg1;
        l0 = api.java.lang.System.currentTimeMillis();
        ((api.io.sentry.rrweb.b) self).i = l0;
        return;
    }

    /** a(Lio/sentry/rrweb/b;)Lio/sentry/rrweb/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.io.sentry.rrweb.b) arg1).e;
        return arg1;
    }

    /** b(Lio/sentry/rrweb/b;Lio/sentry/rrweb/c;)Lio/sentry/rrweb/c; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.rrweb.b) arg1).e = arg2;
        return arg2;
    }

    /** c(Lio/sentry/rrweb/b;)J */
    public static long c(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.rrweb.b) arg1).i;
        return l0;
    }

    /** d(Lio/sentry/rrweb/b;J)J */
    public static long d(Object arg1, long arg2) throws Throwable {
        ((api.io.sentry.rrweb.b) arg1).i = arg2;
        return arg2;
    }

    /** e()J */
    public static long e(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.io.sentry.rrweb.b) self).i;
        return l0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.io.sentry.rrweb.b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.rrweb.b.class);
                    l3 = ((api.io.sentry.rrweb.b) self).i;
                    l5 = ((api.io.sentry.rrweb.b) arg1).i;
                    i1 = Long.compare(l3, l5);
                    if (i1 != 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.io.sentry.rrweb.b) self).e;
                    arg1 = ((api.io.sentry.rrweb.b) arg1).e;
                    if (o1 != arg1) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
            }
        }
    }

    /** f(J)V */
    public static void f(Object self, long arg1) throws Throwable {
        ((api.io.sentry.rrweb.b) self).i = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l1 = 0L;
        o0 = ((api.io.sentry.rrweb.b) self).e;
        l1 = ((api.io.sentry.rrweb.b) self).i;
        o1 = api.java.lang.Long.valueOf(l1);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        i0 = api.io.sentry.util.p.b(o0);
        return i0;
    }
}
