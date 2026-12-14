package lowered.io.sentry.hints;

/** io.sentry.hints.d */
public final class d {
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object a;
    public long b;
    /** Lio/sentry/ILogger; */
    public Object c;

    /** <init>(JLio/sentry/ILogger;)V */
    public static void initialize(Object self, long arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.hints.d) self).b = arg1;
        oA1 = api.java.util.concurrent.CountDownLatch.$allocate();
        iA2 = 1;
        ((api.java.util.concurrent.CountDownLatch) oA1).$init(iA2);
        ((api.io.sentry.hints.d) self).a = oA1;
        ((api.io.sentry.hints.d) self).c = arg2;
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.hints.d) self).a;
        ((api.java.util.concurrent.CountDownLatch) o0).countDown();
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
                        o0 = ((api.io.sentry.hints.d) self).a;
                        l1 = ((api.io.sentry.hints.d) self).b;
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
                    o1 = ((api.io.sentry.hints.d) self).c;
                    o2 = api.io.sentry.h2.ERROR;
                    o3 = "Exception while awaiting for flush in BlockingFlushHint";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, o0);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }
}
