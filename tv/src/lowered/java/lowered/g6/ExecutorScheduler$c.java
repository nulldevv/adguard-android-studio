package lowered.g6;

/** ExecutorScheduler.java (g6.d$c) */
public final class ExecutorScheduler$c {
    public boolean e;
    public boolean i;
    /** Ljava/util/concurrent/Executor; */
    public Object j;
    /** Lf6/a; */
    public Object k;
    public volatile boolean l;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object m;
    /** LY5/a; */
    public Object n;

    /** <init>(Ljava/util/concurrent/Executor;ZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        ((api.X5.Scheduler$b) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init();
        ((api.g6.ExecutorScheduler$c) self).m = o0;
        o0 = api.Y5.CompositeDisposable.$allocate();
        ((api.Y5.CompositeDisposable) o0).$init();
        ((api.g6.ExecutorScheduler$c) self).n = o0;
        ((api.g6.ExecutorScheduler$c) self).j = arg1;
        arg1 = api.f6.MpscLinkedQueue.$allocate();
        ((api.f6.MpscLinkedQueue) arg1).$init();
        ((api.g6.ExecutorScheduler$c) self).k = arg1;
        ((api.g6.ExecutorScheduler$c) self).e = arg2;
        ((api.g6.ExecutorScheduler$c) self).i = arg3;
        return;
    }

    /** b(Ljava/lang/Runnable;)LY5/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g6.ExecutorScheduler$c) self).l;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.b6.EmptyDisposable.INSTANCE;
                    return arg1;
                case 2:
                    arg1 = api.j6.RxJavaPlugins.l(arg1);
                    i0 = ((api.g6.ExecutorScheduler$c) self).e;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.g6.ExecutorScheduler$c$b.$allocate();
                    o1 = ((api.g6.ExecutorScheduler$c) self).n;
                    ((api.g6.ExecutorScheduler$c$b) o0).$init(arg1, o1);
                    arg1 = ((api.g6.ExecutorScheduler$c) self).n;
                    ((api.Y5.CompositeDisposable) arg1).b(o0);
                    block = 5; continue;
                case 4:
                    o0 = api.g6.ExecutorScheduler$c$a.$allocate();
                    ((api.g6.ExecutorScheduler$c$a) o0).$init(arg1);
                case 5:
                    arg1 = ((api.g6.ExecutorScheduler$c) self).k;
                    ((api.f6.MpscLinkedQueue) arg1).offer(o0);
                    arg1 = ((api.g6.ExecutorScheduler$c) self).m;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicInteger) arg1).getAndIncrement();
                    if (iA1 != 0) { block = 9; continue; }
                case 6:
                    try {
                        arg1 = ((api.g6.ExecutorScheduler$c) self).j;
                        ((api.java.util.concurrent.Executor) arg1).execute(self);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    i0 = 1;
                    ((api.g6.ExecutorScheduler$c) self).l = i0;
                    o0 = ((api.g6.ExecutorScheduler$c) self).k;
                    ((api.f6.MpscLinkedQueue) o0).clear();
                    api.j6.RxJavaPlugins.k(arg1);
                    arg1 = api.b6.EmptyDisposable.INSTANCE;
                    return arg1;
                case 9:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LY5/b; */
    public static Object c(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i3 = 0, iA2 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.g6.ExecutorScheduler$c) self).b(arg1);
                    return arg1;
                case 2:
                    i0 = ((api.g6.ExecutorScheduler$c) self).l;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.b6.EmptyDisposable.INSTANCE;
                    return arg1;
                case 4:
                    o0 = api.b6.SequentialDisposable.$allocate();
                    ((api.b6.SequentialDisposable) o0).$init();
                    o1 = api.b6.SequentialDisposable.$allocate();
                    ((api.b6.SequentialDisposable) o1).$init(o0);
                    arg1 = api.j6.RxJavaPlugins.l(arg1);
                    o2 = api.g6.ScheduledRunnable.$allocate();
                    o3 = api.g6.ExecutorScheduler$c$c.$allocate();
                    ((api.g6.ExecutorScheduler$c$c) o3).$init(self, o1, arg1);
                    arg1 = ((api.g6.ExecutorScheduler$c) self).n;
                    ((api.g6.ScheduledRunnable) o2).$init(o3, arg1);
                    arg1 = ((api.g6.ExecutorScheduler$c) self).n;
                    ((api.Y5.CompositeDisposable) arg1).b(o2);
                    arg1 = ((api.g6.ExecutorScheduler$c) self).j;
                    i3 = (arg1 instanceof api.java.util.concurrent.ScheduledExecutorService ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.ScheduledExecutorService.class);
                        arg1 = ((api.java.util.concurrent.ScheduledExecutorService) arg1).schedule(o2, arg2, arg3);
                        ((api.g6.ScheduledRunnable) o2).a(arg1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = caughtError;
                    iA2 = 1;
                    ((api.g6.ExecutorScheduler$c) self).l = iA2;
                    api.j6.RxJavaPlugins.k(arg1);
                    arg1 = api.b6.EmptyDisposable.INSTANCE;
                    return arg1;
                case 8:
                    arg1 = api.g6.ExecutorScheduler$d.a;
                    arg1 = ((api.X5.Scheduler) arg1).d(o2, arg2, arg3);
                    oA2 = api.g6.DisposeOnCancel.$allocate();
                    ((api.g6.DisposeOnCancel) oA2).$init(arg1);
                    ((api.g6.ScheduledRunnable) o2).a(oA2);
                case 9:
                    ((api.b6.SequentialDisposable) o0).a(o2);
                    return o1;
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
                    i0 = ((api.g6.ExecutorScheduler$c) self).l;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = 1;
                    ((api.g6.ExecutorScheduler$c) self).l = i0;
                    o0 = ((api.g6.ExecutorScheduler$c) self).n;
                    ((api.Y5.CompositeDisposable) o0).dispose();
                    o0 = ((api.g6.ExecutorScheduler$c) self).m;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).getAndIncrement();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.g6.ExecutorScheduler$c) self).k;
                    ((api.f6.MpscLinkedQueue) o0).clear();
                case 3:
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g6.ExecutorScheduler$c) self).k;
                    i1 = 1;
                case 1:
                    i2 = ((api.g6.ExecutorScheduler$c) self).l;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    ((api.f6.MpscLinkedQueue) o0).clear();
                    return;
                case 3:
                    o2 = ((api.f6.MpscLinkedQueue) o0).poll();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Runnable.class);
                    if (o2 != null) { block = 8; continue; }
                case 4:
                    i2 = ((api.g6.ExecutorScheduler$c) self).l;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    ((api.f6.MpscLinkedQueue) o0).clear();
                    return;
                case 6:
                    o2 = ((api.g6.ExecutorScheduler$c) self).m;
                    i1 = -i1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o2).addAndGet(i1);
                    if (i1 != 0) { block = 1; continue; }
                case 7:
                    return;
                case 8:
                    ((api.java.lang.Runnable) o2).run();
                    i2 = ((api.g6.ExecutorScheduler$c) self).l;
                    if (i2 == 0) { block = 3; continue; }
                case 9:
                    ((api.f6.MpscLinkedQueue) o0).clear();
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g6.ExecutorScheduler$c) self).k;
                    i1 = ((api.g6.ExecutorScheduler$c) self).l;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.f6.MpscLinkedQueue) o0).clear();
                    return;
                case 2:
                    o1 = ((api.f6.MpscLinkedQueue) o0).poll();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Runnable.class);
                    ((api.java.lang.Runnable) o1).run();
                    i1 = ((api.g6.ExecutorScheduler$c) self).l;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.f6.MpscLinkedQueue) o0).clear();
                    return;
                case 4:
                    o0 = ((api.g6.ExecutorScheduler$c) self).m;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).decrementAndGet();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.g6.ExecutorScheduler$c) self).j;
                    ((api.java.util.concurrent.Executor) o0).execute(self);
                case 6:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g6.ExecutorScheduler$c) self).i;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.g6.ExecutorScheduler$c) self).g();
                    block = 3; continue;
                case 2:
                    ((api.g6.ExecutorScheduler$c) self).f();
                case 3:
                    return;
            }
        }
    }
}
