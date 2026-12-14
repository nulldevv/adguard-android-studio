package lowered.p2;

/** p2.v */
public final class v {
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object a;
    /** Ljava/util/concurrent/locks/Condition; */
    public Object b;
    public long c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        ((api.p2.v) self).a = o0;
        o0 = ((api.java.util.concurrent.locks.ReentrantLock) o0).newCondition();
        ((api.p2.v) self).b = o0;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.v) self).b;
        ((api.java.util.concurrent.locks.Condition) o0).await();
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.v) self).a;
        ((api.java.util.concurrent.locks.ReentrantLock) o0).lock();
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l2 = 0L;
        o0 = ((api.p2.v) self).b;
        ((api.java.util.concurrent.locks.Condition) o0).signalAll();
        l0 = ((api.p2.v) self).c;
        l2 = 1L;
        l0 = l0 + l2;
        ((api.p2.v) self).c = l0;
        return;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.p2.v) self).a;
        ((api.java.util.concurrent.locks.ReentrantLock) o0).unlock();
        return;
    }
}
