package lowered.g8;

/** Semaphore.kt (g8.d) */
public final class Semaphore$d {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object c;
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object d;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object e;
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object f;
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object g;
    public volatile int _availablePermits;
    public int permits;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onCancellationRelease;
    public volatile long deqIdx;
    public volatile long enqIdx;
    /** Ljava/lang/Object; */
    public volatile Object head;
    /** Ljava/lang/Object; */
    public volatile Object tail;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "head";
        o1 = api.g8.Semaphore$d.class;
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.g8.Semaphore$d.c = o0;
        o0 = "deqIdx";
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o1, o0);
        api.g8.Semaphore$d.d = o0;
        o0 = "tail";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.g8.Semaphore$d.e = o0;
        o0 = "enqIdx";
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o1, o0);
        api.g8.Semaphore$d.f = o0;
        o0 = "_availablePermits";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o1, o0);
        api.g8.Semaphore$d.g = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int acquiredPermits) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.g8.Semaphore$d) self).permits = arg1;
                    if (arg1 <= 0) { block = 5; continue; }
                case 1:
                    if (acquiredPermits < 0) { block = 4; continue; }
                case 2:
                    if (acquiredPermits > arg1) { block = 4; continue; }
                case 3:
                    o0 = api.g8.Semaphore$f.$allocate();
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    l3 = 0L;
                    ((api.g8.Semaphore$f) o0).$init(l3, o1, i2);
                    ((api.g8.Semaphore$d) self).head = o0;
                    ((api.g8.Semaphore$d) self).tail = o0;
                    arg1 = arg1 - acquiredPermits;
                    ((api.g8.Semaphore$d) self)._availablePermits = arg1;
                    oA1 = api.g8.Semaphore$b.$allocate();
                    ((api.g8.Semaphore$b) oA1).$init(self);
                    ((api.g8.Semaphore$d) self).onCancellationRelease = oA1;
                    return;
                case 4:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "The number of acquired permits should be in 0..";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 5:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Semaphore should have at least 1 permit, but had ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** c(LX7/l;)V */
    public static void c(Object self, Object waiter) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g8.Semaphore$d) self).f();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.m6.Unit.a;
                    o1 = ((api.g8.Semaphore$d) self).onCancellationRelease;
                    ((api.X7.CancellableContinuation$l) waiter).h(o0, o1);
                    block = 3; continue;
                case 2:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.Waiter";
                    api.kotlin.jvm.internal.Intrinsics.d(waiter, o0);
                    o0 = waiter;
                    o0 = bridge.Runtime.cast(o0, api.X7.Waiter.class);
                    i0 = ((api.g8.Semaphore$d) self).d(o0);
                    if (i0 == 0) { block = 0; continue; }
                case 3:
                    return;
            }
        }
    }

    /** d(LX7/M0;)Z */
    public static int d(Object self, Object waiter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L, l5 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.Semaphore$d.e;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.g8.Semaphore$f.class);
                    o2 = api.g8.Semaphore$d.f;
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).getAndIncrement(self);
                    o4 = api.g8.Semaphore$a.e;
                    i5 = api.g8.Semaphore$e.f();
                    l5 = (long) i5;
                    l5 = l2 / l5;
                case 1:
                    o7 = api.c8.ConcurrentLinkedList$d.c(o1, l5, o4);
                    i8 = api.c8.ConcurrentLinkedList$D.c(o7);
                    if (i8 != 0) { block = 12; continue; }
                case 2:
                    o8 = api.c8.ConcurrentLinkedList$D.b(o7);
                case 3:
                    o9 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o9 = bridge.Runtime.cast(o9, api.c8.ConcurrentLinkedList$C.class);
                    l10 = ((api.c8.ConcurrentLinkedList$C) o9).j;
                    l12 = ((api.c8.ConcurrentLinkedList$C) o8).j;
                    i10 = Long.compare(l10, l12);
                    if (i10 < 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i10 = ((api.c8.ConcurrentLinkedList$C) o8).q();
                    if (i10 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i10 = api.androidx.concurrent.futures.a.a(o0, self, o9, o8);
                    if (i10 == 0) { block = 10; continue; }
                case 8:
                    i0 = ((api.c8.ConcurrentLinkedList$C) o9).m();
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    ((api.c8.ConcurrentLinkedList$e) o9).k();
                    block = 12; continue;
                case 10:
                    i9 = ((api.c8.ConcurrentLinkedList$C) o8).m();
                    if (i9 == 0) { block = 3; continue; }
                case 11:
                    ((api.c8.ConcurrentLinkedList$e) o8).k();
                    block = 3; continue;
                case 12:
                    o0 = api.c8.ConcurrentLinkedList$D.b(o7);
                    o0 = bridge.Runtime.cast(o0, api.g8.Semaphore$f.class);
                    i1 = api.g8.Semaphore$e.f();
                    l4 = (long) i1;
                    l2 = l2 % l4;
                    i1 = (int) l2;
                    o2 = ((api.g8.Semaphore$f) o0).r();
                    i3 = 0;
                    o3 = null;
                    i2 = api.Z7.i.a(o2, i1, o3, waiter);
                    i3 = 1;
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    ((api.X7.Waiter) waiter).d(o0, i1);
                    return i3;
                case 14:
                    o2 = api.g8.Semaphore$e.e();
                    o4 = api.g8.Semaphore$e.g();
                    o0 = ((api.g8.Semaphore$f) o0).r();
                    i0 = api.Z7.i.a(o0, i1, o2, o4);
                    if (i0 == 0) { block = 21; continue; }
                case 15:
                    i0 = (waiter instanceof api.X7.CancellableContinuation$l ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>";
                    api.kotlin.jvm.internal.Intrinsics.d(waiter, o0);
                    waiter = bridge.Runtime.cast(waiter, api.X7.CancellableContinuation$l.class);
                    o0 = api.m6.Unit.a;
                    o1 = ((api.g8.Semaphore$d) self).onCancellationRelease;
                    ((api.X7.CancellableContinuation$l) waiter).h(o0, o1);
                    block = 19; continue;
                case 17:
                    i0 = (waiter instanceof api.f8.Select$b ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    waiter = bridge.Runtime.cast(waiter, api.f8.Select$b.class);
                    o0 = api.m6.Unit.a;
                    ((api.f8.Select$b) waiter).b(o0);
                case 19:
                    return i3;
                case 20:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "unexpected: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(waiter);
                    waiter = ((api.java.lang.StringBuilder) o1).$toString();
                    waiter = ((api.java.lang.Object) waiter).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(waiter);
                    throw (Throwable) o0;
                case 21:
                    iA1 = 0;
                    waiter = null;
                    return iA1;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.Semaphore$d.g;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i2 = ((api.g8.Semaphore$d) self).permits;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).compareAndSet(self, i1, i2);
                    if (i0 == 0) { block = 0; continue; }
                case 2:
                    return;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.Semaphore$d.g;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).getAndDecrement(self);
                    i1 = ((api.g8.Semaphore$d) self).permits;
                    if (i0 > i1) { block = 0; continue; }
                case 1:
                    return i0;
            }
        }
    }

    /** g()I */
    public static int getAvailablePermits(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.g8.Semaphore$d.g;
        i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
        i1 = 0;
        o1 = null;
        i0 = api.java.lang.Math.max(i0, i1);
        return i0;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.Semaphore$d.g;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).getAndIncrement(self);
                    i1 = ((api.g8.Semaphore$d) self).permits;
                    if (i0 >= i1) { block = 5; continue; }
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = ((api.g8.Semaphore$d) self).k();
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    return;
                case 5:
                    ((api.g8.Semaphore$d) self).e();
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The number of released permits cannot be greater than ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.g8.Semaphore$d) self).permits;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.Semaphore$d.g;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i2 = ((api.g8.Semaphore$d) self).permits;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    ((api.g8.Semaphore$d) self).e();
                    block = 0; continue;
                case 2:
                    if (i1 > 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    i2 = i1 + -1;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).compareAndSet(self, i1, i2);
                    if (i0 == 0) { block = 0; continue; }
                case 5:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** j(Ljava/lang/Object;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.CancellableContinuation$l ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.X7.CancellableContinuation$l.class);
                    o0 = api.m6.Unit.a;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.g8.Semaphore$d) self).onCancellationRelease;
                    o0 = ((api.X7.CancellableContinuation$l) arg1).c(o0, o1, o2);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.X7.CancellableContinuation$l) arg1).p(o0);
                    iA1 = 1;
                    block = 6; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.f8.Select$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.f8.Select$b.class);
                    o0 = api.m6.Unit.a;
                    iA1 = ((api.f8.Select$b) arg1).a(self, o0);
                case 6:
                    return iA1;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "unexpected: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l2 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.g8.Semaphore$d.c;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.g8.Semaphore$f.class);
                    o2 = api.g8.Semaphore$d.d;
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).getAndIncrement(self);
                    i4 = api.g8.Semaphore$e.f();
                    l4 = (long) i4;
                    l4 = l2 / l4;
                    o6 = api.g8.Semaphore$c.e;
                case 1:
                    o7 = api.c8.ConcurrentLinkedList$d.c(o1, l4, o6);
                    i8 = api.c8.ConcurrentLinkedList$D.c(o7);
                    if (i8 != 0) { block = 12; continue; }
                case 2:
                    o8 = api.c8.ConcurrentLinkedList$D.b(o7);
                case 3:
                    o9 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o9 = bridge.Runtime.cast(o9, api.c8.ConcurrentLinkedList$C.class);
                    l10 = ((api.c8.ConcurrentLinkedList$C) o9).j;
                    l12 = ((api.c8.ConcurrentLinkedList$C) o8).j;
                    i10 = Long.compare(l10, l12);
                    if (i10 < 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i10 = ((api.c8.ConcurrentLinkedList$C) o8).q();
                    if (i10 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i10 = api.androidx.concurrent.futures.a.a(o0, self, o9, o8);
                    if (i10 == 0) { block = 10; continue; }
                case 8:
                    i0 = ((api.c8.ConcurrentLinkedList$C) o9).m();
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    ((api.c8.ConcurrentLinkedList$e) o9).k();
                    block = 12; continue;
                case 10:
                    i9 = ((api.c8.ConcurrentLinkedList$C) o8).m();
                    if (i9 == 0) { block = 3; continue; }
                case 11:
                    ((api.c8.ConcurrentLinkedList$e) o8).k();
                    block = 3; continue;
                case 12:
                    o0 = api.c8.ConcurrentLinkedList$D.b(o7);
                    o0 = bridge.Runtime.cast(o0, api.g8.Semaphore$f.class);
                    ((api.c8.ConcurrentLinkedList$e) o0).b();
                    l6 = ((api.c8.ConcurrentLinkedList$C) o0).j;
                    i1 = Long.compare(l6, l4);
                    i4 = 0;
                    o4 = null;
                    if (i1 <= 0) { block = 14; continue; }
                case 13:
                    return i4;
                case 14:
                    i1 = api.g8.Semaphore$e.f();
                    l5 = (long) i1;
                    l2 = l2 % l5;
                    i1 = (int) l2;
                    o2 = api.g8.Semaphore$e.e();
                    o3 = ((api.g8.Semaphore$f) o0).r();
                    o2 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o3).getAndSet(i1, o2);
                    if (o2 != null) { block = 21; continue; }
                case 15:
                    i2 = api.g8.Semaphore$e.d();
                case 16:
                    i3 = 1;
                    if (i4 >= i2) { block = 20; continue; }
                case 17:
                    o5 = ((api.g8.Semaphore$f) o0).r();
                    o5 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o5).get(i1);
                    o6 = api.g8.Semaphore$e.g();
                    if (o5 != o6) { block = 19; continue; }
                case 18:
                    return i3;
                case 19:
                    i4 = i4 + 1;
                    block = 16; continue;
                case 20:
                    o2 = api.g8.Semaphore$e.e();
                    o4 = api.g8.Semaphore$e.b();
                    o0 = ((api.g8.Semaphore$f) o0).r();
                    i0 = api.Z7.i.a(o0, i1, o2, o4);
                    i0 = i0 ^ i3;
                    return i0;
                case 21:
                    o0 = api.g8.Semaphore$e.c();
                    if (o2 != o0) { block = 23; continue; }
                case 22:
                    return i4;
                case 23:
                    i0 = ((api.g8.Semaphore$d) self).j(o2);
                    return i0;
            }
        }
    }
}
