package lowered.X7;

/** EventLoop.common.kt (X7.Y) */
public final class EventLoop$Y {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object k;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object l;
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object m;
    /** Ljava/lang/Object; */
    public volatile Object _delayed;
    public volatile int _isCompleted;
    /** Ljava/lang/Object; */
    public volatile Object _queue;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "_queue";
        o1 = api.X7.EventLoop$Y.class;
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.X7.EventLoop$Y.k = o0;
        o0 = "_delayed";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.X7.EventLoop$Y.l = o0;
        o0 = "_isCompleted";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o1, o0);
        api.X7.EventLoop$Y.m = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.X7.EventLoop$Z) self).$init();
        i0 = 0;
        o0 = null;
        ((api.X7.EventLoop$Y) self)._isCompleted = i0;
        return;
    }

    /** W0(LX7/Y;)Z */
    public static int W0(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.X7.EventLoop$Y) arg1).isCompleted();
        return iA0;
    }

    /** b1()Z */
    public static int isCompleted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.EventLoop$Y.m;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** L0()J */
    public static long getNextTime(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.X7.EventLoop$X) self).$parent$L0();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return l2;
                case 2:
                    o0 = api.X7.EventLoop$Y.k;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    l4 = 9223372036854775807L;
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    i1 = (o0 instanceof api.c8.LockFreeTaskQueue$s ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.c8.LockFreeTaskQueue$s.class);
                    i0 = ((api.c8.LockFreeTaskQueue$s) o0).isEmpty();
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    return l2;
                case 6:
                    o1 = api.X7.EventLoop$b0.a();
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    return l4;
                case 8:
                    return l2;
                case 9:
                    o0 = api.X7.EventLoop$Y.l;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.X7.EventLoop$b.class);
                    if (o0 == null) { block = 16; continue; }
                case 10:
                    o0 = ((api.c8.ThreadSafeHeap$N) o0).e();
                    o0 = bridge.Runtime.cast(o0, api.X7.EventLoop$a.class);
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    l0 = ((api.X7.EventLoop$a) o0).nanoTime;
                    o4 = api.X7.AbstractTimeSource$c.a();
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    l4 = ((api.X7.AbstractTimeSource$b) o4).a();
                    block = 15; continue;
                case 14:
                    l4 = api.java.lang.System.nanoTime();
                case 15:
                    l0 = l0 - l4;
                    l0 = api.H6.l.d(l0, l2);
                    return l0;
                case 16:
                    return l4;
            }
        }
    }

    /** Q0()J */
    public static long Q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.EventLoop$X) self).R0();
                    l1 = 0L;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return l1;
                case 2:
                    o0 = api.X7.EventLoop$Y.l;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.X7.EventLoop$b.class);
                    if (o0 == null) { block = 20; continue; }
                case 3:
                    i3 = ((api.c8.ThreadSafeHeap$N) o0).isEmpty();
                    if (i3 != 0) { block = 20; continue; }
                case 4:
                    o3 = api.X7.AbstractTimeSource$c.a();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    l3 = ((api.X7.AbstractTimeSource$b) o3).a();
                    block = 7; continue;
                case 6:
                    l3 = api.java.lang.System.nanoTime();
                case 7:
                    bridge.Runtime.lock(o0);
                case 8:
                    try {
                        o5 = ((api.c8.ThreadSafeHeap$N) o0).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 9:
                    i6 = 0;
                    o6 = null;
                    if (o5 != null) { block = 11; continue; }
                case 10:
                    bridge.Runtime.unlock(o0);
                    block = 17; continue;
                case 11:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.X7.EventLoop$a.class);
                        i7 = ((api.X7.EventLoop$a) o5).l(l3);
                        if (i7 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        i5 = ((api.X7.EventLoop$Y) self).a1(o5);
                        if (i5 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    try {
                        i5 = 0;
                        o5 = null;
                        o6 = ((api.c8.ThreadSafeHeap$N) o0).h(i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    o1 = caughtError;
                    block = 19; continue;
                case 16:
                    bridge.Runtime.unlock(o0);
                case 17:
                    o6 = bridge.Runtime.cast(o6, api.X7.EventLoop$a.class);
                    if (o6 != null) { block = 7; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
                case 20:
                    o0 = ((api.X7.EventLoop$Y) self).Y0();
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    ((api.java.lang.Runnable) o0).run();
                    return l1;
                case 22:
                    l0 = ((api.X7.EventLoop$Y) self).getNextTime();
                    return l0;
            }
        }
    }

    /** X0()V */
    public static void X0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.EventLoop$Y.k;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    if (o1 != null) { block = 4; continue; }
                case 2:
                    o1 = api.X7.EventLoop$Y.k;
                    i2 = 0;
                    o2 = null;
                    o3 = api.X7.EventLoop$b0.a();
                    i1 = api.androidx.concurrent.futures.a.a(o1, self, o2, o3);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    return;
                case 4:
                    i2 = (o1 instanceof api.c8.LockFreeTaskQueue$s ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.c8.LockFreeTaskQueue$s.class);
                    ((api.c8.LockFreeTaskQueue$s) o1).d();
                    return;
                case 6:
                    o2 = api.X7.EventLoop$b0.a();
                    if (o1 != o2) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o2 = api.c8.LockFreeTaskQueue$s.$allocate();
                    i3 = 8;
                    i4 = 1;
                    ((api.c8.LockFreeTaskQueue$s) o2).$init(i3, i4);
                    o3 = "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o3);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Runnable.class);
                    ((api.c8.LockFreeTaskQueue$s) o2).a(o3);
                    o3 = api.X7.EventLoop$Y.k;
                    i1 = api.androidx.concurrent.futures.a.a(o3, self, o1, o2);
                    if (i1 == 0) { block = 1; continue; }
                case 9:
                    return;
            }
        }
    }

    /** Y0()Ljava/lang/Runnable; */
    public static Object Y0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.EventLoop$Y.k;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    i3 = (o1 instanceof api.c8.LockFreeTaskQueue$s ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    o2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.c8.LockFreeTaskQueue$s.class);
                    o3 = ((api.c8.LockFreeTaskQueue$s) o2).j();
                    o4 = api.c8.LockFreeTaskQueue$s.h;
                    if (o3 == o4) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Runnable.class);
                    return o3;
                case 6:
                    o3 = api.X7.EventLoop$Y.k;
                    o2 = ((api.c8.LockFreeTaskQueue$s) o2).i();
                    api.androidx.concurrent.futures.a.a(o3, self, o1, o2);
                    block = 1; continue;
                case 7:
                    o3 = api.X7.EventLoop$b0.a();
                    if (o1 != o3) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    o3 = api.X7.EventLoop$Y.k;
                    i2 = api.androidx.concurrent.futures.a.a(o3, self, o1, o2);
                    if (i2 == 0) { block = 1; continue; }
                case 10:
                    o0 = "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Runnable.class);
                    return o1;
            }
        }
    }

    /** Z0(Ljava/lang/Runnable;)V */
    public static void Z0(Object self, Object task) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.EventLoop$Y) self).a1(task);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.X7.EventLoop$Z) self).V0();
                    block = 3; continue;
                case 2:
                    o0 = api.X7.DefaultExecutor$L.n;
                    ((api.X7.DefaultExecutor$L) o0).Z0(task);
                case 3:
                    return;
            }
        }
    }

    /** a1(Ljava/lang/Runnable;)Z */
    public static int a1(Object self, Object task) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.EventLoop$Y.k;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = ((api.X7.EventLoop$Y) self).isCompleted();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    return i3;
                case 3:
                    i2 = 1;
                    if (o1 != null) { block = 6; continue; }
                case 4:
                    o1 = api.X7.EventLoop$Y.k;
                    i3 = 0;
                    o3 = null;
                    i1 = api.androidx.concurrent.futures.a.a(o1, self, o3, task);
                    if (i1 == 0) { block = 1; continue; }
                case 5:
                    return i2;
                case 6:
                    i4 = (o1 instanceof api.c8.LockFreeTaskQueue$s ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 7:
                    o4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o4);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.c8.LockFreeTaskQueue$s.class);
                    i5 = ((api.c8.LockFreeTaskQueue$s) o4).a(task);
                    if (i5 == 0) { block = 13; continue; }
                case 8:
                    if (i5 == i2) { block = 12; continue; }
                case 9:
                    i1 = 2;
                    if (i5 == i1) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    return i3;
                case 12:
                    o2 = api.X7.EventLoop$Y.k;
                    o3 = ((api.c8.LockFreeTaskQueue$s) o4).i();
                    api.androidx.concurrent.futures.a.a(o2, self, o1, o3);
                    block = 1; continue;
                case 13:
                    return i2;
                case 14:
                    o4 = api.X7.EventLoop$b0.a();
                    if (o1 != o4) { block = 16; continue; }
                case 15:
                    return i3;
                case 16:
                    o3 = api.c8.LockFreeTaskQueue$s.$allocate();
                    i4 = 8;
                    ((api.c8.LockFreeTaskQueue$s) o3).$init(i4, i2);
                    o4 = "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o4);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Runnable.class);
                    ((api.c8.LockFreeTaskQueue$s) o3).a(o4);
                    ((api.c8.LockFreeTaskQueue$s) o3).a(task);
                    o4 = api.X7.EventLoop$Y.k;
                    i1 = api.androidx.concurrent.futures.a.a(o4, self, o1, o3);
                    if (i1 == 0) { block = 1; continue; }
                case 17:
                    return i2;
            }
        }
    }

    /** c1()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.EventLoop$X) self).P0();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.X7.EventLoop$Y.l;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.X7.EventLoop$b.class);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.c8.ThreadSafeHeap$N) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    o0 = api.X7.EventLoop$Y.k;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    i2 = 1;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    i1 = i2;
                    block = 11; continue;
                case 7:
                    i3 = (o0 instanceof api.c8.LockFreeTaskQueue$s ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.c8.LockFreeTaskQueue$s.class);
                    i1 = ((api.c8.LockFreeTaskQueue$s) o0).isEmpty();
                    block = 11; continue;
                case 9:
                    o3 = api.X7.EventLoop$b0.a();
                    if (o0 != o3) { block = 11; continue; }
                case 10:
                    block = 6; continue;
                case 11:
                    return i1;
            }
        }
    }

    /** d1()V */
    public static void d1(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.AbstractTimeSource$c.a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.X7.AbstractTimeSource$b) o0).a();
                    block = 3; continue;
                case 2:
                    l0 = api.java.lang.System.nanoTime();
                case 3:
                    o2 = api.X7.EventLoop$Y.l;
                    o2 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o2).get(self);
                    o2 = bridge.Runtime.cast(o2, api.X7.EventLoop$b.class);
                    if (o2 == null) { block = 7; continue; }
                case 4:
                    o2 = ((api.c8.ThreadSafeHeap$N) o2).i();
                    o2 = bridge.Runtime.cast(o2, api.X7.EventLoop$a.class);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.X7.EventLoop$Z) self).U0(l0, o2);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatch(Lr6/g;Ljava/lang/Runnable;)V */
    public static void dispatch(Object self, Object context, Object arg2) throws Throwable {
        ((api.X7.EventLoop$Y) self).Z0(arg2);
        return;
    }

    /** e1()V */
    public static void e1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X7.EventLoop$Y.k;
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, o1);
        o0 = api.X7.EventLoop$Y.l;
        ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).set(self, o1);
        return;
    }

    /** f1(JLX7/Y$a;)V */
    public static void f1(Object self, long now, Object delayedTask) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.EventLoop$Y) self).g1(now, delayedTask);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    iA1 = 2;
                    if (i0 != iA1) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "unexpected result";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 5:
                    ((api.X7.EventLoop$Z) self).U0(now, delayedTask);
                    block = 8; continue;
                case 6:
                    iA1 = ((api.X7.EventLoop$Y) self).i1(delayedTask);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.X7.EventLoop$Z) self).V0();
                case 8:
                    return;
            }
        }
    }

    /** g1(JLX7/Y$a;)I */
    public static int g1(Object self, long now, Object delayedTask) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.EventLoop$Y) self).isCompleted();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    o0 = api.X7.EventLoop$Y.l;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.X7.EventLoop$b.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.X7.EventLoop$b.$allocate();
                    ((api.X7.EventLoop$b) o1).$init(now);
                    i2 = 0;
                    o2 = null;
                    api.androidx.concurrent.futures.a.a(o0, self, o2, o1);
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.X7.EventLoop$b.class);
                case 4:
                    iA1 = ((api.X7.EventLoop$a) delayedTask).k(now, o1, self);
                    return iA1;
            }
        }
    }

    /** h1(Z)V */
    public static void setIsCompleted(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.X7.EventLoop$Y.m;
        ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).set(self, arg1);
        return;
    }

    /** i1(LX7/Y$a;)Z */
    public static int i1(Object self, Object task) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.EventLoop$Y.l;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.X7.EventLoop$b.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.c8.ThreadSafeHeap$N) o0).e();
                    o0 = bridge.Runtime.cast(o0, api.X7.EventLoop$a.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != task) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    task = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** shutdown()V */
    public static void shutdown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.EventLoop$I0.a;
                    ((api.X7.EventLoop$I0) o0).c();
                    i0 = 1;
                    ((api.X7.EventLoop$Y) self).setIsCompleted(i0);
                    ((api.X7.EventLoop$Y) self).X0();
                case 1:
                    l0 = ((api.X7.EventLoop$Y) self).Q0();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 1; continue; }
                case 2:
                    ((api.X7.EventLoop$Y) self).d1();
                    return;
            }
        }
    }
}
