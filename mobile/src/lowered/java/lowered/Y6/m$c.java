package lowered.Y6;

/** Y6.m$c */
public final class m$c {
    /** Ljava/util/concurrent/PriorityBlockingQueue; */
    public Object e;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object i;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object j;
    public volatile boolean k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.P6.g$b) self).$init();
        o0 = api.java.util.concurrent.PriorityBlockingQueue.$allocate();
        ((api.java.util.concurrent.PriorityBlockingQueue) o0).$init();
        ((api.Y6.m$c) self).e = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init();
        ((api.Y6.m$c) self).i = o0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init();
        ((api.Y6.m$c) self).j = o0;
        return;
    }

    /** b(Ljava/lang/Runnable;)LQ6/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
        l0 = ((api.P6.g$b) self).a(o0);
        arg1 = ((api.Y6.m$c) self).f(arg1, l0);
        return arg1;
    }

    /** c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LQ6/b; */
    public static Object c(Object self, Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        long l0 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
        l0 = ((api.P6.g$b) self).a(o0);
        arg2 = ((api.java.util.concurrent.TimeUnit) arg3).toMillis(arg2);
        l0 = l0 + arg2;
        oA2 = api.Y6.m$a.$allocate();
        ((api.Y6.m$a) oA2).$init(arg1, self, l0);
        arg1 = ((api.Y6.m$c) self).f(oA2, l0);
        return arg1;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.Y6.m$c) self).k = i0;
        return;
    }

    /** f(Ljava/lang/Runnable;J)LQ6/b; */
    public static Object f(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Y6.m$c) self).k;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.T6.b.INSTANCE;
                    return arg1;
                case 2:
                    o0 = api.Y6.m$b.$allocate();
                    oA2 = api.java.lang.Long.valueOf(arg2);
                    oA3 = ((api.Y6.m$c) self).j;
                    iA3 = ((api.java.util.concurrent.atomic.AtomicInteger) oA3).incrementAndGet();
                    ((api.Y6.m$b) o0).$init(arg1, oA2, iA3);
                    arg1 = ((api.Y6.m$c) self).e;
                    ((api.java.util.concurrent.PriorityBlockingQueue) arg1).add(o0);
                    arg1 = ((api.Y6.m$c) self).i;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicInteger) arg1).getAndIncrement();
                    if (iA1 != 0) { block = 11; continue; }
                case 3:
                    iA1 = 1;
                case 4:
                    iA2 = ((api.Y6.m$c) self).k;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.Y6.m$c) self).e;
                    ((api.java.util.concurrent.PriorityBlockingQueue) arg1).clear();
                    arg1 = api.T6.b.INSTANCE;
                    return arg1;
                case 6:
                    oA2 = ((api.Y6.m$c) self).e;
                    oA2 = ((api.java.util.concurrent.PriorityBlockingQueue) oA2).poll();
                    oA2 = bridge.Runtime.cast(oA2, api.Y6.m$b.class);
                    if (oA2 != null) { block = 9; continue; }
                case 7:
                    oA2 = ((api.Y6.m$c) self).i;
                    iA1 = -iA1;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicInteger) oA2).addAndGet(iA1);
                    if (iA1 != 0) { block = 4; continue; }
                case 8:
                    arg1 = api.T6.b.INSTANCE;
                    return arg1;
                case 9:
                    iA3 = ((api.Y6.m$b) oA2).k;
                    if (iA3 != 0) { block = 4; continue; }
                case 10:
                    oA2 = ((api.Y6.m$b) oA2).e;
                    ((api.java.lang.Runnable) oA2).run();
                    block = 4; continue;
                case 11:
                    arg1 = api.Y6.m$c$a.$allocate();
                    ((api.Y6.m$c$a) arg1).$init(self, o0);
                    arg1 = api.Q6.b.d(arg1);
                    return arg1;
            }
        }
    }
}
