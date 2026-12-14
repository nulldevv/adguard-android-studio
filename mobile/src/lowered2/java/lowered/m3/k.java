package lowered.m3;

/** m3.k */
public final class k {
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object a;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.CountDownLatch.$allocate();
        ((api.java.util.concurrent.CountDownLatch) o0).$init(arg1);
        ((api.m3.k) self).a = o0;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.m3.k) self).a;
                        ((api.java.util.concurrent.CountDownLatch) o1).await();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                case 4:
                    return;
                case 5:
                    o1 = caughtError;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                case 7:
                    throw (Throwable) o1;
                case 8:
                    i0 = 1;
                    block = 1; continue;
            }
        }
    }

    /** b(J)Z */
    public static int b(Object self, long arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, oA1 = null, oA2 = null;
        int i2 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    l1 = 0L;
                    arg1 = api.z7.l.d(arg1, l1);
                    arg1 = ((api.java.util.concurrent.TimeUnit) o0).toNanos(arg1);
                    l0 = api.java.lang.System.nanoTime();
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o3 = ((api.m3.k) self).a;
                        l4 = api.java.lang.System.nanoTime();
                        l4 = l4 - l0;
                        l4 = arg1 - l4;
                        o6 = api.java.util.concurrent.TimeUnit.NANOSECONDS;
                        iA1 = ((api.java.util.concurrent.CountDownLatch) o3).await(l4, o6);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    oA2 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) oA2).interrupt();
                case 4:
                    return iA1;
                case 5:
                    oA1 = caughtError;
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    oA2 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) oA2).interrupt();
                case 7:
                    throw (Throwable) oA1;
                case 8:
                    i2 = 1;
                    block = 1; continue;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m3.k) self).a;
        ((api.java.util.concurrent.CountDownLatch) o0).countDown();
        return;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = ((api.m3.k) self).a;
        l0 = ((api.java.util.concurrent.CountDownLatch) o0).getCount();
        i0 = (int) l0;
        return i0;
    }
}
