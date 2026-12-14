package lowered.y1;

/** y1.l */
public final class l {
    /** Ljava/util/concurrent/locks/ReentrantLock; */
    public Object a;
    /** Ljava/util/concurrent/locks/Condition; */
    public Object b;
    /** Ly1/k; */
    public Object c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.locks.ReentrantLock.$allocate();
        ((api.java.util.concurrent.locks.ReentrantLock) o0).$init();
        ((api.y1.l) self).a = o0;
        o0 = ((api.java.util.concurrent.locks.ReentrantLock) o0).newCondition();
        ((api.y1.l) self).b = o0;
        return;
    }

    /** a(J)Ly1/k; */
    public static Object a(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y1.l) self).a;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        arg1 = ((api.java.util.concurrent.TimeUnit) o1).toNanos(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.y1.l) self).c;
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
                        i1 = Long.compare(arg1, l1);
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
                        o1 = ((api.y1.l) self).b;
                        arg1 = ((api.java.util.concurrent.locks.Condition) o1).awaitNanos(arg1);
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
                        oA1 = ((api.y1.l) self).c;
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
                    o0 = ((api.y1.l) self).a;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.y1.l) self).c;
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
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protector";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y1.l) self).a;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        ((api.y1.l) self).c = arg1;
                        arg1 = ((api.y1.l) self).b;
                        ((api.java.util.concurrent.locks.Condition) arg1).signalAll();
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 3:
                    arg1 = caughtError;
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ly1/k;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "protector";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.y1.l) self).a;
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o1 = ((api.y1.l) self).c;
                        if (o1 != arg1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        ((api.y1.l) self).c = arg1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 6:
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }
}
