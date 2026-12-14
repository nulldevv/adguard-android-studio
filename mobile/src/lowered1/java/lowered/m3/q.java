package lowered.m3;

/** m3.q */
public final class q {

    /** a(Ljava/lang/ref/WeakReference;Ljava/util/concurrent/ScheduledFuture;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.m3.q.f(arg1, arg2);
        return;
    }

    /** b(Ljava/util/concurrent/atomic/AtomicReference;Lm3/P;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.m3.q.e(arg1, arg2);
        return;
    }

    /** c(Ljava/lang/Throwable;Ljava/lang/String;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "throwable";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "executorName";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.java.lang.Thread.currentThread();
                    o1 = api.java.lang.Thread.getDefaultUncaughtExceptionHandler();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.Thread$UncaughtExceptionHandler) o1).uncaughtException(o0, arg1);
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.System.err;
                    o0 = ((api.java.lang.Thread) o0).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Uncaught exception in executor \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = "\' on thread ";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).println(arg2);
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                case 3:
                    return;
            }
        }
    }

    /** d(Ljava/util/concurrent/ScheduledThreadPoolExecutor;Lm3/P;JLt7/a;)Lm3/H; */
    public static Object d(Object arg1, Object arg2, long arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "timer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init(arg4);
        arg4 = api.m3.o.$allocate();
        ((api.m3.o) arg4).$init(o0, arg2);
        arg2 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
        arg1 = ((api.java.util.concurrent.ScheduledThreadPoolExecutor) arg1).schedule(arg4, arg3, arg2);
        arg2 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) arg2).$init(o0);
        oA2 = api.m3.p.$allocate();
        ((api.m3.p) oA2).$init(arg2, arg1);
        return oA2;
    }

    /** e(Ljava/util/concurrent/atomic/AtomicReference;Lm3/P;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$pendingBlock";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$executor";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = api.m3.q$a.$allocate();
                        ((api.m3.q$a) o0).$init(arg1);
                        ((api.m3.P) arg2).d(o0);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg2 = null;
                    ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(arg2);
                case 4:
                    return;
            }
        }
    }

    /** f(Ljava/lang/ref/WeakReference;Ljava/util/concurrent/ScheduledFuture;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$handle";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.atomic.AtomicReference.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(o0);
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    ((api.java.util.concurrent.Future) arg2).cancel(iA0);
                    return;
            }
        }
    }
}
