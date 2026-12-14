package lowered.io.sentry;

/** io.sentry.p$a */
public final class p$a {
    public boolean a;
    public boolean b;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object c;
    public long d;
    /** Lio/sentry/ILogger; */
    public Object e;
    public String f;
    /** Ljava/util/Queue; */
    public Object g;

    /** <init>(JLio/sentry/ILogger;Ljava/lang/String;Ljava/util/Queue;)V */
    public static void initialize(Object self, long arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.p$a) self).a = i0;
        ((api.io.sentry.p$a) self).b = i0;
        ((api.io.sentry.p$a) self).d = arg1;
        ((api.io.sentry.p$a) self).f = arg3;
        ((api.io.sentry.p$a) self).g = arg4;
        oA1 = api.java.util.concurrent.CountDownLatch.$allocate();
        iA2 = 1;
        ((api.java.util.concurrent.CountDownLatch) oA1).$init(iA2);
        ((api.io.sentry.p$a) self).c = oA1;
        ((api.io.sentry.p$a) self).e = arg2;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.p$a) self).a;
        return i0;
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.io.sentry.p$a) self).b = arg1;
        oA1 = ((api.io.sentry.p$a) self).c;
        ((api.java.util.concurrent.CountDownLatch) oA1).countDown();
        return;
    }

    /** c(Z)V */
    public static void c(Object self, int arg1) throws Throwable {
        ((api.io.sentry.p$a) self).a = arg1;
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.p$a) self).g;
        o1 = ((api.io.sentry.p$a) self).f;
        ((api.java.util.Queue) o0).add(o1);
        return;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.p$a) self).c;
                        l1 = ((api.io.sentry.p$a) self).d;
                        o3 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        i0 = ((api.java.util.concurrent.CountDownLatch) o0).await(l1, o3);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o1).interrupt();
                    o1 = ((api.io.sentry.p$a) self).e;
                    o2 = api.io.sentry.h2.ERROR;
                    o3 = "Exception while awaiting on lock.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.p$a) self).b;
        return i0;
    }
}
