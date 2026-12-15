package lowered.J7;

/** NewKotlinTypeChecker.kt (J7.q) */
public final class NewKotlinTypeChecker$q {
    /** LJ7/q; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.J7.NewKotlinTypeChecker$q.$allocate();
        ((api.J7.NewKotlinTypeChecker$q) o0).$init();
        api.J7.NewKotlinTypeChecker$q.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** A(LM7/i;)Z */
    public static int A(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.O(self, arg1);
        return iA1;
    }

    /** A0(LM7/j;I)LM7/l; */
    public static Object A0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.M7.TypeSystemContext$o) self).W(arg1);
                    if (arg2 >= i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.M7.TypeSystemContext$o) self).q(arg1, arg2);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** B(LM7/m;)LM7/n; */
    public static Object B(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.w(self, arg1);
        return arg1;
    }

    /** B0(LM7/m;)Ljava/util/Collection; */
    public static Object B0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.l0(self, arg1);
        return arg1;
    }

    /** C(LM7/m;)Z */
    public static int C(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.H(self, arg1);
        return iA1;
    }

    /** C0(LM7/m;)Lq7/d; */
    public static Object C0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.o(self, arg1);
        return arg1;
    }

    /** D(LM7/i;)LM7/j; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.M7.TypeSystemContext$o) self).h0(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.M7.TypeSystemContext$o) self).a(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.M7.TypeSystemContext$o) self).c(arg1);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** D0(LM7/j;)LI7/g0$c; */
    public static Object D0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.k0(self, arg1);
        return arg1;
    }

    /** E(LM7/i;)Z */
    public static int E(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.a0(self, arg1);
        return iA1;
    }

    /** E0(LM7/d;)LM7/i; */
    public static Object E0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.d0(self, arg1);
        return arg1;
    }

    /** F(LM7/l;)Z */
    public static int F(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.X(self, arg1);
        return iA1;
    }

    /** F0(LM7/i;)Z */
    public static int F0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.M7.TypeSystemContext$o) self).c(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.M7.TypeSystemContext$o) self).d(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** G(LM7/g;)LM7/f; */
    public static Object G(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.f(self, arg1);
        return arg1;
    }

    /** G0(ZZ)LI7/g0; */
    public static Object G0(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = api.J7.ClassicTypeSystemContext$a.f0(self, arg1, arg2);
        return oA1;
    }

    /** H(LM7/l;)LM7/i; */
    public static Object H(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.u(self, arg1);
        return arg1;
    }

    /** I(LM7/j;)Z */
    public static int I(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.S(self, arg1);
        return iA1;
    }

    /** J(LM7/j;)LM7/k; */
    public static Object J(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.c(self, arg1);
        return arg1;
    }

    /** K(LM7/k;I)LM7/l; */
    public static Object K(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.M7.TypeSystemContext$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.M7.TypeSystemContext$i.class);
                    arg1 = ((api.M7.TypeSystemContext$o) self).q(arg1, arg2);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.M7.a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.M7.a.class);
                    arg1 = ((api.java.util.AbstractList) arg1).get(arg2);
                    oA2 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.M7.TypeSystemContext$l.class);
                case 4:
                    return arg1;
                case 5:
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "unknown type argument list type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.Reflection.b(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(arg1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** L(LM7/d;)Z */
    public static int L(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.R(self, arg1);
        return iA1;
    }

    /** M(LM7/i;Z)LM7/i; */
    public static Object M(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.p0(self, arg1, arg2);
        return arg1;
    }

    /** N(LM7/i;)LM7/i; */
    public static Object N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.M7.TypeSystemContext$o) self).c(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = 1;
                    o0 = ((api.M7.TypeSystemContext$o) self).g(o0, i1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** O(LM7/i;)LM7/i; */
    public static Object O(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.x(self, arg1);
        return arg1;
    }

    /** P(LM7/i;)Z */
    public static int P(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.J(self, arg1);
        return iA1;
    }

    /** Q(Ljava/util/List;)LM7/i; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.E(self, arg1);
        return arg1;
    }

    /** R(LM7/j;)LM7/e; */
    public static Object R(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.e(self, arg1);
        return arg1;
    }

    /** S(LM7/i;Lq7/c;)Z */
    public static int S(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.B(self, arg1, arg2);
        return iA1;
    }

    /** T(LM7/j;LM7/b;)LM7/j; */
    public static Object T(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.j(self, arg1, arg2);
        return arg1;
    }

    /** U(LM7/i;)LM7/i; */
    public static Object U(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.e0(self, arg1);
        return arg1;
    }

    /** V(LM7/j;)LM7/j; */
    public static Object V(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.M7.TypeSystemContext$o) self).R(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.M7.TypeSystemContext$o) self).l0(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = o0;
                case 4:
                    return arg1;
            }
        }
    }

    /** W(LM7/i;)I */
    public static int W(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.b(self, arg1);
        return iA1;
    }

    /** X(LM7/j;LM7/j;)Z */
    public static int X(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.D(self, arg1, arg2);
        return iA1;
    }

    /** Y(LM7/m;)Z */
    public static int Y(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.G(self, arg1);
        return iA1;
    }

    /** Z(LM7/j;LM7/j;)LM7/i; */
    public static Object Z(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.l(self, arg1, arg2);
        return arg1;
    }

    /** a(LM7/g;)LM7/j; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.o0(self, arg1);
        return arg1;
    }

    /** a0(LM7/m;I)LM7/n; */
    public static Object a0(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.p(self, arg1, arg2);
        return arg1;
    }

    /** b(LM7/g;)LM7/j; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.c0(self, arg1);
        return arg1;
    }

    /** b0(LM7/i;)Z */
    public static int b0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.M7.TypeSystemContext$o) self).o(arg1);
                    i0 = ((api.M7.TypeSystemContext$o) self).k0(o0);
                    arg1 = ((api.M7.TypeSystemContext$o) self).D(arg1);
                    iA1 = ((api.M7.TypeSystemContext$o) self).k0(arg1);
                    if (i0 == iA1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** c(LM7/i;)LM7/j; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.h(self, arg1);
        return arg1;
    }

    /** c0(LM7/i;)Z */
    public static int c0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.Q(self, arg1);
        return iA1;
    }

    /** d(LM7/j;)LM7/d; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.d(self, arg1);
        return arg1;
    }

    /** d0(LM7/n;)LM7/i; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.t(self, arg1);
        return arg1;
    }

    /** e(LM7/j;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.V(self, arg1);
        return iA1;
    }

    /** e0(LM7/m;)Z */
    public static int e0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.K(self, arg1);
        return iA1;
    }

    /** f(LM7/j;)LM7/m; */
    public static Object f(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.n0(self, arg1);
        return arg1;
    }

    /** f0(LM7/m;)Ljava/util/List; */
    public static Object f0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.q(self, arg1);
        return arg1;
    }

    /** g(LM7/j;Z)LM7/j; */
    public static Object g(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.q0(self, arg1, arg2);
        return arg1;
    }

    /** g0(LM7/i;)Z */
    public static int g0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.M7.TypeSystemContext$o) self).c(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.M7.TypeSystemContext$o) self).R(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** h(LM7/m;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.L(self, arg1);
        return iA1;
    }

    /** h0(LM7/i;)LM7/g; */
    public static Object h0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.g(self, arg1);
        return arg1;
    }

    /** i(LM7/j;)Z */
    public static int i(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.Y(self, arg1);
        return iA1;
    }

    /** i0(LM7/m;)LO6/i; */
    public static Object i0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.s(self, arg1);
        return arg1;
    }

    /** j(LM7/i;)Z */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.M7.TypeSystemContext$o) self).n(arg1);
                    i0 = ((api.M7.TypeSystemContext$o) self).t(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.M7.TypeSystemContext$o) self).c0(arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** j0(LM7/j;)Z */
    public static int j0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.M7.TypeSystemContext$o) self).f(arg1);
        iA1 = ((api.M7.TypeSystemContext$o) self).Y(arg1);
        return iA1;
    }

    /** k(LM7/d;)LM7/c; */
    public static Object k(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.m0(self, arg1);
        return arg1;
    }

    /** k0(LM7/j;)Z */
    public static int k0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.N(self, arg1);
        return iA1;
    }

    /** l(LM7/m;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.I(self, arg1);
        return iA1;
    }

    /** l0(LM7/e;)LM7/j; */
    public static Object l0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.g0(self, arg1);
        return arg1;
    }

    /** m(LM7/i;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.M7.TypeSystemContext$j ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.M7.TypeSystemContext$j.class);
                    iA1 = ((api.M7.TypeSystemContext$o) self).k0(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** m0(LM7/i;)Z */
    public static int m0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.M7.TypeSystemContext$o) self).h0(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.M7.TypeSystemContext$o) self).G(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** n(LM7/i;)LM7/m; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.M7.TypeSystemContext$o) self).c(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.M7.TypeSystemContext$o) self).o(arg1);
                case 2:
                    arg1 = ((api.M7.TypeSystemContext$o) self).f(o0);
                    return arg1;
            }
        }
    }

    /** n0(LM7/s;)LM7/n; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.v(self, arg1);
        return arg1;
    }

    /** o(LM7/i;)LM7/j; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.M7.TypeSystemContext$o) self).h0(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.M7.TypeSystemContext$o) self).b(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.M7.TypeSystemContext$o) self).c(arg1);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** o0(LM7/m;)LO6/i; */
    public static Object o0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.r(self, arg1);
        return arg1;
    }

    /** p(LM7/l;)LM7/t; */
    public static Object p(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.z(self, arg1);
        return arg1;
    }

    /** p0(LM7/m;)Z */
    public static int p0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.b0(self, arg1);
        return iA1;
    }

    /** q(LM7/i;I)LM7/l; */
    public static Object q(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.m(self, arg1, arg2);
        return arg1;
    }

    /** q0(LM7/m;)I */
    public static int q0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.h0(self, arg1);
        return iA1;
    }

    /** r(LM7/n;LM7/m;)Z */
    public static int r(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.C(self, arg1, arg2);
        return iA1;
    }

    /** r0(LM7/d;)Z */
    public static int r0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.T(self, arg1);
        return iA1;
    }

    /** s(LM7/m;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.F(self, arg1);
        return iA1;
    }

    /** s0(LM7/i;)Z */
    public static int s0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.U(self, arg1);
        return iA1;
    }

    /** t(LM7/m;)Z */
    public static int t(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.P(self, arg1);
        return iA1;
    }

    /** t0(LM7/i;)LM7/l; */
    public static Object t0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.i(self, arg1);
        return arg1;
    }

    /** u(LM7/n;)Ljava/util/List; */
    public static Object u(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.y(self, arg1);
        return arg1;
    }

    /** u0(LM7/m;)Z */
    public static int u0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.M(self, arg1);
        return iA1;
    }

    /** v(LM7/k;)I */
    public static int v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.M7.TypeSystemContext$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.M7.TypeSystemContext$i.class);
                    iA1 = ((api.M7.TypeSystemContext$o) self).W(arg1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.M7.a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.M7.a.class);
                    iA1 = ((api.M7.a) arg1).size();
                case 4:
                    return iA1;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "unknown type argument list type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.Reflection.b(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** v0(LM7/i;)Ljava/util/List; */
    public static Object v0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.n(self, arg1);
        return arg1;
    }

    /** w(LM7/d;)LM7/b; */
    public static Object w(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.k(self, arg1);
        return arg1;
    }

    /** w0(LM7/j;LM7/m;)Ljava/util/List; */
    public static Object w0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "constructor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** x(LM7/n;)LM7/t; */
    public static Object x(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.A(self, arg1);
        return arg1;
    }

    /** x0(LM7/j;)Z */
    public static int x0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.M7.TypeSystemContext$o) self).f(arg1);
        iA1 = ((api.M7.TypeSystemContext$o) self).h(arg1);
        return iA1;
    }

    /** y(LM7/c;)LM7/l; */
    public static Object y(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.j0(self, arg1);
        return arg1;
    }

    /** y0(LM7/j;)Ljava/util/Collection; */
    public static Object y0(Object self, Object arg1) throws Throwable {
        arg1 = api.J7.ClassicTypeSystemContext$a.i0(self, arg1);
        return arg1;
    }

    /** z(LM7/j;)Z */
    public static int z(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.Z(self, arg1);
        return iA1;
    }

    /** z0(LM7/m;LM7/m;)Z */
    public static int z0(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = api.J7.ClassicTypeSystemContext$a.a(self, arg1, arg2);
        return iA1;
    }
}
