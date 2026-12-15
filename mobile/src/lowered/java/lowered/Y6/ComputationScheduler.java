package lowered.Y6;

/** ComputationScheduler.java (Y6.b) */
public final class ComputationScheduler {
    /** LY6/b$b; */
    public static Object e;
    /** LY6/h; */
    public static Object f;
    public static int g;
    /** LY6/b$c; */
    public static Object h;
    /** Ljava/util/concurrent/ThreadFactory; */
    public Object c;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.java.lang.Runtime.getRuntime();
        i0 = ((api.java.lang.Runtime) o0).availableProcessors();
        o1 = "rx3.computation-threads";
        i2 = 0;
        o2 = null;
        o1 = api.java.lang.Integer.getInteger(o1, i2);
        i1 = ((api.java.lang.Integer) o1).intValue();
        i0 = api.Y6.ComputationScheduler.e(i0, i1);
        api.Y6.ComputationScheduler.g = i0;
        o0 = api.Y6.ComputationScheduler$c.$allocate();
        o1 = api.Y6.RxThreadFactory.$allocate();
        o3 = "RxComputationShutdown";
        ((api.Y6.RxThreadFactory) o1).$init(o3);
        ((api.Y6.ComputationScheduler$c) o0).$init(o1);
        api.Y6.ComputationScheduler.h = o0;
        ((api.Y6.NewThreadWorker) o0).dispose();
        o0 = "rx3.computation-priority";
        i1 = 5;
        o0 = api.java.lang.Integer.getInteger(o0, i1);
        i0 = ((api.java.lang.Integer) o0).intValue();
        i1 = 10;
        i0 = api.java.lang.Math.min(i1, i0);
        i1 = 1;
        i0 = api.java.lang.Math.max(i1, i0);
        o3 = api.Y6.RxThreadFactory.$allocate();
        o4 = "RxComputationThreadPool";
        ((api.Y6.RxThreadFactory) o3).$init(o4, i0, i1);
        api.Y6.ComputationScheduler.f = o3;
        o0 = api.Y6.ComputationScheduler$b.$allocate();
        ((api.Y6.ComputationScheduler$b) o0).$init(i2, o3);
        api.Y6.ComputationScheduler.e = o0;
        ((api.Y6.ComputationScheduler$b) o0).b();
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Y6.ComputationScheduler.f;
        ((api.Y6.ComputationScheduler) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/concurrent/ThreadFactory;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.P6.Scheduler) self).$init();
        ((api.Y6.ComputationScheduler) self).c = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        o0 = api.Y6.ComputationScheduler.e;
        ((api.java.util.concurrent.atomic.AtomicReference) arg1).$init(o0);
        ((api.Y6.ComputationScheduler) self).d = arg1;
        ((api.Y6.ComputationScheduler) self).f();
        return;
    }

    /** e(II)I */
    public static int e(int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 <= 0) { block = 4; continue; }
                case 1:
                    if (arg2 <= arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = arg2;
                case 4:
                    return arg1;
            }
        }
    }

    /** c()LP6/g$b; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y6.ComputationScheduler$a.$allocate();
        o1 = ((api.Y6.ComputationScheduler) self).d;
        o1 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
        o1 = bridge.Runtime.cast(o1, api.Y6.ComputationScheduler$b.class);
        o1 = ((api.Y6.ComputationScheduler$b) o1).a();
        ((api.Y6.ComputationScheduler$a) o0).$init(o1);
        return o0;
    }

    /** d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b; */
    public static Object d(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y6.ComputationScheduler) self).d;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.Y6.ComputationScheduler$b.class);
        o0 = ((api.Y6.ComputationScheduler$b) o0).a();
        arg1 = ((api.Y6.NewThreadWorker) o0).g(arg1, arg2, arg3);
        return arg1;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Y6.ComputationScheduler$b.$allocate();
                    i1 = api.Y6.ComputationScheduler.g;
                    o2 = ((api.Y6.ComputationScheduler) self).c;
                    ((api.Y6.ComputationScheduler$b) o0).$init(i1, o2);
                    o1 = ((api.Y6.ComputationScheduler) self).d;
                    o2 = api.Y6.ComputationScheduler.e;
                    i1 = api.androidx.lifecycle.e.a(o1, o2, o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.Y6.ComputationScheduler$b) o0).b();
                case 2:
                    return;
            }
        }
    }
}
