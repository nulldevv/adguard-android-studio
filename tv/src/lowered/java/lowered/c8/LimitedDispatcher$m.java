package lowered.c8;

/** LimitedDispatcher.kt (c8.m) */
public final class LimitedDispatcher$m {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object m;
    /** LX7/D; */
    public Object dispatcher;
    public int parallelism;
    /** LX7/N; */
    public Object j;
    /** Lc8/r; */
    public Object queue;
    /** Ljava/lang/Object; */
    public Object workerAllocationLock;
    public volatile int runningWorkers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c8.LimitedDispatcher$m.class;
        o1 = "runningWorkers";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.c8.LimitedDispatcher$m.m = o0;
        return;
    }

    /** <init>(LX7/D;I)V */
    public static void initialize(Object self, Object dispatcher, int parallelism) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X7.CoroutineDispatcher) self).$init();
                    ((api.c8.LimitedDispatcher$m) self).dispatcher = dispatcher;
                    ((api.c8.LimitedDispatcher$m) self).parallelism = parallelism;
                    parallelism = (dispatcher instanceof api.X7.Delay ? 1 : 0);
                    if (parallelism == 0) { block = 2; continue; }
                case 1:
                    dispatcher = bridge.Runtime.cast(dispatcher, api.X7.Delay.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    dispatcher = null;
                case 3:
                    if (dispatcher != null) { block = 5; continue; }
                case 4:
                    dispatcher = api.X7.DefaultExecutor$M.a();
                case 5:
                    ((api.c8.LimitedDispatcher$m) self).j = dispatcher;
                    dispatcher = api.c8.LockFreeTaskQueue$r.$allocate();
                    parallelism = 0;
                    oA2 = null;
                    ((api.c8.LockFreeTaskQueue$r) dispatcher).$init(parallelism);
                    ((api.c8.LimitedDispatcher$m) self).queue = dispatcher;
                    dispatcher = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) dispatcher).$init();
                    ((api.c8.LimitedDispatcher$m) self).workerAllocationLock = dispatcher;
                    return;
            }
        }
    }

    /** A0(Lc8/m;)Ljava/lang/Runnable; */
    public static Object A0(Object arg1) throws Throwable {
        arg1 = ((api.c8.LimitedDispatcher$m) arg1).D0();
        return arg1;
    }

    /** N(Lc8/m;)LX7/D; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.c8.LimitedDispatcher$m) arg1).dispatcher;
        return arg1;
    }

    /** D0()Ljava/lang/Runnable; */
    public static Object D0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.LimitedDispatcher$m) self).queue;
                    o0 = ((api.c8.LockFreeTaskQueue$r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Runnable.class);
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.c8.LimitedDispatcher$m) self).workerAllocationLock;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.c8.LimitedDispatcher$m.m;
                        ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).decrementAndGet(self);
                        o2 = ((api.c8.LimitedDispatcher$m) self).queue;
                        i2 = ((api.c8.LockFreeTaskQueue$r) o2).getSize();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    bridge.Runtime.unlock(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 5:
                    try {
                        ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).incrementAndGet(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    block = 0; continue;
                case 7:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
                case 8:
                    return o0;
            }
        }
    }

    /** H0()Z */
    public static int H0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.LimitedDispatcher$m) self).workerAllocationLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.c8.LimitedDispatcher$m.m;
                        i2 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).get(self);
                        i3 = ((api.c8.LimitedDispatcher$m) self).parallelism;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i2 < i3) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).incrementAndGet(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    i0 = 1;
                    return i0;
                case 6:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** dispatch(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatch(Object self, Object context, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    context = ((api.c8.LimitedDispatcher$m) self).queue;
                    ((api.c8.LockFreeTaskQueue$r) context).a(arg2);
                    context = api.c8.LimitedDispatcher$m.m;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) context).get(self);
                    iA2 = ((api.c8.LimitedDispatcher$m) self).parallelism;
                    if (iA1 >= iA2) { block = 5; continue; }
                case 1:
                    iA1 = ((api.c8.LimitedDispatcher$m) self).H0();
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    context = ((api.c8.LimitedDispatcher$m) self).D0();
                    if (context != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = api.c8.LimitedDispatcher$a.$allocate();
                    ((api.c8.LimitedDispatcher$a) arg2).$init(self, context);
                    context = ((api.c8.LimitedDispatcher$m) self).dispatcher;
                    ((api.X7.CoroutineDispatcher) context).dispatch(self, arg2);
                case 5:
                    return;
            }
        }
    }

    /** dispatchYield(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatchYield(Object self, Object context, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    context = ((api.c8.LimitedDispatcher$m) self).queue;
                    ((api.c8.LockFreeTaskQueue$r) context).a(arg2);
                    context = api.c8.LimitedDispatcher$m.m;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) context).get(self);
                    iA2 = ((api.c8.LimitedDispatcher$m) self).parallelism;
                    if (iA1 >= iA2) { block = 5; continue; }
                case 1:
                    iA1 = ((api.c8.LimitedDispatcher$m) self).H0();
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    context = ((api.c8.LimitedDispatcher$m) self).D0();
                    if (context != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = api.c8.LimitedDispatcher$a.$allocate();
                    ((api.c8.LimitedDispatcher$a) arg2).$init(self, context);
                    context = ((api.c8.LimitedDispatcher$m) self).dispatcher;
                    ((api.X7.CoroutineDispatcher) context).dispatchYield(self, arg2);
                case 5:
                    return;
            }
        }
    }

    /** limitedParallelism(I)LX7/D; */
    public static Object limitedParallelism(Object self, int parallelism) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.c8.LimitedDispatcher$n.a(parallelism);
                    i0 = ((api.c8.LimitedDispatcher$m) self).parallelism;
                    if (parallelism < i0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    oA1 = ((api.X7.CoroutineDispatcher) self).limitedParallelism(parallelism);
                    return oA1;
            }
        }
    }
}
