package lowered.g6;

/** IoScheduler.java (g6.e$a) */
public final class IoScheduler$a {
    public long e;
    /** Ljava/util/concurrent/ConcurrentLinkedQueue; */
    public Object i;
    /** LY5/a; */
    public Object j;
    /** Ljava/util/concurrent/ScheduledExecutorService; */
    public Object k;
    /** Ljava/util/concurrent/Future; */
    public Object l;
    /** Ljava/util/concurrent/ThreadFactory; */
    public Object m;

    /** <init>(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ThreadFactory;)V */
    public static void initialize(Object self, long arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, oA1 = null, oA2 = null;
        int iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.util.concurrent.TimeUnit) arg2).toNanos(arg1);
                case 2:
                    l4 = arg1;
                    block = 4; continue;
                case 3:
                    arg1 = 0L;
                    block = 2; continue;
                case 4:
                    ((api.g6.IoScheduler$a) self).e = l4;
                    oA1 = api.java.util.concurrent.ConcurrentLinkedQueue.$allocate();
                    ((api.java.util.concurrent.ConcurrentLinkedQueue) oA1).$init();
                    ((api.g6.IoScheduler$a) self).i = oA1;
                    oA1 = api.Y5.CompositeDisposable.$allocate();
                    ((api.Y5.CompositeDisposable) oA1).$init();
                    ((api.g6.IoScheduler$a) self).j = oA1;
                    ((api.g6.IoScheduler$a) self).m = arg3;
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    oA2 = api.g6.IoScheduler.f;
                    oA1 = api.java.util.concurrent.Executors.newScheduledThreadPool(iA1, oA2);
                    o6 = api.java.util.concurrent.TimeUnit.NANOSECONDS;
                    o0 = oA1;
                    o1 = self;
                    l2 = l4;
                    oA2 = ((api.java.util.concurrent.ScheduledExecutorService) o0).scheduleWithFixedDelay(o1, l2, l4, o6);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    oA1 = null;
                    oA2 = oA1;
                case 7:
                    ((api.g6.IoScheduler$a) self).k = oA1;
                    ((api.g6.IoScheduler$a) self).l = oA2;
                    return;
            }
        }
    }

    /** a(Ljava/util/concurrent/ConcurrentLinkedQueue;LY5/a;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.ConcurrentLinkedQueue) arg1).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    l0 = api.g6.IoScheduler$a.c();
                    o2 = ((api.java.util.concurrent.ConcurrentLinkedQueue) arg1).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.g6.IoScheduler$c.class);
                    l4 = ((api.g6.IoScheduler$c) o3).i();
                    i4 = Long.compare(l4, l0);
                    if (i4 > 0) { block = 6; continue; }
                case 4:
                    i4 = ((api.java.util.concurrent.ConcurrentLinkedQueue) arg1).remove(o3);
                    if (i4 == 0) { block = 2; continue; }
                case 5:
                    ((api.Y5.CompositeDisposable) arg2).a(o3);
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** c()J */
    public static long c() throws Throwable {
        long l0 = 0L;
        l0 = api.java.lang.System.nanoTime();
        return l0;
    }

    /** b()Lg6/e$c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g6.IoScheduler$a) self).j;
                    i0 = ((api.Y5.CompositeDisposable) o0).g();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.g6.IoScheduler.i;
                    return o0;
                case 2:
                    o0 = ((api.g6.IoScheduler$a) self).i;
                    i0 = ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.g6.IoScheduler$a) self).i;
                    o0 = ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).poll();
                    o0 = bridge.Runtime.cast(o0, api.g6.IoScheduler$c.class);
                    if (o0 == null) { block = 2; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = api.g6.IoScheduler$c.$allocate();
                    o1 = ((api.g6.IoScheduler$a) self).m;
                    ((api.g6.IoScheduler$c) o0).$init(o1);
                    o1 = ((api.g6.IoScheduler$a) self).j;
                    ((api.Y5.CompositeDisposable) o1).b(o0);
                    return o0;
            }
        }
    }

    /** d(Lg6/e$c;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l2 = 0L;
        l0 = api.g6.IoScheduler$a.c();
        l2 = ((api.g6.IoScheduler$a) self).e;
        l0 = l0 + l2;
        ((api.g6.IoScheduler$c) arg1).j(l0);
        o0 = ((api.g6.IoScheduler$a) self).i;
        ((api.java.util.concurrent.ConcurrentLinkedQueue) o0).offer(arg1);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g6.IoScheduler$a) self).j;
                    ((api.Y5.CompositeDisposable) o0).dispose();
                    o0 = ((api.g6.IoScheduler$a) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.java.util.concurrent.Future) o0).cancel(i1);
                case 2:
                    o0 = ((api.g6.IoScheduler$a) self).k;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.ExecutorService) o0).shutdownNow();
                case 4:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.g6.IoScheduler$a) self).i;
        o1 = ((api.g6.IoScheduler$a) self).j;
        api.g6.IoScheduler$a.a(o0, o1);
        return;
    }
}
