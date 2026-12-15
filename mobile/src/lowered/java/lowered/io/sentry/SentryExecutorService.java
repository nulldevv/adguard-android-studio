package lowered.io.sentry;

/** SentryExecutorService.java (io.sentry.c2) */
public final class SentryExecutorService {
    /** Ljava/util/concurrent/ScheduledExecutorService; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.io.sentry.SentryExecutorService$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.io.sentry.SentryExecutorService$b) o0).$init(o1);
        o0 = api.java.util.concurrent.Executors.newSingleThreadScheduledExecutor(o0);
        ((api.io.sentry.SentryExecutorService) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/concurrent/ScheduledExecutorService;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.SentryExecutorService) self).a = arg1;
        return;
    }

    /** a(J)V */
    public static void a(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryExecutorService) self).a;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SentryExecutorService) self).a;
                        i1 = ((api.java.util.concurrent.ExecutorService) o1).isShutdown();
                        if (i1 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.SentryExecutorService) self).a;
                        ((api.java.util.concurrent.ExecutorService) o1).shutdown();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.io.sentry.SentryExecutorService) self).a;
                        o2 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        iA1 = ((api.java.util.concurrent.ExecutorService) o1).awaitTermination(arg1, o2);
                        if (iA1 != 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        oA1 = ((api.io.sentry.SentryExecutorService) self).a;
                        ((api.java.util.concurrent.ExecutorService) oA1).shutdownNow();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    oA1 = caughtError;
                    block = 9; continue;
                case 7:
                    try {
                        oA1 = ((api.io.sentry.SentryExecutorService) self).a;
                        ((api.java.util.concurrent.ExecutorService) oA1).shutdownNow();
                        oA1 = api.java.lang.Thread.currentThread();
                        ((api.java.lang.Thread) oA1).interrupt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    throw (Throwable) oA1;
            }
        }
    }

    /** b(Ljava/lang/Runnable;J)Ljava/util/concurrent/Future; */
    public static Object b(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.SentryExecutorService) self).a;
        o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
        arg1 = ((api.java.util.concurrent.ScheduledExecutorService) o0).schedule$2(arg1, arg2, o1);
        return arg1;
    }

    /** isClosed()Z */
    public static int isClosed(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryExecutorService) self).a;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.SentryExecutorService) self).a;
                        i1 = ((api.java.util.concurrent.ExecutorService) o1).isShutdown();
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) o1;
            }
        }
    }

    /** submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future; */
    public static Object submit(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.SentryExecutorService) self).a;
        arg1 = ((api.java.util.concurrent.ExecutorService) o0).submit$2(arg1);
        return arg1;
    }
}
