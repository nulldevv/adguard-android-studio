package lowered.n1;

/** VpnSocketProtectorHolder.kt (n1.l) */
public final class VpnSocketProtectorHolder {
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object lock;
    /** Ljava/util/concurrent/locks/Condition; */
    public Object protectorAppeared;
    /** Ln1/k; */
    public Object protector;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        ((api.n1.VpnSocketProtectorHolder) self).lock = o0;
        o0 = ((api.java.util.concurrent.locks.ReentrantLock) o0).newCondition();
        ((api.n1.VpnSocketProtectorHolder) self).protectorAppeared = o0;
        return;
    }

    /** a(J)Ln1/k; */
    public static Object a(Object self, long timeoutMillis) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n1.VpnSocketProtectorHolder) self).lock;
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
                        o1 = ((api.n1.VpnSocketProtectorHolder) self).protector;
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
                        o1 = ((api.n1.VpnSocketProtectorHolder) self).protectorAppeared;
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
                        oA1 = ((api.n1.VpnSocketProtectorHolder) self).protector;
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

    /** b(Ln1/k;)V */
    public static void b(Object self, Object protector) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protector";
                    api.kotlin.jvm.internal.Intrinsics.f(protector, o0);
                    o0 = ((api.n1.VpnSocketProtectorHolder) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        ((api.n1.VpnSocketProtectorHolder) self).protector = protector;
                        protector = ((api.n1.VpnSocketProtectorHolder) self).protectorAppeared;
                        ((api.java.util.concurrent.locks.Condition) protector).signalAll();
                        protector = api.m6.Unit.a;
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

    /** c(Ln1/k;)V */
    public static void c(Object self, Object protector) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protector";
                    api.kotlin.jvm.internal.Intrinsics.f(protector, o0);
                    o0 = ((api.n1.VpnSocketProtectorHolder) self).lock;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.n1.VpnSocketProtectorHolder) self).protector;
                        if (o1 != protector) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA1 = 0;
                        protector = null;
                        ((api.n1.VpnSocketProtectorHolder) self).protector = protector;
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
                        protector = api.m6.Unit.a;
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
