package lowered.I7;

/** AbstractTypeChecker.kt (I7.f) */
public final class AbstractTypeChecker$f {
    /** LI7/f; */
    public static Object a;
    public static boolean b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.I7.AbstractTypeChecker$f.$allocate();
        ((api.I7.AbstractTypeChecker$f) o0).$init();
        api.I7.AbstractTypeChecker$f.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(LM7/o;LM7/j;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.M7.TypeSystemContext$d ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.M7.TypeSystemContext$d.class);
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).k(arg2);
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).y(arg2);
                    i0 = ((api.M7.TypeSystemContext$o) arg1).F(arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).H(arg2);
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).D(arg2);
                    iA0 = ((api.M7.TypeSystemContext$o) arg1).x0(arg2);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** c(LM7/o;LM7/j;)Z */
    public static int c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).f(arg2);
                    i0 = (arg2 instanceof api.M7.TypeSystemContext$h ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).B0(arg2);
                    i0 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.M7.TypeSystemContext$i.class);
                    o0 = ((api.M7.TypeSystemContext$o) arg1).c(o0);
                    if (o0 == null) { block = 5; continue; }
                case 7:
                    i0 = ((api.M7.TypeSystemContext$o) arg1).x0(o0);
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    return i1;
            }
        }
    }

    /** d(LM7/o;LM7/j;)Z */
    public static int d(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M7.TypeSystemContext$o) arg1).x0(arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.I7.AbstractTypeChecker$f.b(arg1, arg2);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** e(LM7/o;LI7/g0;LM7/j;LM7/j;Z)Z */
    public static int e(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.M7.TypeSystemContext$o) arg1).y0(arg3);
                    i0 = (arg3 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg3).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.M7.TypeSystemContext$i.class);
                    o0 = ((api.M7.TypeSystemContext$o) arg1).n(o5);
                    o2 = ((api.M7.TypeSystemContext$o) arg1).f(arg4);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    if (arg5 == 0) { block = 4; continue; }
                case 7:
                    o2 = api.I7.AbstractTypeChecker$f.a;
                    i7 = 8;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = arg2;
                    o4 = arg4;
                    i0 = api.I7.AbstractTypeChecker$f.t(o2, o3, o4, o5, i6, i7, o8);
                    if (i0 == 0) { block = 4; continue; }
                case 8:
                    i1 = 1;
                case 9:
                    return i1;
            }
        }
    }

    /** t(LI7/f;LI7/g0;LM7/i;LM7/i;ZILjava/lang/Object;)Z */
    public static int t(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object oA4 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 0;
                    oA4 = null;
                case 2:
                    iA0 = ((api.I7.AbstractTypeChecker$f) arg1).s(arg2, arg3, arg4, arg5);
                    return iA0;
            }
        }
    }

    /** a(LI7/g0;LM7/j;LM7/j;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i1 = ((api.M7.TypeSystemContext$o) o0).x0(arg2);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.M7.TypeSystemContext$o) o0).x0(arg3);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    i1 = api.I7.AbstractTypeChecker$f.d(o0, arg2);
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = api.I7.AbstractTypeChecker$f.d(o0, arg3);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 6:
                    i1 = ((api.M7.TypeSystemContext$o) o0).x0(arg2);
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i1 = 0;
                    o1 = null;
                    iA1 = api.I7.AbstractTypeChecker$f.e(o0, arg1, arg2, arg3, i1);
                    if (iA1 == 0) { block = 13; continue; }
                case 8:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 9:
                    i1 = ((api.M7.TypeSystemContext$o) o0).x0(arg3);
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    i1 = api.I7.AbstractTypeChecker$f.c(o0, arg2);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    i1 = 1;
                    iA1 = api.I7.AbstractTypeChecker$f.e(o0, arg1, arg3, arg2, i1);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 13:
                    return o2;
            }
        }
    }

    /** f(LI7/g0;LM7/j;LM7/j;)Ljava/lang/Boolean; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = arg2;
                    o8 = arg3;
                    o9 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i0 = ((api.M7.TypeSystemContext$o) o9).P(o7);
                    i10 = 0;
                    o10 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.M7.TypeSystemContext$o) o9).P(o8);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o13 = arg1;
                    block = 54; continue;
                case 3:
                    i0 = ((api.M7.TypeSystemContext$o) o9).z(o7);
                    i11 = 1;
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    i0 = ((api.M7.TypeSystemContext$o) o9).z(o8);
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    o0 = api.I7.AbstractTypeChecker$f.a;
                    i0 = ((api.I7.AbstractTypeChecker$f) o0).p(o9, o7, o8);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i0 = ((api.I7.AbstractTypeChecker$g0) arg1).n();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i10 = i11;
                case 8:
                    o0 = api.java.lang.Boolean.valueOf(i10);
                    return o0;
                case 9:
                    i0 = ((api.M7.TypeSystemContext$o) o9).i(o7);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    i0 = ((api.M7.TypeSystemContext$o) o9).i(o8);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o13 = arg1;
                    block = 53; continue;
                case 12:
                    o0 = ((api.M7.TypeSystemContext$o) o9).R(o8);
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = ((api.M7.TypeSystemContext$o) o9).l0(o0);
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = o8;
                case 15:
                    o0 = ((api.M7.TypeSystemContext$o) o9).d(o0);
                    i12 = 0;
                    o12 = null;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o1 = ((api.M7.TypeSystemContext$o) o9).E0(o0);
                    block = 18; continue;
                case 17:
                    o1 = o12;
                case 18:
                    if (o0 == null) { block = 31; continue; }
                case 19:
                    if (o1 == null) { block = 31; continue; }
                case 20:
                    i2 = ((api.M7.TypeSystemContext$o) o9).k0(o8);
                    if (i2 == 0) { block = 23; continue; }
                case 21:
                    o1 = ((api.M7.TypeSystemContext$o) o9).M(o1, i11);
                case 22:
                    o13 = arg1;
                    o3 = o1;
                    block = 25; continue;
                case 23:
                    i2 = ((api.M7.TypeSystemContext$o) o9).g0(o8);
                    if (i2 == 0) { block = 22; continue; }
                case 24:
                    o1 = ((api.M7.TypeSystemContext$o) o9).U(o1);
                    block = 22; continue;
                case 25:
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).g(o7, o0);
                    o1 = api.I7.AbstractTypeChecker$a$f$a.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    if (i0 == i11) { block = 30; continue; }
                case 26:
                    i1 = 2;
                    if (i0 == i1) { block = 28; continue; }
                case 27:
                    block = 32; continue;
                case 28:
                    o0 = api.I7.AbstractTypeChecker$f.a;
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    i0 = api.I7.AbstractTypeChecker$f.t(o0, o1, o2, o3, i4, i5, o6);
                    if (i0 == 0) { block = 32; continue; }
                case 29:
                    o0 = api.java.lang.Boolean.TRUE;
                    return o0;
                case 30:
                    o0 = api.I7.AbstractTypeChecker$f.a;
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    i0 = api.I7.AbstractTypeChecker$f.t(o0, o1, o2, o3, i4, i5, o6);
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
                case 31:
                    o13 = arg1;
                case 32:
                    o0 = ((api.M7.TypeSystemContext$o) o9).f(o8);
                    i1 = ((api.M7.TypeSystemContext$o) o9).u0(o0);
                    if (i1 == 0) { block = 40; continue; }
                case 33:
                    ((api.M7.TypeSystemContext$o) o9).k0(o8);
                    o0 = ((api.M7.TypeSystemContext$o) o9).B0(o0);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 36; continue; }
                case 34:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    i10 = i11;
                    block = 39; continue;
                case 36:
                    o8 = ((api.java.lang.Iterable) o0).iterator();
                case 37:
                    i0 = ((api.java.util.Iterator) o8).hasNext();
                    if (i0 == 0) { block = 35; continue; }
                case 38:
                    o0 = ((api.java.util.Iterator) o8).next();
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.M7.TypeSystemContext$i.class);
                    o0 = api.I7.AbstractTypeChecker$f.a;
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    i0 = api.I7.AbstractTypeChecker$f.t(o0, o1, o2, o3, i4, i5, o6);
                    if (i0 != 0) { block = 37; continue; }
                case 39:
                    o0 = api.java.lang.Boolean.valueOf(i10);
                    return o0;
                case 40:
                    o0 = ((api.M7.TypeSystemContext$o) o9).f(o7);
                    i1 = (o7 instanceof api.M7.TypeSystemContext$d ? 1 : 0);
                    if (i1 != 0) { block = 49; continue; }
                case 41:
                    i1 = ((api.M7.TypeSystemContext$o) o9).u0(o0);
                    if (i1 == 0) { block = 52; continue; }
                case 42:
                    o0 = ((api.M7.TypeSystemContext$o) o9).B0(o0);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 45; continue; }
                case 43:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 45; continue; }
                case 44:
                    block = 49; continue;
                case 45:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 46:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 49; continue; }
                case 47:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.M7.TypeSystemContext$i.class);
                    i1 = (o1 instanceof api.M7.TypeSystemContext$d ? 1 : 0);
                    if (i1 != 0) { block = 46; continue; }
                case 48:
                    block = 52; continue;
                case 49:
                    o0 = api.I7.AbstractTypeChecker$f.a;
                    o1 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o0 = ((api.I7.AbstractTypeChecker$f) o0).m(o1, o8, o7);
                    if (o0 == null) { block = 52; continue; }
                case 50:
                    o1 = ((api.M7.TypeSystemContext$o) o9).f(o8);
                    i0 = ((api.M7.TypeSystemContext$o) o9).r(o0, o1);
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    o0 = api.java.lang.Boolean.TRUE;
                    return o0;
                case 52:
                    return o12;
                case 53:
                    i0 = ((api.I7.AbstractTypeChecker$g0) arg1).n();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
                case 54:
                    i0 = ((api.I7.AbstractTypeChecker$g0) arg1).m();
                    if (i0 == 0) { block = 56; continue; }
                case 55:
                    o0 = api.java.lang.Boolean.TRUE;
                    return o0;
                case 56:
                    i0 = ((api.M7.TypeSystemContext$o) o9).k0(o7);
                    if (i0 == 0) { block = 59; continue; }
                case 57:
                    i0 = ((api.M7.TypeSystemContext$o) o9).k0(o8);
                    if (i0 != 0) { block = 59; continue; }
                case 58:
                    o0 = api.java.lang.Boolean.FALSE;
                    return o0;
                case 59:
                    o0 = api.I7.AbstractStrictEqualityTypeChecker.a;
                    o1 = ((api.M7.TypeSystemContext$o) o9).g(o7, i10);
                    o2 = ((api.M7.TypeSystemContext$o) o9).g(o8, i10);
                    i0 = ((api.I7.AbstractStrictEqualityTypeChecker) o0).b(o9, o1, o2);
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
            }
        }
    }

    /** g(LI7/g0;LM7/j;LM7/m;)Ljava/util/List; */
    public static Object g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o1 = ((api.M7.TypeSystemContext$o) o0).w0(arg2, arg3);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i1 = ((api.M7.TypeSystemContext$o) o0).Y(arg3);
                    if (i1 != 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.M7.TypeSystemContext$o) o0).j0(arg2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.n6.q.m();
                    return arg1;
                case 5:
                    i1 = ((api.M7.TypeSystemContext$o) o0).C(arg3);
                    if (i1 == 0) { block = 13; continue; }
                case 6:
                    arg1 = ((api.M7.TypeSystemContext$o) o0).f(arg2);
                    iA1 = ((api.M7.TypeSystemContext$o) o0).z0(arg1, arg3);
                    if (iA1 == 0) { block = 11; continue; }
                case 7:
                    arg1 = api.M7.TypeSystemContext$b.FOR_SUBTYPING;
                    arg1 = ((api.M7.TypeSystemContext$o) o0).T(arg2, arg1);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg2 = arg1;
                case 10:
                    arg1 = api.n6.q.e(arg2);
                    block = 12; continue;
                case 11:
                    arg1 = api.n6.q.m();
                case 12:
                    return arg1;
                case 13:
                    o1 = api.S7.SmartList.$allocate();
                    ((api.S7.SmartList) o1).$init();
                    ((api.I7.AbstractTypeChecker$g0) arg1).k();
                    o2 = ((api.I7.AbstractTypeChecker$g0) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o3 = ((api.I7.AbstractTypeChecker$g0) arg1).i();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    ((api.java.util.ArrayDeque) o2).push(arg2);
                case 14:
                    i4 = ((api.java.util.Collection) o2).isEmpty();
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 33; continue; }
                case 15:
                    i4 = ((api.java.util.Set) o3).size();
                    i5 = 1000;
                    if (i4 > i5) { block = 32; continue; }
                case 16:
                    o4 = ((api.java.util.ArrayDeque) o2).pop();
                    o4 = bridge.Runtime.cast(o4, api.M7.TypeSystemContext$j.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    i5 = ((api.java.util.Set) o3).add(o4);
                    if (i5 == 0) { block = 14; continue; }
                case 17:
                    o5 = api.M7.TypeSystemContext$b.FOR_SUBTYPING;
                    o5 = ((api.M7.TypeSystemContext$o) o0).T(o4, o5);
                    if (o5 != null) { block = 19; continue; }
                case 18:
                    o5 = o4;
                case 19:
                    o6 = ((api.M7.TypeSystemContext$o) o0).f(o5);
                    i6 = ((api.M7.TypeSystemContext$o) o0).z0(o6, arg3);
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    ((api.java.util.List) o1).add(o5);
                    o5 = api.I7.AbstractTypeChecker$c$c.a;
                    block = 24; continue;
                case 21:
                    i6 = ((api.M7.TypeSystemContext$o) o0).W(o5);
                    if (i6 != 0) { block = 23; continue; }
                case 22:
                    o5 = api.I7.AbstractTypeChecker$c$b.a;
                    block = 24; continue;
                case 23:
                    o6 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o5 = ((api.M7.TypeSystemContext$o) o6).D0(o5);
                case 24:
                    o6 = api.I7.AbstractTypeChecker$c$c.a;
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    i6 = i6 ^ 1;
                    if (i6 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i5 = 0;
                    o5 = null;
                case 27:
                    if (o5 != null) { block = 29; continue; }
                case 28:
                    block = 14; continue;
                case 29:
                    o6 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o4 = ((api.M7.TypeSystemContext$o) o6).f(o4);
                    o4 = ((api.M7.TypeSystemContext$o) o6).B0(o4);
                    o4 = ((api.java.util.Collection) o4).iterator();
                case 30:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 14; continue; }
                case 31:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.M7.TypeSystemContext$i.class);
                    o6 = ((api.I7.AbstractTypeChecker$c) o5).a(arg1, o6);
                    ((api.java.util.ArrayDeque) o2).add(o6);
                    block = 30; continue;
                case 32:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Too many supertypes for type: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ". Supertypes = ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    i10 = 63;
                    i11 = 0;
                    o11 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    arg2 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 33:
                    ((api.I7.AbstractTypeChecker$g0) arg1).e();
                    return o1;
            }
        }
    }

    /** h(LI7/g0;LM7/j;LM7/m;)Ljava/util/List; */
    public static Object h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.I7.AbstractTypeChecker$f) self).g(arg1, arg2, arg3);
        arg1 = ((api.I7.AbstractTypeChecker$f) self).w(arg1, arg2);
        return arg1;
    }

    /** i(LI7/g0;LM7/i;LM7/i;Z)Z */
    public static int i(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA4 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    arg2 = ((api.I7.AbstractTypeChecker$g0) arg1).p(arg2);
                    arg2 = ((api.I7.AbstractTypeChecker$g0) arg1).o(arg2);
                    arg3 = ((api.I7.AbstractTypeChecker$g0) arg1).p(arg3);
                    arg3 = ((api.I7.AbstractTypeChecker$g0) arg1).o(arg3);
                    o1 = api.I7.AbstractTypeChecker$f.a;
                    o2 = ((api.M7.TypeSystemContext$o) o0).o(arg2);
                    o3 = ((api.M7.TypeSystemContext$o) o0).D(arg3);
                    o2 = ((api.I7.AbstractTypeChecker$f) o1).f(arg1, o2, o3);
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o2).booleanValue();
                    ((api.I7.AbstractTypeChecker$g0) arg1).c(arg2, arg3, arg4);
                    return i0;
                case 2:
                    oA4 = ((api.I7.AbstractTypeChecker$g0) arg1).c(arg2, arg3, arg4);
                    if (oA4 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) oA4).booleanValue();
                    return iA1;
                case 4:
                    arg2 = ((api.M7.TypeSystemContext$o) o0).o(arg2);
                    arg3 = ((api.M7.TypeSystemContext$o) o0).D(arg3);
                    iA1 = ((api.I7.AbstractTypeChecker$f) o1).u(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }

    /** j(LM7/t;LM7/t;)LM7/t; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "declared";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "useSite";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.M7.TypeSystemContext$t.INV;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg2 != o0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    if (arg1 != arg2) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** k(LI7/g0;LM7/i;LM7/i;)Z */
    public static int k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "a";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "b";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i1 = 1;
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o9 = api.I7.AbstractTypeChecker$f.a;
                    i2 = ((api.I7.AbstractTypeChecker$f) o9).o(o0, arg2);
                    i10 = 0;
                    o10 = null;
                    if (i2 == 0) { block = 14; continue; }
                case 3:
                    i2 = ((api.I7.AbstractTypeChecker$f) o9).o(o0, arg3);
                    if (i2 == 0) { block = 14; continue; }
                case 4:
                    o2 = ((api.I7.AbstractTypeChecker$g0) arg1).p(arg2);
                    o2 = ((api.I7.AbstractTypeChecker$g0) arg1).o(o2);
                    o3 = ((api.I7.AbstractTypeChecker$g0) arg1).p(arg3);
                    o3 = ((api.I7.AbstractTypeChecker$g0) arg1).o(o3);
                    o4 = ((api.M7.TypeSystemContext$o) o0).o(o2);
                    o5 = ((api.M7.TypeSystemContext$o) o0).n(o2);
                    o6 = ((api.M7.TypeSystemContext$o) o0).n(o3);
                    i5 = ((api.M7.TypeSystemContext$o) o0).z0(o5, o6);
                    if (i5 != 0) { block = 6; continue; }
                case 5:
                    return i10;
                case 6:
                    i5 = ((api.M7.TypeSystemContext$o) o0).W(o4);
                    if (i5 != 0) { block = 14; continue; }
                case 7:
                    iA1 = ((api.M7.TypeSystemContext$o) o0).b0(o2);
                    if (iA1 != 0) { block = 13; continue; }
                case 8:
                    iA1 = ((api.M7.TypeSystemContext$o) o0).b0(o3);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    iA1 = ((api.M7.TypeSystemContext$o) o0).k0(o4);
                    arg2 = ((api.M7.TypeSystemContext$o) o0).o(o3);
                    iA2 = ((api.M7.TypeSystemContext$o) o0).k0(arg2);
                    if (iA1 != iA2) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = i10;
                case 13:
                    return i1;
                case 14:
                    i7 = 8;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o2 = o9;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    i0 = api.I7.AbstractTypeChecker$f.t(o2, o3, o4, o5, i6, i7, o8);
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    i7 = 8;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o2 = o9;
                    o3 = arg1;
                    o4 = arg3;
                    o5 = arg2;
                    iA1 = api.I7.AbstractTypeChecker$f.t(o2, o3, o4, o5, i6, i7, o8);
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = i10;
                case 18:
                    return i1;
            }
        }
    }

    /** l(LI7/g0;LM7/j;LM7/m;)Ljava/util/List; */
    public static Object l(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "subType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "superConstructor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i1 = ((api.M7.TypeSystemContext$o) o0).j0(arg2);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.I7.AbstractTypeChecker$f.a;
                    arg1 = ((api.I7.AbstractTypeChecker$f) o0).h(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    i1 = ((api.M7.TypeSystemContext$o) o0).Y(arg3);
                    if (i1 != 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.M7.TypeSystemContext$o) o0).h(arg3);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.I7.AbstractTypeChecker$f.a;
                    arg1 = ((api.I7.AbstractTypeChecker$f) o0).g(arg1, arg2, arg3);
                    return arg1;
                case 5:
                    o1 = api.S7.SmartList.$allocate();
                    ((api.S7.SmartList) o1).$init();
                    ((api.I7.AbstractTypeChecker$g0) arg1).k();
                    o2 = ((api.I7.AbstractTypeChecker$g0) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o3 = ((api.I7.AbstractTypeChecker$g0) arg1).i();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    ((api.java.util.ArrayDeque) o2).push(arg2);
                case 6:
                    i4 = ((api.java.util.Collection) o2).isEmpty();
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 21; continue; }
                case 7:
                    i4 = ((api.java.util.Set) o3).size();
                    i5 = 1000;
                    if (i4 > i5) { block = 20; continue; }
                case 8:
                    o4 = ((api.java.util.ArrayDeque) o2).pop();
                    o4 = bridge.Runtime.cast(o4, api.M7.TypeSystemContext$j.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    i5 = ((api.java.util.Set) o3).add(o4);
                    if (i5 == 0) { block = 6; continue; }
                case 9:
                    i5 = ((api.M7.TypeSystemContext$o) o0).j0(o4);
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    ((api.S7.SmartList) o1).add(o4);
                    o5 = api.I7.AbstractTypeChecker$c$c.a;
                    block = 12; continue;
                case 11:
                    o5 = api.I7.AbstractTypeChecker$c$b.a;
                case 12:
                    o6 = api.I7.AbstractTypeChecker$c$c.a;
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    i6 = i6 ^ 1;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i5 = 0;
                    o5 = null;
                case 15:
                    if (o5 != null) { block = 17; continue; }
                case 16:
                    block = 6; continue;
                case 17:
                    o6 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o4 = ((api.M7.TypeSystemContext$o) o6).f(o4);
                    o4 = ((api.M7.TypeSystemContext$o) o6).B0(o4);
                    o4 = ((api.java.util.Collection) o4).iterator();
                case 18:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 6; continue; }
                case 19:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.M7.TypeSystemContext$i.class);
                    o6 = ((api.I7.AbstractTypeChecker$c) o5).a(arg1, o6);
                    ((api.java.util.ArrayDeque) o2).add(o6);
                    block = 18; continue;
                case 20:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Too many supertypes for type: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ". Supertypes = ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    i10 = 63;
                    i11 = 0;
                    o11 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    arg2 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 21:
                    ((api.I7.AbstractTypeChecker$g0) arg1).e();
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 22:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.M7.TypeSystemContext$j.class);
                    o2 = api.I7.AbstractTypeChecker$f.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = ((api.I7.AbstractTypeChecker$f) o2).h(arg1, o1, arg3);
                    api.n6.q.C(arg2, o1);
                    block = 22; continue;
                case 24:
                    return arg2;
            }
        }
    }

    /** m(LM7/o;LM7/i;LM7/i;)LM7/n; */
    public static Object m(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M7.TypeSystemContext$o) arg1).W(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 0;
                    o3 = null;
                    if (i2 >= i0) { block = 19; continue; }
                case 2:
                    o4 = ((api.M7.TypeSystemContext$o) arg1).q(arg2, i2);
                    i5 = ((api.M7.TypeSystemContext$o) arg1).F(o4);
                    i6 = 1;
                    i5 = i5 ^ i6;
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o3 = o4;
                case 4:
                    if (o3 == null) { block = 18; continue; }
                case 5:
                    o3 = ((api.M7.TypeSystemContext$o) arg1).H(o3);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    o4 = ((api.M7.TypeSystemContext$o) arg1).o(o3);
                    o4 = ((api.M7.TypeSystemContext$o) arg1).V(o4);
                    i4 = ((api.M7.TypeSystemContext$o) arg1).F0(o4);
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    o4 = ((api.M7.TypeSystemContext$o) arg1).o(arg3);
                    o4 = ((api.M7.TypeSystemContext$o) arg1).V(o4);
                    i4 = ((api.M7.TypeSystemContext$o) arg1).F0(o4);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i6 = i1;
                case 11:
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o3, arg3);
                    if (i4 != 0) { block = 17; continue; }
                case 12:
                    if (i6 == 0) { block = 15; continue; }
                case 13:
                    o4 = ((api.M7.TypeSystemContext$o) arg1).n(o3);
                    o5 = ((api.M7.TypeSystemContext$o) arg1).n(arg3);
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o4, o5);
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    o3 = ((api.I7.AbstractTypeChecker$f) self).m(arg1, o3, arg3);
                    if (o3 == null) { block = 18; continue; }
                case 16:
                    return o3;
                case 17:
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).n(arg2);
                    arg1 = ((api.M7.TypeSystemContext$o) arg1).a0(arg2, i2);
                    return arg1;
                case 18:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 19:
                    return o3;
            }
        }
    }

    /** n(LI7/g0;LM7/j;)Z */
    public static int n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o1 = ((api.M7.TypeSystemContext$o) o0).f(arg2);
                    i2 = ((api.M7.TypeSystemContext$o) o0).Y(o1);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.M7.TypeSystemContext$o) o0).t(o1);
                    return iA1;
                case 2:
                    o1 = ((api.M7.TypeSystemContext$o) o0).f(arg2);
                    i1 = ((api.M7.TypeSystemContext$o) o0).t(o1);
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 23; continue;
                case 4:
                    ((api.I7.AbstractTypeChecker$g0) arg1).k();
                    o1 = ((api.I7.AbstractTypeChecker$g0) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o3 = ((api.I7.AbstractTypeChecker$g0) arg1).i();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    ((api.java.util.ArrayDeque) o1).push(arg2);
                case 5:
                    i4 = ((api.java.util.Collection) o1).isEmpty();
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 22; continue; }
                case 6:
                    i4 = ((api.java.util.Set) o3).size();
                    i5 = 1000;
                    if (i4 > i5) { block = 21; continue; }
                case 7:
                    o4 = ((api.java.util.ArrayDeque) o1).pop();
                    o4 = bridge.Runtime.cast(o4, api.M7.TypeSystemContext$j.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    i5 = ((api.java.util.Set) o3).add(o4);
                    if (i5 == 0) { block = 5; continue; }
                case 8:
                    i5 = ((api.M7.TypeSystemContext$o) o0).j0(o4);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    o5 = api.I7.AbstractTypeChecker$c$c.a;
                    block = 11; continue;
                case 10:
                    o5 = api.I7.AbstractTypeChecker$c$b.a;
                case 11:
                    o6 = api.I7.AbstractTypeChecker$c$c.a;
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    i6 = i6 ^ i2;
                    if (i6 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i5 = 0;
                    o5 = null;
                case 14:
                    if (o5 != null) { block = 16; continue; }
                case 15:
                    block = 5; continue;
                case 16:
                    o6 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o4 = ((api.M7.TypeSystemContext$o) o6).f(o4);
                    o4 = ((api.M7.TypeSystemContext$o) o6).B0(o4);
                    o4 = ((api.java.util.Collection) o4).iterator();
                case 17:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 18:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.M7.TypeSystemContext$i.class);
                    o6 = ((api.I7.AbstractTypeChecker$c) o5).a(arg1, o6);
                    o7 = ((api.M7.TypeSystemContext$o) o0).f(o6);
                    i7 = ((api.M7.TypeSystemContext$o) o0).t(o7);
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    ((api.I7.AbstractTypeChecker$g0) arg1).e();
                    block = 23; continue;
                case 20:
                    ((api.java.util.ArrayDeque) o1).add(o6);
                    block = 17; continue;
                case 21:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Too many supertypes for type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ". Supertypes = ";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    i10 = 63;
                    i11 = 0;
                    o11 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    arg2 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 22:
                    ((api.I7.AbstractTypeChecker$g0) arg1).e();
                    i2 = 0;
                    o2 = null;
                case 23:
                    return i2;
            }
        }
    }

    /** o(LM7/o;LM7/i;)Z */
    public static int o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.TypeSystemContext$o) arg1).n(arg2);
                    i0 = ((api.M7.TypeSystemContext$o) arg1).l(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.M7.TypeSystemContext$o) arg1).m0(arg2);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.M7.TypeSystemContext$o) arg1).g0(arg2);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.M7.TypeSystemContext$o) arg1).A(arg2);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.M7.TypeSystemContext$o) arg1).o(arg2);
                    o0 = ((api.M7.TypeSystemContext$o) arg1).f(o0);
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).D(arg2);
                    arg1 = ((api.M7.TypeSystemContext$o) arg1).f(arg2);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** p(LM7/o;LM7/j;LM7/j;)Z */
    public static int p(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.TypeSystemContext$o) arg1).R(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.M7.TypeSystemContext$o) arg1).l0(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = arg2;
                case 3:
                    o1 = ((api.M7.TypeSystemContext$o) arg1).R(arg3);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.M7.TypeSystemContext$o) arg1).l0(o1);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = arg3;
                case 6:
                    o0 = ((api.M7.TypeSystemContext$o) arg1).f(o0);
                    o1 = ((api.M7.TypeSystemContext$o) arg1).f(o1);
                    i2 = 0;
                    o2 = null;
                    if (o0 == o1) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i0 = ((api.M7.TypeSystemContext$o) arg1).g0(arg2);
                    if (i0 != 0) { block = 11; continue; }
                case 9:
                    i0 = ((api.M7.TypeSystemContext$o) arg1).g0(arg3);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    iA2 = ((api.M7.TypeSystemContext$o) arg1).k0(arg2);
                    if (iA2 == 0) { block = 14; continue; }
                case 12:
                    iA1 = ((api.M7.TypeSystemContext$o) arg1).k0(arg3);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** q(LI7/g0;LM7/k;LM7/j;)Z */
    public static int q(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = arg1;
                    o8 = arg2;
                    o9 = arg3;
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
                    o0 = "capturedSubArguments";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
                    o0 = "superType";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o0);
                    o10 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o11 = ((api.M7.TypeSystemContext$o) o10).f(o9);
                    i0 = ((api.M7.TypeSystemContext$o) o10).v(o8);
                    i12 = ((api.M7.TypeSystemContext$o) o10).q0(o11);
                    i13 = 0;
                    o13 = null;
                    if (i0 != i12) { block = 25; continue; }
                case 1:
                    i1 = ((api.M7.TypeSystemContext$o) o10).W(o9);
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 25; continue;
                case 3:
                    i14 = i13;
                case 4:
                    i0 = 1;
                    if (i14 >= i12) { block = 24; continue; }
                case 5:
                    o1 = ((api.M7.TypeSystemContext$o) o10).q(o9, i14);
                    i2 = ((api.M7.TypeSystemContext$o) o10).F(o1);
                    if (i2 != 0) { block = 23; continue; }
                case 6:
                    o3 = ((api.M7.TypeSystemContext$o) o10).H(o1);
                    o2 = ((api.M7.TypeSystemContext$o) o10).K(o8, i14);
                    ((api.M7.TypeSystemContext$o) o10).p(o2);
                    o4 = api.M7.TypeSystemContext$t.INV;
                    o5 = ((api.M7.TypeSystemContext$o) o10).H(o2);
                    o2 = api.I7.AbstractTypeChecker$f.a;
                    o6 = ((api.M7.TypeSystemContext$o) o10).a0(o11, i14);
                    o6 = ((api.M7.TypeSystemContext$o) o10).x(o6);
                    o1 = ((api.M7.TypeSystemContext$o) o10).p(o1);
                    o1 = ((api.I7.AbstractTypeChecker$f) o2).j(o6, o1);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i0 = ((api.I7.AbstractTypeChecker$g0) arg1).m();
                    return i0;
                case 8:
                    if (o1 != o4) { block = 12; continue; }
                case 9:
                    i4 = ((api.I7.AbstractTypeChecker$f) o2).v(o10, o5, o3, o11);
                    if (i4 != 0) { block = 23; continue; }
                case 10:
                    i4 = ((api.I7.AbstractTypeChecker$f) o2).v(o10, o3, o5, o11);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    block = 23; continue;
                case 12:
                    i4 = api.I7.AbstractTypeChecker$g0.a(arg1);
                    i6 = 100;
                    if (i4 > i6) { block = 22; continue; }
                case 13:
                    i4 = api.I7.AbstractTypeChecker$g0.a(arg1);
                    i4 = i4 + i0;
                    api.I7.AbstractTypeChecker$g0.b(o7, i4);
                    o4 = api.I7.AbstractTypeChecker$a$f$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o4)[i1];
                    if (i1 == i0) { block = 19; continue; }
                case 14:
                    i0 = 2;
                    if (i1 == i0) { block = 18; continue; }
                case 15:
                    i0 = 3;
                    if (i1 != i0) { block = 17; continue; }
                case 16:
                    i6 = 8;
                    i15 = 0;
                    o15 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o2;
                    o1 = arg1;
                    o2 = o3;
                    o3 = o5;
                    i5 = i6;
                    o6 = o15;
                    i0 = api.I7.AbstractTypeChecker$f.t(o0, o1, o2, o3, i4, i5, o6);
                    block = 20; continue;
                case 17:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 18:
                    i6 = 8;
                    i15 = 0;
                    o15 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o2;
                    o1 = arg1;
                    o2 = o5;
                    i5 = i6;
                    o6 = o15;
                    i0 = api.I7.AbstractTypeChecker$f.t(o0, o1, o2, o3, i4, i5, o6);
                    block = 20; continue;
                case 19:
                    i0 = ((api.I7.AbstractTypeChecker$f) o2).k(o7, o5, o3);
                case 20:
                    i1 = api.I7.AbstractTypeChecker$g0.a(arg1);
                    i1 = i1 + -1;
                    api.I7.AbstractTypeChecker$g0.b(o7, i1);
                    if (i0 != 0) { block = 23; continue; }
                case 21:
                    return i13;
                case 22:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Arguments depth is too high. Some related argument: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o5);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 23:
                    i14 = i14 + 1;
                    block = 4; continue;
                case 24:
                    return i0;
                case 25:
                    return i13;
            }
        }
    }

    /** r(LI7/g0;LM7/i;LM7/i;)Z */
    public static int r(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "subType";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "superType";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        iA1 = api.I7.AbstractTypeChecker$f.t(o1, o2, o3, o4, i5, i6, o7);
        return iA1;
    }

    /** s(LI7/g0;LM7/i;LM7/i;Z)Z */
    public static int s(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "subType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "superType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = ((api.I7.AbstractTypeChecker$g0) arg1).f(arg2, arg3);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    iA1 = ((api.I7.AbstractTypeChecker$f) self).i(arg1, arg2, arg3, arg4);
                    return iA1;
            }
        }
    }

    /** u(LI7/g0;LM7/j;LM7/j;)Z */
    public static int u(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i4 = api.I7.AbstractTypeChecker$f.b;
                    if (i4 == 0) { block = 6; continue; }
                case 1:
                    i4 = ((api.M7.TypeSystemContext$o) o3).e(o1);
                    if (i4 != 0) { block = 4; continue; }
                case 2:
                    o4 = ((api.M7.TypeSystemContext$o) o3).f(o1);
                    i4 = ((api.M7.TypeSystemContext$o) o3).u0(o4);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.I7.AbstractTypeChecker$g0) arg1).l(arg2);
                case 4:
                    i4 = ((api.M7.TypeSystemContext$o) o3).e(o2);
                    if (i4 != 0) { block = 6; continue; }
                case 5:
                    i4 = ((api.I7.AbstractTypeChecker$g0) o0).l(o2);
                case 6:
                    o4 = api.I7.c.a;
                    i4 = ((api.I7.c) o4).d(o0, o1, o2);
                    i5 = 0;
                    o5 = null;
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    return i5;
                case 8:
                    o4 = api.I7.AbstractTypeChecker$f.a;
                    o6 = ((api.M7.TypeSystemContext$o) o3).o(o1);
                    o7 = ((api.M7.TypeSystemContext$o) o3).D(o2);
                    o6 = ((api.I7.AbstractTypeChecker$f) o4).a(o0, o6, o7);
                    if (o6 == null) { block = 10; continue; }
                case 9:
                    i6 = ((api.java.lang.Boolean) o6).booleanValue();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    api.I7.AbstractTypeChecker$g0.d(o0, o1, o2, i3, i4, o5);
                    return i6;
                case 10:
                    o6 = ((api.M7.TypeSystemContext$o) o3).f(o2);
                    o7 = ((api.M7.TypeSystemContext$o) o3).f(o1);
                    i7 = ((api.M7.TypeSystemContext$o) o3).z0(o7, o6);
                    i8 = 1;
                    if (i7 == 0) { block = 13; continue; }
                case 11:
                    i7 = ((api.M7.TypeSystemContext$o) o3).q0(o6);
                    if (i7 != 0) { block = 13; continue; }
                case 12:
                    return i8;
                case 13:
                    o7 = ((api.M7.TypeSystemContext$o) o3).f(o2);
                    i7 = ((api.M7.TypeSystemContext$o) o3).s(o7);
                    if (i7 == 0) { block = 15; continue; }
                case 14:
                    return i8;
                case 15:
                    o4 = ((api.I7.AbstractTypeChecker$f) o4).l(o0, o1, o6);
                    o7 = api.java.util.ArrayList.$allocate();
                    i9 = 10;
                    i10 = api.n6.q.x(o4, i9);
                    ((api.java.util.ArrayList) o7).$init(i10);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 16:
                    i10 = ((api.java.util.Iterator) o4).hasNext();
                    if (i10 == 0) { block = 21; continue; }
                case 17:
                    o10 = ((api.java.util.Iterator) o4).next();
                    o10 = bridge.Runtime.cast(o10, api.M7.TypeSystemContext$j.class);
                    o11 = ((api.I7.AbstractTypeChecker$g0) o0).o(o10);
                    o11 = ((api.M7.TypeSystemContext$o) o3).c(o11);
                    if (o11 != null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o10 = o11;
                case 20:
                    ((api.java.util.Collection) o7).add(o10);
                    block = 16; continue;
                case 21:
                    i4 = ((api.java.util.List) o7).size();
                    if (i4 == 0) { block = 48; continue; }
                case 22:
                    if (i4 == i8) { block = 47; continue; }
                case 23:
                    o4 = api.M7.a.$allocate();
                    i10 = ((api.M7.TypeSystemContext$o) o3).q0(o6);
                    ((api.M7.a) o4).$init(i10);
                    i10 = ((api.M7.TypeSystemContext$o) o3).q0(o6);
                    i11 = i5;
                    i12 = i11;
                case 24:
                    if (i11 >= i10) { block = 43; continue; }
                case 25:
                    if (i12 != 0) { block = 29; continue; }
                case 26:
                    o12 = ((api.M7.TypeSystemContext$o) o3).a0(o6, i11);
                    o12 = ((api.M7.TypeSystemContext$o) o3).x(o12);
                    o13 = api.M7.TypeSystemContext$t.OUT;
                    if (o12 == o13) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    i12 = i5;
                    block = 30; continue;
                case 29:
                    i12 = i8;
                case 30:
                    if (i12 != 0) { block = 42; continue; }
                case 31:
                    o13 = api.java.util.ArrayList.$allocate();
                    i14 = api.n6.q.x(o7, i9);
                    ((api.java.util.ArrayList) o13).$init(i14);
                    o14 = ((api.java.lang.Iterable) o7).iterator();
                case 32:
                    i15 = ((api.java.util.Iterator) o14).hasNext();
                    if (i15 == 0) { block = 41; continue; }
                case 33:
                    o15 = ((api.java.util.Iterator) o14).next();
                    o15 = bridge.Runtime.cast(o15, api.M7.TypeSystemContext$j.class);
                    o5 = ((api.M7.TypeSystemContext$o) o3).A0(o15, i11);
                    if (o5 == null) { block = 40; continue; }
                case 34:
                    o9 = ((api.M7.TypeSystemContext$o) o3).p(o5);
                    o8 = api.M7.TypeSystemContext$t.INV;
                    if (o9 != o8) { block = 36; continue; }
                case 35:
                    block = 37; continue;
                case 36:
                    i5 = 0;
                    o5 = null;
                case 37:
                    if (o5 == null) { block = 40; continue; }
                case 38:
                    o5 = ((api.M7.TypeSystemContext$o) o3).H(o5);
                    if (o5 == null) { block = 40; continue; }
                case 39:
                    ((api.java.util.Collection) o13).add(o5);
                    i5 = 0;
                    o5 = null;
                    i8 = 1;
                    i9 = 10;
                    block = 32; continue;
                case 40:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Incorrect type: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o15);
                    o4 = ", subType: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ", superType: ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 41:
                    o5 = ((api.M7.TypeSystemContext$o) o3).Q(o13);
                    o5 = ((api.M7.TypeSystemContext$o) o3).t0(o5);
                    ((api.java.util.AbstractCollection) o4).add(o5);
                case 42:
                    i11 = i11 + 1;
                    i5 = 0;
                    o5 = null;
                    i8 = 1;
                    i9 = 10;
                    block = 24; continue;
                case 43:
                    if (i12 != 0) { block = 46; continue; }
                case 44:
                    o1 = api.I7.AbstractTypeChecker$f.a;
                    i1 = ((api.I7.AbstractTypeChecker$f) o1).q(o0, o4, o2);
                    if (i1 == 0) { block = 46; continue; }
                case 45:
                    i1 = 1;
                    return i1;
                case 46:
                    o1 = api.I7.AbstractTypeChecker$b$f$b.$allocate();
                    ((api.I7.AbstractTypeChecker$b$f$b) o1).$init(o7, o0, o3, o2);
                    i0 = ((api.I7.AbstractTypeChecker$g0) o0).q(o1);
                    return i0;
                case 47:
                    o1 = api.I7.AbstractTypeChecker$f.a;
                    o4 = api.n6.q.m0(o7);
                    o4 = bridge.Runtime.cast(o4, api.M7.TypeSystemContext$j.class);
                    o3 = ((api.M7.TypeSystemContext$o) o3).J(o4);
                    i0 = ((api.I7.AbstractTypeChecker$f) o1).q(o0, o3, o2);
                    return i0;
                case 48:
                    o2 = api.I7.AbstractTypeChecker$f.a;
                    i0 = ((api.I7.AbstractTypeChecker$f) o2).n(o0, o1);
                    return i0;
            }
        }
    }

    /** v(LM7/o;LM7/i;LM7/i;LM7/m;)Z */
    public static int v(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).c(arg2);
                    i0 = (arg2 instanceof api.M7.TypeSystemContext$d ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.M7.TypeSystemContext$d.class);
                    i0 = ((api.M7.TypeSystemContext$o) arg1).L(arg2);
                    if (i0 != 0) { block = 14; continue; }
                case 2:
                    o0 = ((api.M7.TypeSystemContext$o) arg1).k(arg2);
                    o0 = ((api.M7.TypeSystemContext$o) arg1).y(o0);
                    i0 = ((api.M7.TypeSystemContext$o) arg1).F(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 14; continue;
                case 4:
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).w(arg2);
                    o0 = api.M7.TypeSystemContext$b.FOR_SUBTYPING;
                    if (arg2 == o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).n(arg3);
                    iA3 = (arg2 instanceof api.M7.TypeSystemContext$s ? 1 : 0);
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.M7.TypeSystemContext$s.class);
                    block = 9; continue;
                case 8:
                    iA2 = 0;
                    arg2 = null;
                case 9:
                    if (arg2 != null) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    arg2 = ((api.M7.TypeSystemContext$o) arg1).n0(arg2);
                    if (arg2 == null) { block = 14; continue; }
                case 12:
                    iA1 = ((api.M7.TypeSystemContext$o) arg1).r(arg2, arg4);
                    iA2 = 1;
                    if (iA1 != iA2) { block = 14; continue; }
                case 13:
                    i1 = iA2;
                case 14:
                    return i1;
            }
        }
    }

    /** w(LI7/g0;Ljava/util/List;)Ljava/util/List; */
    public static Object w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 2;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.M7.TypeSystemContext$j.class);
                    o3 = ((api.M7.TypeSystemContext$o) arg1).J(o3);
                    i4 = ((api.M7.TypeSystemContext$o) arg1).v(o3);
                    i5 = 0;
                    o5 = null;
                case 5:
                    if (i5 >= i4) { block = 8; continue; }
                case 6:
                    o6 = ((api.M7.TypeSystemContext$o) arg1).K(o3, i5);
                    o6 = ((api.M7.TypeSystemContext$o) arg1).H(o6);
                    o6 = ((api.M7.TypeSystemContext$o) arg1).h0(o6);
                    if (o6 != null) { block = 3; continue; }
                case 7:
                    i5 = i5 + 1;
                    block = 5; continue;
                case 8:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 3; continue;
                case 9:
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    arg2 = o0;
                case 11:
                    return arg2;
            }
        }
    }
}
