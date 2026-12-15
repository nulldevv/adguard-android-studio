package lowered.io.sentry.android.replay.util;

/** Executors.kt (io.sentry.android.replay.util.g) */
public final class Executors {

    /** a(Ljava/lang/Runnable;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.replay.util.Executors.f(arg1, arg2, arg3);
        return;
    }

    /** b(Ljava/lang/Runnable;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.replay.util.Executors.j(arg1, arg2, arg3);
        return;
    }

    /** c(Ljava/lang/Runnable;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.io.sentry.android.replay.util.Executors.i(arg1, arg2, arg3);
        return;
    }

    /** d(Ljava/util/concurrent/ExecutorService;Lio/sentry/q2;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    bridge.Runtime.lock(arg1);
                case 1:
                    try {
                        i0 = ((api.java.util.concurrent.ExecutorService) arg1).isShutdown();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.java.util.concurrent.ExecutorService) arg1).shutdown();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = caughtError;
                    block = 11; continue;
                case 5:
                    try {
                        l0 = ((api.io.sentry.SentryOptions) arg2).getShutdownTimeoutMillis();
                        arg2 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        iA1 = ((api.java.util.concurrent.ExecutorService) arg1).awaitTermination(l0, arg2);
                        if (iA1 != 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.java.util.concurrent.ExecutorService) arg1).shutdownNow();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    try {
                        ((api.java.util.concurrent.ExecutorService) arg1).shutdownNow();
                        arg2 = api.java.lang.Thread.currentThread();
                        ((api.java.lang.Thread) arg2).interrupt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        arg2 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(arg1);
                    return;
                case 11:
                    bridge.Runtime.unlock(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** e(Ljava/util/concurrent/ScheduledExecutorService;Lio/sentry/q2;Ljava/lang/String;JJLjava/util/concurrent/TimeUnit;Ljava/lang/Runnable;)Ljava/util/concurrent/ScheduledFuture; */
    public static Object e(Object arg1, Object arg2, Object arg3, long arg4, long arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null;
        int i0 = 0;
        long l6 = 0L, l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg2;
                    o2 = arg3;
                    o0 = arg7;
                    o3 = "<this>";
                    o4 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o3);
                    o3 = "options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o3);
                    o3 = "taskName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o3);
                    o3 = "unit";
                    o10 = arg6;
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o3);
                    o3 = "task";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                case 1:
                    try {
                        o5 = api.io.sentry.android.replay.util.e.$allocate();
                        ((api.io.sentry.android.replay.util.e) o5).$init(o0, arg2, arg3);
                        o4 = arg1;
                        l6 = arg4;
                        l8 = arg5;
                        o10 = arg6;
                        o0 = ((api.java.util.concurrent.ScheduledExecutorService) o4).scheduleAtFixedRate(o5, l6, l8, o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Failed to submit task ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(arg3);
                    o2 = " to executor";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.io.sentry.ILogger) o1).b(o3, o2, o0);
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** f(Ljava/lang/Runnable;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$task";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "$taskName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                case 1:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to execute task ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.io.sentry.ILogger) arg2).b(o0, arg3, arg1);
                case 4:
                    return;
            }
        }
    }

    /** g(Lio/sentry/Y;Lio/sentry/q2;Ljava/lang/String;Ljava/lang/Runnable;)Ljava/util/concurrent/Future; */
    public static Object g(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "taskName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "task";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                case 1:
                    try {
                        o0 = api.io.sentry.android.replay.util.f.$allocate();
                        ((api.io.sentry.android.replay.util.f) o0).$init(arg4, arg2, arg3);
                        arg1 = ((api.io.sentry.ISentryExecutorService) arg1).submit(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg4 = api.io.sentry.SentryLevel.ERROR;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to submit task ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = " to executor";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.io.sentry.ILogger) arg2).b(arg4, arg3, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** h(Ljava/util/concurrent/ExecutorService;Lio/sentry/q2;Ljava/lang/String;Ljava/lang/Runnable;)Ljava/util/concurrent/Future; */
    public static Object h(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "taskName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "task";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                case 1:
                    try {
                        o0 = api.io.sentry.android.replay.util.d.$allocate();
                        ((api.io.sentry.android.replay.util.d) o0).$init(arg4, arg2, arg3);
                        arg1 = ((api.java.util.concurrent.ExecutorService) arg1).submit$2(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    arg4 = api.io.sentry.SentryLevel.ERROR;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to submit task ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = " to executor";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.io.sentry.ILogger) arg2).b(arg4, arg3, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** i(Ljava/lang/Runnable;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void i(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$task";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "$taskName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                case 1:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to execute task ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.io.sentry.ILogger) arg2).b(o0, arg3, arg1);
                case 4:
                    return;
            }
        }
    }

    /** j(Ljava/lang/Runnable;Lio/sentry/q2;Ljava/lang/String;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$task";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "$taskName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                case 1:
                    try {
                        ((api.java.lang.Runnable) arg1).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = ((api.io.sentry.SentryOptions) arg2).getLogger();
                    o0 = api.io.sentry.SentryLevel.ERROR;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to execute task ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.io.sentry.ILogger) arg2).b(o0, arg3, arg1);
                case 4:
                    return;
            }
        }
    }
}
