package lowered.Y6;

/** NewThreadWorker.java (Y6.g) */
public final class NewThreadWorker {
    /** Ljava/util/concurrent/ScheduledExecutorService; */
    public Object e;
    public volatile boolean i;

    /** <init>(Ljava/util/concurrent/ThreadFactory;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.P6.Scheduler$b) self).$init();
        arg1 = api.Y6.SchedulerPoolFactory.a(arg1);
        ((api.Y6.NewThreadWorker) self).e = arg1;
        return;
    }

    /** b(Ljava/lang/Runnable;)LQ6/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i2 = 0;
        long l0 = 0L;
        l0 = 0L;
        i2 = 0;
        o2 = null;
        arg1 = ((api.Y6.NewThreadWorker) self).c(arg1, l0, o2);
        return arg1;
    }

    /** c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b; */
    public static Object c(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i5 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Y6.NewThreadWorker) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.T6.EmptyDisposable.INSTANCE;
                    return arg1;
                case 2:
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = arg1;
                    l2 = arg2;
                    o4 = arg3;
                    arg1 = ((api.Y6.NewThreadWorker) o0).f(o1, l2, o4, o5);
                    return arg1;
            }
        }
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Y6.NewThreadWorker) self).i;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.Y6.NewThreadWorker) self).i = i0;
                    o0 = ((api.Y6.NewThreadWorker) self).e;
                    ((api.java.util.concurrent.ExecutorService) o0).shutdownNow();
                case 2:
                    return;
            }
        }
    }

    /** f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;LQ6/c;)LY6/j; */
    public static Object f(Object self, Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.b7.RxJavaPlugins.l(arg1);
                    o0 = api.Y6.ScheduledRunnable.$allocate();
                    ((api.Y6.ScheduledRunnable) o0).$init(arg1, arg4);
                    if (arg4 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.Q6.DisposableContainer) arg4).b(o0);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    l1 = 0L;
                    iA1 = Long.compare(arg2, l1);
                    if (iA1 > 0) { block = 6; continue; }
                case 4:
                    try {
                        arg1 = ((api.Y6.NewThreadWorker) self).e;
                        arg1 = ((api.java.util.concurrent.ExecutorService) arg1).submit(o0);
                        block = 7; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.Y6.NewThreadWorker) self).e;
                        arg1 = ((api.java.util.concurrent.ScheduledExecutorService) arg1).schedule(o0, arg2, arg3);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.Y6.ScheduledRunnable) o0).a(arg1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    block = 12; continue;
                case 9:
                    if (arg4 == null) { block = 11; continue; }
                case 10:
                    ((api.Q6.DisposableContainer) arg4).c(o0);
                case 11:
                    api.b7.RxJavaPlugins.k(arg1);
                case 12:
                    return o0;
            }
        }
    }

    /** g(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b; */
    public static Object g(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y6.ScheduledDirectTask.$allocate();
                    arg1 = api.b7.RxJavaPlugins.l(arg1);
                    i1 = 1;
                    ((api.Y6.ScheduledDirectTask) o0).$init(arg1, i1);
                    l1 = 0L;
                    iA1 = Long.compare(arg2, l1);
                    if (iA1 > 0) { block = 3; continue; }
                case 1:
                    try {
                        arg1 = ((api.Y6.NewThreadWorker) self).e;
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
                        arg1 = ((api.Y6.NewThreadWorker) self).e;
                        arg1 = ((api.java.util.concurrent.ScheduledExecutorService) arg1).schedule(o0, arg2, arg3);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        ((api.Y6.AbstractDirectTask) o0).b(arg1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    return o0;
                case 6:
                    api.b7.RxJavaPlugins.k(arg1);
                    arg1 = api.T6.EmptyDisposable.INSTANCE;
                    return arg1;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Y6.NewThreadWorker) self).i;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.Y6.NewThreadWorker) self).i = i0;
                    o0 = ((api.Y6.NewThreadWorker) self).e;
                    ((api.java.util.concurrent.ExecutorService) o0).shutdown();
                case 2:
                    return;
            }
        }
    }
}
