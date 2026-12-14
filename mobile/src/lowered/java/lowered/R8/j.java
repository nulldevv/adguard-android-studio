package lowered.R8;

/** R8.j */
public final class j {
    /** LR8/b; */
    public Object l;
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public Object m;

    /** <init>(JLR8/j;LR8/b;I)V */
    public static void initialize(Object self, long arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        ((api.U8.C) self).$init(arg1, arg2, arg4);
        ((api.R8.j) self).l = arg3;
        oA1 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
        iA2 = api.R8.c.b;
        iA2 = iA2 * 2;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) oA1).$init(iA2);
        ((api.R8.j) self).m = oA1;
        return;
    }

    /** A(ILjava/lang/Object;)V */
    public static void A(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.j) self).m;
        arg1 = arg1 * 2;
        arg1 = arg1 + 1;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).set(arg1, arg2);
        return;
    }

    /** B(ILjava/lang/Object;)V */
    public static void B(Object self, int arg1, Object arg2) throws Throwable {
        ((api.R8.j) self).z(arg1, arg2);
        return;
    }

    /** n()I */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.R8.c.b;
        return i0;
    }

    /** o(ILjava/lang/Throwable;Lj7/g;)V */
    public static void o(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = api.R8.c.b;
                    if (arg1 < iA2) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = arg1 - iA2;
                case 5:
                    arg2 = ((api.R8.j) self).v(arg1);
                case 6:
                    o1 = ((api.R8.j) self).w(arg1);
                    i2 = (o1 instanceof api.P8.M0 ? 1 : 0);
                    if (i2 != 0) { block = 26; continue; }
                case 7:
                    i2 = (o1 instanceof api.R8.v ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    block = 26; continue;
                case 9:
                    o2 = api.R8.c.j();
                    if (o1 == o2) { block = 22; continue; }
                case 10:
                    o2 = api.R8.c.i();
                    if (o1 != o2) { block = 12; continue; }
                case 11:
                    block = 22; continue;
                case 12:
                    o2 = api.R8.c.p();
                    if (o1 == o2) { block = 6; continue; }
                case 13:
                    o2 = api.R8.c.q();
                    if (o1 != o2) { block = 15; continue; }
                case 14:
                    block = 6; continue;
                case 15:
                    oA1 = api.R8.c.f();
                    if (o1 == oA1) { block = 21; continue; }
                case 16:
                    oA1 = api.R8.c.d;
                    if (o1 != oA1) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    oA1 = api.R8.c.z();
                    if (o1 != oA1) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "unexpected state: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 21:
                    return;
                case 22:
                    ((api.R8.j) self).s(arg1);
                    if (i0 == 0) { block = 25; continue; }
                case 23:
                    oA1 = ((api.R8.j) self).u();
                    oA1 = ((api.R8.b) oA1).i;
                    if (oA1 == null) { block = 25; continue; }
                case 24:
                    api.U8.x.b(oA1, arg2, arg3);
                case 25:
                    return;
                case 26:
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o2 = api.R8.c.j();
                    block = 29; continue;
                case 28:
                    o2 = api.R8.c.i();
                case 29:
                    i1 = ((api.R8.j) self).r(arg1, o1, o2);
                    if (i1 == 0) { block = 6; continue; }
                case 30:
                    ((api.R8.j) self).s(arg1);
                    i1 = i0 ^ 1;
                    ((api.R8.j) self).x(arg1, i1);
                    if (i0 == 0) { block = 33; continue; }
                case 31:
                    oA1 = ((api.R8.j) self).u();
                    oA1 = ((api.R8.b) oA1).i;
                    if (oA1 == null) { block = 33; continue; }
                case 32:
                    api.U8.x.b(oA1, arg2, arg3);
                case 33:
                    return;
            }
        }
    }

    /** r(ILjava/lang/Object;Ljava/lang/Object;)Z */
    public static int r(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.j) self).m;
        arg1 = arg1 * 2;
        arg1 = arg1 + 1;
        arg1 = api.R8.i.a(o0, arg1, arg2, arg3);
        return arg1;
    }

    /** s(I)V */
    public static void s(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.R8.j) self).z(arg1, o0);
        return;
    }

    /** t(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object t(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R8.j) self).m;
        arg1 = arg1 * 2;
        arg1 = arg1 + 1;
        oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).getAndSet(arg1, arg2);
        return oA1;
    }

    /** u()LR8/b; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.j) self).l;
        api.kotlin.jvm.internal.p.d(o0);
        return o0;
    }

    /** v(I)Ljava/lang/Object; */
    public static Object v(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R8.j) self).m;
        arg1 = arg1 * 2;
        oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).get(arg1);
        return oA1;
    }

    /** w(I)Ljava/lang/Object; */
    public static Object w(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R8.j) self).m;
        arg1 = arg1 * 2;
        arg1 = arg1 + 1;
        oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).get(arg1);
        return oA1;
    }

    /** x(IZ)V */
    public static void x(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.R8.j) self).u();
                    l0 = ((api.U8.C) self).j;
                    i2 = api.R8.c.b;
                    l2 = (long) i2;
                    l0 = l0 * l2;
                    l2 = (long) arg1;
                    l0 = l0 + l2;
                    ((api.R8.b) oA2).I0(l0);
                case 2:
                    ((api.U8.C) self).p();
                    return;
            }
        }
    }

    /** y(I)Ljava/lang/Object; */
    public static Object y(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.j) self).v(arg1);
        ((api.R8.j) self).s(arg1);
        return o0;
    }

    /** z(ILjava/lang/Object;)V */
    public static void z(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.R8.j) self).m;
        arg1 = arg1 * 2;
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).lazySet(arg1, arg2);
        return;
    }
}
