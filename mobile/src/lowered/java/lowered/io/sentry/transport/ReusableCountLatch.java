package lowered.io.sentry.transport;

/** ReusableCountLatch.java (io.sentry.transport.A) */
public final class ReusableCountLatch {
    /** Lio/sentry/transport/A$a; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.transport.ReusableCountLatch) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 < 0) { block = 2; continue; }
                case 1:
                    o0 = api.io.sentry.transport.ReusableCountLatch$a.$allocate();
                    ((api.io.sentry.transport.ReusableCountLatch$a) o0).$init(arg1);
                    ((api.io.sentry.transport.ReusableCountLatch) self).a = o0;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "negative initial count \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = "\' is not allowed";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.ReusableCountLatch) self).a;
        api.io.sentry.transport.ReusableCountLatch$a.b(o0);
        return;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.transport.ReusableCountLatch) self).a;
        i0 = api.io.sentry.transport.ReusableCountLatch$a.a(o0);
        return i0;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.ReusableCountLatch) self).a;
        api.io.sentry.transport.ReusableCountLatch$a.c(o0);
        return;
    }

    /** d(JLjava/util/concurrent/TimeUnit;)Z */
    public static int d(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.io.sentry.transport.ReusableCountLatch) self).a;
        i1 = 1;
        arg1 = ((api.java.util.concurrent.TimeUnit) arg2).toNanos(arg1);
        iA1 = ((api.java.util.concurrent.locks.AbstractQueuedSynchronizer) o0).tryAcquireSharedNanos(i1, arg1);
        return iA1;
    }
}
