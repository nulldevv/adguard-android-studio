package lowered.p2;

/** JavaExecutorServiceView.kt (p2.s) */
public final class JavaExecutorServiceView$s {
    /** Lp2/O; */
    public Object executor;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object lock;
    /** Ljava/util/concurrent/locks/Condition; */
    public Object stateChanged;
    /** Ljava/util/LinkedHashSet; */
    public Object notStarted;
    public int unfinished;
    public boolean shutDown;

    /** <init>(Lp2/O;)V */
    public static void initialize(Object self, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.f(executor, o0);
        ((api.java.util.concurrent.AbstractExecutorService) self).$init();
        ((api.p2.JavaExecutorServiceView$s) self).executor = executor;
        executor = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) executor).$init();
        ((api.p2.JavaExecutorServiceView$s) self).lock = executor;
        executor = ((api.java.util.concurrent.locks.ReentrantLock) executor).newCondition();
        ((api.p2.JavaExecutorServiceView$s) self).stateChanged = executor;
        executor = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) executor).$init();
        ((api.p2.JavaExecutorServiceView$s) self).notStarted = executor;
        return;
    }

    /** f(Lp2/s;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.p2.JavaExecutorServiceView$s) arg1).m();
        return;
    }

    /** i(Lp2/s;Lp2/s$b;)Ljava/lang/Runnable; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.p2.JavaExecutorServiceView$s) arg1).o(arg2);
        return arg1;
    }

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p2.JavaExecutorServiceView$s) self).shutDown;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.p2.JavaExecutorServiceView$s) self).unfinished;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** J(Lp2/s$b;)Z */
    public static int J(Object self, Object task) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i1 = ((api.p2.JavaExecutorServiceView$b) task).getStarted();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    iA1 = 0;
                    task = null;
                    return iA1;
                case 4:
                    try {
                        o1 = ((api.p2.JavaExecutorServiceView$s) self).notStarted;
                        i1 = ((api.java.util.AbstractCollection) o1).remove(task);
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.p2.JavaExecutorServiceView$b) task).setCommand(o1);
                        iA1 = ((api.p2.JavaExecutorServiceView$s) self).unfinished;
                        iA1 = iA1 + -1;
                        ((api.p2.JavaExecutorServiceView$s) self).unfinished = iA1;
                        task = ((api.p2.JavaExecutorServiceView$s) self).stateChanged;
                        ((api.java.util.concurrent.locks.Condition) task).signalAll();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    task = caughtError;
                    block = 9; continue;
                case 8:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    iA1 = 1;
                    return iA1;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) task;
            }
        }
    }

    /** awaitTermination(JLjava/util/concurrent/TimeUnit;)Z */
    public static int awaitTermination(Object self, long timeout, Object unit) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.Intrinsics.f(unit, o0);
                    timeout = ((api.java.util.concurrent.TimeUnit) unit).toNanos(timeout);
                    unit = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) unit).lock();
                case 1:
                    try {
                        i0 = ((api.p2.JavaExecutorServiceView$s) self).B();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    l0 = 0L;
                    i0 = Long.compare(timeout, l0);
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.concurrent.locks.Lock) unit).unlock();
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
                case 5:
                    try {
                        o0 = ((api.p2.JavaExecutorServiceView$s) self).stateChanged;
                        timeout = ((api.java.util.concurrent.locks.Condition) o0).awaitNanos(timeout);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 1; continue;
                case 7:
                    oA1 = caughtError;
                    block = 9; continue;
                case 8:
                    ((api.java.util.concurrent.locks.Lock) unit).unlock();
                    iA1 = 1;
                    return iA1;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) unit).unlock();
                    throw (Throwable) oA1;
            }
        }
    }

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object command) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "command";
                    api.kotlin.jvm.internal.Intrinsics.f(command, o0);
                    o0 = api.p2.JavaExecutorServiceView$b.$allocate();
                    ((api.p2.JavaExecutorServiceView$b) o0).$init(self, command);
                    command = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) command).lock();
                case 1:
                    try {
                        i1 = ((api.p2.JavaExecutorServiceView$s) self).shutDown;
                        if (i1 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.p2.JavaExecutorServiceView$s) self).notStarted;
                        ((api.java.util.Collection) o1).add(o0);
                        i1 = ((api.p2.JavaExecutorServiceView$s) self).unfinished;
                        i1 = i1 + 1;
                        ((api.p2.JavaExecutorServiceView$s) self).unfinished = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) command).unlock();
                case 4:
                    try {
                        command = ((api.p2.JavaExecutorServiceView$s) self).executor;
                        o1 = api.p2.JavaExecutorServiceView$c.$allocate();
                        ((api.p2.JavaExecutorServiceView$c) o1).$init(o0);
                        ((api.p2.WorkExecutor$O) command).a(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return;
                case 6:
                    command = caughtError;
                    i0 = ((api.p2.JavaExecutorServiceView$s) self).J(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    throw (Throwable) command;
                case 8:
                    o0 = api.java.util.concurrent.RejectedExecutionException.$allocate();
                    o1 = "The executor refused the task";
                    ((api.java.util.concurrent.RejectedExecutionException) o0).$init(o1, command);
                    throw (Throwable) o0;
                case 9:
                    o0 = caughtError;
                    block = 11; continue;
                case 10:
                    try {
                        o0 = api.java.util.concurrent.RejectedExecutionException.$allocate();
                        o1 = "The view of the executor has been shut down";
                        ((api.java.util.concurrent.RejectedExecutionException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    ((api.java.util.concurrent.locks.Lock) command).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** isShutdown()Z */
    public static int isShutdown(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i1 = ((api.p2.JavaExecutorServiceView$s) self).shutDown;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return i1;
                case 3:
                    o1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
            }
        }
    }

    /** isTerminated()Z */
    public static int isTerminated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i1 = ((api.p2.JavaExecutorServiceView$s) self).B();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return i1;
                case 3:
                    o1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i1 = ((api.p2.JavaExecutorServiceView$s) self).unfinished;
                        i1 = i1 + -1;
                        ((api.p2.JavaExecutorServiceView$s) self).unfinished = i1;
                        o1 = ((api.p2.JavaExecutorServiceView$s) self).stateChanged;
                        ((api.java.util.concurrent.locks.Condition) o1).signalAll();
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 3:
                    o1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
            }
        }
    }

    /** o(Lp2/s$b;)Ljava/lang/Runnable; */
    public static Object o(Object self, Object task) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.p2.JavaExecutorServiceView$s) self).notStarted;
                        i1 = ((api.java.util.AbstractCollection) o1).remove(task);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    iA1 = 0;
                    task = null;
                    return task;
                case 4:
                    i1 = 1;
                case 5:
                    try {
                        ((api.p2.JavaExecutorServiceView$b) task).setStarted(i1);
                        task = ((api.p2.JavaExecutorServiceView$b) task).getCommand();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return task;
                case 7:
                    task = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) task;
            }
        }
    }

    /** shutdown()V */
    public static void shutdown(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                    i1 = 1;
                case 1:
                    try {
                        ((api.p2.JavaExecutorServiceView$s) self).shutDown = i1;
                        o1 = ((api.p2.JavaExecutorServiceView$s) self).stateChanged;
                        ((api.java.util.concurrent.locks.Condition) o1).signalAll();
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 3:
                    o1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
            }
        }
    }

    /** shutdownNow()Ljava/util/List; */
    public static Object shutdownNow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.JavaExecutorServiceView$s) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                    i1 = 1;
                case 1:
                    try {
                        ((api.p2.JavaExecutorServiceView$s) self).shutDown = i1;
                        o1 = api.java.util.ArrayList.$allocate();
                        o2 = ((api.p2.JavaExecutorServiceView$s) self).notStarted;
                        i2 = ((api.java.util.AbstractCollection) o2).size();
                        ((api.java.util.ArrayList) o1).$init(i2);
                        o2 = ((api.p2.JavaExecutorServiceView$s) self).notStarted;
                        o2 = ((api.java.util.AbstractCollection) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o2).hasNext();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o2).next();
                        o3 = bridge.Runtime.cast(o3, api.p2.JavaExecutorServiceView$b.class);
                        o4 = ((api.p2.JavaExecutorServiceView$b) o3).getCommand();
                        if (o4 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.ArrayList) o1).add(o4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i4 = 0;
                        o4 = null;
                        ((api.p2.JavaExecutorServiceView$b) o3).setCommand(o4);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.p2.JavaExecutorServiceView$s) self).unfinished;
                        o3 = ((api.p2.JavaExecutorServiceView$s) self).notStarted;
                        i3 = ((api.java.util.AbstractCollection) o3).size();
                        i2 = i2 - i3;
                        ((api.p2.JavaExecutorServiceView$s) self).unfinished = i2;
                        o2 = ((api.p2.JavaExecutorServiceView$s) self).notStarted;
                        ((api.java.util.AbstractCollection) o2).clear();
                        o2 = ((api.p2.JavaExecutorServiceView$s) self).stateChanged;
                        ((api.java.util.concurrent.locks.Condition) o2).signalAll();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return o1;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
            }
        }
    }

    /** submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future; */
    public static Object submit(Object self, Object task) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "task";
        api.kotlin.jvm.internal.Intrinsics.f(task, o0);
        o0 = api.p2.JavaExecutorServiceView$a.$allocate();
        i1 = 0;
        o1 = null;
        task = api.java.util.concurrent.Executors.callable(task, o1);
        o1 = "callable(...)";
        api.kotlin.jvm.internal.Intrinsics.e(task, o1);
        ((api.p2.JavaExecutorServiceView$a) o0).$init(task);
        task = ((api.p2.JavaExecutorServiceView$s) self).u(o0);
        return task;
    }

    /** submit(Ljava/lang/Runnable;Ljava/lang/Object;)Ljava/util/concurrent/Future; */
    public static Object submit2(Object self, Object task, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "task";
        api.kotlin.jvm.internal.Intrinsics.f(task, o0);
        o0 = api.p2.JavaExecutorServiceView$a.$allocate();
        task = api.java.util.concurrent.Executors.callable(task, arg2);
        arg2 = "callable(...)";
        api.kotlin.jvm.internal.Intrinsics.e(task, arg2);
        ((api.p2.JavaExecutorServiceView$a) o0).$init(task);
        task = ((api.p2.JavaExecutorServiceView$s) self).u(o0);
        return task;
    }

    /** submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future; */
    public static Object submit3(Object self, Object task) throws Throwable {
        Object o0 = null;
        o0 = "task";
        api.kotlin.jvm.internal.Intrinsics.f(task, o0);
        o0 = api.p2.JavaExecutorServiceView$a.$allocate();
        ((api.p2.JavaExecutorServiceView$a) o0).$init(task);
        task = ((api.p2.JavaExecutorServiceView$s) self).u(o0);
        return task;
    }

    /** u(Lp2/s$a;)Lp2/s$a; */
    public static Object u(Object self, Object task) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.p2.JavaExecutorServiceView$s) self).execute(task);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.p2.JavaExecutorServiceView$a) task).a();
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    return task;
                case 4:
                    throw (Throwable) o0;
            }
        }
    }
}
