package lowered.h8;

/** h8.q */
public final class q {
    /** [[B */
    public transient byte[][] m;
    /** [I */
    public transient int[] n;

    /** <init>([[B[I)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "segments";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "directory";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.h8.e.l;
        o0 = ((api.h8.e) o0).i();
        ((api.h8.e) self).$init(o0);
        ((api.h8.q) self).m = arg1;
        ((api.h8.q) self).n = arg2;
        return;
    }

    /** A()[B */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.e) self).u();
                    o0 = new byte[i0];
                    o1 = ((api.h8.q) self).z();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o5 = ((api.h8.q) self).y();
                    i6 = i1 + i2;
                    i5 = ((int[]) o5)[i6];
                    o6 = ((api.h8.q) self).y();
                    i6 = ((int[]) o6)[i2];
                    o7 = ((api.h8.q) self).z();
                    o7 = ((Object[]) o7)[i2];
                    i3 = i6 - i3;
                    i8 = i5 + i3;
                    api.n6.i.g(o7, o0, i4, i5, i8);
                    i4 = i4 + i3;
                    i2 = i2 + 1;
                    i3 = i6;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** B()Lh8/e; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.h8.e.$allocate();
        o1 = ((api.h8.q) self).A();
        ((api.h8.e) o0).$init(o1);
        return o0;
    }

    /** e(I[BII)V */
    public static void e(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "target";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.h8.e) self).u();
                    l1 = (long) i0;
                    l3 = (long) arg1;
                    l9 = (long) arg4;
                    l5 = l9;
                    api.h8.a.b(l1, l3, l5);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    l5 = (long) i0;
                    l7 = (long) arg3;
                    api.h8.a.b(l5, l7, l9);
                    arg4 = arg4 + arg1;
                    i0 = api.i8.c.b(self, arg1);
                case 1:
                    if (arg1 >= arg4) { block = 6; continue; }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o1 = ((api.h8.q) self).y();
                    i2 = i0 + -1;
                    i1 = ((int[]) o1)[i2];
                case 5:
                    o2 = ((api.h8.q) self).y();
                    i2 = ((int[]) o2)[i0];
                    i2 = i2 - i1;
                    o3 = ((api.h8.q) self).y();
                    o4 = ((api.h8.q) self).z();
                    i4 = java.lang.reflect.Array.getLength(o4);
                    i4 = i4 + i0;
                    i3 = ((int[]) o3)[i4];
                    i2 = i2 + i1;
                    i2 = api.java.lang.Math.min(arg4, i2);
                    i2 = i2 - arg1;
                    i1 = arg1 - i1;
                    i3 = i3 + i1;
                    o1 = ((api.h8.q) self).z();
                    o1 = ((Object[]) o1)[i0];
                    i4 = i3 + i2;
                    api.n6.i.g(o1, arg2, arg3, i3, i4);
                    arg3 = arg3 + i2;
                    arg1 = arg1 + i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    i1 = (arg1 instanceof api.h8.e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.h8.e.class);
                    i1 = ((api.h8.e) arg1).u();
                    i3 = ((api.h8.e) self).u();
                    if (i1 != i3) { block = 6; continue; }
                case 4:
                    i1 = ((api.h8.e) self).u();
                    iA1 = ((api.h8.q) self).q(i2, arg1, i2, i1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = i2;
                case 7:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.e) self).j();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    o0 = ((api.h8.q) self).z();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = i1;
                case 3:
                    if (i1 >= i0) { block = 8; continue; }
                case 4:
                    o4 = ((api.h8.q) self).y();
                    i5 = i0 + i1;
                    i4 = ((int[]) o4)[i5];
                    o5 = ((api.h8.q) self).y();
                    i5 = ((int[]) o5)[i1];
                    o6 = ((api.h8.q) self).z();
                    o6 = ((Object[]) o6)[i1];
                    i3 = i5 - i3;
                    i3 = i3 + i4;
                case 5:
                    if (i4 >= i3) { block = 7; continue; }
                case 6:
                    i2 = i2 * 31;
                    i7 = ((byte[]) o6)[i4];
                    i2 = i2 + i7;
                    i4 = i4 + 1;
                    block = 5; continue;
                case 7:
                    i1 = i1 + 1;
                    i3 = i5;
                    block = 3; continue;
                case 8:
                    ((api.h8.e) self).s(i2);
                    i0 = i2;
                case 9:
                    return i0;
            }
        }
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.h8.q) self).y();
        o1 = ((api.h8.q) self).z();
        i1 = java.lang.reflect.Array.getLength(o1);
        i1 = i1 + -1;
        i0 = ((int[]) o0)[i1];
        return i0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.q) self).B();
        o0 = ((api.h8.e) o0).m();
        return o0;
    }

    /** o()[B */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.q) self).A();
        return o0;
    }

    /** p(I)B */
    public static int p(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h8.q) self).y();
                    o1 = ((api.h8.q) self).z();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i1 = i1 + -1;
                    i0 = ((int[]) o0)[i1];
                    l1 = (long) i0;
                    l3 = (long) arg1;
                    l5 = 1L;
                    api.h8.a.b(l1, l3, l5);
                    i0 = api.i8.c.b(self, arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.h8.q) self).y();
                    i2 = i0 + -1;
                    i1 = ((int[]) o1)[i2];
                case 3:
                    o2 = ((api.h8.q) self).y();
                    o3 = ((api.h8.q) self).z();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i3 = i3 + i0;
                    i2 = ((int[]) o2)[i3];
                    o3 = ((api.h8.q) self).z();
                    o0 = ((Object[]) o3)[i0];
                    arg1 = arg1 - i1;
                    arg1 = arg1 + i2;
                    arg1 = ((byte[]) o0)[arg1];
                    return arg1;
            }
        }
    }

    /** q(ILh8/e;II)Z */
    public static int q(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 < 0) { block = 12; continue; }
                case 1:
                    i1 = ((api.h8.e) self).u();
                    i1 = i1 - arg4;
                    if (arg1 <= i1) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    arg4 = arg4 + arg1;
                    i1 = api.i8.c.b(self, arg1);
                case 4:
                    if (arg1 >= arg4) { block = 11; continue; }
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    i2 = i0;
                    block = 8; continue;
                case 7:
                    o2 = ((api.h8.q) self).y();
                    i3 = i1 + -1;
                    i2 = ((int[]) o2)[i3];
                case 8:
                    o3 = ((api.h8.q) self).y();
                    i3 = ((int[]) o3)[i1];
                    i3 = i3 - i2;
                    o4 = ((api.h8.q) self).y();
                    o5 = ((api.h8.q) self).z();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i5 = i5 + i1;
                    i4 = ((int[]) o4)[i5];
                    i3 = i3 + i2;
                    i3 = api.java.lang.Math.min(arg4, i3);
                    i3 = i3 - arg1;
                    i2 = arg1 - i2;
                    i4 = i4 + i2;
                    o2 = ((api.h8.q) self).z();
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.h8.e) arg2).r(arg3, o2, i4, i3);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    arg3 = arg3 + i3;
                    arg1 = arg1 + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 11:
                    i0 = 1;
                case 12:
                    return i0;
            }
        }
    }

    /** r(I[BII)Z */
    public static int r(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 < 0) { block = 14; continue; }
                case 1:
                    i1 = ((api.h8.e) self).u();
                    i1 = i1 - arg4;
                    if (arg1 > i1) { block = 14; continue; }
                case 2:
                    if (arg3 < 0) { block = 14; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i1 = i1 - arg4;
                    if (arg3 <= i1) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    arg4 = arg4 + arg1;
                    i1 = api.i8.c.b(self, arg1);
                case 6:
                    if (arg1 >= arg4) { block = 13; continue; }
                case 7:
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    i2 = i0;
                    block = 10; continue;
                case 9:
                    o2 = ((api.h8.q) self).y();
                    i3 = i1 + -1;
                    i2 = ((int[]) o2)[i3];
                case 10:
                    o3 = ((api.h8.q) self).y();
                    i3 = ((int[]) o3)[i1];
                    i3 = i3 - i2;
                    o4 = ((api.h8.q) self).y();
                    o5 = ((api.h8.q) self).z();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i5 = i5 + i1;
                    i4 = ((int[]) o4)[i5];
                    i3 = i3 + i2;
                    i3 = api.java.lang.Math.min(arg4, i3);
                    i3 = i3 - arg1;
                    i2 = arg1 - i2;
                    i4 = i4 + i2;
                    o2 = ((api.h8.q) self).z();
                    o2 = ((Object[]) o2)[i1];
                    i2 = api.h8.a.a(o2, i4, arg2, arg3, i3);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    arg3 = arg3 + i3;
                    arg1 = arg1 + i3;
                    i1 = i1 + 1;
                    block = 6; continue;
                case 13:
                    i0 = 1;
                case 14:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.q) self).B();
        o0 = ((api.h8.e) o0).$toString();
        return o0;
    }

    /** x(Lh8/b;II)V */
    public static void x(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l0 = 0L, lA2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "buffer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = arg2 + arg3;
                    i1 = api.i8.c.b(self, arg2);
                case 1:
                    if (arg2 >= i0) { block = 9; continue; }
                case 2:
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    block = 5; continue;
                case 4:
                    o2 = ((api.h8.q) self).y();
                    i3 = i1 + -1;
                    i2 = ((int[]) o2)[i3];
                case 5:
                    o3 = ((api.h8.q) self).y();
                    i3 = ((int[]) o3)[i1];
                    i3 = i3 - i2;
                    o4 = ((api.h8.q) self).y();
                    o5 = ((api.h8.q) self).z();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i5 = i5 + i1;
                    i4 = ((int[]) o4)[i5];
                    i3 = i3 + i2;
                    i3 = api.java.lang.Math.min(i0, i3);
                    i3 = i3 - arg2;
                    i2 = arg2 - i2;
                    i7 = i4 + i2;
                    o2 = ((api.h8.q) self).z();
                    o6 = ((Object[]) o2)[i1];
                    o2 = api.h8.o.$allocate();
                    i8 = i7 + i3;
                    i9 = 1;
                    i10 = 0;
                    o10 = null;
                    o5 = o2;
                    ((api.h8.o) o5).$init(o6, i7, i8, i9, i10);
                    o4 = ((api.h8.b) arg1).e;
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    ((api.h8.o) o2).g = o2;
                    ((api.h8.o) o2).f = o2;
                    ((api.h8.b) arg1).e = o2;
                    block = 8; continue;
                case 7:
                    api.kotlin.jvm.internal.p.c(o4);
                    o4 = ((api.h8.o) o4).g;
                    api.kotlin.jvm.internal.p.c(o4);
                    ((api.h8.o) o4).c(o2);
                case 8:
                    arg2 = arg2 + i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    l0 = ((api.h8.b) arg1).Q0();
                    lA2 = (long) arg3;
                    l0 = l0 + lA2;
                    ((api.h8.b) arg1).P0(l0);
                    return;
            }
        }
    }

    /** y()[I */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.q) self).n;
        return o0;
    }

    /** z()[[B */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.q) self).m;
        return o0;
    }
}
