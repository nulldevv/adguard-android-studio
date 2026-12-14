package lowered.e8;

/** e8.n */
public final class n {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object b;
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object c;
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object d;
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object e;
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public Object a;
    public volatile int blockingTasksInBuffer;
    public volatile int consumerIndex;
    /** Ljava/lang/Object; */
    public volatile Object lastScheduledTask;
    public volatile int producerIndex;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Object.class;
        o1 = "lastScheduledTask";
        o2 = api.e8.n.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.e8.n.b = o0;
        o0 = "producerIndex";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o2, o0);
        api.e8.n.c = o0;
        o0 = "consumerIndex";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o2, o0);
        api.e8.n.d = o0;
        o0 = "blockingTasksInBuffer";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o2, o0);
        api.e8.n.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
        i1 = 128;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).$init(i1);
        ((api.e8.n) self).a = o0;
        return;
    }

    /** a(Le8/h;Z)Le8/h; */
    public static Object a(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.e8.n) self).b(arg1);
                    return arg1;
                case 2:
                    oA2 = api.e8.n.b;
                    arg1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) oA2).getAndSet(self, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.e8.h.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg1 = ((api.e8.n) self).b(arg1);
                    return arg1;
            }
        }
    }

    /** b(Le8/h;)Le8/h; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e8.n) self).d();
                    i1 = 127;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.e8.h) arg1).i;
                    i0 = ((api.e8.i) o0).b();
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    o0 = api.e8.n.e;
                    ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).incrementAndGet(self);
                case 4:
                    o0 = api.e8.n.c;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i0 = i0 & i1;
                case 5:
                    o1 = ((api.e8.n) self).a;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o1).get(i0);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    api.java.lang.Thread.$yield();
                    block = 5; continue;
                case 7:
                    o1 = ((api.e8.n) self).a;
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o1).lazySet(i0, arg1);
                    arg1 = api.e8.n.c;
                    ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) arg1).incrementAndGet(self);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** c(Le8/h;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.e8.h) arg1).i;
                    iA1 = ((api.e8.i) arg1).b();
                    i0 = 1;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = api.e8.n.e;
                    ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) arg1).decrementAndGet(self);
                case 3:
                    return;
            }
        }
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.e8.n.c;
        i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
        o1 = api.e8.n.d;
        i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).get(self);
        i0 = i0 - i1;
        return i0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e8.n.b;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.e8.n) self).d();
                    i0 = i0 + 1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.e8.n) self).d();
                case 3:
                    return i0;
            }
        }
    }

    /** f(Le8/d;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e8.n.b;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).getAndSet(self, o1);
                    o0 = bridge.Runtime.cast(o0, api.e8.h.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.c8.r) arg1).a(o0);
                case 2:
                    i0 = ((api.e8.n) self).j(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 3:
                    return;
            }
        }
    }

    /** g()Le8/h; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e8.n.b;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).getAndSet(self, o1);
                    o0 = bridge.Runtime.cast(o0, api.e8.h.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.e8.n) self).i();
                case 2:
                    return o0;
            }
        }
    }

    /** h()Le8/h; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.e8.n) self).k(i0);
        return o0;
    }

    /** i()Le8/h; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e8.n.d;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    o2 = api.e8.n.c;
                    i2 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o2).get(self);
                    i2 = i1 - i2;
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    i2 = i1 & 127;
                    i4 = i1 + 1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).compareAndSet(self, i1, i4);
                    if (i0 == 0) { block = 0; continue; }
                case 3:
                    o0 = ((api.e8.n) self).a;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).getAndSet(i2, o3);
                    o0 = bridge.Runtime.cast(o0, api.e8.h.class);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 0; continue;
                case 5:
                    ((api.e8.n) self).c(o0);
                    return o0;
            }
        }
    }

    /** j(Le8/d;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e8.n) self).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    ((api.c8.r) arg1).a(o0);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** k(Z)Le8/h; */
    public static Object k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e8.n.b;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.e8.h.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    block = 8; continue;
                case 2:
                    o3 = ((api.e8.h) o1).i;
                    i3 = ((api.e8.i) o3).b();
                    i4 = 1;
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i4 = 0;
                    o4 = null;
                case 5:
                    if (i4 != arg1) { block = 8; continue; }
                case 6:
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 7:
                    return o1;
                case 8:
                    o0 = api.e8.n.d;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    o1 = api.e8.n.c;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).get(self);
                case 9:
                    if (i0 == i1) { block = 15; continue; }
                case 10:
                    if (arg1 == 0) { block = 13; continue; }
                case 11:
                    o3 = api.e8.n.e;
                    i3 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o3).get(self);
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    return o2;
                case 13:
                    i1 = i1 + -1;
                    o3 = ((api.e8.n) self).m(i1, arg1);
                    if (o3 == null) { block = 9; continue; }
                case 14:
                    return o3;
                case 15:
                    return o2;
            }
        }
    }

    /** l(I)Le8/h; */
    public static Object l(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e8.n.d;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    o1 = api.e8.n.c;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o1).get(self);
                    i2 = 1;
                    if (arg1 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    if (i0 == i1) { block = 10; continue; }
                case 4:
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o3 = api.e8.n.e;
                    i3 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o3).get(self);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    return oA1;
                case 7:
                    arg1 = i0 + 1;
                    o0 = ((api.e8.n) self).m(i0, i2);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    i0 = arg1;
                    block = 3; continue;
                case 9:
                    return o0;
                case 10:
                    return oA1;
            }
        }
    }

    /** m(IZ)Le8/h; */
    public static Object m(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 127;
                    o0 = ((api.e8.n) self).a;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.e8.h.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o2 = ((api.e8.h) o0).i;
                    i2 = ((api.e8.i) o2).b();
                    i3 = 1;
                    if (i2 != i3) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (i3 != arg2) { block = 9; continue; }
                case 5:
                    o2 = ((api.e8.n) self).a;
                    arg1 = api.Z7.i.a(o2, arg1, o0, o1);
                    if (arg1 == 0) { block = 9; continue; }
                case 6:
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA1 = api.e8.n.e;
                    ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) oA1).decrementAndGet(self);
                case 8:
                    return o0;
                case 9:
                    return o1;
            }
        }
    }

    /** n(ILkotlin/jvm/internal/F;)J */
    public static long n(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.e8.n) self).i();
                    block = 3; continue;
                case 2:
                    o0 = ((api.e8.n) self).l(arg1);
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.kotlin.jvm.internal.F) arg2).e = o0;
                    lA1 = -1L;
                    return lA1;
                case 5:
                    lA1 = ((api.e8.n) self).o(arg1, arg2);
                    return lA1;
            }
        }
    }

    /** o(ILkotlin/jvm/internal/F;)J */
    public static long o(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l2 = 0L, l4 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.e8.n.b;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.e8.h.class);
                    l2 = -2L;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return l2;
                case 2:
                    o4 = ((api.e8.h) o1).i;
                    i4 = ((api.e8.i) o4).b();
                    i5 = 1;
                    if (i4 != i5) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i5 = 2;
                case 5:
                    i4 = i5 & arg1;
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    return l2;
                case 7:
                    o2 = api.e8.l.f;
                    l2 = ((api.e8.g) o2).a();
                    l4 = ((api.e8.h) o1).e;
                    l2 = l2 - l4;
                    l4 = api.e8.l.b;
                    i6 = Long.compare(l2, l4);
                    if (i6 >= 0) { block = 9; continue; }
                case 8:
                    l4 = l4 - l2;
                    return l4;
                case 9:
                    i2 = 0;
                    o2 = null;
                    i0 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 10:
                    ((api.kotlin.jvm.internal.F) arg2).e = o1;
                    lA1 = -1L;
                    return lA1;
            }
        }
    }
}
