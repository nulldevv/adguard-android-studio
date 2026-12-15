package lowered.W8;

/** CoroutineScheduler.kt (W8.a) */
public final class CoroutineScheduler {
    /** LW8/a$a; */
    public static Object o;
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object p;
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object q;
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object r;
    /** LU8/F; */
    public static Object s;
    public volatile int _isTerminated;
    public volatile long controlState;
    public int corePoolSize;
    public int maxPoolSize;
    public long idleWorkerKeepAliveNs;
    public String schedulerName;
    /** LW8/d; */
    public Object globalCpuQueue;
    /** LW8/d; */
    public Object globalBlockingQueue;
    /** LU8/A; */
    public Object workers;
    public volatile long parkedWorkersStack;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.W8.CoroutineScheduler$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.W8.CoroutineScheduler$a) o0).$init(o1);
        api.W8.CoroutineScheduler.o = o0;
        o0 = "parkedWorkersStack";
        o1 = api.W8.CoroutineScheduler.class;
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o1, o0);
        api.W8.CoroutineScheduler.p = o0;
        o0 = "controlState";
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o1, o0);
        api.W8.CoroutineScheduler.q = o0;
        o0 = "_isTerminated";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o1, o0);
        api.W8.CoroutineScheduler.r = o0;
        o0 = api.U8.Symbol.$allocate();
        o1 = "NOT_IN_STACK";
        ((api.U8.Symbol) o0).$init(o1);
        api.W8.CoroutineScheduler.s = o0;
        return;
    }

    /** <init>(IIJLjava/lang/String;)V */
    public static void initialize(Object self, int corePoolSize, int maxPoolSize, long idleWorkerKeepAliveNs, Object schedulerName) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, iA3 = 0, iA5 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.W8.CoroutineScheduler) self).corePoolSize = corePoolSize;
                    ((api.W8.CoroutineScheduler) self).maxPoolSize = maxPoolSize;
                    ((api.W8.CoroutineScheduler) self).idleWorkerKeepAliveNs = idleWorkerKeepAliveNs;
                    ((api.W8.CoroutineScheduler) self).schedulerName = schedulerName;
                    iA5 = 1;
                    if (corePoolSize < iA5) { block = 8; continue; }
                case 1:
                    schedulerName = "Max pool size ";
                    if (maxPoolSize < corePoolSize) { block = 7; continue; }
                case 2:
                    i0 = 0x1ffffe;
                    if (maxPoolSize > i0) { block = 6; continue; }
                case 3:
                    l0 = 0L;
                    maxPoolSize = Long.compare(idleWorkerKeepAliveNs, l0);
                    if (maxPoolSize <= 0) { block = 5; continue; }
                case 4:
                    oA2 = api.W8.Tasks$d.$allocate();
                    ((api.W8.Tasks$d) oA2).$init();
                    ((api.W8.CoroutineScheduler) self).globalCpuQueue = oA2;
                    oA2 = api.W8.Tasks$d.$allocate();
                    ((api.W8.Tasks$d) oA2).$init();
                    ((api.W8.CoroutineScheduler) self).globalBlockingQueue = oA2;
                    oA2 = api.U8.ResizableAtomicArray.$allocate();
                    iA3 = corePoolSize + 1;
                    iA3 = iA3 * 2;
                    ((api.U8.ResizableAtomicArray) oA2).$init(iA3);
                    ((api.W8.CoroutineScheduler) self).workers = oA2;
                    lA1 = (long) corePoolSize;
                    iA3 = 42;
                    lA1 = lA1 << iA3;
                    ((api.W8.CoroutineScheduler) self).controlState = lA1;
                    corePoolSize = 0;
                    oA1 = null;
                    ((api.W8.CoroutineScheduler) self)._isTerminated = corePoolSize;
                    return;
                case 5:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    oA2 = "Idle worker keep alive time ";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    ((api.java.lang.StringBuilder) oA1).append(idleWorkerKeepAliveNs);
                    oA2 = " must be positive";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 6:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(schedulerName);
                    ((api.java.lang.StringBuilder) oA1).append(maxPoolSize);
                    oA2 = " should not exceed maximal supported number of threads 2097150";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 7:
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    ((api.java.lang.StringBuilder) oA3).append(schedulerName);
                    ((api.java.lang.StringBuilder) oA3).append(maxPoolSize);
                    oA2 = " should be greater than or equals to core pool size ";
                    ((api.java.lang.StringBuilder) oA3).append(oA2);
                    ((api.java.lang.StringBuilder) oA3).append(corePoolSize);
                    oA1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 8:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "Core pool size ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(corePoolSize);
                    oA1 = " should be at least 1";
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** K(LW8/a;Ljava/lang/Runnable;LW8/i;ZILjava/lang/Object;)V */
    public static void K(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.W8.Tasks$l.g;
                case 2:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA3 = null;
                case 4:
                    ((api.W8.CoroutineScheduler) arg1).D(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** P0(LW8/a;JILjava/lang/Object;)Z */
    public static int P0(Object arg1, long arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.W8.CoroutineScheduler.q;
                    arg2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) oA1).get(arg1);
                case 2:
                    iA0 = ((api.W8.CoroutineScheduler) arg1).I0(arg2);
                    return iA0;
            }
        }
    }

    /** f()Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.W8.CoroutineScheduler.q;
        return o0;
    }

    /** D(Ljava/lang/Runnable;LW8/i;Z)V */
    public static void D(Object self, Object arg1, Object taskContext, int tailDispatch) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.P8.AbstractTimeSource$b) o0).d();
                case 2:
                    arg1 = ((api.W8.CoroutineScheduler) self).p(arg1, taskContext);
                    taskContext = ((api.W8.Tasks$h) arg1).taskContext;
                    iA2 = ((api.W8.Tasks$i) taskContext).b();
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA2 != i1) { block = 4; continue; }
                case 3:
                    iA2 = i1;
                    block = 5; continue;
                case 4:
                    iA2 = i0;
                case 5:
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    o2 = api.W8.CoroutineScheduler.q;
                    l3 = 2097152L;
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).addAndGet(self, l3);
                    block = 8; continue;
                case 7:
                    l2 = 0L;
                case 8:
                    o4 = ((api.W8.CoroutineScheduler) self).v();
                    arg1 = ((api.W8.CoroutineScheduler) self).E0(o4, arg1, tailDispatch);
                    if (arg1 == null) { block = 12; continue; }
                case 9:
                    iA1 = ((api.W8.CoroutineScheduler) self).i(arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = api.java.util.concurrent.RejectedExecutionException.$allocate();
                    taskContext = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) taskContext).$init();
                    oA3 = ((api.W8.CoroutineScheduler) self).schedulerName;
                    ((api.java.lang.StringBuilder) taskContext).append(oA3);
                    oA3 = " was terminated";
                    ((api.java.lang.StringBuilder) taskContext).append(oA3);
                    taskContext = ((api.java.lang.StringBuilder) taskContext).$toString();
                    ((api.java.util.concurrent.RejectedExecutionException) arg1).$init(taskContext);
                    throw (Throwable) arg1;
                case 12:
                    if (tailDispatch == 0) { block = 15; continue; }
                case 13:
                    if (o4 == null) { block = 15; continue; }
                case 14:
                    i0 = i1;
                case 15:
                    if (iA2 == 0) { block = 17; continue; }
                case 16:
                    ((api.W8.CoroutineScheduler) self).s0(l2, i0);
                    block = 20; continue;
                case 17:
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    ((api.W8.CoroutineScheduler) self).x0();
                case 20:
                    return;
            }
        }
    }

    /** E0(LW8/a$c;LW8/h;Z)LW8/h; */
    public static Object E0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o0 = ((api.W8.CoroutineScheduler$c) arg1).state;
                    o1 = api.W8.CoroutineScheduler$d.TERMINATED;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    o0 = ((api.W8.Tasks$h) arg2).taskContext;
                    i0 = ((api.W8.Tasks$i) o0).b();
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.W8.CoroutineScheduler$c) arg1).state;
                    o1 = api.W8.CoroutineScheduler$d.BLOCKING;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    return arg2;
                case 7:
                    i0 = 1;
                    ((api.W8.CoroutineScheduler$c) arg1).mayHaveLocalTasks = i0;
                    arg1 = ((api.W8.CoroutineScheduler$c) arg1).localQueue;
                    arg1 = ((api.W8.WorkQueue) arg1).a(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** I0(J)Z */
    public static int I0(Object self, long state) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 2097151L;
                    l0 = l0 & state;
                    i0 = (int) l0;
                    l1 = 4398044413952L;
                    state = state & l1;
                    i1 = 21;
                    state = state >> i1;
                    iA1 = (int) state;
                    i0 = i0 - iA1;
                    iA1 = 0;
                    oA1 = null;
                    iA2 = api.z7.l.c(i0, iA1);
                    i0 = ((api.W8.CoroutineScheduler) self).corePoolSize;
                    if (iA2 >= i0) { block = 6; continue; }
                case 1:
                    iA2 = ((api.W8.CoroutineScheduler) self).n();
                    i0 = 1;
                    if (iA2 != i0) { block = 4; continue; }
                case 2:
                    i1 = ((api.W8.CoroutineScheduler) self).corePoolSize;
                    if (i1 <= i0) { block = 4; continue; }
                case 3:
                    ((api.W8.CoroutineScheduler) self).n();
                case 4:
                    if (iA2 <= 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    return iA1;
            }
        }
    }

    /** N(LW8/a$c;)I */
    public static int N(Object self, Object worker) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    worker = ((api.W8.CoroutineScheduler$c) worker).getNextParkedWorker();
                case 1:
                    o0 = api.W8.CoroutineScheduler.s;
                    if (worker != o0) { block = 3; continue; }
                case 2:
                    iA1 = -1;
                    return iA1;
                case 3:
                    if (worker != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    worker = null;
                    return iA1;
                case 5:
                    worker = bridge.Runtime.cast(worker, api.W8.CoroutineScheduler$c.class);
                    i0 = ((api.W8.CoroutineScheduler$c) worker).getIndexInArray();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    worker = ((api.W8.CoroutineScheduler$c) worker).getNextParkedWorker();
                    block = 1; continue;
            }
        }
    }

    /** Q0()Z */
    public static int Q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.CoroutineScheduler) self).R();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = api.W8.CoroutineScheduler$c.j();
                    i3 = -1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o2).compareAndSet(o0, i3, i1);
                    if (i1 == 0) { block = 0; continue; }
                case 3:
                    api.java.util.concurrent.locks.LockSupport.unpark(o0);
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** R()LW8/a$c; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W8.CoroutineScheduler.p;
                case 1:
                    l3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    l1 = 2097151L;
                    l1 = l1 & l3;
                    i1 = (int) l1;
                    o2 = ((api.W8.CoroutineScheduler) self).workers;
                    o1 = ((api.U8.ResizableAtomicArray) o2).b(i1);
                    o7 = o1;
                    o7 = bridge.Runtime.cast(o7, api.W8.CoroutineScheduler$c.class);
                    if (o7 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 3:
                    l1 = 2097152L;
                    l1 = l1 + l3;
                    l5 = -2097152L;
                    l1 = l1 & l5;
                    i5 = ((api.W8.CoroutineScheduler) self).N(o7);
                    if (i5 < 0) { block = 1; continue; }
                case 4:
                    o6 = api.W8.CoroutineScheduler.p;
                    l8 = (long) i5;
                    l8 = l8 | l1;
                    o1 = o6;
                    o2 = self;
                    l5 = l8;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).compareAndSet(o2, l3, l5);
                    if (i1 == 0) { block = 1; continue; }
                case 5:
                    o0 = api.W8.CoroutineScheduler.s;
                    ((api.W8.CoroutineScheduler$c) o7).setNextParkedWorker(o0);
                    return o7;
            }
        }
    }

    /** X(LW8/a$c;)Z */
    public static int X(Object self, Object worker) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.CoroutineScheduler$c) worker).getNextParkedWorker();
                    o1 = api.W8.CoroutineScheduler.s;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    worker = null;
                    return iA1;
                case 2:
                    o0 = api.W8.CoroutineScheduler.p;
                case 3:
                    l3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    l1 = 2097151L;
                    l1 = l1 & l3;
                    i1 = (int) l1;
                    l5 = 2097152L;
                    l5 = l5 + l3;
                    l7 = -2097152L;
                    l5 = l5 & l7;
                    i2 = ((api.W8.CoroutineScheduler$c) worker).getIndexInArray();
                    o7 = ((api.W8.CoroutineScheduler) self).workers;
                    o1 = ((api.U8.ResizableAtomicArray) o7).b(i1);
                    ((api.W8.CoroutineScheduler$c) worker).setNextParkedWorker(o1);
                    o1 = api.W8.CoroutineScheduler.p;
                    l7 = (long) i2;
                    l5 = l5 | l7;
                    o2 = self;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).compareAndSet(o2, l3, l5);
                    if (i1 == 0) { block = 3; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 10000L;
        ((api.W8.CoroutineScheduler) self).p0(l0);
        return;
    }

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object command) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = command;
        api.W8.CoroutineScheduler.K(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** f0(LW8/a$c;II)V */
    public static void f0(Object self, Object worker, int oldIndex, int newIndex) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W8.CoroutineScheduler.p;
                case 1:
                    l3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    l1 = 2097151L;
                    l1 = l1 & l3;
                    i1 = (int) l1;
                    l5 = 2097152L;
                    l5 = l5 + l3;
                    l7 = -2097152L;
                    l5 = l5 & l7;
                    if (i1 != oldIndex) { block = 5; continue; }
                case 2:
                    if (newIndex != 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.W8.CoroutineScheduler) self).N(worker);
                    block = 5; continue;
                case 4:
                    i1 = newIndex;
                case 5:
                    if (i1 < 0) { block = 1; continue; }
                case 6:
                    o2 = api.W8.CoroutineScheduler.p;
                    l7 = (long) i1;
                    l5 = l5 | l7;
                    o1 = o2;
                    o2 = self;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).compareAndSet(o2, l3, l5);
                    if (i1 == 0) { block = 1; continue; }
                case 7:
                    return;
            }
        }
    }

    /** i(LW8/h;)Z */
    public static int i(Object self, Object task) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.Tasks$h) task).taskContext;
                    i0 = ((api.W8.Tasks$i) o0).b();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.W8.CoroutineScheduler) self).globalBlockingQueue;
                    iA1 = ((api.U8.LockFreeTaskQueue$r) o0).a(task);
                    block = 3; continue;
                case 2:
                    o0 = ((api.W8.CoroutineScheduler) self).globalCpuQueue;
                    iA1 = ((api.U8.LockFreeTaskQueue$r) o0).a(task);
                case 3:
                    return iA1;
            }
        }
    }

    /** isTerminated()Z */
    public static int isTerminated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W8.CoroutineScheduler.r;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    if (i0 == 0) { block = 2; continue; }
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

    /** l0(LW8/h;)V */
    public static void l0(Object self, Object task) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.lang.Runnable) task).run();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    task = api.P8.AbstractTimeSource$c.a();
                    if (task == null) { block = 7; continue; }
                case 2:
                    ((api.P8.AbstractTimeSource$b) task).e();
                    block = 7; continue;
                case 3:
                    task = caughtError;
                case 4:
                    try {
                        o0 = api.java.lang.Thread.currentThread();
                        o1 = ((api.java.lang.Thread) o0).getUncaughtExceptionHandler();
                        ((api.java.lang.Thread$UncaughtExceptionHandler) o1).uncaughtException(o0, task);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    task = api.P8.AbstractTimeSource$c.a();
                    if (task == null) { block = 7; continue; }
                case 6:
                    block = 2; continue;
                case 7:
                    return;
                case 8:
                    task = caughtError;
                    o0 = api.P8.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.P8.AbstractTimeSource$b) o0).e();
                case 10:
                    throw (Throwable) task;
            }
        }
    }

    /** n()I */
    public static int n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W8.CoroutineScheduler) self).workers;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.W8.CoroutineScheduler) self).isTerminated();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    i0 = -1;
                    return i0;
                case 4:
                    try {
                        o1 = api.W8.CoroutineScheduler.q;
                        l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(self);
                        l4 = 2097151L;
                        l6 = l2 & l4;
                        i6 = (int) l6;
                        l7 = 4398044413952L;
                        l2 = l2 & l7;
                        i7 = 21;
                        l2 = l2 >> i7;
                        i2 = (int) l2;
                        i2 = i6 - i2;
                        i3 = 0;
                        o3 = null;
                        i2 = api.z7.l.c(i2, i3);
                        i7 = ((api.W8.CoroutineScheduler) self).corePoolSize;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 5:
                    if (i2 < i7) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return i3;
                case 7:
                    try {
                        i7 = ((api.W8.CoroutineScheduler) self).maxPoolSize;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 8:
                    if (i6 < i7) { block = 10; continue; }
                case 9:
                    bridge.Runtime.unlock(o0);
                    return i3;
                case 10:
                    try {
                        o3 = api.W8.CoroutineScheduler.f();
                        l6 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).get(self);
                        l6 = l6 & l4;
                        i3 = (int) l6;
                        i3 = i3 + 1;
                        if (i3 <= 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 11:
                    try {
                        o6 = ((api.W8.CoroutineScheduler) self).workers;
                        o6 = ((api.U8.ResizableAtomicArray) o6).b(i3);
                        if (o6 != null) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 12:
                    try {
                        o6 = api.W8.CoroutineScheduler$c.$allocate();
                        ((api.W8.CoroutineScheduler$c) o6).$init(self, i3);
                        o7 = ((api.W8.CoroutineScheduler) self).workers;
                        ((api.U8.ResizableAtomicArray) o7).c(i3, o6);
                        l7 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).incrementAndGet(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 13:
                    l4 = l4 & l7;
                    i1 = (int) l4;
                    if (i3 != i1) { block = 15; continue; }
                case 14:
                    i2 = i2 + 1;
                    bridge.Runtime.unlock(o0);
                    ((api.java.lang.Thread) o6).start();
                    return i2;
                case 15:
                    try {
                        o1 = "Failed requirement.";
                        o2 = api.java.lang.IllegalArgumentException.$allocate();
                        o1 = ((api.java.lang.Object) o1).$toString();
                        ((api.java.lang.IllegalArgumentException) o2).$init(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 17:
                    try {
                        o1 = "Failed requirement.";
                        o2 = api.java.lang.IllegalArgumentException.$allocate();
                        o1 = ((api.java.lang.Object) o1).$toString();
                        ((api.java.lang.IllegalArgumentException) o2).$init(o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 18:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** p(Ljava/lang/Runnable;LW8/i;)LW8/h; */
    public static Object p(Object self, Object arg1, Object taskContext) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W8.Tasks$l.f;
                    l0 = ((api.W8.Tasks$g) o0).a();
                    i2 = (arg1 instanceof api.W8.Tasks$h ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.W8.Tasks$h.class);
                    ((api.W8.Tasks$h) arg1).submissionTime = l0;
                    ((api.W8.Tasks$h) arg1).taskContext = taskContext;
                    return arg1;
                case 2:
                    o2 = api.W8.Tasks$k.$allocate();
                    ((api.W8.Tasks$k) o2).$init(arg1, l0, taskContext);
                    return o2;
            }
        }
    }

    /** p0(J)V */
    public static void p0(Object self, long timeout) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W8.CoroutineScheduler.r;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).compareAndSet(self, i1, i2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.W8.CoroutineScheduler) self).v();
                    o1 = ((api.W8.CoroutineScheduler) self).workers;
                    bridge.Runtime.lock(o1);
                case 3:
                    try {
                        o3 = api.W8.CoroutineScheduler.f();
                        l3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).get(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 4:
                    l5 = 2097151L;
                    l3 = l3 & l5;
                    i3 = (int) l3;
                    bridge.Runtime.unlock(o1);
                    if (i2 > i3) { block = 12; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    o4 = ((api.W8.CoroutineScheduler) self).workers;
                    o4 = ((api.U8.ResizableAtomicArray) o4).b(i1);
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o4 = bridge.Runtime.cast(o4, api.W8.CoroutineScheduler$c.class);
                    if (o4 == o0) { block = 10; continue; }
                case 7:
                    i5 = ((api.java.lang.Thread) o4).isAlive();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    api.java.util.concurrent.locks.LockSupport.unpark(o4);
                    ((api.java.lang.Thread) o4).join(timeout);
                    block = 7; continue;
                case 9:
                    o4 = ((api.W8.CoroutineScheduler$c) o4).localQueue;
                    o5 = ((api.W8.CoroutineScheduler) self).globalBlockingQueue;
                    ((api.W8.WorkQueue) o4).f(o5);
                case 10:
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 12:
                    oA1 = ((api.W8.CoroutineScheduler) self).globalBlockingQueue;
                    ((api.U8.LockFreeTaskQueue$r) oA1).b();
                    oA1 = ((api.W8.CoroutineScheduler) self).globalCpuQueue;
                    ((api.U8.LockFreeTaskQueue$r) oA1).b();
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    oA1 = ((api.W8.CoroutineScheduler$c) o0).g(i2);
                    if (oA1 != null) { block = 20; continue; }
                case 15:
                    oA1 = ((api.W8.CoroutineScheduler) self).globalCpuQueue;
                    oA1 = ((api.U8.LockFreeTaskQueue$r) oA1).d();
                    oA1 = bridge.Runtime.cast(oA1, api.W8.Tasks$h.class);
                    if (oA1 != null) { block = 20; continue; }
                case 16:
                    oA1 = ((api.W8.CoroutineScheduler) self).globalBlockingQueue;
                    oA1 = ((api.U8.LockFreeTaskQueue$r) oA1).d();
                    oA1 = bridge.Runtime.cast(oA1, api.W8.Tasks$h.class);
                    if (oA1 != null) { block = 20; continue; }
                case 17:
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    oA1 = api.W8.CoroutineScheduler$d.TERMINATED;
                    ((api.W8.CoroutineScheduler$c) o0).u(oA1);
                case 19:
                    oA1 = api.W8.CoroutineScheduler.p;
                    l0 = 0L;
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) oA1).set(self, l0);
                    oA1 = api.W8.CoroutineScheduler.q;
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) oA1).set(self, l0);
                    return;
                case 20:
                    ((api.W8.CoroutineScheduler) self).l0(oA1);
                    block = 13; continue;
                case 21:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** s0(JZ)V */
    public static void s0(Object self, long stateSnapshot, int skipUnpark) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (skipUnpark == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    skipUnpark = ((api.W8.CoroutineScheduler) self).Q0();
                    if (skipUnpark == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    iA1 = ((api.W8.CoroutineScheduler) self).I0(stateSnapshot);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    ((api.W8.CoroutineScheduler) self).Q0();
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l2 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.W8.CoroutineScheduler) self).workers;
                    i1 = ((api.U8.ResizableAtomicArray) o1).a();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = i2;
                    i5 = i4;
                    i6 = i5;
                    i7 = i6;
                    i8 = i3;
                case 1:
                    if (i8 >= i1) { block = 17; continue; }
                case 2:
                    o9 = ((api.W8.CoroutineScheduler) self).workers;
                    o9 = ((api.U8.ResizableAtomicArray) o9).b(i8);
                    o9 = bridge.Runtime.cast(o9, api.W8.CoroutineScheduler$c.class);
                    if (o9 != null) { block = 4; continue; }
                case 3:
                    block = 16; continue;
                case 4:
                    o10 = ((api.W8.CoroutineScheduler$c) o9).localQueue;
                    i10 = ((api.W8.WorkQueue) o10).getSize();
                    o9 = ((api.W8.CoroutineScheduler$c) o9).state;
                    o11 = api.W8.CoroutineScheduler$b.a;
                    i9 = ((api.java.lang.Enum) o9).ordinal();
                    i9 = ((int[]) o11)[i9];
                    if (i9 == i3) { block = 15; continue; }
                case 5:
                    i11 = 2;
                    if (i9 == i11) { block = 14; continue; }
                case 6:
                    i11 = 3;
                    if (i9 == i11) { block = 13; continue; }
                case 7:
                    i11 = 4;
                    if (i9 == i11) { block = 11; continue; }
                case 8:
                    i10 = 5;
                    if (i9 == i10) { block = 10; continue; }
                case 9:
                    block = 16; continue;
                case 10:
                    i7 = i7 + 1;
                    block = 16; continue;
                case 11:
                    i6 = i6 + 1;
                    if (i10 <= 0) { block = 16; continue; }
                case 12:
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(i10);
                    i10 = 100;
                    ((api.java.lang.StringBuilder) o9).append$3(i10);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.java.util.Collection) o0).add(o9);
                    block = 16; continue;
                case 13:
                    i2 = i2 + 1;
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(i10);
                    i10 = 99;
                    ((api.java.lang.StringBuilder) o9).append$3(i10);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.java.util.Collection) o0).add(o9);
                    block = 16; continue;
                case 14:
                    i4 = i4 + 1;
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(i10);
                    i10 = 98;
                    ((api.java.lang.StringBuilder) o9).append$3(i10);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.java.util.Collection) o0).add(o9);
                    block = 16; continue;
                case 15:
                    i5 = i5 + 1;
                case 16:
                    i8 = i8 + 1;
                    block = 1; continue;
                case 17:
                    o1 = api.W8.CoroutineScheduler.q;
                    l8 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(self);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = ((api.W8.CoroutineScheduler) self).schedulerName;
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i3 = 64;
                    ((api.java.lang.StringBuilder) o1).append$3(i3);
                    o3 = api.P8.DebugStrings.getHexAddress(self);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = "[Pool Size {core = ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i3 = ((api.W8.CoroutineScheduler) self).corePoolSize;
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o3 = ", max = ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    i3 = ((api.W8.CoroutineScheduler) self).maxPoolSize;
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o3 = "}, Worker States {CPU = ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ", blocking = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i4);
                    o2 = ", parked = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i5);
                    o2 = ", dormant = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i6);
                    o2 = ", terminated = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i7);
                    o2 = "}, running workers queues = ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ", global CPU queue size = ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.W8.CoroutineScheduler) self).globalCpuQueue;
                    i0 = ((api.U8.LockFreeTaskQueue$r) o0).getSize();
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", global blocking queue size = ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.W8.CoroutineScheduler) self).globalBlockingQueue;
                    i0 = ((api.U8.LockFreeTaskQueue$r) o0).getSize();
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", Control State {created workers= ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    l2 = 2097151L;
                    l2 = l2 & l8;
                    i0 = (int) l2;
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", blocking tasks = ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    l2 = 4398044413952L;
                    l2 = l2 & l8;
                    i0 = 21;
                    l2 = l2 >> i0;
                    i0 = (int) l2;
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", CPUs acquired = ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.W8.CoroutineScheduler) self).corePoolSize;
                    l2 = 9223367638808264704L;
                    l2 = l2 & l8;
                    i4 = 42;
                    l2 = l2 >> i4;
                    i2 = (int) l2;
                    i0 = i0 - i2;
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = "}]";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }

    /** v()LW8/a$c; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Thread.currentThread();
                    i1 = (o0 instanceof api.W8.CoroutineScheduler$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.W8.CoroutineScheduler$c.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = api.W8.CoroutineScheduler$c.a(o0);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, self);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o2 = o0;
                case 6:
                    return o2;
            }
        }
    }

    /** x0()V */
    public static void x0(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.W8.CoroutineScheduler) self).Q0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    l2 = 0L;
                    i0 = api.W8.CoroutineScheduler.P0(self, l2, i0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.W8.CoroutineScheduler) self).Q0();
                    return;
            }
        }
    }
}
