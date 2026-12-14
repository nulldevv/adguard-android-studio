package lowered.io.sentry.android.core;

/** io.sentry.android.core.c0$a */
public final class c0$a {
    public boolean a;
    public boolean b;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object c;
    public long d;
    /** Lio/sentry/ILogger; */
    public Object e;

    /** <init>(JLio/sentry/ILogger;)V */
    public static void initialize(Object self, long arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.core.c0$a) self).reset();
        ((api.io.sentry.android.core.c0$a) self).d = arg1;
        oA1 = "ILogger is required.";
        oA1 = api.io.sentry.util.p.c(arg2, oA1);
        oA1 = bridge.Runtime.cast(oA1, api.io.sentry.ILogger.class);
        ((api.io.sentry.android.core.c0$a) self).e = oA1;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.core.c0$a) self).a;
        return i0;
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.io.sentry.android.core.c0$a) self).b = arg1;
        oA1 = ((api.io.sentry.android.core.c0$a) self).c;
        ((api.java.util.concurrent.CountDownLatch) oA1).countDown();
        return;
    }

    /** c(Z)V */
    public static void c(Object self, int arg1) throws Throwable {
        ((api.io.sentry.android.core.c0$a) self).a = arg1;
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
                        o0 = ((api.io.sentry.android.core.c0$a) self).c;
                        l1 = ((api.io.sentry.android.core.c0$a) self).d;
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
                    o1 = ((api.io.sentry.android.core.c0$a) self).e;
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
        i0 = ((api.io.sentry.android.core.c0$a) self).b;
        return i0;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = api.java.util.concurrent.CountDownLatch.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
        ((api.io.sentry.android.core.c0$a) self).c = o0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.c0$a) self).a = i0;
        ((api.io.sentry.android.core.c0$a) self).b = i0;
        return;
    }
}
