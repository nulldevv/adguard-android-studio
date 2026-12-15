package lowered.y1;

/** VpnSocketProtectorHolder.kt (y1.l) */
public final class VpnSocketProtectorHolder {
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object lock;
    /** Ljava/util/concurrent/locks/Condition; */
    public Object protectorAppeared;
    /** Ly1/k; */
    public Object protector;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        ((api.y1.VpnSocketProtectorHolder) self).lock = o0;
        o0 = ((api.java.util.concurrent.locks.ReentrantLock) o0).newCondition();
        ((api.y1.VpnSocketProtectorHolder) self).protectorAppeared = o0;
        return;
    }

    /** a(J)Ly1/k; */
    public static Object a(Object self, long timeoutMillis) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.VpnSocketProtectorHolder) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        timeoutMillis = ((api.java.util.concurrent.TimeUnit) o1).toNanos(timeoutMillis);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.y1.VpnSocketProtectorHolder) self).protector;
                        if (o1 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        l1 = 0L;
                        i1 = Long.compare(timeoutMillis, l1);
                        if (i1 <= 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.y1.VpnSocketProtectorHolder) self).protectorAppeared;
                        timeoutMillis = ((api.java.util.concurrent.locks.Condition) o1).awaitNanos(timeoutMillis);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 2; continue;
                case 6:
                    oA1 = caughtError;
                    block = 10; continue;
                case 7:
                    try {
                        oA1 = api.java.lang.Thread.currentThread();
                        ((api.java.lang.Thread) oA1).interrupt();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        oA1 = ((api.y1.VpnSocketProtectorHolder) self).protector;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return oA1;
                case 10:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) oA1;
            }
        }
    }

    /** b()Ly1/k; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.VpnSocketProtectorHolder) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.y1.VpnSocketProtectorHolder) self).protector;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return o1;
                case 3:
                    o1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) o1;
            }
        }
    }

    /** c(Ly1/k;)V */
    public static void c(Object self, Object protector) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protector";
                    api.kotlin.jvm.internal.Intrinsics.g(protector, o0);
                    o0 = ((api.y1.VpnSocketProtectorHolder) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        ((api.y1.VpnSocketProtectorHolder) self).protector = protector;
                        protector = ((api.y1.VpnSocketProtectorHolder) self).protectorAppeared;
                        ((api.java.util.concurrent.locks.Condition) protector).signalAll();
                        protector = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 3:
                    protector = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) protector;
            }
        }
    }

    /** d(Ly1/k;)V */
    public static void d(Object self, Object protector) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protector";
                    api.kotlin.jvm.internal.Intrinsics.g(protector, o0);
                    o0 = ((api.y1.VpnSocketProtectorHolder) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.y1.VpnSocketProtectorHolder) self).protector;
                        if (o1 != protector) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA1 = 0;
                        protector = null;
                        ((api.y1.VpnSocketProtectorHolder) self).protector = protector;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        protector = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        protector = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) protector;
            }
        }
    }
}
