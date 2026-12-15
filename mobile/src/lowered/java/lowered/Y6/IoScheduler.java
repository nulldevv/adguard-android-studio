package lowered.Y6;

/** IoScheduler.java (Y6.e) */
public final class IoScheduler {
    /** LY6/h; */
    public static Object e;
    /** LY6/h; */
    public static Object f;
    public static long g;
    /** Ljava/util/concurrent/TimeUnit; */
    public static Object h;
    /** LY6/e$c; */
    public static Object i;
    public static boolean j;
    /** LY6/e$a; */
    public static Object k;
    /** Ljava/util/concurrent/ThreadFactory; */
    public Object c;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.SECONDS;
        api.Y6.IoScheduler.h = o0;
        o0 = "rx3.io-keep-alive-time";
        l1 = 60L;
        o0 = api.java.lang.Long.getLong(o0, l1);
        l0 = ((api.java.lang.Long) o0).longValue();
        api.Y6.IoScheduler.g = l0;
        o0 = api.Y6.IoScheduler$c.$allocate();
        o1 = api.Y6.RxThreadFactory.$allocate();
        o2 = "RxCachedThreadSchedulerShutdown";
        ((api.Y6.RxThreadFactory) o1).$init(o2);
        ((api.Y6.IoScheduler$c) o0).$init(o1);
        api.Y6.IoScheduler.i = o0;
        ((api.Y6.NewThreadWorker) o0).dispose();
        o0 = "rx3.io-priority";
        i1 = 5;
        o0 = api.java.lang.Integer.getInteger(o0, i1);
        i0 = ((api.java.lang.Integer) o0).intValue();
        i1 = 10;
        i0 = api.java.lang.Math.min(i1, i0);
        i1 = 1;
        i0 = api.java.lang.Math.max(i1, i0);
        o1 = api.Y6.RxThreadFactory.$allocate();
        o2 = "RxCachedThreadScheduler";
        ((api.Y6.RxThreadFactory) o1).$init(o2, i0);
        api.Y6.IoScheduler.e = o1;
        o2 = api.Y6.RxThreadFactory.$allocate();
        o3 = "RxCachedWorkerPoolEvictor";
        ((api.Y6.RxThreadFactory) o2).$init(o3, i0);
        api.Y6.IoScheduler.f = o2;
        o0 = "rx3.io-scheduled-release";
        i0 = api.java.lang.Boolean.getBoolean(o0);
        api.Y6.IoScheduler.j = i0;
        o0 = api.Y6.IoScheduler$a.$allocate();
        l2 = 0L;
        i4 = 0;
        o4 = null;
        ((api.Y6.IoScheduler$a) o0).$init(l2, o4, o1);
        api.Y6.IoScheduler.k = o0;
        ((api.Y6.IoScheduler$a) o0).e();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Y6.IoScheduler.e;
        ((api.Y6.IoScheduler) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/concurrent/ThreadFactory;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.P6.Scheduler) self).$init();
        ((api.Y6.IoScheduler) self).c = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        o0 = api.Y6.IoScheduler.k;
        ((api.java.util.concurrent.atomic.AtomicReference) arg1).$init(o0);
        ((api.Y6.IoScheduler) self).d = arg1;
        ((api.Y6.IoScheduler) self).e();
        return;
    }

    /** c()LP6/g$b; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y6.IoScheduler$b.$allocate();
        o1 = ((api.Y6.IoScheduler) self).d;
        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
        o1 = bridge.Runtime.cast(o1, api.Y6.IoScheduler$a.class);
        ((api.Y6.IoScheduler$b) o0).$init(o1);
        return o0;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y6.IoScheduler$a.$allocate();
                    l1 = api.Y6.IoScheduler.g;
                    o3 = api.Y6.IoScheduler.h;
                    o4 = ((api.Y6.IoScheduler) self).c;
                    ((api.Y6.IoScheduler$a) o0).$init(l1, o3, o4);
                    o1 = ((api.Y6.IoScheduler) self).d;
                    o2 = api.Y6.IoScheduler.k;
                    i1 = api.androidx.lifecycle.e.a(o1, o2, o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.Y6.IoScheduler$a) o0).e();
                case 2:
                    return;
            }
        }
    }
}
