package lowered.W8;

/** CoroutineScheduler.kt (W8.a$c) */
public final class CoroutineScheduler$c {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object p;
    /** LW8/n; */
    public Object localQueue;
    /** Lkotlin/jvm/internal/G; */
    public Object stolenTask;
    public volatile int indexInArray;
    /** LW8/a$d; */
    public Object state;
    public long terminationDeadline;
    public long minDelayUntilStealableTaskNs;
    public int rngState;
    public boolean mayHaveLocalTasks;
    /** Ljava/lang/Object; */
    public volatile Object nextParkedWorker;
    /** LW8/a; */
    public Object o;
    public volatile int workerCtl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.W8.CoroutineScheduler$c.class;
        o1 = "workerCtl";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.W8.CoroutineScheduler$c.p = o0;
        return;
    }

    /** <init>(LW8/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.W8.CoroutineScheduler$c) self).o = arg1;
        ((api.java.lang.Thread) self).$init();
        iA1 = 1;
        ((api.java.lang.Thread) self).setDaemon(iA1);
        arg1 = api.W8.WorkQueue.$allocate();
        ((api.W8.WorkQueue) arg1).$init();
        ((api.W8.CoroutineScheduler$c) self).localQueue = arg1;
        arg1 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) arg1).$init();
        ((api.W8.CoroutineScheduler$c) self).stolenTask = arg1;
        arg1 = api.W8.CoroutineScheduler$d.DORMANT;
        ((api.W8.CoroutineScheduler$c) self).state = arg1;
        arg1 = api.W8.CoroutineScheduler.s;
        ((api.W8.CoroutineScheduler$c) self).nextParkedWorker = arg1;
        arg1 = api.x7.Random$c.e;
        iA1 = ((api.x7.Random$a) arg1).c();
        ((api.W8.CoroutineScheduler$c) self).rngState = iA1;
        return;
    }

    /** <init>(LW8/a;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.W8.CoroutineScheduler$c) self).$init(arg1);
        ((api.W8.CoroutineScheduler$c) self).setIndexInArray(arg2);
        return;
    }

    /** a(LW8/a$c;)LW8/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.W8.CoroutineScheduler$c) arg1).o;
        return arg1;
    }

    /** j()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object j() throws Throwable {
        Object o0 = null;
        o0 = api.W8.CoroutineScheduler$c.p;
        return o0;
    }

    /** b(I)V */
    public static void b(Object self, int taskMode) throws Throwable {
        Object o0 = null, oA1 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (taskMode != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.W8.CoroutineScheduler$c) self).o;
                    o0 = api.W8.CoroutineScheduler.f();
                    l1 = -2097152L;
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).addAndGet(oA1, l1);
                    oA1 = ((api.W8.CoroutineScheduler$c) self).state;
                    o0 = api.W8.CoroutineScheduler$d.TERMINATED;
                    if (oA1 == o0) { block = 4; continue; }
                case 3:
                    oA1 = api.W8.CoroutineScheduler$d.DORMANT;
                    ((api.W8.CoroutineScheduler$c) self).state = oA1;
                case 4:
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(Object self, int taskMode) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (taskMode != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.W8.CoroutineScheduler$d.BLOCKING;
                    taskMode = ((api.W8.CoroutineScheduler$c) self).u(oA1);
                    if (taskMode == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.W8.CoroutineScheduler$c) self).o;
                    ((api.W8.CoroutineScheduler) oA1).x0();
                case 4:
                    return;
            }
        }
    }

    /** d(LW8/h;)V */
    public static void d(Object self, Object task) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.W8.Tasks$h) task).taskContext;
        i0 = ((api.W8.Tasks$i) o0).b();
        ((api.W8.CoroutineScheduler$c) self).k(i0);
        ((api.W8.CoroutineScheduler$c) self).c(i0);
        o1 = ((api.W8.CoroutineScheduler$c) self).o;
        ((api.W8.CoroutineScheduler) o1).l0(task);
        ((api.W8.CoroutineScheduler$c) self).b(i0);
        return;
    }

    /** e(Z)LW8/h; */
    public static Object e(Object self, int scanLocalQueue) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (scanLocalQueue == 0) { block = 12; continue; }
                case 1:
                    oA1 = ((api.W8.CoroutineScheduler$c) self).o;
                    scanLocalQueue = ((api.W8.CoroutineScheduler) oA1).corePoolSize;
                    scanLocalQueue = scanLocalQueue * 2;
                    scanLocalQueue = ((api.W8.CoroutineScheduler$c) self).m(scanLocalQueue);
                    if (scanLocalQueue != 0) { block = 3; continue; }
                case 2:
                    scanLocalQueue = 1;
                    block = 4; continue;
                case 3:
                    scanLocalQueue = 0;
                    oA1 = null;
                case 4:
                    if (scanLocalQueue == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    o0 = ((api.W8.CoroutineScheduler$c) self).localQueue;
                    o0 = ((api.W8.WorkQueue) o0).g();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    if (scanLocalQueue != 0) { block = 14; continue; }
                case 10:
                    oA1 = ((api.W8.CoroutineScheduler$c) self).o();
                    if (oA1 == null) { block = 14; continue; }
                case 11:
                    return oA1;
                case 12:
                    oA1 = ((api.W8.CoroutineScheduler$c) self).o();
                    if (oA1 == null) { block = 14; continue; }
                case 13:
                    return oA1;
                case 14:
                    scanLocalQueue = 3;
                    oA1 = ((api.W8.CoroutineScheduler$c) self).v(scanLocalQueue);
                    return oA1;
            }
        }
    }

    /** f()LW8/h; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.CoroutineScheduler$c) self).localQueue;
                    o0 = ((api.W8.WorkQueue) o0).h();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    o0 = ((api.W8.CoroutineScheduler) o0).globalBlockingQueue;
                    o0 = ((api.U8.LockFreeTaskQueue$r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.Tasks$h.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    o0 = ((api.W8.CoroutineScheduler$c) self).v(i0);
                case 3:
                    return o0;
            }
        }
    }

    /** g(Z)LW8/h; */
    public static Object g(Object self, int mayHaveLocalTasks) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.W8.CoroutineScheduler$c) self).s();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.W8.CoroutineScheduler$c) self).e(mayHaveLocalTasks);
                    return oA1;
                case 2:
                    oA1 = ((api.W8.CoroutineScheduler$c) self).f();
                    return oA1;
            }
        }
    }

    /** h()I */
    public static int getIndexInArray(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.W8.CoroutineScheduler$c) self).indexInArray;
        return i0;
    }

    /** i()Ljava/lang/Object; */
    public static Object getNextParkedWorker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W8.CoroutineScheduler$c) self).nextParkedWorker;
        return o0;
    }

    /** k(I)V */
    public static void k(Object self, int mode) throws Throwable {
        Object o0 = null, oA1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    ((api.W8.CoroutineScheduler$c) self).terminationDeadline = l0;
                    oA1 = ((api.W8.CoroutineScheduler$c) self).state;
                    o0 = api.W8.CoroutineScheduler$d.PARKING;
                    if (oA1 != o0) { block = 2; continue; }
                case 1:
                    oA1 = api.W8.CoroutineScheduler$d.BLOCKING;
                    ((api.W8.CoroutineScheduler$c) self).state = oA1;
                case 2:
                    return;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.CoroutineScheduler$c) self).nextParkedWorker;
                    o1 = api.W8.CoroutineScheduler.s;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** m(I)I */
    public static int m(Object self, int upperBound) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.W8.CoroutineScheduler$c) self).rngState;
                    i1 = i0 << 13;
                    i0 = i0 ^ i1;
                    i1 = i0 >> 17;
                    i0 = i0 ^ i1;
                    i1 = i0 << 5;
                    i0 = i0 ^ i1;
                    ((api.W8.CoroutineScheduler$c) self).rngState = i0;
                    i1 = upperBound + -1;
                    i2 = i1 & upperBound;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    upperBound = i0 & i1;
                    return upperBound;
                case 2:
                    i1 = 0x7fffffff;
                    i0 = i0 & i1;
                    i0 = i0 % upperBound;
                    return i0;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.W8.CoroutineScheduler$c) self).terminationDeadline;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    l0 = api.java.lang.System.nanoTime();
                    o4 = ((api.W8.CoroutineScheduler$c) self).o;
                    l4 = ((api.W8.CoroutineScheduler) o4).idleWorkerKeepAliveNs;
                    l0 = l0 + l4;
                    ((api.W8.CoroutineScheduler$c) self).terminationDeadline = l0;
                case 2:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    l0 = ((api.W8.CoroutineScheduler) o0).idleWorkerKeepAliveNs;
                    api.java.util.concurrent.locks.LockSupport.parkNanos(l0);
                    l0 = api.java.lang.System.nanoTime();
                    l4 = ((api.W8.CoroutineScheduler$c) self).terminationDeadline;
                    l0 = l0 - l4;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    ((api.W8.CoroutineScheduler$c) self).terminationDeadline = l2;
                    ((api.W8.CoroutineScheduler$c) self).w();
                case 4:
                    return;
            }
        }
    }

    /** o()LW8/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i0 = ((api.W8.CoroutineScheduler$c) self).m(i0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    o0 = ((api.W8.CoroutineScheduler) o0).globalCpuQueue;
                    o0 = ((api.U8.LockFreeTaskQueue$r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.Tasks$h.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    o0 = ((api.W8.CoroutineScheduler) o0).globalBlockingQueue;
                    o0 = ((api.U8.LockFreeTaskQueue$r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.Tasks$h.class);
                    return o0;
                case 4:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    o0 = ((api.W8.CoroutineScheduler) o0).globalBlockingQueue;
                    o0 = ((api.U8.LockFreeTaskQueue$r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.Tasks$h.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    o0 = ((api.W8.CoroutineScheduler) o0).globalCpuQueue;
                    o0 = ((api.U8.LockFreeTaskQueue$r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.W8.Tasks$h.class);
                    return o0;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = i0;
                case 2:
                    o2 = ((api.W8.CoroutineScheduler$c) self).o;
                    i2 = ((api.W8.CoroutineScheduler) o2).isTerminated();
                    if (i2 != 0) { block = 11; continue; }
                case 3:
                    o2 = ((api.W8.CoroutineScheduler$c) self).state;
                    o3 = api.W8.CoroutineScheduler$d.TERMINATED;
                    if (o2 == o3) { block = 11; continue; }
                case 4:
                    i2 = ((api.W8.CoroutineScheduler$c) self).mayHaveLocalTasks;
                    o2 = ((api.W8.CoroutineScheduler$c) self).g(i2);
                    l3 = 0L;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.W8.CoroutineScheduler$c) self).minDelayUntilStealableTaskNs = l3;
                    ((api.W8.CoroutineScheduler$c) self).d(o2);
                    block = 1; continue;
                case 6:
                    ((api.W8.CoroutineScheduler$c) self).mayHaveLocalTasks = i0;
                    l5 = ((api.W8.CoroutineScheduler$c) self).minDelayUntilStealableTaskNs;
                    i2 = Long.compare(l5, l3);
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    i1 = 1;
                    block = 2; continue;
                case 9:
                    o1 = api.W8.CoroutineScheduler$d.PARKING;
                    ((api.W8.CoroutineScheduler$c) self).u(o1);
                    api.java.lang.Thread.interrupted();
                    l1 = ((api.W8.CoroutineScheduler$c) self).minDelayUntilStealableTaskNs;
                    api.java.util.concurrent.locks.LockSupport.parkNanos(l1);
                    ((api.W8.CoroutineScheduler$c) self).minDelayUntilStealableTaskNs = l3;
                    block = 1; continue;
                case 10:
                    ((api.W8.CoroutineScheduler$c) self).t();
                    block = 2; continue;
                case 11:
                    o0 = api.W8.CoroutineScheduler$d.TERMINATED;
                    ((api.W8.CoroutineScheduler$c) self).u(o0);
                    return;
            }
        }
    }

    /** q(I)V */
    public static void setIndexInArray(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.W8.CoroutineScheduler$c) self).o;
                    o1 = ((api.W8.CoroutineScheduler) o1).schedulerName;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "-worker-";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    o1 = "TERMINATED";
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.String.valueOf(arg1);
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.Thread) self).setName(o0);
                    ((api.W8.CoroutineScheduler$c) self).indexInArray = arg1;
                    return;
            }
        }
    }

    /** r(Ljava/lang/Object;)V */
    public static void setNextParkedWorker(Object self, Object arg1) throws Throwable {
        ((api.W8.CoroutineScheduler$c) self).nextParkedWorker = arg1;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        ((api.W8.CoroutineScheduler$c) self).p();
        return;
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i7 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.CoroutineScheduler$c) self).state;
                    o1 = api.W8.CoroutineScheduler$d.CPU_ACQUIRED;
                    i2 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    o1 = api.W8.CoroutineScheduler.f();
                case 3:
                    l5 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(o0);
                    l3 = 9223367638808264704L;
                    l3 = l3 & l5;
                    i7 = 42;
                    l3 = l3 >> i7;
                    i3 = (int) l3;
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    block = 7; continue;
                case 5:
                    l3 = 4398046511104L;
                    l7 = l5 - l3;
                    o3 = api.W8.CoroutineScheduler.f();
                    o4 = o0;
                    i3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).compareAndSet(o4, l5, l7);
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    o0 = api.W8.CoroutineScheduler$d.CPU_ACQUIRED;
                    ((api.W8.CoroutineScheduler$c) self).state = o0;
                case 7:
                    return i2;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.W8.CoroutineScheduler$c) self).l();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    ((api.W8.CoroutineScheduler) o0).X(self);
                    return;
                case 2:
                    o0 = api.W8.CoroutineScheduler$c.p;
                    i1 = -1;
                    ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).set(self, i1);
                case 3:
                    i0 = ((api.W8.CoroutineScheduler$c) self).l();
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = api.W8.CoroutineScheduler$c.p;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    if (i0 != i1) { block = 9; continue; }
                case 5:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    i0 = ((api.W8.CoroutineScheduler) o0).isTerminated();
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.W8.CoroutineScheduler$c) self).state;
                    o2 = api.W8.CoroutineScheduler$d.TERMINATED;
                    if (o0 != o2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = api.W8.CoroutineScheduler$d.PARKING;
                    ((api.W8.CoroutineScheduler$c) self).u(o0);
                    api.java.lang.Thread.interrupted();
                    ((api.W8.CoroutineScheduler$c) self).n();
                    block = 3; continue;
                case 9:
                    return;
            }
        }
    }

    /** u(LW8/a$d;)Z */
    public static int u(Object self, Object newState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.CoroutineScheduler$c) self).state;
                    o1 = api.W8.CoroutineScheduler$d.CPU_ACQUIRED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.W8.CoroutineScheduler$c) self).o;
                    o3 = api.W8.CoroutineScheduler.f();
                    l4 = 4398046511104L;
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).addAndGet(o2, l4);
                case 5:
                    if (o0 == newState) { block = 7; continue; }
                case 6:
                    ((api.W8.CoroutineScheduler$c) self).state = newState;
                case 7:
                    return i1;
            }
        }
    }

    /** v(I)LW8/h; */
    public static Object v(Object self, int stealingMode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i10 = 0, i12 = 0, i14 = 0, i15 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.W8.CoroutineScheduler$c) o0).o;
                    o2 = api.W8.CoroutineScheduler.f();
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).get(o1);
                    l3 = 2097151L;
                    l1 = l1 & l3;
                    i1 = (int) l1;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    i2 = ((api.W8.CoroutineScheduler$c) o0).m(i1);
                    o4 = ((api.W8.CoroutineScheduler$c) o0).o;
                    l5 = 9223372036854775807L;
                    i7 = 0;
                    o7 = null;
                    l8 = l5;
                case 3:
                    l10 = 0L;
                    if (i7 >= i1) { block = 14; continue; }
                case 4:
                    i12 = 1;
                    i2 = i2 + i12;
                    if (i2 <= i1) { block = 6; continue; }
                case 5:
                    i2 = i12;
                case 6:
                    o12 = ((api.W8.CoroutineScheduler) o4).workers;
                    o12 = ((api.U8.ResizableAtomicArray) o12).b(i2);
                    o12 = bridge.Runtime.cast(o12, api.W8.CoroutineScheduler$c.class);
                    if (o12 == null) { block = 12; continue; }
                case 7:
                    if (o12 == o0) { block = 12; continue; }
                case 8:
                    o12 = ((api.W8.CoroutineScheduler$c) o12).localQueue;
                    o13 = ((api.W8.CoroutineScheduler$c) o0).stolenTask;
                    i14 = stealingMode;
                    l12 = ((api.W8.WorkQueue) o12).n(i14, o13);
                    l15 = -1L;
                    i15 = Long.compare(l12, l15);
                    if (i15 != 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.W8.CoroutineScheduler$c) o0).stolenTask;
                    o2 = ((api.kotlin.jvm.internal.Ref$G) o1).e;
                    o2 = bridge.Runtime.cast(o2, api.W8.Tasks$h.class);
                    ((api.kotlin.jvm.internal.Ref$G) o1).e = o3;
                    return o2;
                case 10:
                    i10 = Long.compare(l12, l10);
                    if (i10 <= 0) { block = 13; continue; }
                case 11:
                    l8 = api.java.lang.Math.min(l8, l12);
                    block = 13; continue;
                case 12:
                    i14 = stealingMode;
                case 13:
                    i7 = i7 + 1;
                    block = 3; continue;
                case 14:
                    i1 = Long.compare(l8, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    l8 = l10;
                case 17:
                    ((api.W8.CoroutineScheduler$c) o0).minDelayUntilStealableTaskNs = l8;
                    return o3;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i6 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.CoroutineScheduler$c) self).o;
                    o1 = ((api.W8.CoroutineScheduler) o0).workers;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        i2 = ((api.W8.CoroutineScheduler) o0).isTerminated();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o1);
                    return;
                case 4:
                    try {
                        o2 = api.W8.CoroutineScheduler.f();
                        l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).get(o0);
                        l4 = 2097151L;
                        l2 = l2 & l4;
                        i2 = (int) l2;
                        i3 = ((api.W8.CoroutineScheduler) o0).corePoolSize;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    if (i2 > i3) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(o1);
                    return;
                case 7:
                    try {
                        o2 = api.W8.CoroutineScheduler$c.p;
                        i3 = -1;
                        i6 = 1;
                        i2 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o2).compareAndSet(self, i3, i6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    bridge.Runtime.unlock(o1);
                    return;
                case 10:
                    try {
                        i2 = ((api.W8.CoroutineScheduler$c) self).indexInArray;
                        i3 = 0;
                        o3 = null;
                        ((api.W8.CoroutineScheduler$c) self).setIndexInArray(i3);
                        ((api.W8.CoroutineScheduler) o0).f0(self, i2, i3);
                        o3 = api.W8.CoroutineScheduler.f();
                        l6 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).getAndDecrement(o0);
                        l3 = l6 & l4;
                        i3 = (int) l3;
                        if (i3 == i2) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.W8.CoroutineScheduler) o0).workers;
                        o4 = ((api.U8.ResizableAtomicArray) o4).b(i3);
                        api.kotlin.jvm.internal.Intrinsics.d(o4);
                        o4 = bridge.Runtime.cast(o4, api.W8.CoroutineScheduler$c.class);
                        o5 = ((api.W8.CoroutineScheduler) o0).workers;
                        ((api.U8.ResizableAtomicArray) o5).c(i2, o4);
                        ((api.W8.CoroutineScheduler$c) o4).setIndexInArray(i2);
                        ((api.W8.CoroutineScheduler) o0).f0(o4, i3, i2);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o0 = ((api.W8.CoroutineScheduler) o0).workers;
                        i2 = 0;
                        o2 = null;
                        ((api.U8.ResizableAtomicArray) o0).c(i3, o2);
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(o1);
                    o0 = api.W8.CoroutineScheduler$d.TERMINATED;
                    ((api.W8.CoroutineScheduler$c) self).state = o0;
                    return;
                case 15:
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
