package lowered.R8;

/** BufferedChannel.kt (R8.j) */
public final class BufferedChannel$j {
    /** LR8/b; */
    public Object _channel;
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public Object m;

    /** <init>(JLR8/j;LR8/b;I)V */
    public static void initialize(Object self, long id, Object prev, Object channel, int pointers) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        ((api.U8.ConcurrentLinkedList$C) self).$init(id, prev, pointers);
        ((api.R8.BufferedChannel$j) self)._channel = channel;
        oA1 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
        iA2 = api.R8.BufferedChannel$c.b;
        iA2 = iA2 * 2;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) oA1).$init(iA2);
        ((api.R8.BufferedChannel$j) self).m = oA1;
        return;
    }

    /** A(ILjava/lang/Object;)V */
    public static void A(Object self, int index, Object value) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.BufferedChannel$j) self).m;
        index = index * 2;
        index = index + 1;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).set(index, value);
        return;
    }

    /** B(ILjava/lang/Object;)V */
    public static void B(Object self, int index, Object element) throws Throwable {
        ((api.R8.BufferedChannel$j) self).z(index, element);
        return;
    }

    /** n()I */
    public static int getNumberOfSlots(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.R8.BufferedChannel$c.b;
        return i0;
    }

    /** o(ILjava/lang/Throwable;Lj7/g;)V */
    public static void o(Object self, int index, Object cause, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = api.R8.BufferedChannel$c.b;
                    if (index < iA2) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    index = index - iA2;
                case 5:
                    cause = ((api.R8.BufferedChannel$j) self).v(index);
                case 6:
                    o1 = ((api.R8.BufferedChannel$j) self).w(index);
                    i2 = (o1 instanceof api.P8.Waiter ? 1 : 0);
                    if (i2 != 0) { block = 26; continue; }
                case 7:
                    i2 = (o1 instanceof api.R8.BufferedChannel$v ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    block = 26; continue;
                case 9:
                    o2 = api.R8.BufferedChannel$c.j();
                    if (o1 == o2) { block = 22; continue; }
                case 10:
                    o2 = api.R8.BufferedChannel$c.i();
                    if (o1 != o2) { block = 12; continue; }
                case 11:
                    block = 22; continue;
                case 12:
                    o2 = api.R8.BufferedChannel$c.p();
                    if (o1 == o2) { block = 6; continue; }
                case 13:
                    o2 = api.R8.BufferedChannel$c.q();
                    if (o1 != o2) { block = 15; continue; }
                case 14:
                    block = 6; continue;
                case 15:
                    oA1 = api.R8.BufferedChannel$c.f();
                    if (o1 == oA1) { block = 21; continue; }
                case 16:
                    oA1 = api.R8.BufferedChannel$c.d;
                    if (o1 != oA1) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    oA1 = api.R8.BufferedChannel$c.z();
                    if (o1 != oA1) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    cause = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) cause).$init();
                    context = "unexpected state: ";
                    ((api.java.lang.StringBuilder) cause).append(context);
                    ((api.java.lang.StringBuilder) cause).append$2(o1);
                    cause = ((api.java.lang.StringBuilder) cause).$toString();
                    cause = ((api.java.lang.Object) cause).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(cause);
                    throw (Throwable) oA1;
                case 21:
                    return;
                case 22:
                    ((api.R8.BufferedChannel$j) self).s(index);
                    if (i0 == 0) { block = 25; continue; }
                case 23:
                    oA1 = ((api.R8.BufferedChannel$j) self).getChannel();
                    oA1 = ((api.R8.b) oA1).onUndeliveredElement;
                    if (oA1 == null) { block = 25; continue; }
                case 24:
                    api.U8.OnUndeliveredElement$x.b(oA1, cause, context);
                case 25:
                    return;
                case 26:
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o2 = api.R8.BufferedChannel$c.j();
                    block = 29; continue;
                case 28:
                    o2 = api.R8.BufferedChannel$c.i();
                case 29:
                    i1 = ((api.R8.BufferedChannel$j) self).r(index, o1, o2);
                    if (i1 == 0) { block = 6; continue; }
                case 30:
                    ((api.R8.BufferedChannel$j) self).s(index);
                    i1 = i0 ^ 1;
                    ((api.R8.BufferedChannel$j) self).x(index, i1);
                    if (i0 == 0) { block = 33; continue; }
                case 31:
                    oA1 = ((api.R8.BufferedChannel$j) self).getChannel();
                    oA1 = ((api.R8.b) oA1).onUndeliveredElement;
                    if (oA1 == null) { block = 33; continue; }
                case 32:
                    api.U8.OnUndeliveredElement$x.b(oA1, cause, context);
                case 33:
                    return;
            }
        }
    }

    /** r(ILjava/lang/Object;Ljava/lang/Object;)Z */
    public static int r(Object self, int index, Object from, Object to) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.BufferedChannel$j) self).m;
        index = index * 2;
        index = index + 1;
        index = api.R8.i.a(o0, index, from, to);
        return index;
    }

    /** s(I)V */
    public static void s(Object self, int index) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.R8.BufferedChannel$j) self).z(index, o0);
        return;
    }

    /** t(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object t(Object self, int index, Object update) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R8.BufferedChannel$j) self).m;
        index = index * 2;
        index = index + 1;
        oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).getAndSet(index, update);
        return oA1;
    }

    /** u()LR8/b; */
    public static Object getChannel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.BufferedChannel$j) self)._channel;
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        return o0;
    }

    /** v(I)Ljava/lang/Object; */
    public static Object v(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R8.BufferedChannel$j) self).m;
        index = index * 2;
        oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).get(index);
        return oA1;
    }

    /** w(I)Ljava/lang/Object; */
    public static Object w(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R8.BufferedChannel$j) self).m;
        index = index * 2;
        index = index + 1;
        oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).get(index);
        return oA1;
    }

    /** x(IZ)V */
    public static void x(Object self, int index, int receiver) throws Throwable {
        Object oA2 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (receiver == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.R8.BufferedChannel$j) self).getChannel();
                    l0 = ((api.U8.ConcurrentLinkedList$C) self).j;
                    i2 = api.R8.BufferedChannel$c.b;
                    l2 = (long) i2;
                    l0 = l0 * l2;
                    l2 = (long) index;
                    l0 = l0 + l2;
                    ((api.R8.b) oA2).I0(l0);
                case 2:
                    ((api.U8.ConcurrentLinkedList$C) self).p();
                    return;
            }
        }
    }

    /** y(I)Ljava/lang/Object; */
    public static Object y(Object self, int index) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.BufferedChannel$j) self).v(index);
        ((api.R8.BufferedChannel$j) self).s(index);
        return o0;
    }

    /** z(ILjava/lang/Object;)V */
    public static void z(Object self, int index, Object value) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.BufferedChannel$j) self).m;
        index = index * 2;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).lazySet(index, value);
        return;
    }
}
