package lowered.U8;

/** U8.m */
public final class m {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object m;
    /** LP8/D; */
    public Object e;
    public int i;
    /** LP8/N; */
    public Object j;
    /** LU8/r; */
    public Object k;
    /** Ljava/lang/Object; */
    public Object l;
    public volatile int runningWorkers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.U8.m.class;
        o1 = "runningWorkers";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.U8.m.m = o0;
        return;
    }

    /** <init>(LP8/D;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.P8.D) self).$init();
                    ((api.U8.m) self).e = arg1;
                    ((api.U8.m) self).i = arg2;
                    arg2 = (arg1 instanceof api.P8.N ? 1 : 0);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.P8.N.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.P8.M.a();
                case 5:
                    ((api.U8.m) self).j = arg1;
                    arg1 = api.U8.r.$allocate();
                    arg2 = 0;
                    oA2 = null;
                    ((api.U8.r) arg1).$init(arg2);
                    ((api.U8.m) self).k = arg1;
                    arg1 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) arg1).$init();
                    ((api.U8.m) self).l = arg1;
                    return;
            }
        }
    }

    /** E0(LU8/m;)Ljava/lang/Runnable; */
    public static Object E0(Object arg1) throws Throwable {
        arg1 = ((api.U8.m) arg1).I0();
        return arg1;
    }

    /** N(LU8/m;)LP8/D; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.U8.m) arg1).e;
        return arg1;
    }

    /** I0()Ljava/lang/Runnable; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.m) self).k;
                    o0 = ((api.U8.r) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Runnable.class);
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.U8.m) self).l;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.U8.m.m;
                        ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).decrementAndGet(self);
                        o2 = ((api.U8.m) self).k;
                        i2 = ((api.U8.r) o2).c();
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

    /** P0()Z */
    public static int P0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U8.m) self).l;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.U8.m.m;
                        i2 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).get(self);
                        i3 = ((api.U8.m) self).i;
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

    /** dispatch(Lj7/g;Ljava/lang/Runnable;)V */
    public static void dispatch(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.U8.m) self).k;
                    ((api.U8.r) arg1).a(arg2);
                    arg1 = api.U8.m.m;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) arg1).get(self);
                    iA2 = ((api.U8.m) self).i;
                    if (iA1 >= iA2) { block = 5; continue; }
                case 1:
                    iA1 = ((api.U8.m) self).P0();
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.U8.m) self).I0();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = api.U8.m$a.$allocate();
                    ((api.U8.m$a) arg2).$init(self, arg1);
                    arg1 = ((api.U8.m) self).e;
                    ((api.P8.D) arg1).dispatch(self, arg2);
                case 5:
                    return;
            }
        }
    }

    /** dispatchYield(Lj7/g;Ljava/lang/Runnable;)V */
    public static void dispatchYield(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.U8.m) self).k;
                    ((api.U8.r) arg1).a(arg2);
                    arg1 = api.U8.m.m;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) arg1).get(self);
                    iA2 = ((api.U8.m) self).i;
                    if (iA1 >= iA2) { block = 5; continue; }
                case 1:
                    iA1 = ((api.U8.m) self).P0();
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    arg1 = ((api.U8.m) self).I0();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = api.U8.m$a.$allocate();
                    ((api.U8.m$a) arg2).$init(self, arg1);
                    arg1 = ((api.U8.m) self).e;
                    ((api.P8.D) arg1).dispatchYield(self, arg2);
                case 5:
                    return;
            }
        }
    }

    /** limitedParallelism(I)LP8/D; */
    public static Object limitedParallelism(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.U8.n.a(arg1);
                    i0 = ((api.U8.m) self).i;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    oA1 = ((api.P8.D) self).$parent$limitedParallelism(arg1);
                    return oA1;
            }
        }
    }
}
