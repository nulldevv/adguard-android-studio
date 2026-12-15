package lowered.io.sentry.transport;

/** QueuedThreadPoolExecutor.java (io.sentry.transport.w) */
public final class QueuedThreadPoolExecutor {
    public static long m;
    public int e;
    /** Lio/sentry/z1; */
    public Object i;
    /** Lio/sentry/ILogger; */
    public Object j;
    /** Lio/sentry/A1; */
    public Object k;
    /** Lio/sentry/transport/A; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        long l0 = 0L;
        l0 = 2000L;
        l0 = api.io.sentry.DateUtils.h(l0);
        api.io.sentry.transport.QueuedThreadPoolExecutor.m = l0;
        return;
    }

    /** <init>(IILjava/util/concurrent/ThreadFactory;Ljava/util/concurrent/RejectedExecutionHandler;Lio/sentry/ILogger;Lio/sentry/A1;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        o5 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
        o6 = api.java.util.concurrent.LinkedBlockingQueue.$allocate();
        ((api.java.util.concurrent.LinkedBlockingQueue) o6).$init();
        l3 = 0L;
        o0 = self;
        i1 = arg1;
        i2 = arg1;
        o7 = arg3;
        o8 = arg4;
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).$init(i1, i2, l3, o5, o6, o7, o8);
        arg1 = 0;
        oA1 = null;
        ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).i = oA1;
        oA1 = api.io.sentry.transport.ReusableCountLatch.$allocate();
        ((api.io.sentry.transport.ReusableCountLatch) oA1).$init();
        ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).l = oA1;
        ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).e = arg2;
        ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).j = arg5;
        ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).k = arg6;
        return;
    }

    /** afterExecute(Ljava/lang/Runnable;Ljava/lang/Throwable;)V */
    public static void afterExecute(Object self, Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.util.concurrent.ThreadPoolExecutor) self).$parent$afterExecute(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    arg1 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).l;
                    ((api.io.sentry.transport.ReusableCountLatch) arg1).a();
                    return;
                case 2:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).l;
                    ((api.io.sentry.transport.ReusableCountLatch) arg2).a();
                    throw (Throwable) arg1;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).i;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).k;
                    o2 = ((api.io.sentry.SentryDateProvider) o2).now();
                    l2 = ((api.io.sentry.SentryDate) o2).e(o0);
                    l4 = api.io.sentry.transport.QueuedThreadPoolExecutor.m;
                    i0 = Long.compare(l2, l4);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).l;
                    i0 = ((api.io.sentry.transport.ReusableCountLatch) o0).b();
                    i1 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).e;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** m(J)V */
    public static void m(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).l;
                        o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        ((api.io.sentry.transport.ReusableCountLatch) o0).d(arg1, o1);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    oA1 = caughtError;
                    oA2 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).j;
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = "Failed to wait till idle";
                    ((api.io.sentry.ILogger) oA2).b(o0, o1, oA1);
                    oA1 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) oA1).interrupt();
                case 3:
                    return;
            }
        }
    }

    /** submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future; */
    public static Object submit(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).l;
                    ((api.io.sentry.transport.ReusableCountLatch) o0).c();
                    arg1 = ((api.java.util.concurrent.AbstractExecutorService) self).$parent$submit(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).k;
                    arg1 = ((api.io.sentry.SentryDateProvider) arg1).now();
                    ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).i = arg1;
                    arg1 = ((api.io.sentry.transport.QueuedThreadPoolExecutor) self).j;
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Submit cancelled";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                    arg1 = api.io.sentry.transport.QueuedThreadPoolExecutor$a.$allocate();
                    ((api.io.sentry.transport.QueuedThreadPoolExecutor$a) arg1).$init();
                    return arg1;
            }
        }
    }
}
