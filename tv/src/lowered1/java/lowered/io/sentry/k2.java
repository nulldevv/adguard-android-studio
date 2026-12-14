package lowered.io.sentry;

/** io.sentry.k2 */
public final class k2 {
    /** Ljava/util/Date; */
    public Object e;
    public long i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        o0 = api.io.sentry.j.c();
        l1 = api.java.lang.System.nanoTime();
        ((api.io.sentry.k2) self).$init(o0, l1);
        return;
    }

    /** <init>(Ljava/util/Date;J)V */
    public static void initialize$2(Object self, Object arg1, long arg2) throws Throwable {
        ((api.io.sentry.z1) self).$init();
        ((api.io.sentry.k2) self).e = arg1;
        ((api.io.sentry.k2) self).i = arg2;
        return;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.z1.class);
        iA1 = ((api.io.sentry.k2) self).d(arg1);
        return iA1;
    }

    /** d(Lio/sentry/z1;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.io.sentry.k2 ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.k2.class);
                    o0 = ((api.io.sentry.k2) self).e;
                    l0 = ((api.java.util.Date) o0).getTime();
                    o2 = ((api.io.sentry.k2) arg1).e;
                    l2 = ((api.java.util.Date) o2).getTime();
                    i4 = Long.compare(l0, l2);
                    if (i4 != 0) { block = 3; continue; }
                case 2:
                    l0 = ((api.io.sentry.k2) self).i;
                    o0 = api.java.lang.Long.valueOf(l0);
                    l1 = ((api.io.sentry.k2) arg1).i;
                    arg1 = api.java.lang.Long.valueOf(l1);
                    iA1 = ((api.java.lang.Long) o0).compareTo(arg1);
                    return iA1;
                case 3:
                    arg1 = api.java.lang.Long.valueOf(l0);
                    o0 = api.java.lang.Long.valueOf(l2);
                    iA1 = ((api.java.lang.Long) arg1).compareTo(o0);
                    return iA1;
                case 4:
                    iA1 = ((api.io.sentry.z1) self).$parent$d(arg1);
                    return iA1;
            }
        }
    }

    /** e(Lio/sentry/z1;)J */
    public static long e(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.io.sentry.k2 ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.k2.class);
                    l0 = ((api.io.sentry.k2) self).i;
                    l2 = ((api.io.sentry.k2) arg1).i;
                    l0 = l0 - l2;
                    return l0;
                case 2:
                    l0 = ((api.io.sentry.z1) self).$parent$e(arg1);
                    return l0;
            }
        }
    }

    /** i(Lio/sentry/z1;)J */
    public static long i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.io.sentry.k2 ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.k2.class);
                    iA1 = ((api.io.sentry.k2) self).d(arg1);
                    if (iA1 >= 0) { block = 4; continue; }
                case 3:
                    l0 = ((api.io.sentry.k2) self).k(self, o0);
                    return l0;
                case 4:
                    l0 = ((api.io.sentry.k2) self).k(o0, self);
                    return l0;
                case 5:
                    l0 = ((api.io.sentry.z1) self).$parent$i(arg1);
                    return l0;
            }
        }
    }

    /** j()J */
    public static long j(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.io.sentry.k2) self).e;
        l0 = api.io.sentry.j.a(o0);
        return l0;
    }

    /** k(Lio/sentry/k2;Lio/sentry/k2;)J */
    public static long k(Object self, Object arg1, Object arg2) throws Throwable {
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        l0 = ((api.io.sentry.k2) arg2).i;
        l2 = ((api.io.sentry.k2) arg1).i;
        l0 = l0 - l2;
        lA1 = ((api.io.sentry.k2) arg1).j();
        lA1 = lA1 + l0;
        return lA1;
    }
}
