package lowered.Z7;

/** BufferedChannel.kt (Z7.b) */
public final class b {
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object k;
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object l;
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object m;
    /** Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object n;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object o;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object p;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object q;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object r;
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object s;
    /** Ljava/lang/Object; */
    public volatile Object _closeCause;
    public volatile long bufferEnd;
    /** Ljava/lang/Object; */
    public volatile Object bufferEndSegment;
    /** Ljava/lang/Object; */
    public volatile Object closeHandler;
    public volatile long completedExpandBuffersAndPauseFlag;
    public int capacity;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onUndeliveredElement;
    /** LB6/o; */
    public Object onUndeliveredElementReceiveCancellationConstructor;
    /** Ljava/lang/Object; */
    public volatile Object receiveSegment;
    public volatile long receivers;
    /** Ljava/lang/Object; */
    public volatile Object sendSegment;
    public volatile long sendersAndCloseStatus;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "sendersAndCloseStatus";
        o1 = api.Z7.b.class;
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o1, o0);
        api.Z7.b.k = o0;
        o0 = "receivers";
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o1, o0);
        api.Z7.b.l = o0;
        o0 = "bufferEnd";
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o1, o0);
        api.Z7.b.m = o0;
        o0 = "completedExpandBuffersAndPauseFlag";
        o0 = api.java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(o1, o0);
        api.Z7.b.n = o0;
        o0 = "sendSegment";
        o2 = api.java.lang.Object.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.Z7.b.o = o0;
        o0 = "receiveSegment";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.Z7.b.p = o0;
        o0 = "bufferEndSegment";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.Z7.b.q = o0;
        o0 = "_closeCause";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.Z7.b.r = o0;
        o0 = "closeHandler";
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o1, o2, o0);
        api.Z7.b.s = o0;
        return;
    }

    /** <init>(ILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, int arg1, Object onUndeliveredElement) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i5 = 0, i7 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.Z7.b) self).capacity = arg1;
                    ((api.Z7.b) self).onUndeliveredElement = onUndeliveredElement;
                    if (arg1 < 0) { block = 7; continue; }
                case 1:
                    l0 = api.Z7.BufferedChannel$c.t(arg1);
                    ((api.Z7.b) self).bufferEnd = l0;
                    l0 = ((api.Z7.b) self).getBufferEndCounter();
                    ((api.Z7.b) self).completedExpandBuffersAndPauseFlag = l0;
                    oA1 = api.Z7.BufferedChannel$j.$allocate();
                    i5 = 0;
                    o5 = null;
                    i7 = 3;
                    l3 = 0L;
                    o2 = oA1;
                    o6 = self;
                    ((api.Z7.BufferedChannel$j) o2).$init(l3, o5, o6, i7);
                    ((api.Z7.b) self).sendSegment = oA1;
                    ((api.Z7.b) self).receiveSegment = oA1;
                    i0 = ((api.Z7.b) self).isRendezvousOrUnlimited();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    oA1 = api.Z7.BufferedChannel$c.n();
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>";
                    api.kotlin.jvm.internal.Intrinsics.d(oA1, o0);
                case 3:
                    ((api.Z7.b) self).bufferEndSegment = oA1;
                    if (onUndeliveredElement == null) { block = 5; continue; }
                case 4:
                    oA1 = api.Z7.b$c.$allocate();
                    ((api.Z7.b$c) oA1).$init(self);
                    block = 6; continue;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                case 6:
                    ((api.Z7.b) self).onUndeliveredElementReceiveCancellationConstructor = oA1;
                    oA1 = api.Z7.BufferedChannel$c.l();
                    ((api.Z7.b) self)._closeCause = oA1;
                    return;
                case 7:
                    onUndeliveredElement = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) onUndeliveredElement).$init();
                    o0 = "Invalid channel capacity: ";
                    ((api.java.lang.StringBuilder) onUndeliveredElement).append(o0);
                    ((api.java.lang.StringBuilder) onUndeliveredElement).append(arg1);
                    oA1 = ", should be >=0";
                    ((api.java.lang.StringBuilder) onUndeliveredElement).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) onUndeliveredElement).$toString();
                    onUndeliveredElement = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) onUndeliveredElement).$init(oA1);
                    throw (Throwable) onUndeliveredElement;
            }
        }
    }

    /** T(LZ7/b;JILjava/lang/Object;)V */
    public static void T(Object arg1, long arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 4; continue; }
                case 1:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    arg2 = 1L;
                case 3:
                    ((api.Z7.b) arg1).S(arg2);
                    return;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    oA1 = "Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LZ7/b;JLZ7/j;)LZ7/j; */
    public static Object b(Object arg1, long arg2, Object arg3) throws Throwable {
        arg1 = ((api.Z7.b) arg1).I(arg2, arg3);
        return arg1;
    }

    /** c(LZ7/b;JLZ7/j;)LZ7/j; */
    public static Object c(Object arg1, long arg2, Object arg3) throws Throwable {
        arg1 = ((api.Z7.b) arg1).J(arg2, arg3);
        return arg1;
    }

    /** f(LZ7/b;)Ljava/lang/Throwable; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.Z7.b) arg1).getReceiveException();
        return arg1;
    }

    /** h()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object h() throws Throwable {
        Object o0 = null;
        o0 = api.Z7.b.p;
        return o0;
    }

    /** j()Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object j() throws Throwable {
        Object o0 = null;
        o0 = api.Z7.b.l;
        return o0;
    }

    /** m()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object m() throws Throwable {
        Object o0 = null;
        o0 = api.Z7.b.o;
        return o0;
    }

    /** o()Ljava/util/concurrent/atomic/AtomicLongFieldUpdater; */
    public static Object o() throws Throwable {
        Object o0 = null;
        o0 = api.Z7.b.k;
        return o0;
    }

    /** p(LZ7/b;J)Z */
    public static int p(Object arg1, long arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.Z7.b) arg1).isClosedForSend0(arg2);
        return iA0;
    }

    /** p0(LZ7/b;Lr6/d;)Ljava/lang/Object; */
    public static Object p0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o8 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i9 = 0, i12 = 0;
        long l4 = 0L, l7 = 0L, l9 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.Z7.BufferedChannel$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$d.class);
                    i1 = ((api.Z7.BufferedChannel$d) o0).j;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.Z7.BufferedChannel$d) o0).j = i1;
                case 3:
                    o6 = o0;
                    block = 5; continue;
                case 4:
                    o0 = api.Z7.BufferedChannel$d.$allocate();
                    ((api.Z7.BufferedChannel$d) o0).$init(arg1, arg2);
                    block = 3; continue;
                case 5:
                    arg2 = ((api.Z7.BufferedChannel$d) o6).e;
                    o0 = api.s6.b.d();
                    i1 = ((api.Z7.BufferedChannel$d) o6).j;
                    i2 = 1;
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    api.m6.Result$p.b(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.Z7.Channel$h.class);
                    arg1 = ((api.Z7.Channel$h) arg2).k();
                    block = 24; continue;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    api.m6.Result$p.b(arg2);
                    arg2 = api.Z7.b.h();
                    arg2 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) arg2).get(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.Z7.BufferedChannel$j.class);
                case 10:
                    i1 = ((api.Z7.b) arg1).isClosedForReceive();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    arg2 = api.Z7.Channel$h.b;
                    arg1 = ((api.Z7.b) arg1).getCloseCause();
                    arg1 = ((api.Z7.Channel$b) arg2).a(arg1);
                    block = 24; continue;
                case 12:
                    o1 = api.Z7.b.j();
                    l4 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).getAndIncrement(arg1);
                    i1 = api.Z7.BufferedChannel$c.b;
                    l7 = (long) i1;
                    l7 = l4 / l7;
                    l9 = (long) i1;
                    l9 = l4 % l9;
                    i3 = (int) l9;
                    l9 = ((api.c8.ConcurrentLinkedList$C) arg2).j;
                    i1 = Long.compare(l9, l7);
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = api.Z7.b.b(arg1, l7, arg2);
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    block = 10; continue;
                case 15:
                    arg2 = o1;
                case 16:
                    i12 = 0;
                    o12 = null;
                    o7 = arg1;
                    o8 = arg2;
                    i9 = i3;
                    l10 = l4;
                    o1 = api.Z7.b.v(o7, o8, i9, l10, o12);
                    o7 = api.Z7.BufferedChannel$c.r();
                    if (o1 == o7) { block = 25; continue; }
                case 17:
                    o7 = api.Z7.BufferedChannel$c.h();
                    if (o1 != o7) { block = 20; continue; }
                case 18:
                    l7 = ((api.Z7.b) arg1).getSendersCounter();
                    i1 = Long.compare(l4, l7);
                    if (i1 >= 0) { block = 10; continue; }
                case 19:
                    ((api.c8.ConcurrentLinkedList$e) arg2).b();
                    block = 10; continue;
                case 20:
                    o7 = api.Z7.BufferedChannel$c.s();
                    if (o1 != o7) { block = 23; continue; }
                case 21:
                    ((api.Z7.BufferedChannel$d) o6).j = i2;
                    o1 = arg1;
                    o2 = arg2;
                    arg1 = ((api.Z7.b) o1).q0(o2, i3, l4, o6);
                    if (arg1 != o0) { block = 24; continue; }
                case 22:
                    return o0;
                case 23:
                    ((api.c8.ConcurrentLinkedList$e) arg2).b();
                    arg1 = api.Z7.Channel$h.b;
                    arg1 = ((api.Z7.Channel$b) arg1).c(o1);
                case 24:
                    return arg1;
                case 25:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "unexpected";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** q(LZ7/b;LX7/l;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        ((api.Z7.b) arg1).i0(arg2);
        return;
    }

    /** r(LZ7/b;Ljava/lang/Object;LX7/l;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.Z7.b) arg1).k0(arg2, arg3);
        return;
    }

    /** s(LZ7/b;LX7/M0;LZ7/j;I)V */
    public static void s(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.Z7.b) arg1).n0(arg2, arg3, arg4);
        return;
    }

    /** t(LZ7/b;LX7/M0;LZ7/j;I)V */
    public static void t(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.Z7.b) arg1).o0(arg2, arg3, arg4);
        return;
    }

    /** u(LZ7/b;LZ7/j;IJLr6/d;)Ljava/lang/Object; */
    public static Object u(Object arg1, Object arg2, int arg3, long arg4, Object arg5) throws Throwable {
        arg1 = ((api.Z7.b) arg1).q0(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** v(LZ7/b;LZ7/j;IJLjava/lang/Object;)Ljava/lang/Object; */
    public static Object v(Object arg1, Object arg2, int arg3, long arg4, Object arg5) throws Throwable {
        arg1 = ((api.Z7.b) arg1).C0(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** v0(LZ7/b;Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object v0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o8 = null, o11 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i11 = 0, i12 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.m();
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$j.class);
                case 1:
                    o1 = api.Z7.b.o();
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).getAndIncrement(arg1);
                    l3 = 1152921504606846975L;
                    l3 = l3 & l1;
                    i1 = api.Z7.b.p(arg1, l1);
                    i2 = api.Z7.BufferedChannel$c.b;
                    l5 = (long) i2;
                    l5 = l3 / l5;
                    l7 = (long) i2;
                    l7 = l3 % l7;
                    i2 = (int) l7;
                    l7 = ((api.c8.ConcurrentLinkedList$C) o0).j;
                    i7 = Long.compare(l7, l5);
                    if (i7 == 0) { block = 7; continue; }
                case 2:
                    o5 = api.Z7.b.c(arg1, l5, o0);
                    if (o5 != null) { block = 6; continue; }
                case 3:
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    arg1 = ((api.Z7.b) arg1).j0(arg2, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 25; continue; }
                case 5:
                    return arg1;
                case 6:
                    o0 = o5;
                case 7:
                    i11 = 0;
                    o11 = null;
                    o5 = arg1;
                    o6 = o0;
                    i7 = i2;
                    o8 = arg2;
                    l9 = l3;
                    i12 = i1;
                    i5 = api.Z7.b.w(o5, o6, i7, o8, l9, o11, i12);
                    if (i5 == 0) { block = 24; continue; }
                case 8:
                    i6 = 1;
                    if (i5 == i6) { block = 25; continue; }
                case 9:
                    i6 = 2;
                    if (i5 == i6) { block = 21; continue; }
                case 10:
                    i1 = 3;
                    if (i5 == i1) { block = 19; continue; }
                case 11:
                    i1 = 4;
                    if (i5 == i1) { block = 15; continue; }
                case 12:
                    i1 = 5;
                    if (i5 == i1) { block = 14; continue; }
                case 13:
                    block = 1; continue;
                case 14:
                    ((api.c8.ConcurrentLinkedList$e) o0).b();
                    block = 1; continue;
                case 15:
                    l1 = ((api.Z7.b) arg1).getReceiversCounter();
                    i1 = Long.compare(l3, l1);
                    if (i1 >= 0) { block = 17; continue; }
                case 16:
                    ((api.c8.ConcurrentLinkedList$e) o0).b();
                case 17:
                    arg1 = ((api.Z7.b) arg1).j0(arg2, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 25; continue; }
                case 18:
                    return arg1;
                case 19:
                    o5 = arg1;
                    o6 = o0;
                    i7 = i2;
                    o8 = arg2;
                    l9 = l3;
                    o11 = arg3;
                    arg1 = ((api.Z7.b) o5).w0(o6, i7, o8, l9, o11);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 25; continue; }
                case 20:
                    return arg1;
                case 21:
                    if (i1 == 0) { block = 25; continue; }
                case 22:
                    ((api.c8.ConcurrentLinkedList$C) o0).p();
                    arg1 = ((api.Z7.b) arg1).j0(arg2, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 25; continue; }
                case 23:
                    return arg1;
                case 24:
                    ((api.c8.ConcurrentLinkedList$e) o0).b();
                case 25:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** w(LZ7/b;LZ7/j;ILjava/lang/Object;JLjava/lang/Object;Z)I */
    public static int w(Object arg1, Object arg2, int arg3, Object arg4, long arg5, Object arg6, int arg7) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.Z7.b) arg1).E0(arg2, arg3, arg4, arg5, arg6, arg7);
        return iA0;
    }

    /** A()LZ7/j; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i2 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.q;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = api.Z7.b.o;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(self);
                    o1 = bridge.Runtime.cast(o1, api.Z7.BufferedChannel$j.class);
                    l2 = ((api.c8.ConcurrentLinkedList$C) o1).j;
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.Z7.BufferedChannel$j.class);
                    l4 = ((api.c8.ConcurrentLinkedList$C) o4).j;
                    i2 = Long.compare(l2, l4);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    o0 = o1;
                case 2:
                    o1 = api.Z7.b.p;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(self);
                    o1 = bridge.Runtime.cast(o1, api.Z7.BufferedChannel$j.class);
                    l2 = ((api.c8.ConcurrentLinkedList$C) o1).j;
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.Z7.BufferedChannel$j.class);
                    l4 = ((api.c8.ConcurrentLinkedList$C) o4).j;
                    i2 = Long.compare(l2, l4);
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    o0 = o1;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.c8.ConcurrentLinkedList$e.class);
                    o0 = api.c8.ConcurrentLinkedList$d.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$j.class);
                    return o0;
            }
        }
    }

    /** A0(LZ7/j;IJ)Z */
    public static int A0(Object self, Object segment, int index, long arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i1 = 0, iA1 = 0, iA3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.BufferedChannel$j) segment).w(index);
                    i1 = (o0 instanceof api.X7.Waiter ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    o1 = api.Z7.b.l;
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(self);
                    i1 = Long.compare(arg3, l1);
                    if (i1 < 0) { block = 7; continue; }
                case 2:
                    o1 = api.Z7.BufferedChannel$c.p();
                    i1 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    iA3 = ((api.Z7.b) self).z0(o0, segment, index);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    oA3 = api.Z7.BufferedChannel$c.d;
                    ((api.Z7.BufferedChannel$j) segment).A(index, oA3);
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    oA3 = api.Z7.BufferedChannel$c.j();
                    ((api.Z7.BufferedChannel$j) segment).A(index, oA3);
                    iA3 = 0;
                    oA3 = null;
                    ((api.Z7.BufferedChannel$j) segment).x(index, iA3);
                    iA1 = iA3;
                case 6:
                    return iA1;
                case 7:
                    iA1 = ((api.Z7.b) self).B0(segment, index, arg3);
                    return iA1;
            }
        }
    }

    /** B(Ljava/lang/Throwable;Z)Z */
    public static int B(Object self, Object cause, int cancel) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cancel == 0) { block = 2; continue; }
                case 1:
                    ((api.Z7.b) self).d0();
                case 2:
                    o0 = api.Z7.b.r;
                    o1 = api.Z7.BufferedChannel$c.l();
                    iA1 = api.androidx.concurrent.futures.a.a(o0, self, o1, cause);
                    if (cancel == 0) { block = 4; continue; }
                case 3:
                    ((api.Z7.b) self).e0();
                    block = 5; continue;
                case 4:
                    ((api.Z7.b) self).f0();
                case 5:
                    ((api.Z7.b) self).E();
                    ((api.Z7.b) self).h0();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    ((api.Z7.b) self).U();
                case 7:
                    return iA1;
            }
        }
    }

    /** B0(LZ7/j;IJ)Z */
    public static int B0(Object self, Object segment, int index, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.BufferedChannel$j) segment).w(index);
                    i1 = (o0 instanceof api.X7.Waiter ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 9; continue; }
                case 1:
                    o1 = api.Z7.b.l;
                    l4 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(self);
                    i1 = Long.compare(arg3, l4);
                    if (i1 >= 0) { block = 4; continue; }
                case 2:
                    o1 = api.Z7.BufferedChannel$v.$allocate();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.X7.Waiter.class);
                    ((api.Z7.BufferedChannel$v) o1).$init(o2);
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i0 == 0) { block = 0; continue; }
                case 3:
                    return i3;
                case 4:
                    o1 = api.Z7.BufferedChannel$c.p();
                    i1 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i1 == 0) { block = 0; continue; }
                case 5:
                    iA3 = ((api.Z7.b) self).z0(o0, segment, index);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    oA3 = api.Z7.BufferedChannel$c.d;
                    ((api.Z7.BufferedChannel$j) segment).A(index, oA3);
                    i2 = i3;
                    block = 8; continue;
                case 7:
                    oA3 = api.Z7.BufferedChannel$c.j();
                    ((api.Z7.BufferedChannel$j) segment).A(index, oA3);
                    ((api.Z7.BufferedChannel$j) segment).x(index, i2);
                case 8:
                    return i2;
                case 9:
                    o1 = api.Z7.BufferedChannel$c.j();
                    if (o0 != o1) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    if (o0 != null) { block = 14; continue; }
                case 12:
                    o1 = api.Z7.BufferedChannel$c.k();
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i0 == 0) { block = 0; continue; }
                case 13:
                    return i3;
                case 14:
                    o1 = api.Z7.BufferedChannel$c.d;
                    if (o0 != o1) { block = 16; continue; }
                case 15:
                    return i3;
                case 16:
                    o1 = api.Z7.BufferedChannel$c.o();
                    if (o0 == o1) { block = 25; continue; }
                case 17:
                    o1 = api.Z7.BufferedChannel$c.f();
                    if (o0 == o1) { block = 25; continue; }
                case 18:
                    o1 = api.Z7.BufferedChannel$c.i();
                    if (o0 != o1) { block = 20; continue; }
                case 19:
                    block = 25; continue;
                case 20:
                    o1 = api.Z7.BufferedChannel$c.z();
                    if (o0 != o1) { block = 22; continue; }
                case 21:
                    return i3;
                case 22:
                    o1 = api.Z7.BufferedChannel$c.q();
                    if (o0 != o1) { block = 24; continue; }
                case 23:
                    block = 0; continue;
                case 24:
                    segment = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "Unexpected cell state: ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append$2(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) segment).$init(oA2);
                    throw (Throwable) segment;
                case 25:
                    return i3;
            }
        }
    }

    /** C(J)V */
    public static void C(Object self, long sendersCur) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.Z7.b) self).D(sendersCur);
        ((api.Z7.b) self).r0(oA1);
        return;
    }

    /** C0(LZ7/j;IJLjava/lang/Object;)Ljava/lang/Object; */
    public static Object C0(Object self, Object segment, int index, long arg3, Object waiter) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.BufferedChannel$j) segment).w(index);
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o1 = api.Z7.b.k;
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(self);
                    l3 = 1152921504606846975L;
                    l1 = l1 & l3;
                    i1 = Long.compare(arg3, l1);
                    if (i1 < 0) { block = 9; continue; }
                case 2:
                    if (waiter != null) { block = 4; continue; }
                case 3:
                    segment = api.Z7.BufferedChannel$c.s();
                    return segment;
                case 4:
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, waiter);
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    ((api.Z7.b) self).G();
                    segment = api.Z7.BufferedChannel$c.r();
                    return segment;
                case 6:
                    o1 = api.Z7.BufferedChannel$c.d;
                    if (o0 != o1) { block = 9; continue; }
                case 7:
                    o1 = api.Z7.BufferedChannel$c.f();
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    ((api.Z7.b) self).G();
                    segment = ((api.Z7.BufferedChannel$j) segment).y(index);
                    return segment;
                case 9:
                    segment = ((api.Z7.b) self).D0(segment, index, arg3, waiter);
                    return segment;
            }
        }
    }

    /** D(J)LZ7/j; */
    public static Object D(Object self, long sendersCur) throws Throwable {
        Object o0 = null;
        int i1 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.b) self).A();
                    i1 = ((api.Z7.b) self).isConflatedDropOldest();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    l1 = ((api.Z7.b) self).c0(o0);
                    l3 = -1L;
                    i3 = Long.compare(l1, l3);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    ((api.Z7.b) self).F(l1);
                case 3:
                    ((api.Z7.b) self).z(o0, sendersCur);
                    return o0;
            }
        }
    }

    /** D0(LZ7/j;IJLjava/lang/Object;)Ljava/lang/Object; */
    public static Object D0(Object self, Object segment, int index, long arg3, Object waiter) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA3 = 0, iA4 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.BufferedChannel$j) segment).w(index);
                    if (o0 == null) { block = 22; continue; }
                case 1:
                    o1 = api.Z7.BufferedChannel$c.k();
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    o1 = api.Z7.BufferedChannel$c.d;
                    if (o0 != o1) { block = 6; continue; }
                case 4:
                    o1 = api.Z7.BufferedChannel$c.f();
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i0 == 0) { block = 0; continue; }
                case 5:
                    ((api.Z7.b) self).G();
                    segment = ((api.Z7.BufferedChannel$j) segment).y(index);
                    return segment;
                case 6:
                    o1 = api.Z7.BufferedChannel$c.j();
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    segment = api.Z7.BufferedChannel$c.h();
                    return segment;
                case 8:
                    o1 = api.Z7.BufferedChannel$c.o();
                    if (o0 != o1) { block = 10; continue; }
                case 9:
                    segment = api.Z7.BufferedChannel$c.h();
                    return segment;
                case 10:
                    o1 = api.Z7.BufferedChannel$c.z();
                    if (o0 != o1) { block = 12; continue; }
                case 11:
                    ((api.Z7.b) self).G();
                    segment = api.Z7.BufferedChannel$c.h();
                    return segment;
                case 12:
                    o1 = api.Z7.BufferedChannel$c.p();
                    if (o0 == o1) { block = 0; continue; }
                case 13:
                    o1 = api.Z7.BufferedChannel$c.q();
                    i1 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i1 == 0) { block = 0; continue; }
                case 14:
                    iA3 = (o0 instanceof api.Z7.BufferedChannel$v ? 1 : 0);
                    if (iA3 == 0) { block = 16; continue; }
                case 15:
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$v.class);
                    o0 = ((api.Z7.BufferedChannel$v) o0).a;
                case 16:
                    iA4 = ((api.Z7.b) self).z0(o0, segment, index);
                    if (iA4 == 0) { block = 18; continue; }
                case 17:
                    oA3 = api.Z7.BufferedChannel$c.f();
                    ((api.Z7.BufferedChannel$j) segment).A(index, oA3);
                    ((api.Z7.b) self).G();
                    segment = ((api.Z7.BufferedChannel$j) segment).y(index);
                    block = 21; continue;
                case 18:
                    oA4 = api.Z7.BufferedChannel$c.j();
                    ((api.Z7.BufferedChannel$j) segment).A(index, oA4);
                    iA4 = 0;
                    oA4 = null;
                    ((api.Z7.BufferedChannel$j) segment).x(index, iA4);
                    if (iA3 == 0) { block = 20; continue; }
                case 19:
                    ((api.Z7.b) self).G();
                case 20:
                    segment = api.Z7.BufferedChannel$c.h();
                case 21:
                    return segment;
                case 22:
                    o1 = api.Z7.b.k;
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(self);
                    l3 = 1152921504606846975L;
                    l1 = l1 & l3;
                    i1 = Long.compare(arg3, l1);
                    if (i1 >= 0) { block = 25; continue; }
                case 23:
                    o1 = api.Z7.BufferedChannel$c.o();
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i0 == 0) { block = 0; continue; }
                case 24:
                    ((api.Z7.b) self).G();
                    segment = api.Z7.BufferedChannel$c.h();
                    return segment;
                case 25:
                    if (waiter != null) { block = 27; continue; }
                case 26:
                    segment = api.Z7.BufferedChannel$c.s();
                    return segment;
                case 27:
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, waiter);
                    if (i0 == 0) { block = 0; continue; }
                case 28:
                    ((api.Z7.b) self).G();
                    segment = api.Z7.BufferedChannel$c.r();
                    return segment;
            }
        }
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        ((api.Z7.b) self).isClosedForSend();
        return;
    }

    /** E0(LZ7/j;ILjava/lang/Object;JLjava/lang/Object;Z)I */
    public static int E0(Object self, Object segment, int index, Object element, long arg4, Object waiter, int closed) throws Throwable {
        Object o0 = null, o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Z7.BufferedChannel$j) segment).B(index, element);
                    if (closed == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.Z7.b) self).F0(segment, index, element, arg4, waiter, closed);
                    return iA1;
                case 2:
                    o0 = ((api.Z7.BufferedChannel$j) segment).w(index);
                    i1 = 1;
                    if (o0 != null) { block = 10; continue; }
                case 3:
                    i0 = ((api.Z7.b) self).x(arg4);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = api.Z7.BufferedChannel$c.d;
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o2, o0);
                    if (i0 == 0) { block = 17; continue; }
                case 5:
                    return i1;
                case 6:
                    if (waiter != null) { block = 8; continue; }
                case 7:
                    iA1 = 3;
                    return iA1;
                case 8:
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o2, waiter);
                    if (i0 == 0) { block = 17; continue; }
                case 9:
                    iA1 = 2;
                    return iA1;
                case 10:
                    i2 = (o0 instanceof api.X7.Waiter ? 1 : 0);
                    if (i2 == 0) { block = 17; continue; }
                case 11:
                    ((api.Z7.BufferedChannel$j) segment).s(index);
                    iA3 = ((api.Z7.b) self).y0(o0, element);
                    if (iA3 == 0) { block = 13; continue; }
                case 12:
                    element = api.Z7.BufferedChannel$c.f();
                    ((api.Z7.BufferedChannel$j) segment).A(index, element);
                    ((api.Z7.b) self).l0();
                    iA1 = 0;
                    segment = null;
                    block = 16; continue;
                case 13:
                    element = api.Z7.BufferedChannel$c.i();
                    element = ((api.Z7.BufferedChannel$j) segment).t(index, element);
                    oA4 = api.Z7.BufferedChannel$c.i();
                    if (element == oA4) { block = 15; continue; }
                case 14:
                    ((api.Z7.BufferedChannel$j) segment).x(index, i1);
                case 15:
                    iA1 = 5;
                case 16:
                    return iA1;
                case 17:
                    iA1 = ((api.Z7.b) self).F0(segment, index, element, arg4, waiter, closed);
                    return iA1;
            }
        }
    }

    /** F(J)V */
    public static void F(Object self, long globalCellIndex) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.p;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$j.class);
                case 1:
                    o1 = api.Z7.b.l;
                    l8 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).get(self);
                    i2 = ((api.Z7.b) self).capacity;
                    l2 = (long) i2;
                    l2 = l2 + l8;
                    l4 = ((api.Z7.b) self).getBufferEndCounter();
                    l2 = api.java.lang.Math.max(l2, l4);
                    i2 = Long.compare(globalCellIndex, l2);
                    if (i2 >= 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    l2 = 1L;
                    l5 = l8 + l2;
                    o2 = self;
                    l3 = l8;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).compareAndSet(o2, l3, l5);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    i1 = api.Z7.BufferedChannel$c.b;
                    l2 = (long) i1;
                    l2 = l8 / l2;
                    l4 = (long) i1;
                    l4 = l8 % l4;
                    i4 = (int) l4;
                    l5 = ((api.c8.ConcurrentLinkedList$C) o0).j;
                    i1 = Long.compare(l5, l2);
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.Z7.b) self).I(l2, o0);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    o0 = o1;
                case 8:
                    i7 = 0;
                    o7 = null;
                    o2 = self;
                    o3 = o0;
                    l5 = l8;
                    o1 = ((api.Z7.b) o2).C0(o3, i4, l5, o7);
                    o2 = api.Z7.BufferedChannel$c.h();
                    if (o1 != o2) { block = 11; continue; }
                case 9:
                    l1 = ((api.Z7.b) self).getSendersCounter();
                    i1 = Long.compare(l8, l1);
                    if (i1 >= 0) { block = 1; continue; }
                case 10:
                    ((api.c8.ConcurrentLinkedList$e) o0).b();
                    block = 1; continue;
                case 11:
                    ((api.c8.ConcurrentLinkedList$e) o0).b();
                    o2 = ((api.Z7.b) self).onUndeliveredElement;
                    if (o2 == null) { block = 1; continue; }
                case 12:
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o1 = api.c8.OnUndeliveredElement$x.d(o2, o1, o4, i3, o4);
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 1; continue;
                case 14:
                    throw (Throwable) o1;
            }
        }
    }

    /** F0(LZ7/j;ILjava/lang/Object;JLjava/lang/Object;Z)I */
    public static int F0(Object self, Object segment, int index, Object element, long arg4, Object waiter, int closed) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.BufferedChannel$j) segment).w(index);
                    i1 = 4;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != null) { block = 12; continue; }
                case 1:
                    i0 = ((api.Z7.b) self).x(arg4);
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    if (closed != 0) { block = 5; continue; }
                case 3:
                    o0 = api.Z7.BufferedChannel$c.d;
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o4, o0);
                    if (i0 == 0) { block = 0; continue; }
                case 4:
                    return i3;
                case 5:
                    if (closed == 0) { block = 8; continue; }
                case 6:
                    o0 = api.Z7.BufferedChannel$c.j();
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o4, o0);
                    if (i0 == 0) { block = 0; continue; }
                case 7:
                    ((api.Z7.BufferedChannel$j) segment).x(index, i2);
                    return i1;
                case 8:
                    if (waiter != null) { block = 10; continue; }
                case 9:
                    iA1 = 3;
                    return iA1;
                case 10:
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o4, waiter);
                    if (i0 == 0) { block = 0; continue; }
                case 11:
                    iA1 = 2;
                    return iA1;
                case 12:
                    o4 = api.Z7.BufferedChannel$c.k();
                    if (o0 != o4) { block = 15; continue; }
                case 13:
                    o1 = api.Z7.BufferedChannel$c.d;
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o1);
                    if (i0 == 0) { block = 0; continue; }
                case 14:
                    return i3;
                case 15:
                    oA4 = api.Z7.BufferedChannel$c.i();
                    iA5 = 5;
                    if (o0 != oA4) { block = 17; continue; }
                case 16:
                    ((api.Z7.BufferedChannel$j) segment).s(index);
                    return iA5;
                case 17:
                    oA4 = api.Z7.BufferedChannel$c.o();
                    if (o0 != oA4) { block = 19; continue; }
                case 18:
                    ((api.Z7.BufferedChannel$j) segment).s(index);
                    return iA5;
                case 19:
                    oA4 = api.Z7.BufferedChannel$c.z();
                    if (o0 != oA4) { block = 21; continue; }
                case 20:
                    ((api.Z7.BufferedChannel$j) segment).s(index);
                    ((api.Z7.b) self).E();
                    return i1;
                case 21:
                    ((api.Z7.BufferedChannel$j) segment).s(index);
                    iA4 = (o0 instanceof api.Z7.BufferedChannel$v ? 1 : 0);
                    if (iA4 == 0) { block = 23; continue; }
                case 22:
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$v.class);
                    o0 = ((api.Z7.BufferedChannel$v) o0).a;
                case 23:
                    iA3 = ((api.Z7.b) self).y0(o0, element);
                    if (iA3 == 0) { block = 25; continue; }
                case 24:
                    element = api.Z7.BufferedChannel$c.f();
                    ((api.Z7.BufferedChannel$j) segment).A(index, element);
                    ((api.Z7.b) self).l0();
                    block = 28; continue;
                case 25:
                    element = api.Z7.BufferedChannel$c.i();
                    element = ((api.Z7.BufferedChannel$j) segment).t(index, element);
                    oA4 = api.Z7.BufferedChannel$c.i();
                    if (element == oA4) { block = 27; continue; }
                case 26:
                    ((api.Z7.BufferedChannel$j) segment).x(index, i3);
                case 27:
                    i2 = iA5;
                case 28:
                    return i2;
            }
        }
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o10 = null;
        int i0 = 0, i1 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l5 = 0L, l7 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z7.b) self).isRendezvousOrUnlimited();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.Z7.b.q;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$j.class);
                case 3:
                    o1 = api.Z7.b.m;
                    l7 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).getAndIncrement(self);
                    i9 = api.Z7.BufferedChannel$c.b;
                    l1 = (long) i9;
                    l2 = l7 / l1;
                    l4 = ((api.Z7.b) self).getSendersCounter();
                    i1 = Long.compare(l4, l7);
                    i10 = 0;
                    o10 = null;
                    i11 = 1;
                    l12 = 0L;
                    if (i1 > 0) { block = 8; continue; }
                case 4:
                    l4 = ((api.c8.ConcurrentLinkedList$C) o0).j;
                    i1 = Long.compare(l4, l2);
                    if (i1 >= 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.c8.ConcurrentLinkedList$e) o0).getNext();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.Z7.b) self).g0(l2, o0);
                case 7:
                    api.Z7.b.T(self, l12, i11, o10);
                    return;
                case 8:
                    l4 = ((api.c8.ConcurrentLinkedList$C) o0).j;
                    i1 = Long.compare(l4, l2);
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    o1 = self;
                    o4 = o0;
                    l5 = l7;
                    o1 = ((api.Z7.b) o1).H(l2, o4, l5);
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 3; continue;
                case 11:
                    o0 = o1;
                case 12:
                    l1 = (long) i9;
                    l1 = l7 % l1;
                    i1 = (int) l1;
                    i1 = ((api.Z7.b) self).A0(o0, i1, l7);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    api.Z7.b.T(self, l12, i11, o10);
                    return;
                case 14:
                    api.Z7.b.T(self, l12, i11, o10);
                    block = 3; continue;
            }
        }
    }

    /** G0(J)V */
    public static void G0(Object self, long value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.l;
                case 1:
                    l3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    i1 = Long.compare(l3, value);
                    if (i1 < 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = api.Z7.b.l;
                    o2 = self;
                    l5 = value;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).compareAndSet(o2, l3, l5);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    return;
            }
        }
    }

    /** H(JLZ7/j;J)LZ7/j; */
    public static Object H(Object self, long id, Object startFrom, long currentBufferEndCounter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    l0 = id;
                    o2 = api.Z7.b.q;
                    o3 = api.Z7.BufferedChannel$c.y();
                    o3 = bridge.Runtime.cast(o3, api.kotlin.jvm.functions.Function2.class);
                    o4 = startFrom;
                case 1:
                    o5 = api.c8.ConcurrentLinkedList$d.c(o4, l0, o3);
                    i7 = api.c8.ConcurrentLinkedList$D.c(o5);
                    if (i7 != 0) { block = 12; continue; }
                case 2:
                    o7 = api.c8.ConcurrentLinkedList$D.b(o5);
                case 3:
                    o8 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o2).get(self);
                    o8 = bridge.Runtime.cast(o8, api.c8.ConcurrentLinkedList$C.class);
                    l9 = ((api.c8.ConcurrentLinkedList$C) o8).j;
                    l11 = ((api.c8.ConcurrentLinkedList$C) o7).j;
                    i9 = Long.compare(l9, l11);
                    if (i9 < 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i9 = ((api.c8.ConcurrentLinkedList$C) o7).q();
                    if (i9 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i9 = api.androidx.concurrent.futures.a.a(o2, self, o8, o7);
                    if (i9 == 0) { block = 10; continue; }
                case 8:
                    i2 = ((api.c8.ConcurrentLinkedList$C) o8).m();
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    ((api.c8.ConcurrentLinkedList$e) o8).k();
                    block = 12; continue;
                case 10:
                    i8 = ((api.c8.ConcurrentLinkedList$C) o7).m();
                    if (i8 == 0) { block = 3; continue; }
                case 11:
                    ((api.c8.ConcurrentLinkedList$e) o7).k();
                    block = 3; continue;
                case 12:
                    i2 = api.c8.ConcurrentLinkedList$D.c(o5);
                    i7 = 1;
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    ((api.Z7.b) self).E();
                    ((api.Z7.b) self).g0(id, startFrom);
                    api.Z7.b.T(self, l8, i7, o10);
                    block = 19; continue;
                case 14:
                    o2 = api.c8.ConcurrentLinkedList$D.b(o5);
                    o11 = o2;
                    o11 = bridge.Runtime.cast(o11, api.Z7.BufferedChannel$j.class);
                    l2 = ((api.c8.ConcurrentLinkedList$C) o11).j;
                    i0 = Long.compare(l2, l0);
                    if (i0 <= 0) { block = 18; continue; }
                case 15:
                    o0 = api.Z7.b.m;
                    l4 = 1L;
                    l4 = currentBufferEndCounter + l4;
                    i12 = api.Z7.BufferedChannel$c.b;
                    l13 = (long) i12;
                    l13 = l13 * l2;
                    o1 = self;
                    l2 = l4;
                    l4 = l13;
                    i0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).compareAndSet(o1, l2, l4);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    l0 = ((api.c8.ConcurrentLinkedList$C) o11).j;
                    l2 = (long) i12;
                    l0 = l0 * l2;
                    l0 = l0 - currentBufferEndCounter;
                    ((api.Z7.b) self).S(l0);
                    block = 19; continue;
                case 17:
                    api.Z7.b.T(self, l8, i7, o10);
                    block = 19; continue;
                case 18:
                    o10 = o11;
                case 19:
                    return o10;
            }
        }
    }

    /** H0(J)V */
    public static void H0(Object self, long value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.k;
                case 1:
                    l3 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    l1 = 1152921504606846975L;
                    l1 = l1 & l3;
                    i5 = Long.compare(l1, value);
                    if (i5 < 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i5 = 60;
                    l5 = l3 >> i5;
                    i5 = (int) l5;
                    l5 = api.Z7.BufferedChannel$c.b(l1, i5);
                    o1 = api.Z7.b.k;
                    o2 = self;
                    i1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).compareAndSet(o2, l3, l5);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    return;
            }
        }
    }

    /** I(JLZ7/j;)LZ7/j; */
    public static Object I(Object self, long id, Object startFrom) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.p;
                    o1 = api.Z7.BufferedChannel$c.y();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function2.class);
                case 1:
                    o2 = api.c8.ConcurrentLinkedList$d.c(startFrom, id, o1);
                    i3 = api.c8.ConcurrentLinkedList$D.c(o2);
                    if (i3 != 0) { block = 12; continue; }
                case 2:
                    o3 = api.c8.ConcurrentLinkedList$D.b(o2);
                case 3:
                    o4 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o4 = bridge.Runtime.cast(o4, api.c8.ConcurrentLinkedList$C.class);
                    l5 = ((api.c8.ConcurrentLinkedList$C) o4).j;
                    l7 = ((api.c8.ConcurrentLinkedList$C) o3).j;
                    i5 = Long.compare(l5, l7);
                    if (i5 < 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i5 = ((api.c8.ConcurrentLinkedList$C) o3).q();
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i5 = api.androidx.concurrent.futures.a.a(o0, self, o4, o3);
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    i0 = ((api.c8.ConcurrentLinkedList$C) o4).m();
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    ((api.c8.ConcurrentLinkedList$e) o4).k();
                    block = 12; continue;
                case 10:
                    i4 = ((api.c8.ConcurrentLinkedList$C) o3).m();
                    if (i4 == 0) { block = 3; continue; }
                case 11:
                    ((api.c8.ConcurrentLinkedList$e) o3).k();
                    block = 3; continue;
                case 12:
                    i0 = api.c8.ConcurrentLinkedList$D.c(o2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    ((api.Z7.b) self).E();
                    id = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    i0 = api.Z7.BufferedChannel$c.b;
                    l2 = (long) i0;
                    id = id * l2;
                    l2 = ((api.Z7.b) self).getSendersCounter();
                    iA1 = Long.compare(id, l2);
                    if (iA1 >= 0) { block = 29; continue; }
                case 14:
                    ((api.c8.ConcurrentLinkedList$e) startFrom).b();
                    block = 29; continue;
                case 15:
                    startFrom = api.c8.ConcurrentLinkedList$D.b(o2);
                    startFrom = bridge.Runtime.cast(startFrom, api.Z7.BufferedChannel$j.class);
                    i0 = ((api.Z7.b) self).isRendezvousOrUnlimited();
                    if (i0 != 0) { block = 25; continue; }
                case 16:
                    l2 = ((api.Z7.b) self).getBufferEndCounter();
                    i0 = api.Z7.BufferedChannel$c.b;
                    l4 = (long) i0;
                    l2 = l2 / l4;
                    i0 = Long.compare(id, l2);
                    if (i0 > 0) { block = 25; continue; }
                case 17:
                    o0 = api.Z7.b.q;
                case 18:
                    o2 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o2 = bridge.Runtime.cast(o2, api.c8.ConcurrentLinkedList$C.class);
                    l3 = ((api.c8.ConcurrentLinkedList$C) o2).j;
                    l5 = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    i3 = Long.compare(l3, l5);
                    if (i3 >= 0) { block = 25; continue; }
                case 19:
                    i3 = ((api.c8.ConcurrentLinkedList$C) startFrom).q();
                    if (i3 == 0) { block = 25; continue; }
                case 20:
                    i3 = api.androidx.concurrent.futures.a.a(o0, self, o2, startFrom);
                    if (i3 == 0) { block = 23; continue; }
                case 21:
                    i0 = ((api.c8.ConcurrentLinkedList$C) o2).m();
                    if (i0 == 0) { block = 25; continue; }
                case 22:
                    ((api.c8.ConcurrentLinkedList$e) o2).k();
                    block = 25; continue;
                case 23:
                    i2 = ((api.c8.ConcurrentLinkedList$C) startFrom).m();
                    if (i2 == 0) { block = 18; continue; }
                case 24:
                    ((api.c8.ConcurrentLinkedList$e) startFrom).k();
                    block = 18; continue;
                case 25:
                    l2 = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    iA1 = Long.compare(l2, id);
                    if (iA1 <= 0) { block = 28; continue; }
                case 26:
                    iA1 = api.Z7.BufferedChannel$c.b;
                    l4 = (long) iA1;
                    l2 = l2 * l4;
                    ((api.Z7.b) self).G0(l2);
                    l2 = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    id = (long) iA1;
                    l2 = l2 * id;
                    id = ((api.Z7.b) self).getSendersCounter();
                    iA1 = Long.compare(l2, id);
                    if (iA1 >= 0) { block = 29; continue; }
                case 27:
                    ((api.c8.ConcurrentLinkedList$e) startFrom).b();
                    block = 29; continue;
                case 28:
                    o1 = startFrom;
                case 29:
                    return o1;
            }
        }
    }

    /** I0(J)V */
    public static void I0(Object self, long globalIndex) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o9 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z7.b) self).isRendezvousOrUnlimited();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    l0 = ((api.Z7.b) self).getBufferEndCounter();
                    i0 = Long.compare(l0, globalIndex);
                    if (i0 <= 0) { block = 2; continue; }
                case 3:
                    iA1 = api.Z7.BufferedChannel$c.g();
                    i0 = 0;
                    o0 = null;
                    iA2 = i0;
                case 4:
                    l1 = 4611686018427387903L;
                    if (iA2 >= iA1) { block = 9; continue; }
                case 5:
                    l3 = ((api.Z7.b) self).getBufferEndCounter();
                    o5 = api.Z7.b.n;
                    l5 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o5).get(self);
                    l1 = l1 & l5;
                    i1 = Long.compare(l3, l1);
                    if (i1 != 0) { block = 8; continue; }
                case 6:
                    l1 = ((api.Z7.b) self).getBufferEndCounter();
                    i1 = Long.compare(l3, l1);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    iA2 = iA2 + 1;
                    block = 4; continue;
                case 9:
                    o9 = api.Z7.b.n;
                case 10:
                    l5 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o9).get(self);
                    globalIndex = l5 & l1;
                    i10 = 1;
                    l7 = api.Z7.BufferedChannel$c.a(globalIndex, i10);
                    o3 = o9;
                    o4 = self;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).compareAndSet(o4, l5, l7);
                    if (iA1 == 0) { block = 10; continue; }
                case 11:
                    globalIndex = ((api.Z7.b) self).getBufferEndCounter();
                    o9 = api.Z7.b.n;
                    l5 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o9).get(self);
                    l3 = l5 & l1;
                    l7 = 4611686018427387904L;
                    l7 = l7 & l5;
                    l11 = 0L;
                    i7 = Long.compare(l7, l11);
                    if (i7 == 0) { block = 13; continue; }
                case 12:
                    i7 = i10;
                    block = 14; continue;
                case 13:
                    i7 = i0;
                case 14:
                    i8 = Long.compare(globalIndex, l3);
                    if (i8 != 0) { block = 18; continue; }
                case 15:
                    l11 = ((api.Z7.b) self).getBufferEndCounter();
                    iA1 = Long.compare(globalIndex, l11);
                    if (iA1 != 0) { block = 18; continue; }
                case 16:
                    l5 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o9).get(self);
                    globalIndex = l5 & l1;
                    l7 = api.Z7.BufferedChannel$c.a(globalIndex, i0);
                    o3 = o9;
                    o4 = self;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).compareAndSet(o4, l5, l7);
                    if (iA1 == 0) { block = 16; continue; }
                case 17:
                    return;
                case 18:
                    if (i7 != 0) { block = 11; continue; }
                case 19:
                    l7 = api.Z7.BufferedChannel$c.a(l3, i10);
                    o3 = o9;
                    o4 = self;
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o3).compareAndSet(o4, l5, l7);
                    block = 11; continue;
            }
        }
    }

    /** J(JLZ7/j;)LZ7/j; */
    public static Object J(Object self, long id, Object startFrom) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.o;
                    o1 = api.Z7.BufferedChannel$c.y();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function2.class);
                case 1:
                    o2 = api.c8.ConcurrentLinkedList$d.c(startFrom, id, o1);
                    i3 = api.c8.ConcurrentLinkedList$D.c(o2);
                    if (i3 != 0) { block = 12; continue; }
                case 2:
                    o3 = api.c8.ConcurrentLinkedList$D.b(o2);
                case 3:
                    o4 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o4 = bridge.Runtime.cast(o4, api.c8.ConcurrentLinkedList$C.class);
                    l5 = ((api.c8.ConcurrentLinkedList$C) o4).j;
                    l7 = ((api.c8.ConcurrentLinkedList$C) o3).j;
                    i5 = Long.compare(l5, l7);
                    if (i5 < 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i5 = ((api.c8.ConcurrentLinkedList$C) o3).q();
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i5 = api.androidx.concurrent.futures.a.a(o0, self, o4, o3);
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    i0 = ((api.c8.ConcurrentLinkedList$C) o4).m();
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    ((api.c8.ConcurrentLinkedList$e) o4).k();
                    block = 12; continue;
                case 10:
                    i4 = ((api.c8.ConcurrentLinkedList$C) o3).m();
                    if (i4 == 0) { block = 3; continue; }
                case 11:
                    ((api.c8.ConcurrentLinkedList$e) o3).k();
                    block = 3; continue;
                case 12:
                    i0 = api.c8.ConcurrentLinkedList$D.c(o2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 15; continue; }
                case 13:
                    ((api.Z7.b) self).E();
                    id = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    i0 = api.Z7.BufferedChannel$c.b;
                    l2 = (long) i0;
                    id = id * l2;
                    l2 = ((api.Z7.b) self).getReceiversCounter();
                    iA1 = Long.compare(id, l2);
                    if (iA1 >= 0) { block = 19; continue; }
                case 14:
                    ((api.c8.ConcurrentLinkedList$e) startFrom).b();
                    block = 19; continue;
                case 15:
                    startFrom = api.c8.ConcurrentLinkedList$D.b(o2);
                    startFrom = bridge.Runtime.cast(startFrom, api.Z7.BufferedChannel$j.class);
                    l2 = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    iA1 = Long.compare(l2, id);
                    if (iA1 <= 0) { block = 18; continue; }
                case 16:
                    iA1 = api.Z7.BufferedChannel$c.b;
                    l4 = (long) iA1;
                    l2 = l2 * l4;
                    ((api.Z7.b) self).H0(l2);
                    l2 = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    id = (long) iA1;
                    l2 = l2 * id;
                    id = ((api.Z7.b) self).getReceiversCounter();
                    iA1 = Long.compare(l2, id);
                    if (iA1 >= 0) { block = 19; continue; }
                case 17:
                    ((api.c8.ConcurrentLinkedList$e) startFrom).b();
                    block = 19; continue;
                case 18:
                    o1 = startFrom;
                case 19:
                    return o1;
            }
        }
    }

    /** K()J */
    public static long getBufferEndCounter(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = api.Z7.b.m;
        l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
        return l0;
    }

    /** L()Ljava/lang/Throwable; */
    public static Object getCloseCause(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Z7.b.r;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Throwable.class);
        return o0;
    }

    /** M()Ljava/lang/Throwable; */
    public static Object getReceiveException(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.b) self).getCloseCause();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.Z7.Channel$m.$allocate();
                    o1 = "Channel was closed";
                    ((api.Z7.Channel$m) o0).$init(o1);
                case 2:
                    return o0;
            }
        }
    }

    /** O()J */
    public static long getReceiversCounter(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = api.Z7.b.l;
        l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
        return l0;
    }

    /** P()Ljava/lang/Throwable; */
    public static Object getSendException(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.b) self).getCloseCause();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.Z7.Channel$n.$allocate();
                    o1 = "Channel was closed";
                    ((api.Z7.Channel$n) o0).$init(o1);
                case 2:
                    return o0;
            }
        }
    }

    /** Q()J */
    public static long getSendersCounter(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l2 = 0L;
        o0 = api.Z7.b.k;
        l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
        l2 = 1152921504606846975L;
        l0 = l0 & l2;
        return l0;
    }

    /** R()Z */
    public static int R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i8 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.p;
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.Z7.BufferedChannel$j.class);
                    l4 = ((api.Z7.b) self).getReceiversCounter();
                    l2 = ((api.Z7.b) self).getSendersCounter();
                    i2 = Long.compare(l2, l4);
                    i3 = 0;
                    o3 = null;
                    if (i2 > 0) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    i2 = api.Z7.BufferedChannel$c.b;
                    l6 = (long) i2;
                    l6 = l4 / l6;
                    l8 = ((api.c8.ConcurrentLinkedList$C) o1).j;
                    i8 = Long.compare(l8, l6);
                    if (i8 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.Z7.b) self).I(l6, o1);
                    if (o1 != null) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$j.class);
                    l0 = ((api.c8.ConcurrentLinkedList$C) o0).j;
                    i0 = Long.compare(l0, l6);
                    if (i0 >= 0) { block = 0; continue; }
                case 5:
                    return i3;
                case 6:
                    ((api.c8.ConcurrentLinkedList$e) o1).b();
                    l2 = (long) i2;
                    l2 = l4 % l2;
                    i0 = (int) l2;
                    i0 = ((api.Z7.b) self).V(o1, i0, l4);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                    return i0;
                case 8:
                    o2 = api.Z7.b.l;
                    l0 = 1L;
                    l6 = l4 + l0;
                    o3 = self;
                    ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).compareAndSet(o3, l4, l6);
                    block = 0; continue;
            }
        }
    }

    /** S(J)V */
    public static void S(Object self, long nAttempts) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.n;
                    nAttempts = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).addAndGet(self, nAttempts);
                    l0 = 4611686018427387904L;
                    nAttempts = nAttempts & l0;
                    l2 = 0L;
                    iA1 = Long.compare(nAttempts, l2);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    oA1 = api.Z7.b.n;
                    nAttempts = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) oA1).get(self);
                    nAttempts = nAttempts & l0;
                    iA1 = Long.compare(nAttempts, l2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** U()V */
    public static void U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.s;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o2 = api.Z7.BufferedChannel$c.d();
                    block = 4; continue;
                case 3:
                    o2 = api.Z7.BufferedChannel$c.e();
                case 4:
                    i2 = api.androidx.concurrent.futures.a.a(o0, self, o1, o2);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i0 = 1;
                    o0 = api.kotlin.jvm.internal.TypeIntrinsics.f(o1, i0);
                    o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.functions.Function1.class);
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function1.class);
                    o0 = ((api.Z7.b) self).getCloseCause();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    return;
            }
        }
    }

    /** V(LZ7/j;IJ)Z */
    public static int V(Object self, Object segment, int index, long globalIndex) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.BufferedChannel$j) segment).w(index);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 20; continue; }
                case 1:
                    o2 = api.Z7.BufferedChannel$c.k();
                    if (o0 != o2) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    segment = api.Z7.BufferedChannel$c.d;
                    index = 1;
                    if (o0 != segment) { block = 5; continue; }
                case 4:
                    return index;
                case 5:
                    segment = api.Z7.BufferedChannel$c.j();
                    if (o0 != segment) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    segment = api.Z7.BufferedChannel$c.z();
                    if (o0 != segment) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    segment = api.Z7.BufferedChannel$c.f();
                    if (o0 != segment) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    segment = api.Z7.BufferedChannel$c.o();
                    if (o0 != segment) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    segment = api.Z7.BufferedChannel$c.p();
                    if (o0 != segment) { block = 15; continue; }
                case 14:
                    return index;
                case 15:
                    segment = api.Z7.BufferedChannel$c.q();
                    if (o0 != segment) { block = 17; continue; }
                case 16:
                    return i1;
                case 17:
                    l2 = ((api.Z7.b) self).getReceiversCounter();
                    iA1 = Long.compare(globalIndex, l2);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    i1 = index;
                case 19:
                    return i1;
                case 20:
                    o2 = api.Z7.BufferedChannel$c.o();
                    i0 = ((api.Z7.BufferedChannel$j) segment).r(index, o0, o2);
                    if (i0 == 0) { block = 0; continue; }
                case 21:
                    ((api.Z7.b) self).G();
                    return i1;
            }
        }
    }

    /** W(JZ)Z */
    public static int W(Object self, long sendersAndCloseStatusCur, int isClosedForReceive) throws Throwable {
        Object o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 60;
                    l0 = sendersAndCloseStatusCur >> i0;
                    i0 = (int) l0;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i2 = 1;
                    if (i0 == i2) { block = 10; continue; }
                case 2:
                    i3 = 2;
                    l4 = 1152921504606846975L;
                    if (i0 == i3) { block = 7; continue; }
                case 3:
                    isClosedForReceive = 3;
                    if (i0 != isClosedForReceive) { block = 6; continue; }
                case 4:
                    sendersAndCloseStatusCur = sendersAndCloseStatusCur & l4;
                    ((api.Z7.b) self).C(sendersAndCloseStatusCur);
                case 5:
                    i1 = i2;
                    block = 10; continue;
                case 6:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    oA2 = "unexpected close status: ";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    ((api.java.lang.StringBuilder) oA1).append(i0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 7:
                    sendersAndCloseStatusCur = sendersAndCloseStatusCur & l4;
                    ((api.Z7.b) self).D(sendersAndCloseStatusCur);
                    if (isClosedForReceive == 0) { block = 5; continue; }
                case 8:
                    iA1 = ((api.Z7.b) self).R();
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    return i1;
            }
        }
    }

    /** X()Z */
    public static int isClosedForReceive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = api.Z7.b.k;
        l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
        i0 = ((api.Z7.b) self).isClosedForReceive0(l0);
        return i0;
    }

    /** Y(J)Z */
    public static int isClosedForReceive0(Object self, long arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 1;
        iA1 = ((api.Z7.b) self).W(arg1, i0);
        return iA1;
    }

    /** Z(J)Z */
    public static int isClosedForSend0(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.Z7.b) self).W(arg1, i0);
        return iA1;
    }

    /** a()Ljava/lang/Object; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.l;
                    l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    o2 = api.Z7.b.k;
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).get(self);
                    i4 = ((api.Z7.b) self).isClosedForReceive0(l2);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.Z7.Channel$h.b;
                    o1 = ((api.Z7.b) self).getCloseCause();
                    o0 = ((api.Z7.Channel$b) o0).a(o1);
                    return o0;
                case 2:
                    l4 = 1152921504606846975L;
                    l2 = l2 & l4;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    o0 = api.Z7.Channel$h.b;
                    o0 = ((api.Z7.Channel$b) o0).b();
                    return o0;
                case 4:
                    o0 = api.Z7.BufferedChannel$c.i();
                    o1 = api.Z7.b.h();
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(self);
                    o1 = bridge.Runtime.cast(o1, api.Z7.BufferedChannel$j.class);
                case 5:
                    i2 = ((api.Z7.b) self).isClosedForReceive();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.Z7.Channel$h.b;
                    o1 = ((api.Z7.b) self).getCloseCause();
                    o0 = ((api.Z7.Channel$b) o0).a(o1);
                    block = 25; continue;
                case 7:
                    o2 = api.Z7.b.j();
                    l7 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).getAndIncrement(self);
                    i2 = api.Z7.BufferedChannel$c.b;
                    l3 = (long) i2;
                    l3 = l7 / l3;
                    l5 = (long) i2;
                    l5 = l7 % l5;
                    i9 = (int) l5;
                    l5 = ((api.c8.ConcurrentLinkedList$C) o1).j;
                    i2 = Long.compare(l5, l3);
                    if (i2 == 0) { block = 11; continue; }
                case 8:
                    o2 = api.Z7.b.b(self, l3, o1);
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    o10 = o2;
                    block = 12; continue;
                case 11:
                    o10 = o1;
                case 12:
                    o1 = self;
                    o2 = o10;
                    i3 = i9;
                    l4 = l7;
                    o6 = o0;
                    o1 = api.Z7.b.v(o1, o2, i3, l4, o6);
                    o2 = api.Z7.BufferedChannel$c.r();
                    if (o1 != o2) { block = 19; continue; }
                case 13:
                    i1 = (o0 instanceof api.X7.Waiter ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o0 = bridge.Runtime.cast(o0, api.X7.Waiter.class);
                    block = 16; continue;
                case 15:
                    i0 = 0;
                    o0 = null;
                case 16:
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    api.Z7.b.s(self, o0, o10, i9);
                case 18:
                    ((api.Z7.b) self).I0(l7);
                    ((api.c8.ConcurrentLinkedList$C) o10).p();
                    o0 = api.Z7.Channel$h.b;
                    o0 = ((api.Z7.Channel$b) o0).b();
                    block = 25; continue;
                case 19:
                    o2 = api.Z7.BufferedChannel$c.h();
                    if (o1 != o2) { block = 23; continue; }
                case 20:
                    l1 = ((api.Z7.b) self).getSendersCounter();
                    i1 = Long.compare(l7, l1);
                    if (i1 >= 0) { block = 22; continue; }
                case 21:
                    ((api.c8.ConcurrentLinkedList$e) o10).b();
                case 22:
                    o1 = o10;
                    block = 5; continue;
                case 23:
                    o0 = api.Z7.BufferedChannel$c.s();
                    if (o1 == o0) { block = 26; continue; }
                case 24:
                    ((api.c8.ConcurrentLinkedList$e) o10).b();
                    o0 = api.Z7.Channel$h.b;
                    o0 = ((api.Z7.Channel$b) o0).c(o1);
                case 25:
                    return o0;
                case 26:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "unexpected";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** a0()Z */
    public static int isConflatedDropOldest(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** b0()Z */
    public static int isRendezvousOrUnlimited(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z7.b) self).getBufferEndCounter();
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    l2 = 9223372036854775807L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** c0(LZ7/j;)J */
    public static long c0(Object self, Object lastSegment) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.Z7.BufferedChannel$c.b;
                    i0 = i0 + -1;
                case 1:
                    l1 = -1L;
                    i3 = -1;
                    if (i3 >= i0) { block = 12; continue; }
                case 2:
                    l3 = ((api.c8.ConcurrentLinkedList$C) lastSegment).j;
                    i5 = api.Z7.BufferedChannel$c.b;
                    l5 = (long) i5;
                    l3 = l3 * l5;
                    l5 = (long) i0;
                    l3 = l3 + l5;
                    l5 = ((api.Z7.b) self).getReceiversCounter();
                    i5 = Long.compare(l3, l5);
                    if (i5 >= 0) { block = 4; continue; }
                case 3:
                    return l1;
                case 4:
                    o1 = ((api.Z7.BufferedChannel$j) lastSegment).w(i0);
                    if (o1 == null) { block = 9; continue; }
                case 5:
                    o2 = api.Z7.BufferedChannel$c.k();
                    if (o1 != o2) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    o2 = api.Z7.BufferedChannel$c.d;
                    if (o1 != o2) { block = 11; continue; }
                case 8:
                    return l3;
                case 9:
                    o2 = api.Z7.BufferedChannel$c.z();
                    i1 = ((api.Z7.BufferedChannel$j) lastSegment).r(i0, o1, o2);
                    if (i1 == 0) { block = 4; continue; }
                case 10:
                    ((api.c8.ConcurrentLinkedList$C) lastSegment).p();
                case 11:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 12:
                    lastSegment = ((api.c8.ConcurrentLinkedList$e) lastSegment).getPrev();
                    lastSegment = bridge.Runtime.cast(lastSegment, api.Z7.BufferedChannel$j.class);
                    if (lastSegment != null) { block = 0; continue; }
                case 13:
                    return l1;
            }
        }
    }

    /** d(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.Z7.b.v0(self, arg1, arg2);
        return arg1;
    }

    /** d0()V */
    public static void d0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i0 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.Z7.b.k;
                case 1:
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o6).get(self);
                    i0 = 60;
                    l0 = l2 >> i0;
                    i0 = (int) l0;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    l0 = 1152921504606846975L;
                    l0 = l0 & l2;
                    i4 = 1;
                    l4 = api.Z7.BufferedChannel$c.b(l0, i4);
                    o0 = o6;
                    o1 = self;
                    i0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).compareAndSet(o1, l2, l4);
                    if (i0 == 0) { block = 1; continue; }
                case 3:
                    return;
            }
        }
    }

    /** e(Ljava/lang/Throwable;)Z */
    public static int e(Object self, Object cause) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.Z7.b) self).B(cause, i0);
        return iA1;
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i0 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.Z7.b.k;
                case 1:
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o6).get(self);
                    l0 = 1152921504606846975L;
                    l0 = l0 & l2;
                    i4 = 3;
                    l4 = api.Z7.BufferedChannel$c.b(l0, i4);
                    o0 = o6;
                    o1 = self;
                    i0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).compareAndSet(o1, l2, l4);
                    if (i0 == 0) { block = 1; continue; }
                case 2:
                    return;
            }
        }
    }

    /** f0()V */
    public static void f0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.Z7.b.k;
                case 1:
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o6).get(self);
                    i0 = 60;
                    l0 = l2 >> i0;
                    i0 = (int) l0;
                    l4 = 1152921504606846975L;
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    l0 = l2 & l4;
                    i4 = 3;
                    l0 = api.Z7.BufferedChannel$c.b(l0, i4);
                case 5:
                    l4 = l0;
                    block = 7; continue;
                case 6:
                    l0 = l2 & l4;
                    i4 = 2;
                    l0 = api.Z7.BufferedChannel$c.b(l0, i4);
                    block = 5; continue;
                case 7:
                    o0 = o6;
                    o1 = self;
                    i0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).compareAndSet(o1, l2, l4);
                    if (i0 == 0) { block = 1; continue; }
                case 8:
                    return;
            }
        }
    }

    /** g(Lr6/d;)Ljava/lang/Object; */
    public static Object g(Object self, Object arg1) throws Throwable {
        arg1 = api.Z7.b.p0(self, arg1);
        return arg1;
    }

    /** g0(JLZ7/j;)V */
    public static void g0(Object self, long id, Object startFrom) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    i0 = Long.compare(l0, id);
                    if (i0 >= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.c8.ConcurrentLinkedList$e) startFrom).getNext();
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$j.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    startFrom = o0;
                    block = 0; continue;
                case 4:
                    iA1 = ((api.c8.ConcurrentLinkedList$C) startFrom).isRemoved();
                    if (iA1 == 0) { block = 8; continue; }
                case 5:
                    oA1 = ((api.c8.ConcurrentLinkedList$e) startFrom).getNext();
                    oA1 = bridge.Runtime.cast(oA1, api.Z7.BufferedChannel$j.class);
                    if (oA1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    startFrom = oA1;
                    block = 4; continue;
                case 8:
                    oA1 = api.Z7.b.q;
                case 9:
                    oA2 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) oA1).get(self);
                    oA2 = bridge.Runtime.cast(oA2, api.c8.ConcurrentLinkedList$C.class);
                    l0 = ((api.c8.ConcurrentLinkedList$C) oA2).j;
                    l2 = ((api.c8.ConcurrentLinkedList$C) startFrom).j;
                    i0 = Long.compare(l0, l2);
                    if (i0 < 0) { block = 11; continue; }
                case 10:
                    block = 16; continue;
                case 11:
                    i0 = ((api.c8.ConcurrentLinkedList$C) startFrom).q();
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 4; continue;
                case 13:
                    i0 = api.androidx.concurrent.futures.a.a(oA1, self, oA2, startFrom);
                    if (i0 == 0) { block = 17; continue; }
                case 14:
                    iA1 = ((api.c8.ConcurrentLinkedList$C) oA2).m();
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    ((api.c8.ConcurrentLinkedList$e) oA2).k();
                case 16:
                    return;
                case 17:
                    iA2 = ((api.c8.ConcurrentLinkedList$C) startFrom).m();
                    if (iA2 == 0) { block = 9; continue; }
                case 18:
                    ((api.c8.ConcurrentLinkedList$e) startFrom).k();
                    block = 9; continue;
            }
        }
    }

    /** h0()V */
    public static void h0(Object self) throws Throwable {
        return;
    }

    /** i(Ljava/util/concurrent/CancellationException;)V */
    public static void i(Object self, Object cause) throws Throwable {
        ((api.Z7.b) self).y(cause);
        return;
    }

    /** i0(LX7/l;)V */
    public static void i0(Object self, Object cont) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m6.Result$o.e;
        o0 = api.Z7.Channel$h.b;
        o1 = ((api.Z7.b) self).getCloseCause();
        o0 = ((api.Z7.Channel$b) o0).a(o1);
        o0 = api.Z7.Channel$h.b(o0);
        o0 = api.m6.Result$o.a(o0);
        ((api.r6.Continuation$d) cont).resumeWith(o0);
        return;
    }

    /** iterator()LZ7/f; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Z7.BufferedChannel$a$b$a.$allocate();
        ((api.Z7.BufferedChannel$a$b$a) o0).$init(self);
        return o0;
    }

    /** j0(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object j0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.CancellableContinuationImpl$m.$allocate();
                    o1 = api.s6.b.c(arg2);
                    i2 = 1;
                    ((api.X7.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.X7.CancellableContinuationImpl$m) o0).z();
                    o1 = ((api.Z7.b) self).onUndeliveredElement;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.c8.OnUndeliveredElement$x.d(o1, arg1, o3, i2, o3);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.Z7.b) self).getSendException();
                    api.m6.Exceptions$a.a(arg1, o1);
                    o1 = api.m6.Result$o.e;
                    arg1 = api.m6.Result$p.a(arg1);
                    arg1 = api.m6.Result$o.a(arg1);
                    ((api.r6.Continuation$d) o0).resumeWith(arg1);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.Z7.b) self).getSendException();
                    o1 = api.m6.Result$o.e;
                    arg1 = api.m6.Result$p.a(arg1);
                    arg1 = api.m6.Result$o.a(arg1);
                    ((api.r6.Continuation$d) o0).resumeWith(arg1);
                case 4:
                    arg1 = ((api.X7.CancellableContinuationImpl$m) o0).w();
                    o0 = api.s6.b.d();
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    api.t6.DebugProbes.c(arg2);
                case 6:
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** k(Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.s;
                    i1 = 0;
                    o1 = null;
                    i1 = api.androidx.concurrent.futures.a.a(o0, self, o1, arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o2 = api.Z7.BufferedChannel$c.d();
                    if (o1 != o2) { block = 5; continue; }
                case 3:
                    o1 = api.Z7.b.s;
                    o2 = api.Z7.BufferedChannel$c.d();
                    o3 = api.Z7.BufferedChannel$c.e();
                    i1 = api.androidx.concurrent.futures.a.a(o1, self, o2, o3);
                    if (i1 == 0) { block = 2; continue; }
                case 4:
                    o0 = ((api.Z7.b) self).getCloseCause();
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    return;
                case 5:
                    arg1 = api.Z7.BufferedChannel$c.e();
                    if (o1 != arg1) { block = 7; continue; }
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Another handler was already registered and successfully invoked";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Another handler is already registered: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k0(Ljava/lang/Object;LX7/l;)V */
    public static void k0(Object self, Object element, Object cont) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.b) self).onUndeliveredElement;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.r6.Continuation$d) cont).getContext();
                    api.c8.OnUndeliveredElement$x.b(o0, element, o1);
                case 2:
                    element = ((api.Z7.b) self).getSendException();
                    o0 = api.m6.Result$o.e;
                    element = api.m6.Result$p.a(element);
                    element = api.m6.Result$o.a(element);
                    ((api.r6.Continuation$d) cont).resumeWith(element);
                    return;
            }
        }
    }

    /** l(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object l(Object self, Object element) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null, o8 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z7.b.k;
                    l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
                    i0 = ((api.Z7.b) self).x0(l0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    element = api.Z7.Channel$h.b;
                    element = ((api.Z7.Channel$b) element).b();
                    return element;
                case 2:
                    o8 = api.Z7.BufferedChannel$c.j();
                    o0 = api.Z7.b.m();
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$j.class);
                case 3:
                    o1 = api.Z7.b.o();
                    l1 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o1).getAndIncrement(self);
                    l3 = 1152921504606846975L;
                    l9 = l1 & l3;
                    i11 = api.Z7.b.p(self, l1);
                    i1 = api.Z7.BufferedChannel$c.b;
                    l2 = (long) i1;
                    l2 = l9 / l2;
                    l4 = (long) i1;
                    l4 = l9 % l4;
                    i12 = (int) l4;
                    l4 = ((api.c8.ConcurrentLinkedList$C) o0).j;
                    i1 = Long.compare(l4, l2);
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    o1 = api.Z7.b.c(self, l2, o0);
                    if (o1 != null) { block = 7; continue; }
                case 5:
                    if (i11 == 0) { block = 3; continue; }
                case 6:
                    element = api.Z7.Channel$h.b;
                    o0 = ((api.Z7.b) self).getSendException();
                    element = ((api.Z7.Channel$b) element).a(o0);
                    block = 31; continue;
                case 7:
                    o13 = o1;
                    block = 9; continue;
                case 8:
                    o13 = o0;
                case 9:
                    o0 = self;
                    o1 = o13;
                    i2 = i12;
                    o3 = element;
                    l4 = l9;
                    o6 = o8;
                    i7 = i11;
                    i0 = api.Z7.b.w(o0, o1, i2, o3, l4, o6, i7);
                    if (i0 == 0) { block = 30; continue; }
                case 10:
                    i1 = 1;
                    if (i0 == i1) { block = 29; continue; }
                case 11:
                    i1 = 2;
                    if (i0 == i1) { block = 21; continue; }
                case 12:
                    i1 = 3;
                    if (i0 == i1) { block = 20; continue; }
                case 13:
                    i1 = 4;
                    if (i0 == i1) { block = 18; continue; }
                case 14:
                    i1 = 5;
                    if (i0 == i1) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.c8.ConcurrentLinkedList$e) o13).b();
                case 17:
                    o0 = o13;
                    block = 3; continue;
                case 18:
                    l0 = ((api.Z7.b) self).getReceiversCounter();
                    iA1 = Long.compare(l9, l0);
                    if (iA1 >= 0) { block = 6; continue; }
                case 19:
                    ((api.c8.ConcurrentLinkedList$e) o13).b();
                    block = 6; continue;
                case 20:
                    element = api.java.lang.IllegalStateException.$allocate();
                    o0 = "unexpected";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) element).$init(o0);
                    throw (Throwable) element;
                case 21:
                    if (i11 == 0) { block = 23; continue; }
                case 22:
                    ((api.c8.ConcurrentLinkedList$C) o13).p();
                    block = 6; continue;
                case 23:
                    iA1 = (o8 instanceof api.X7.Waiter ? 1 : 0);
                    if (iA1 == 0) { block = 25; continue; }
                case 24:
                    o8 = bridge.Runtime.cast(o8, api.X7.Waiter.class);
                    block = 26; continue;
                case 25:
                    i8 = 0;
                    o8 = null;
                case 26:
                    if (o8 == null) { block = 28; continue; }
                case 27:
                    api.Z7.b.t(self, o8, o13, i12);
                case 28:
                    ((api.c8.ConcurrentLinkedList$C) o13).p();
                    element = api.Z7.Channel$h.b;
                    element = ((api.Z7.Channel$b) element).b();
                    block = 31; continue;
                case 29:
                    element = api.Z7.Channel$h.b;
                    o0 = api.m6.Unit.a;
                    element = ((api.Z7.Channel$b) element).c(o0);
                    block = 31; continue;
                case 30:
                    ((api.c8.ConcurrentLinkedList$e) o13).b();
                    block = 29; continue;
                case 31:
                    return element;
            }
        }
    }

    /** l0()V */
    public static void l0(Object self) throws Throwable {
        return;
    }

    /** m0()V */
    public static void m0(Object self) throws Throwable {
        return;
    }

    /** n()Z */
    public static int isClosedForSend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        o0 = api.Z7.b.k;
        l0 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o0).get(self);
        i0 = ((api.Z7.b) self).isClosedForSend0(l0);
        return i0;
    }

    /** n0(LX7/M0;LZ7/j;I)V */
    public static void n0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.Z7.b) self).m0();
        ((api.X7.Waiter) arg1).d(arg2, arg3);
        return;
    }

    /** o0(LX7/M0;LZ7/j;I)V */
    public static void o0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.Z7.BufferedChannel$c.b;
        arg3 = arg3 + i0;
        ((api.X7.Waiter) arg1).d(arg2, arg3);
        return;
    }

    /** q0(LZ7/j;IJLr6/d;)Ljava/lang/Object; */
    public static Object q0(Object self, Object arg1, int arg2, long arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, iA4 = 0;
        long l2 = 0L, l4 = 0L, l5 = 0L, lA2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg4 instanceof api.Z7.BufferedChannel$e ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg4;
                    o0 = bridge.Runtime.cast(o0, api.Z7.BufferedChannel$e.class);
                    i1 = ((api.Z7.BufferedChannel$e) o0).n;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.Z7.BufferedChannel$e) o0).n = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.Z7.BufferedChannel$e.$allocate();
                    ((api.Z7.BufferedChannel$e) o0).$init(self, arg4);
                case 4:
                    arg4 = ((api.Z7.BufferedChannel$e) o0).l;
                    o1 = api.s6.b.d();
                    i2 = ((api.Z7.BufferedChannel$e) o0).n;
                    i3 = 1;
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.Z7.BufferedChannel$e) o0).i;
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.BufferedChannel$j.class);
                    arg1 = ((api.Z7.BufferedChannel$e) o0).e;
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.b.class);
                    api.m6.Result$p.b(arg4);
                    block = 39; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 8:
                    api.m6.Result$p.b(arg4);
                    ((api.Z7.BufferedChannel$e) o0).e = self;
                    ((api.Z7.BufferedChannel$e) o0).i = arg1;
                    ((api.Z7.BufferedChannel$e) o0).j = arg2;
                    ((api.Z7.BufferedChannel$e) o0).k = arg3;
                    ((api.Z7.BufferedChannel$e) o0).n = i3;
                    arg4 = api.s6.b.c(o0);
                    arg4 = api.X7.CancellableContinuation$o.b(arg4);
                case 9:
                    try {
                        o8 = api.Z7.BufferedChannel$s.$allocate();
                        o2 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$35>>";
                        api.kotlin.jvm.internal.Intrinsics.d(arg4, o2);
                        ((api.Z7.BufferedChannel$s) o8).$init(arg4);
                        o2 = self;
                        o3 = arg1;
                        i4 = arg2;
                        l5 = arg3;
                        o7 = o8;
                        o2 = api.Z7.b.v(o2, o3, i4, l5, o7);
                        o3 = api.Z7.BufferedChannel$c.r();
                        if (o2 != o3) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        api.Z7.b.s(self, o8, arg1, arg2);
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 40; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        oA2 = api.Z7.BufferedChannel$c.h();
                        i9 = 0;
                        o9 = null;
                        if (o2 != oA2) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        l2 = ((api.Z7.b) self).getSendersCounter();
                        arg2 = Long.compare(arg3, l2);
                        if (arg2 >= 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        arg1 = api.Z7.b.h();
                        arg1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) arg1).get(self);
                        arg1 = bridge.Runtime.cast(arg1, api.Z7.BufferedChannel$j.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        arg2 = ((api.Z7.b) self).isClosedForReceive();
                        if (arg2 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    try {
                        api.Z7.b.q(self, arg4);
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 18:
                    try {
                        oA2 = api.Z7.b.j();
                        lA2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) oA2).getAndIncrement(self);
                        iA4 = api.Z7.BufferedChannel$c.b;
                        l2 = (long) iA4;
                        l2 = lA2 / l2;
                        l4 = (long) iA4;
                        l4 = lA2 % l4;
                        iA4 = (int) l4;
                        l4 = ((api.c8.ConcurrentLinkedList$C) arg1).j;
                        i4 = Long.compare(l4, l2);
                        if (i4 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    try {
                        o2 = api.Z7.b.b(self, l2, arg1);
                        if (o2 != null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 20:
                    try {
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 21:
                    try {
                        arg1 = o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 22:
                    try {
                        o2 = self;
                        o3 = arg1;
                        i4 = iA4;
                        l5 = lA2;
                        o7 = o8;
                        o2 = api.Z7.b.v(o2, o3, i4, l5, o7);
                        o3 = api.Z7.BufferedChannel$c.r();
                        if (o2 != o3) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 23:
                    try {
                        api.Z7.b.s(self, o8, arg1, iA4);
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 24:
                    try {
                        oA4 = api.Z7.BufferedChannel$c.h();
                        if (o2 != oA4) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 25:
                    try {
                        l2 = ((api.Z7.b) self).getSendersCounter();
                        arg2 = Long.compare(lA2, l2);
                        if (arg2 >= 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 26:
                    try {
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 27:
                    try {
                        oA2 = api.Z7.BufferedChannel$c.s();
                        if (o2 == oA2) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 28:
                    try {
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                        arg1 = api.Z7.Channel$h.b;
                        arg1 = ((api.Z7.Channel$b) arg1).c(o2);
                        arg1 = api.Z7.Channel$h.b(arg1);
                        oA2 = ((api.Z7.b) self).onUndeliveredElement;
                        if (oA2 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 29:
                    try {
                        oA3 = ((api.X7.CancellableContinuationImpl$m) arg4).getContext();
                        o9 = api.c8.OnUndeliveredElement$x.a(oA2, o2, oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 30:
                    try {
                        ((api.X7.CancellableContinuationImpl$m) arg4).h(arg1, o9);
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 31:
                    try {
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        oA2 = "unexpected";
                        oA2 = ((api.java.lang.Object) oA2).$toString();
                        ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 32:
                    try {
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                        arg1 = api.Z7.Channel$h.b;
                        arg1 = ((api.Z7.Channel$b) arg1).c(o2);
                        arg1 = api.Z7.Channel$h.b(arg1);
                        oA2 = ((api.Z7.b) self).onUndeliveredElement;
                        if (oA2 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 33:
                    try {
                        oA3 = ((api.X7.CancellableContinuationImpl$m) arg4).getContext();
                        o9 = api.c8.OnUndeliveredElement$x.a(oA2, o2, oA3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 34:
                    block = 30; continue;
                case 35:
                    arg4 = ((api.X7.CancellableContinuationImpl$m) arg4).w();
                    arg1 = api.s6.b.d();
                    if (arg4 != arg1) { block = 37; continue; }
                case 36:
                    api.t6.DebugProbes.c(o0);
                case 37:
                    if (arg4 != o1) { block = 39; continue; }
                case 38:
                    return o1;
                case 39:
                    arg4 = bridge.Runtime.cast(arg4, api.Z7.Channel$h.class);
                    arg1 = ((api.Z7.Channel$h) arg4).k();
                    return arg1;
                case 40:
                    ((api.X7.CancellableContinuationImpl$m) arg4).I();
                    throw (Throwable) arg1;
            }
        }
    }

    /** r0(LZ7/j;)V */
    public static void r0(Object self, Object lastSegment) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, iA1 = 0;
        long l6 = 0L, l8 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z7.b) self).onUndeliveredElement;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    o3 = api.c8.InlineList.b(o1, i2, o1);
                case 1:
                    i4 = api.Z7.BufferedChannel$c.b;
                    i4 = i4 - i2;
                case 2:
                    i5 = -1;
                    if (i5 >= i4) { block = 33; continue; }
                case 3:
                    l6 = ((api.c8.ConcurrentLinkedList$C) lastSegment).j;
                    i8 = api.Z7.BufferedChannel$c.b;
                    l8 = (long) i8;
                    l6 = l6 * l8;
                    l8 = (long) i4;
                    l6 = l6 + l8;
                case 4:
                    o8 = ((api.Z7.BufferedChannel$j) lastSegment).w(i4);
                    o9 = api.Z7.BufferedChannel$c.f();
                    if (o8 == o9) { block = 34; continue; }
                case 5:
                    o9 = api.Z7.BufferedChannel$c.d;
                    if (o8 != o9) { block = 11; continue; }
                case 6:
                    l9 = ((api.Z7.b) self).getReceiversCounter();
                    i9 = Long.compare(l6, l9);
                    if (i9 < 0) { block = 34; continue; }
                case 7:
                    o9 = api.Z7.BufferedChannel$c.z();
                    i8 = ((api.Z7.BufferedChannel$j) lastSegment).r(i4, o8, o9);
                    if (i8 == 0) { block = 4; continue; }
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o5 = ((api.Z7.BufferedChannel$j) lastSegment).v(i4);
                    o1 = api.c8.OnUndeliveredElement$x.c(o0, o5, o1);
                case 10:
                    ((api.Z7.BufferedChannel$j) lastSegment).s(i4);
                    ((api.c8.ConcurrentLinkedList$C) lastSegment).p();
                    block = 32; continue;
                case 11:
                    o9 = api.Z7.BufferedChannel$c.k();
                    if (o8 == o9) { block = 30; continue; }
                case 12:
                    if (o8 != null) { block = 14; continue; }
                case 13:
                    block = 30; continue;
                case 14:
                    i9 = (o8 instanceof api.X7.Waiter ? 1 : 0);
                    if (i9 != 0) { block = 22; continue; }
                case 15:
                    i9 = (o8 instanceof api.Z7.BufferedChannel$v ? 1 : 0);
                    if (i9 == 0) { block = 17; continue; }
                case 16:
                    block = 22; continue;
                case 17:
                    o9 = api.Z7.BufferedChannel$c.p();
                    if (o8 == o9) { block = 34; continue; }
                case 18:
                    o9 = api.Z7.BufferedChannel$c.q();
                    if (o8 != o9) { block = 20; continue; }
                case 19:
                    block = 34; continue;
                case 20:
                    o9 = api.Z7.BufferedChannel$c.p();
                    if (o8 == o9) { block = 4; continue; }
                case 21:
                    block = 32; continue;
                case 22:
                    l9 = ((api.Z7.b) self).getReceiversCounter();
                    i9 = Long.compare(l6, l9);
                    if (i9 < 0) { block = 34; continue; }
                case 23:
                    i9 = (o8 instanceof api.Z7.BufferedChannel$v ? 1 : 0);
                    if (i9 == 0) { block = 25; continue; }
                case 24:
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.Z7.BufferedChannel$v.class);
                    o9 = ((api.Z7.BufferedChannel$v) o9).a;
                    block = 26; continue;
                case 25:
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.X7.Waiter.class);
                case 26:
                    o10 = api.Z7.BufferedChannel$c.z();
                    i8 = ((api.Z7.BufferedChannel$j) lastSegment).r(i4, o8, o10);
                    if (i8 == 0) { block = 4; continue; }
                case 27:
                    if (o0 == null) { block = 29; continue; }
                case 28:
                    o5 = ((api.Z7.BufferedChannel$j) lastSegment).v(i4);
                    o1 = api.c8.OnUndeliveredElement$x.c(o0, o5, o1);
                case 29:
                    o3 = api.c8.InlineList.c(o3, o9);
                    ((api.Z7.BufferedChannel$j) lastSegment).s(i4);
                    ((api.c8.ConcurrentLinkedList$C) lastSegment).p();
                    block = 32; continue;
                case 30:
                    o9 = api.Z7.BufferedChannel$c.z();
                    i8 = ((api.Z7.BufferedChannel$j) lastSegment).r(i4, o8, o9);
                    if (i8 == 0) { block = 4; continue; }
                case 31:
                    ((api.c8.ConcurrentLinkedList$C) lastSegment).p();
                case 32:
                    i4 = i4 + -1;
                    block = 2; continue;
                case 33:
                    lastSegment = ((api.c8.ConcurrentLinkedList$e) lastSegment).getPrev();
                    lastSegment = bridge.Runtime.cast(lastSegment, api.Z7.BufferedChannel$j.class);
                    if (lastSegment != null) { block = 1; continue; }
                case 34:
                    if (o3 == null) { block = 40; continue; }
                case 35:
                    iA1 = (o3 instanceof api.java.util.ArrayList ? 1 : 0);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    o3 = bridge.Runtime.cast(o3, api.X7.Waiter.class);
                    ((api.Z7.b) self).t0(o3);
                    block = 40; continue;
                case 37:
                    lastSegment = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }";
                    api.kotlin.jvm.internal.Intrinsics.d(o3, lastSegment);
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    iA1 = ((api.java.util.ArrayList) o3).size();
                    iA1 = iA1 - i2;
                case 38:
                    if (i5 >= iA1) { block = 40; continue; }
                case 39:
                    o0 = ((api.java.util.ArrayList) o3).get(iA1);
                    o0 = bridge.Runtime.cast(o0, api.X7.Waiter.class);
                    ((api.Z7.b) self).t0(o0);
                    iA1 = iA1 + -1;
                    block = 38; continue;
                case 40:
                    if (o1 != null) { block = 42; continue; }
                case 41:
                    return;
                case 42:
                    throw (Throwable) o1;
            }
        }
    }

    /** s0(LX7/M0;)V */
    public static void s0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.Z7.b) self).u0(arg1, i0);
        return;
    }

    /** t0(LX7/M0;)V */
    public static void t0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.Z7.b) self).u0(arg1, i0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i14 = 0, i15 = 0;
        long l2 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.Z7.b.k;
                    l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).get(o0);
                    i4 = 60;
                    l2 = l2 >> i4;
                    i2 = (int) l2;
                    i3 = 3;
                    i4 = 2;
                    if (i2 == i4) { block = 4; continue; }
                case 1:
                    if (i2 == i3) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o2 = "cancelled,";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    block = 5; continue;
                case 4:
                    o2 = "closed,";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o5 = "capacity=";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    i5 = ((api.Z7.b) o0).capacity;
                    ((api.java.lang.StringBuilder) o2).append(i5);
                    i5 = 44;
                    ((api.java.lang.StringBuilder) o2).append$2(i5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "data=[";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = new api.Z7.BufferedChannel$j[i3];
                    o3 = api.Z7.b.p;
                    o3 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o3).get(o0);
                    i6 = 0;
                    o6 = null;
                    ((Object[]) o2)[i6] = o3;
                    o3 = api.Z7.b.o;
                    o3 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o3).get(o0);
                    i7 = 1;
                    ((Object[]) o2)[i7] = o3;
                    o3 = api.Z7.b.q;
                    o3 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o3).get(o0);
                    ((Object[]) o2)[i4] = o3;
                    o2 = api.n6.q.p(o2);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o8 = o4;
                    o8 = bridge.Runtime.cast(o8, api.Z7.BufferedChannel$j.class);
                    o9 = api.Z7.BufferedChannel$c.n();
                    if (o8 == o9) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 6; continue;
                case 9:
                    o2 = ((api.java.lang.Iterable) o3).iterator();
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 70; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o2).next();
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.Z7.BufferedChannel$j.class);
                    l8 = ((api.c8.ConcurrentLinkedList$C) o4).j;
                case 13:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o10 = o4;
                    o10 = bridge.Runtime.cast(o10, api.Z7.BufferedChannel$j.class);
                    l10 = ((api.c8.ConcurrentLinkedList$C) o10).j;
                    i12 = Long.compare(l8, l10);
                    if (i12 <= 0) { block = 15; continue; }
                case 14:
                    o3 = o4;
                    l8 = l10;
                case 15:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 != 0) { block = 13; continue; }
                case 16:
                    o3 = bridge.Runtime.cast(o3, api.Z7.BufferedChannel$j.class);
                    l10 = ((api.Z7.b) self).getReceiversCounter();
                    l12 = ((api.Z7.b) self).getSendersCounter();
                case 17:
                    i2 = api.Z7.BufferedChannel$c.b;
                    i4 = i6;
                case 18:
                    if (i4 >= i2) { block = 65; continue; }
                case 19:
                    l8 = ((api.c8.ConcurrentLinkedList$C) o3).j;
                    i14 = api.Z7.BufferedChannel$c.b;
                    l14 = (long) i14;
                    l8 = l8 * l14;
                    l14 = (long) i4;
                    l8 = l8 + l14;
                    i14 = Long.compare(l8, l12);
                    if (i14 < 0) { block = 21; continue; }
                case 20:
                    i15 = Long.compare(l8, l10);
                    if (i15 >= 0) { block = 66; continue; }
                case 21:
                    o15 = ((api.Z7.BufferedChannel$j) o3).w(i4);
                    o6 = ((api.Z7.BufferedChannel$j) o3).v(i4);
                    i7 = (o15 instanceof api.X7.CancellableContinuation$l ? 1 : 0);
                    if (i7 == 0) { block = 29; continue; }
                case 22:
                    i7 = Long.compare(l8, l10);
                    if (i7 >= 0) { block = 25; continue; }
                case 23:
                    if (i14 < 0) { block = 25; continue; }
                case 24:
                    o7 = "receive";
                    block = 61; continue;
                case 25:
                    if (i14 >= 0) { block = 28; continue; }
                case 26:
                    if (i7 < 0) { block = 28; continue; }
                case 27:
                    o7 = "send";
                    block = 61; continue;
                case 28:
                    o7 = "cont";
                    block = 61; continue;
                case 29:
                    i7 = (o15 instanceof api.f8.Select$b ? 1 : 0);
                    if (i7 == 0) { block = 37; continue; }
                case 30:
                    i7 = Long.compare(l8, l10);
                    if (i7 >= 0) { block = 33; continue; }
                case 31:
                    if (i14 < 0) { block = 33; continue; }
                case 32:
                    o7 = "onReceive";
                    block = 61; continue;
                case 33:
                    if (i14 >= 0) { block = 36; continue; }
                case 34:
                    if (i7 < 0) { block = 36; continue; }
                case 35:
                    o7 = "onSend";
                    block = 61; continue;
                case 36:
                    o7 = "select";
                    block = 61; continue;
                case 37:
                    i7 = (o15 instanceof api.Z7.BufferedChannel$s ? 1 : 0);
                    if (i7 == 0) { block = 39; continue; }
                case 38:
                    o7 = "receiveCatching";
                    block = 61; continue;
                case 39:
                    i7 = (o15 instanceof api.Z7.BufferedChannel$b ? 1 : 0);
                    if (i7 == 0) { block = 41; continue; }
                case 40:
                    o7 = "sendBroadcast";
                    block = 61; continue;
                case 41:
                    i7 = (o15 instanceof api.Z7.BufferedChannel$v ? 1 : 0);
                    if (i7 == 0) { block = 43; continue; }
                case 42:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "EB(";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o15);
                    i8 = 41;
                    ((api.java.lang.StringBuilder) o7).append$2(i8);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    block = 61; continue;
                case 43:
                    o7 = api.Z7.BufferedChannel$c.q();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o15, o7);
                    if (i7 == 0) { block = 45; continue; }
                case 44:
                    block = 46; continue;
                case 45:
                    o7 = api.Z7.BufferedChannel$c.p();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o15, o7);
                    if (i7 == 0) { block = 47; continue; }
                case 46:
                    o7 = "resuming_sender";
                    block = 61; continue;
                case 47:
                    if (o15 != null) { block = 49; continue; }
                case 48:
                    block = 64; continue;
                case 49:
                    o7 = api.Z7.BufferedChannel$c.k();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o15, o7);
                    if (i7 == 0) { block = 51; continue; }
                case 50:
                    block = 64; continue;
                case 51:
                    o7 = api.Z7.BufferedChannel$c.f();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o15, o7);
                    if (i7 == 0) { block = 53; continue; }
                case 52:
                    block = 64; continue;
                case 53:
                    o7 = api.Z7.BufferedChannel$c.o();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o15, o7);
                    if (i7 == 0) { block = 55; continue; }
                case 54:
                    block = 64; continue;
                case 55:
                    o7 = api.Z7.BufferedChannel$c.i();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o15, o7);
                    if (i7 == 0) { block = 57; continue; }
                case 56:
                    block = 64; continue;
                case 57:
                    o7 = api.Z7.BufferedChannel$c.j();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o15, o7);
                    if (i7 == 0) { block = 59; continue; }
                case 58:
                    block = 64; continue;
                case 59:
                    o7 = api.Z7.BufferedChannel$c.z();
                    i7 = api.kotlin.jvm.internal.Intrinsics.a(o15, o7);
                    if (i7 != 0) { block = 64; continue; }
                case 60:
                    o7 = ((api.java.lang.Object) o15).$toString();
                case 61:
                    if (o6 == null) { block = 63; continue; }
                case 62:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    i9 = 40;
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    ((api.java.lang.StringBuilder) o8).append$2(i5);
                    ((api.java.lang.StringBuilder) o8).append$2(o6);
                    o6 = "),";
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    block = 64; continue;
                case 63:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(i5);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                case 64:
                    i4 = i4 + 1;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    block = 18; continue;
                case 65:
                    o2 = ((api.c8.ConcurrentLinkedList$e) o3).getNext();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.Z7.BufferedChannel$j.class);
                    if (o3 != null) { block = 69; continue; }
                case 66:
                    i2 = api.V7.o.j1(o1);
                    if (i2 != i5) { block = 68; continue; }
                case 67:
                    i2 = ((api.java.lang.StringBuilder) o1).length();
                    i4 = 1;
                    i2 = i2 - i4;
                    o2 = ((api.java.lang.StringBuilder) o1).deleteCharAt(i2);
                    o3 = "this.deleteCharAt(index)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                case 68:
                    o2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o1;
                case 69:
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    block = 17; continue;
                case 70:
                    o1 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** u0(LX7/M0;Z)V */
    public static void u0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z7.BufferedChannel$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.BufferedChannel$b.class);
                    arg1 = ((api.Z7.BufferedChannel$b) arg1).getCont();
                    oA2 = api.m6.Result$o.e;
                    oA2 = api.java.lang.Boolean.FALSE;
                    oA2 = api.m6.Result$o.a(oA2);
                    ((api.r6.Continuation$d) arg1).resumeWith(oA2);
                    block = 13; continue;
                case 2:
                    i0 = (arg1 instanceof api.X7.CancellableContinuation$l ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.r6.Continuation$d.class);
                    o0 = api.m6.Result$o.e;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.Z7.b) self).getReceiveException();
                    block = 6; continue;
                case 5:
                    oA2 = ((api.Z7.b) self).getSendException();
                case 6:
                    oA2 = api.m6.Result$p.a(oA2);
                    oA2 = api.m6.Result$o.a(oA2);
                    ((api.r6.Continuation$d) arg1).resumeWith(oA2);
                    block = 13; continue;
                case 7:
                    arg2 = (arg1 instanceof api.Z7.BufferedChannel$s ? 1 : 0);
                    if (arg2 == 0) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.BufferedChannel$s.class);
                    arg1 = ((api.Z7.BufferedChannel$s) arg1).e;
                    oA2 = api.m6.Result$o.e;
                    oA2 = api.Z7.Channel$h.b;
                    o0 = ((api.Z7.b) self).getCloseCause();
                    oA2 = ((api.Z7.Channel$b) oA2).a(o0);
                    oA2 = api.Z7.Channel$h.b(oA2);
                    oA2 = api.m6.Result$o.a(oA2);
                    ((api.r6.Continuation$d) arg1).resumeWith(oA2);
                    block = 13; continue;
                case 9:
                    arg2 = (arg1 instanceof api.Z7.BufferedChannel$a$b$a ? 1 : 0);
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.BufferedChannel$a$b$a.class);
                    ((api.Z7.BufferedChannel$a$b$a) arg1).j();
                    block = 13; continue;
                case 11:
                    arg2 = (arg1 instanceof api.f8.Select$b ? 1 : 0);
                    if (arg2 == 0) { block = 14; continue; }
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.f8.Select$b.class);
                    oA2 = api.Z7.BufferedChannel$c.z();
                    ((api.f8.Select$b) arg1).a(self, oA2);
                case 13:
                    return;
                case 14:
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected waiter: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** w0(LZ7/j;ILjava/lang/Object;JLr6/d;)Ljava/lang/Object; */
    public static Object w0(Object self, Object arg1, int arg2, Object arg3, long arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i18 = 0, i19 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l16 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o0 = arg3;
                    o1 = api.s6.b.c(arg5);
                    o10 = api.X7.CancellableContinuation$o.b(o1);
                    i8 = 0;
                    o8 = null;
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    o4 = arg3;
                    l5 = arg4;
                    o7 = o10;
                case 1:
                    try {
                        i1 = api.Z7.b.w(o1, o2, i3, o4, l5, o7, i8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    if (i1 == 0) { block = 42; continue; }
                case 3:
                    i11 = 1;
                    if (i1 == i11) { block = 41; continue; }
                case 4:
                    i12 = 2;
                    if (i1 == i12) { block = 40; continue; }
                case 5:
                    i13 = 4;
                    if (i1 == i13) { block = 38; continue; }
                case 6:
                    o14 = "unexpected";
                    i15 = 5;
                    if (i1 != i15) { block = 37; continue; }
                case 7:
                    try {
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                        o1 = api.Z7.b.m();
                        o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o1).get(o9);
                        o1 = bridge.Runtime.cast(o1, api.Z7.BufferedChannel$j.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        o2 = api.Z7.b.o();
                        l2 = ((api.java.util.concurrent.atomic.AtomicLongFieldUpdater) o2).getAndIncrement(o9);
                        l4 = 1152921504606846975L;
                        l16 = l2 & l4;
                        i18 = api.Z7.b.p(o9, l2);
                        i2 = api.Z7.BufferedChannel$c.b;
                        l3 = (long) i2;
                        l3 = l16 / l3;
                        l5 = (long) i2;
                        l5 = l16 % l5;
                        i8 = (int) l5;
                        l5 = ((api.c8.ConcurrentLinkedList$C) o1).j;
                        i2 = Long.compare(l5, l3);
                        if (i2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        o2 = api.Z7.b.c(o9, l3, o1);
                        if (o2 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        if (i18 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        api.Z7.b.r(o9, o0, o10);
                        block = 44; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = caughtError;
                        block = 49; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o7 = o2;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o7 = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        o1 = self;
                        o2 = o7;
                        i3 = i8;
                        o4 = arg3;
                        l5 = l16;
                        arg1 = o7;
                        o7 = o10;
                        i19 = i8;
                        i8 = i18;
                        i1 = api.Z7.b.w(o1, o2, i3, o4, l5, o7, i8);
                        if (i1 == 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        if (i1 == i11) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        if (i1 == i12) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        i2 = 3;
                        if (i1 == i2) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        if (i1 == i13) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        if (i1 == i15) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 21:
                    try {
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 22:
                    try {
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 23:
                    try {
                        o1 = arg1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 24:
                    try {
                        l1 = ((api.Z7.b) self).getReceiversCounter();
                        i1 = Long.compare(l16, l1);
                        if (i1 >= 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 25:
                    try {
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 26:
                    try {
                        o0 = api.java.lang.IllegalStateException.$allocate();
                        o1 = ((api.java.lang.Object) o14).$toString();
                        ((api.java.lang.IllegalStateException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 27:
                    try {
                        if (i18 == 0) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 28:
                    try {
                        ((api.c8.ConcurrentLinkedList$C) arg1).p();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 29:
                    try {
                        i0 = (o10 instanceof api.X7.Waiter ? 1 : 0);
                        if (i0 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 30:
                    try {
                        o0 = o10;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 31:
                    try {
                        i0 = 0;
                        o0 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 32:
                    try {
                        if (o0 == null) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 33:
                    try {
                        o2 = arg1;
                        i1 = i19;
                        api.Z7.b.t(o9, o0, o2, i1);
                        block = 44; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 34:
                    try {
                        o0 = api.m6.Result$o.e;
                        o0 = api.m6.Unit.a;
                        o0 = api.m6.Result$o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 35:
                    try {
                        ((api.r6.Continuation$d) o10).resumeWith(o0);
                        block = 44; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 36:
                    try {
                        o2 = arg1;
                        ((api.c8.ConcurrentLinkedList$e) o2).b();
                        o0 = api.m6.Result$o.e;
                        o0 = api.m6.Unit.a;
                        o0 = api.m6.Result$o.a(o0);
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 37:
                    try {
                        o0 = api.java.lang.IllegalStateException.$allocate();
                        o1 = ((api.java.lang.Object) o14).$toString();
                        ((api.java.lang.IllegalStateException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 38:
                    try {
                        l1 = ((api.Z7.b) self).getReceiversCounter();
                        i1 = Long.compare(arg4, l1);
                        if (i1 >= 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 39:
                    try {
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 40:
                    try {
                        o0 = arg1;
                        i1 = arg2;
                        api.Z7.b.t(o9, o10, o0, i1);
                        block = 44; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 41:
                    try {
                        o0 = api.m6.Result$o.e;
                        o0 = api.m6.Unit.a;
                        o0 = api.m6.Result$o.a(o0);
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 42:
                    try {
                        o0 = arg1;
                        ((api.c8.ConcurrentLinkedList$e) arg1).b();
                        o0 = api.m6.Result$o.e;
                        o0 = api.m6.Unit.a;
                        o0 = api.m6.Result$o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 43:
                    block = 35; continue;
                case 44:
                    o0 = ((api.X7.CancellableContinuationImpl$m) o10).w();
                    o1 = api.s6.b.d();
                    if (o0 != o1) { block = 46; continue; }
                case 45:
                    api.t6.DebugProbes.c(arg5);
                case 46:
                    o1 = api.s6.b.d();
                    if (o0 != o1) { block = 48; continue; }
                case 47:
                    return o0;
                case 48:
                    o0 = api.m6.Unit.a;
                    return o0;
                case 49:
                    ((api.X7.CancellableContinuationImpl$m) o10).I();
                    throw (Throwable) o0;
            }
        }
    }

    /** x(J)Z */
    public static int x(Object self, long curSenders) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.Z7.b) self).getBufferEndCounter();
                    i0 = Long.compare(curSenders, l0);
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    l0 = ((api.Z7.b) self).getReceiversCounter();
                    i2 = ((api.Z7.b) self).capacity;
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    iA1 = Long.compare(curSenders, l0);
                    if (iA1 >= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** x0(J)Z */
    public static int x0(Object self, long curSendersAndCloseStatus) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z7.b) self).isClosedForSend0(curSendersAndCloseStatus);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    oA1 = null;
                    return iA1;
                case 2:
                    l0 = 1152921504606846975L;
                    curSendersAndCloseStatus = curSendersAndCloseStatus & l0;
                    iA1 = ((api.Z7.b) self).x(curSendersAndCloseStatus);
                    iA1 = iA1 ^ 1;
                    return iA1;
            }
        }
    }

    /** y(Ljava/lang/Throwable;)Z */
    public static int y(Object self, Object cause) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cause != null) { block = 2; continue; }
                case 1:
                    cause = api.java.util.concurrent.CancellationException.$allocate();
                    o0 = "Channel was cancelled";
                    ((api.java.util.concurrent.CancellationException) cause).$init(o0);
                case 2:
                    i0 = 1;
                    iA1 = ((api.Z7.b) self).B(cause, i0);
                    return iA1;
            }
        }
    }

    /** y0(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int y0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.f8.Select$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.f8.Select$b.class);
                    iA1 = ((api.f8.Select$b) arg1).a(self, arg2);
                    block = 12; continue;
                case 2:
                    i0 = (arg1 instanceof api.Z7.BufferedChannel$s ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.BufferedChannel$s.class);
                    o0 = ((api.Z7.BufferedChannel$s) arg1).e;
                    o2 = api.Z7.Channel$h.b;
                    o2 = ((api.Z7.Channel$b) o2).c(arg2);
                    o2 = api.Z7.Channel$h.b(o2);
                    o3 = ((api.Z7.b) self).onUndeliveredElement;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.Z7.BufferedChannel$s) arg1).e;
                    arg1 = ((api.X7.CancellableContinuationImpl$m) arg1).getContext();
                    o1 = api.c8.OnUndeliveredElement$x.a(o3, arg2, arg1);
                case 5:
                    iA1 = api.Z7.BufferedChannel$c.u(o0, o2, o1);
                    block = 12; continue;
                case 6:
                    i0 = (arg1 instanceof api.Z7.BufferedChannel$a$b$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.BufferedChannel$a$b$a.class);
                    iA1 = ((api.Z7.BufferedChannel$a$b$a) arg1).i(arg2);
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.X7.CancellableContinuation$l ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.X7.CancellableContinuation$l.class);
                    o0 = ((api.Z7.b) self).onUndeliveredElement;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o1 = ((api.r6.Continuation$d) arg1).getContext();
                    o1 = api.c8.OnUndeliveredElement$x.a(o0, arg2, o1);
                case 11:
                    iA1 = api.Z7.BufferedChannel$c.u(arg1, arg2, o1);
                case 12:
                    return iA1;
                case 13:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected receiver type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** z(LZ7/j;J)V */
    public static void z(Object self, Object lastSegment, long sendersCounter) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o0 = api.c8.InlineList.b(o0, i1, o0);
                case 1:
                    i2 = -1;
                    if (lastSegment == null) { block = 18; continue; }
                case 2:
                    i3 = api.Z7.BufferedChannel$c.b;
                    i3 = i3 - i1;
                case 3:
                    if (i2 >= i3) { block = 17; continue; }
                case 4:
                    l4 = ((api.c8.ConcurrentLinkedList$C) lastSegment).j;
                    i6 = api.Z7.BufferedChannel$c.b;
                    l6 = (long) i6;
                    l4 = l4 * l6;
                    l6 = (long) i3;
                    l4 = l4 + l6;
                    i4 = Long.compare(l4, sendersCounter);
                    if (i4 < 0) { block = 18; continue; }
                case 5:
                    o4 = ((api.Z7.BufferedChannel$j) lastSegment).w(i3);
                    if (o4 == null) { block = 14; continue; }
                case 6:
                    o5 = api.Z7.BufferedChannel$c.k();
                    if (o4 != o5) { block = 8; continue; }
                case 7:
                    block = 14; continue;
                case 8:
                    i5 = (o4 instanceof api.Z7.BufferedChannel$v ? 1 : 0);
                    if (i5 == 0) { block = 11; continue; }
                case 9:
                    o5 = api.Z7.BufferedChannel$c.z();
                    i5 = ((api.Z7.BufferedChannel$j) lastSegment).r(i3, o4, o5);
                    if (i5 == 0) { block = 5; continue; }
                case 10:
                    o4 = bridge.Runtime.cast(o4, api.Z7.BufferedChannel$v.class);
                    o4 = ((api.Z7.BufferedChannel$v) o4).a;
                    o0 = api.c8.InlineList.c(o0, o4);
                    ((api.Z7.BufferedChannel$j) lastSegment).x(i3, i1);
                    block = 16; continue;
                case 11:
                    i5 = (o4 instanceof api.X7.Waiter ? 1 : 0);
                    if (i5 == 0) { block = 16; continue; }
                case 12:
                    o5 = api.Z7.BufferedChannel$c.z();
                    i5 = ((api.Z7.BufferedChannel$j) lastSegment).r(i3, o4, o5);
                    if (i5 == 0) { block = 5; continue; }
                case 13:
                    o0 = api.c8.InlineList.c(o0, o4);
                    ((api.Z7.BufferedChannel$j) lastSegment).x(i3, i1);
                    block = 16; continue;
                case 14:
                    o5 = api.Z7.BufferedChannel$c.z();
                    i4 = ((api.Z7.BufferedChannel$j) lastSegment).r(i3, o4, o5);
                    if (i4 == 0) { block = 5; continue; }
                case 15:
                    ((api.c8.ConcurrentLinkedList$C) lastSegment).p();
                case 16:
                    i3 = i3 + -1;
                    block = 3; continue;
                case 17:
                    lastSegment = ((api.c8.ConcurrentLinkedList$e) lastSegment).getPrev();
                    lastSegment = bridge.Runtime.cast(lastSegment, api.Z7.BufferedChannel$j.class);
                    block = 1; continue;
                case 18:
                    if (o0 == null) { block = 24; continue; }
                case 19:
                    iA1 = (o0 instanceof api.java.util.ArrayList ? 1 : 0);
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    o0 = bridge.Runtime.cast(o0, api.X7.Waiter.class);
                    ((api.Z7.b) self).s0(o0);
                    block = 24; continue;
                case 21:
                    lastSegment = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, lastSegment);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    iA1 = ((api.java.util.ArrayList) o0).size();
                    iA1 = iA1 - i1;
                case 22:
                    if (i2 >= iA1) { block = 24; continue; }
                case 23:
                    oA2 = ((api.java.util.ArrayList) o0).get(iA1);
                    oA2 = bridge.Runtime.cast(oA2, api.X7.Waiter.class);
                    ((api.Z7.b) self).s0(oA2);
                    iA1 = iA1 + -1;
                    block = 22; continue;
                case 24:
                    return;
            }
        }
    }

    /** z0(Ljava/lang/Object;LZ7/j;I)Z */
    public static int z0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.CancellableContinuation$l ? 1 : 0);
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.X7.CancellableContinuation$l.class);
                    arg2 = api.m6.Unit.a;
                    iA1 = api.Z7.BufferedChannel$c.C(arg1, arg2, o2, i1, o2);
                    block = 10; continue;
                case 2:
                    i0 = (arg1 instanceof api.f8.Select$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>";
                    api.kotlin.jvm.internal.Intrinsics.d(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.f8.Select$a.class);
                    o0 = api.m6.Unit.a;
                    arg1 = ((api.f8.Select$a) arg1).f(self, o0);
                    o0 = api.f8.Select$d.REREGISTER;
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    ((api.Z7.BufferedChannel$j) arg2).s(arg3);
                case 5:
                    arg2 = api.f8.Select$d.SUCCESSFUL;
                    if (arg1 != arg2) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 10; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    block = 10; continue;
                case 8:
                    iA2 = (arg1 instanceof api.Z7.BufferedChannel$b ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.Z7.BufferedChannel$b.class);
                    arg1 = ((api.Z7.BufferedChannel$b) arg1).getCont();
                    arg2 = api.java.lang.Boolean.TRUE;
                    iA1 = api.Z7.BufferedChannel$c.C(arg1, arg2, o2, i1, o2);
                case 10:
                    return iA1;
                case 11:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Unexpected waiter: ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
