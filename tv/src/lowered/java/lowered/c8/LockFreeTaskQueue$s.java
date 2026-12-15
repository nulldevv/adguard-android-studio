package lowered.c8;

/** LockFreeTaskQueue.kt (c8.s) */
public final class LockFreeTaskQueue$s {
    /** Lc8/s$a; */
    public static Object e;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object f;
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object g;
    /** Lc8/F; */
    public static Object h;
    /** Ljava/lang/Object; */
    public volatile Object _next;
    public volatile long _state;
    public int capacity;
    public boolean singleConsumer;
    public int mask;
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.c8.LockFreeTaskQueue$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.c8.LockFreeTaskQueue$a) o0).$init(o1);
        api.c8.LockFreeTaskQueue$s.e = o0;
        o0 = api.java.lang.Object.class;
        o1 = "_next";
        o2 = api.c8.LockFreeTaskQueue$s.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.c8.LockFreeTaskQueue$s.f = o0;
        o0 = "_state";
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o2, o0);
        api.c8.LockFreeTaskQueue$s.g = o0;
        o0 = api.c8.Symbol.$allocate();
        o1 = "REMOVE_FROZEN";
        ((api.c8.Symbol) o0).$init(o1);
        api.c8.LockFreeTaskQueue$s.h = o0;
        return;
    }

    /** <init>(IZ)V */
    public static void initialize(Object self, int capacity, int singleConsumer) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.c8.LockFreeTaskQueue$s) self).capacity = capacity;
                    ((api.c8.LockFreeTaskQueue$s) self).singleConsumer = singleConsumer;
                    singleConsumer = capacity + -1;
                    ((api.c8.LockFreeTaskQueue$s) self).mask = singleConsumer;
                    o0 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).$init(capacity);
                    ((api.c8.LockFreeTaskQueue$s) self).d = o0;
                    i0 = 0x3fffffff;
                    o1 = "Check failed.";
                    if (singleConsumer > i0) { block = 4; continue; }
                case 1:
                    capacity = capacity & singleConsumer;
                    if (capacity != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 4:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** a(Ljava/lang/Object;)I */
    public static int a(Object self, Object element) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.LockFreeTaskQueue$s.g;
                case 1:
                    l3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    l1 = 3458764513820540928L;
                    l1 = l1 & l3;
                    l7 = 0L;
                    i1 = Long.compare(l1, l7);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    element = api.c8.LockFreeTaskQueue$s.e;
                    iA1 = ((api.c8.LockFreeTaskQueue$a) element).a(l3);
                    return iA1;
                case 3:
                    l1 = 1073741823L;
                    l1 = l1 & l3;
                    i1 = (int) l1;
                    l5 = 1152921503533105152L;
                    l5 = l5 & l3;
                    i2 = 30;
                    l5 = l5 >> i2;
                    i9 = (int) l5;
                    i10 = ((api.c8.LockFreeTaskQueue$s) self).mask;
                    i2 = i9 + 2;
                    i2 = i2 & i10;
                    i5 = i1 & i10;
                    i6 = 1;
                    if (i2 != i5) { block = 5; continue; }
                case 4:
                    return i6;
                case 5:
                    i2 = ((api.c8.LockFreeTaskQueue$s) self).singleConsumer;
                    i5 = 0x3fffffff;
                    if (i2 != 0) { block = 10; continue; }
                case 6:
                    o2 = ((api.c8.LockFreeTaskQueue$s) self).d;
                    i11 = i9 & i10;
                    o2 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o2).get(i11);
                    if (o2 == null) { block = 10; continue; }
                case 7:
                    i2 = ((api.c8.LockFreeTaskQueue$s) self).capacity;
                    i3 = 1024;
                    if (i2 < i3) { block = 9; continue; }
                case 8:
                    i9 = i9 - i1;
                    i1 = i9 & i5;
                    i2 = i2 >> 1;
                    if (i1 <= i2) { block = 1; continue; }
                case 9:
                    return i6;
                case 10:
                    i1 = i9 + 1;
                    i1 = i1 & i5;
                    o2 = api.c8.LockFreeTaskQueue$s.g;
                    o5 = api.c8.LockFreeTaskQueue$s.e;
                    l5 = ((api.c8.LockFreeTaskQueue$a) o5).c(l3, i1);
                    o1 = o2;
                    o2 = self;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).compareAndSet(o2, l3, l5);
                    if (i1 == 0) { block = 1; continue; }
                case 11:
                    o0 = ((api.c8.LockFreeTaskQueue$s) self).d;
                    i1 = i9 & i10;
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).set(i1, element);
                    o0 = self;
                case 12:
                    o1 = api.c8.LockFreeTaskQueue$s.g;
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(o0);
                    l3 = 1152921504606846976L;
                    l1 = l1 & l3;
                    i1 = Long.compare(l1, l7);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.c8.LockFreeTaskQueue$s) o0).i();
                    o0 = ((api.c8.LockFreeTaskQueue$s) o0).e(i9, element);
                    if (o0 != null) { block = 12; continue; }
                case 14:
                    iA1 = 0;
                    element = null;
                    return iA1;
            }
        }
    }

    /** b(J)Lc8/s; */
    public static Object b(Object self, long state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.LockFreeTaskQueue$s.$allocate();
                    i1 = ((api.c8.LockFreeTaskQueue$s) self).capacity;
                    i1 = i1 * 2;
                    i2 = ((api.c8.LockFreeTaskQueue$s) self).singleConsumer;
                    ((api.c8.LockFreeTaskQueue$s) o0).$init(i1, i2);
                    l1 = 1073741823L;
                    l1 = l1 & state;
                    i1 = (int) l1;
                    l2 = 1152921503533105152L;
                    l2 = l2 & state;
                    i4 = 30;
                    l2 = l2 >> i4;
                    i2 = (int) l2;
                case 1:
                    i3 = ((api.c8.LockFreeTaskQueue$s) self).mask;
                    i4 = i1 & i3;
                    i5 = i2 & i3;
                    if (i4 == i5) { block = 5; continue; }
                case 2:
                    o4 = ((api.c8.LockFreeTaskQueue$s) self).d;
                    i3 = i3 & i1;
                    o3 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o4).get(i3);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = api.c8.LockFreeTaskQueue$b.$allocate();
                    ((api.c8.LockFreeTaskQueue$b) o3).$init(i1);
                case 4:
                    o4 = ((api.c8.LockFreeTaskQueue$s) o0).d;
                    i5 = ((api.c8.LockFreeTaskQueue$s) o0).mask;
                    i5 = i5 & i1;
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o4).set(i5, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = api.c8.LockFreeTaskQueue$s.g;
                    o2 = api.c8.LockFreeTaskQueue$s.e;
                    l3 = 1152921504606846976L;
                    state = ((api.c8.LockFreeTaskQueue$a) o2).d(state, l3);
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).set(o0, state);
                    return o0;
            }
        }
    }

    /** c(J)Lc8/s; */
    public static Object c(Object self, long state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.LockFreeTaskQueue$s.f;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.c8.LockFreeTaskQueue$s.class);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = api.c8.LockFreeTaskQueue$s.f;
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.c8.LockFreeTaskQueue$s) self).b(state);
                    api.androidx.concurrent.futures.a.a(o1, self, o2, o3);
                    block = 1; continue;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i0 = 0, i4 = 0, i9 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.c8.LockFreeTaskQueue$s.g;
                case 1:
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o6).get(self);
                    l0 = 2305843009213693952L;
                    l4 = l2 & l0;
                    l7 = 0L;
                    i4 = Long.compare(l4, l7);
                    i9 = 1;
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    return i9;
                case 3:
                    l4 = 1152921504606846976L;
                    l4 = l4 & l2;
                    i4 = Long.compare(l4, l7);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 5:
                    l4 = l2 | l0;
                    o0 = o6;
                    o1 = self;
                    i0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).compareAndSet(o1, l2, l4);
                    if (i0 == 0) { block = 1; continue; }
                case 6:
                    return i9;
            }
        }
    }

    /** e(ILjava/lang/Object;)Lc8/s; */
    public static Object e(Object self, int index, Object element) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.LockFreeTaskQueue$s) self).d;
                    i1 = ((api.c8.LockFreeTaskQueue$s) self).mask;
                    i1 = i1 & index;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).get(i1);
                    i1 = (o0 instanceof api.c8.LockFreeTaskQueue$b ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.c8.LockFreeTaskQueue$b.class);
                    i0 = ((api.c8.LockFreeTaskQueue$b) o0).a;
                    if (i0 != index) { block = 3; continue; }
                case 2:
                    o0 = ((api.c8.LockFreeTaskQueue$s) self).d;
                    i1 = ((api.c8.LockFreeTaskQueue$s) self).mask;
                    index = index & i1;
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).set(index, element);
                    return self;
                case 3:
                    index = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** f()I */
    public static int getSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        o0 = api.c8.LockFreeTaskQueue$s.g;
        l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
        l2 = 1073741823L;
        l2 = l2 & l0;
        i2 = (int) l2;
        l3 = 1152921503533105152L;
        l0 = l0 & l3;
        i3 = 30;
        l0 = l0 >> i3;
        i0 = (int) l0;
        i0 = i0 - i2;
        i1 = 0x3fffffff;
        i0 = i0 & i1;
        return i0;
    }

    /** g()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.LockFreeTaskQueue$s.g;
                    l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    l2 = 1073741823L;
                    l2 = l2 & l0;
                    i2 = (int) l2;
                    l3 = 1152921503533105152L;
                    l0 = l0 & l3;
                    i3 = 30;
                    l0 = l0 >> i3;
                    i0 = (int) l0;
                    if (i2 != i0) { block = 2; continue; }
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

    /** h()J */
    public static long h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i0 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.c8.LockFreeTaskQueue$s.g;
                case 1:
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o6).get(self);
                    l0 = 1152921504606846976L;
                    l4 = l2 & l0;
                    l7 = 0L;
                    i4 = Long.compare(l4, l7);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    return l2;
                case 3:
                    l7 = l2 | l0;
                    o0 = o6;
                    o1 = self;
                    l4 = l7;
                    i0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).compareAndSet(o1, l2, l4);
                    if (i0 == 0) { block = 1; continue; }
                case 4:
                    return l7;
            }
        }
    }

    /** i()Lc8/s; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = ((api.c8.LockFreeTaskQueue$s) self).h();
        o0 = ((api.c8.LockFreeTaskQueue$s) self).c(l0);
        return o0;
    }

    /** j()Ljava/lang/Object; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i5 = 0, i7 = 0, i8 = 0, i10 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.LockFreeTaskQueue$s.g;
                case 1:
                    l3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    l1 = 1152921504606846976L;
                    l1 = l1 & l3;
                    l5 = 0L;
                    i1 = Long.compare(l1, l5);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.c8.LockFreeTaskQueue$s.h;
                    return o0;
                case 3:
                    l1 = 1073741823L;
                    l1 = l1 & l3;
                    i7 = (int) l1;
                    l1 = 1152921503533105152L;
                    l1 = l1 & l3;
                    i5 = 30;
                    l1 = l1 >> i5;
                    i1 = (int) l1;
                    i2 = ((api.c8.LockFreeTaskQueue$s) self).mask;
                    i1 = i1 & i2;
                    i5 = i7 & i2;
                    i8 = 0;
                    o8 = null;
                    if (i1 != i5) { block = 5; continue; }
                case 4:
                    return o8;
                case 5:
                    o1 = ((api.c8.LockFreeTaskQueue$s) self).d;
                    i2 = i2 & i7;
                    o9 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o1).get(i2);
                    if (o9 != null) { block = 8; continue; }
                case 6:
                    i1 = ((api.c8.LockFreeTaskQueue$s) self).singleConsumer;
                    if (i1 == 0) { block = 1; continue; }
                case 7:
                    return o8;
                case 8:
                    i1 = (o9 instanceof api.c8.LockFreeTaskQueue$b ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return o8;
                case 10:
                    i1 = i7 + 1;
                    i2 = 0x3fffffff;
                    i10 = i1 & i2;
                    o1 = api.c8.LockFreeTaskQueue$s.g;
                    o2 = api.c8.LockFreeTaskQueue$s.e;
                    l5 = ((api.c8.LockFreeTaskQueue$a) o2).b(l3, i10);
                    o2 = self;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).compareAndSet(o2, l3, l5);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.c8.LockFreeTaskQueue$s) self).d;
                    i1 = ((api.c8.LockFreeTaskQueue$s) self).mask;
                    i1 = i1 & i7;
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).set(i1, o8);
                    return o9;
                case 12:
                    i1 = ((api.c8.LockFreeTaskQueue$s) self).singleConsumer;
                    if (i1 == 0) { block = 1; continue; }
                case 13:
                    o0 = self;
                case 14:
                    o0 = ((api.c8.LockFreeTaskQueue$s) o0).k(i7, i10);
                    if (o0 != null) { block = 14; continue; }
                case 15:
                    return o9;
            }
        }
    }

    /** k(II)Lc8/s; */
    public static Object k(Object self, int oldHead, int newHead) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.c8.LockFreeTaskQueue$s.g;
                case 1:
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) oA1).get(self);
                    l0 = 1073741823L;
                    l0 = l0 & l2;
                    i6 = (int) l0;
                    l0 = 1152921504606846976L;
                    l0 = l0 & l2;
                    l4 = 0L;
                    i0 = Long.compare(l0, l4);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.c8.LockFreeTaskQueue$s) self).i();
                    return oA1;
                case 3:
                    o0 = api.c8.LockFreeTaskQueue$s.g;
                    o1 = api.c8.LockFreeTaskQueue$s.e;
                    l4 = ((api.c8.LockFreeTaskQueue$a) o1).b(l2, newHead);
                    o1 = self;
                    i0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).compareAndSet(o1, l2, l4);
                    if (i0 == 0) { block = 1; continue; }
                case 4:
                    oA1 = ((api.c8.LockFreeTaskQueue$s) self).d;
                    newHead = ((api.c8.LockFreeTaskQueue$s) self).mask;
                    newHead = newHead & i6;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) oA1).set(newHead, o0);
                    return o0;
            }
        }
    }
}
