package lowered.g6;

/** SingleScheduler.java (g6.l) */
public final class SingleScheduler {
    /** Lg6/h; */
    public static Object e;
    /** Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object f;
    /** Ljava/util/concurrent/ThreadFactory; */
    public Object c;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.java.util.concurrent.Executors.newScheduledThreadPool(i0);
        api.g6.SingleScheduler.f = o0;
        ((api.java.util.concurrent.ExecutorService) o0).shutdown();
        o0 = "rx3.single-priority";
        i1 = 5;
        o0 = api.java.lang.Integer.getInteger(o0, i1);
        i0 = ((api.java.lang.Integer) o0).intValue();
        i1 = 10;
        i0 = api.java.lang.Math.min(i1, i0);
        i1 = 1;
        i0 = api.java.lang.Math.max(i1, i0);
        o2 = api.g6.RxThreadFactory.$allocate();
        o3 = "RxSingleScheduler";
        ((api.g6.RxThreadFactory) o2).$init(o3, i0, i1);
        api.g6.SingleScheduler.e = o2;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.g6.SingleScheduler.e;
        ((api.g6.SingleScheduler) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/concurrent/ThreadFactory;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.X5.Scheduler) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init();
        ((api.g6.SingleScheduler) self).d = o0;
        ((api.g6.SingleScheduler) self).c = arg1;
        arg1 = api.g6.SingleScheduler.e(arg1);
        ((api.java.util.concurrent.atomic.AtomicReference) o0).lazySet(arg1);
        return;
    }

    /** e(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = api.g6.SchedulerPoolFactory.a(arg1);
        return arg1;
    }

    /** c()LX5/g$b; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.g6.SingleScheduler$a.$allocate();
        o1 = ((api.g6.SingleScheduler) self).d;
        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
        o1 = bridge.Runtime.cast(o1, api.java.util.concurrent.ScheduledExecutorService.class);
        ((api.g6.SingleScheduler$a) o0).$init(o1);
        return o0;
    }

    /** d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LY5/b; */
    public static Object d(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g6.ScheduledDirectTask.$allocate();
                    arg1 = api.j6.RxJavaPlugins.l(arg1);
                    i1 = 1;
                    ((api.g6.ScheduledDirectTask) o0).$init(arg1, i1);
                    l1 = 0L;
                    iA1 = Long.compare(arg2, l1);
                    if (iA1 > 0) { block = 3; continue; }
                case 1:
                    try {
                        arg1 = ((api.g6.SingleScheduler) self).d;
                        arg1 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.ScheduledExecutorService.class);
                        arg1 = ((api.java.util.concurrent.ExecutorService) arg1).submit(o0);
                        block = 4; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.g6.SingleScheduler) self).d;
                        arg1 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.ScheduledExecutorService.class);
                        arg1 = ((api.java.util.concurrent.ScheduledExecutorService) arg1).schedule(o0, arg2, arg3);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        ((api.g6.AbstractDirectTask) o0).b(arg1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    return o0;
                case 6:
                    api.j6.RxJavaPlugins.k(arg1);
                    arg1 = api.b6.EmptyDisposable.INSTANCE;
                    return arg1;
            }
        }
    }
}
