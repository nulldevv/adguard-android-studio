package lowered.m3;

/** m3.t */
public final class t {
    /** Lm3/P; */
    public Object e;
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object i;
    /** Ljava/util/concurrent/locks/Condition; */
    public Object j;
    /** Ljava/util/LinkedHashSet; */
    public Object k;
    public int l;
    public boolean m;

    /** <init>(Lm3/P;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "executor";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.util.concurrent.AbstractExecutorService) self).$init();
        ((api.m3.t) self).e = arg1;
        arg1 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) arg1).$init();
        ((api.m3.t) self).i = arg1;
        arg1 = ((api.java.util.concurrent.locks.ReentrantLock) arg1).newCondition();
        ((api.m3.t) self).j = arg1;
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.m3.t) self).k = arg1;
        return;
    }

    /** f(Lm3/t;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.m3.t) arg1).n();
        return;
    }

    /** i(Lm3/t;Lm3/t$b;)Ljava/lang/Runnable; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.m3.t) arg1).p(arg2);
        return arg1;
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.m3.t) self).m;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.m3.t) self).l;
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

    /** K(Lm3/t$b;)Z */
    public static int K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i1 = ((api.m3.t$b) arg1).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    try {
                        o1 = ((api.m3.t) self).k;
                        i1 = ((api.java.util.AbstractCollection) o1).remove(arg1);
                        if (i1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.m3.t$b) arg1).d(o1);
                        iA1 = ((api.m3.t) self).l;
                        iA1 = iA1 + -1;
                        ((api.m3.t) self).l = iA1;
                        arg1 = ((api.m3.t) self).j;
                        ((api.java.util.concurrent.locks.Condition) arg1).signalAll();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    block = 9; continue;
                case 8:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    iA1 = 1;
                    return iA1;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** awaitTermination(JLjava/util/concurrent/TimeUnit;)Z */
    public static int awaitTermination(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unit";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.java.util.concurrent.TimeUnit) arg2).toNanos(arg1);
                    arg2 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) arg2).lock();
                case 1:
                    try {
                        i0 = ((api.m3.t) self).D();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.concurrent.locks.Lock) arg2).unlock();
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
                case 5:
                    try {
                        o0 = ((api.m3.t) self).j;
                        arg1 = ((api.java.util.concurrent.locks.Condition) o0).awaitNanos(arg1);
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
                    ((api.java.util.concurrent.locks.Lock) arg2).unlock();
                    iA1 = 1;
                    return iA1;
                case 9:
                    ((api.java.util.concurrent.locks.Lock) arg2).unlock();
                    throw (Throwable) oA1;
            }
        }
    }

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "command";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.m3.t$b.$allocate();
                    ((api.m3.t$b) o0).$init(self, arg1);
                    arg1 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) arg1).lock();
                case 1:
                    try {
                        i1 = ((api.m3.t) self).m;
                        if (i1 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.m3.t) self).k;
                        ((api.java.util.Collection) o1).add(o0);
                        i1 = ((api.m3.t) self).l;
                        i1 = i1 + 1;
                        ((api.m3.t) self).l = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) arg1).unlock();
                case 4:
                    try {
                        arg1 = ((api.m3.t) self).e;
                        o1 = api.m3.t$c.$allocate();
                        ((api.m3.t$c) o1).$init(o0);
                        ((api.m3.P) arg1).d(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return;
                case 6:
                    arg1 = caughtError;
                    i0 = ((api.m3.t) self).K(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    o0 = api.java.util.concurrent.RejectedExecutionException.$allocate();
                    o1 = "The executor refused the task";
                    ((api.java.util.concurrent.RejectedExecutionException) o0).$init(o1, arg1);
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
                    ((api.java.util.concurrent.locks.Lock) arg1).unlock();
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
                    o0 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i1 = ((api.m3.t) self).m;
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
                    o0 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i1 = ((api.m3.t) self).D();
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

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i1 = ((api.m3.t) self).l;
                        i1 = i1 + -1;
                        ((api.m3.t) self).l = i1;
                        o1 = ((api.m3.t) self).j;
                        ((api.java.util.concurrent.locks.Condition) o1).signalAll();
                        o1 = api.e7.E.a;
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

    /** p(Lm3/t$b;)Ljava/lang/Runnable; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.m3.t) self).k;
                        i1 = ((api.java.util.AbstractCollection) o1).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    i1 = 1;
                case 5:
                    try {
                        ((api.m3.t$b) arg1).e(i1);
                        arg1 = ((api.m3.t$b) arg1).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return arg1;
                case 7:
                    arg1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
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
                    o0 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                    i1 = 1;
                case 1:
                    try {
                        ((api.m3.t) self).m = i1;
                        o1 = ((api.m3.t) self).j;
                        ((api.java.util.concurrent.locks.Condition) o1).signalAll();
                        o1 = api.e7.E.a;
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
                    o0 = ((api.m3.t) self).i;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                    i1 = 1;
                case 1:
                    try {
                        ((api.m3.t) self).m = i1;
                        o1 = api.java.util.ArrayList.$allocate();
                        o2 = ((api.m3.t) self).k;
                        i2 = ((api.java.util.AbstractCollection) o2).size();
                        ((api.java.util.ArrayList) o1).$init(i2);
                        o2 = ((api.m3.t) self).k;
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
                        o3 = bridge.Runtime.cast(o3, api.m3.t$b.class);
                        o4 = ((api.m3.t$b) o3).a();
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
                        ((api.m3.t$b) o3).d(o4);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.m3.t) self).l;
                        o3 = ((api.m3.t) self).k;
                        i3 = ((api.java.util.AbstractCollection) o3).size();
                        i2 = i2 - i3;
                        ((api.m3.t) self).l = i2;
                        o2 = ((api.m3.t) self).k;
                        ((api.java.util.AbstractCollection) o2).clear();
                        o2 = ((api.m3.t) self).j;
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
    public static Object submit(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "task";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.m3.t$a.$allocate();
        i1 = 0;
        o1 = null;
        arg1 = api.java.util.concurrent.Executors.callable(arg1, o1);
        o1 = "callable(...)";
        api.kotlin.jvm.internal.p.f(arg1, o1);
        ((api.m3.t$a) o0).$init(arg1);
        arg1 = ((api.m3.t) self).v(o0);
        return arg1;
    }

    /** submit(Ljava/lang/Runnable;Ljava/lang/Object;)Ljava/util/concurrent/Future; */
    public static Object submit$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "task";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.m3.t$a.$allocate();
        arg1 = api.java.util.concurrent.Executors.callable(arg1, arg2);
        arg2 = "callable(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.m3.t$a) o0).$init(arg1);
        arg1 = ((api.m3.t) self).v(o0);
        return arg1;
    }

    /** submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future; */
    public static Object submit$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "task";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.m3.t$a.$allocate();
        ((api.m3.t$a) o0).$init(arg1);
        arg1 = ((api.m3.t) self).v(o0);
        return arg1;
    }

    /** v(Lm3/t$a;)Lm3/t$a; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.m3.t) self).execute(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.m3.t$a) arg1).a();
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    throw (Throwable) o0;
            }
        }
    }
}
