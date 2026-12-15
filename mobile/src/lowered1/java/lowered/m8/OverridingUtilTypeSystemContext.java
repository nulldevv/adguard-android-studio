package lowered.m8;

/** OverridingUtilTypeSystemContext.kt (m8.m) */
public final class OverridingUtilTypeSystemContext {
    /** Ljava/util/Map; */
    public Object a;
    /** LB8/e$a; */
    public Object b;
    /** LB8/g; */
    public Object c;
    /** LB8/f; */
    public Object d;
    /** Lkotlin/jvm/functions/Function2; */
    public Object e;

    /** <init>(Ljava/util/Map;LB8/e$a;LB8/g;LB8/f;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "equalityAxioms";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "kotlinTypePreparator";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m8.OverridingUtilTypeSystemContext) self).a = arg1;
        ((api.m8.OverridingUtilTypeSystemContext) self).b = arg2;
        ((api.m8.OverridingUtilTypeSystemContext) self).c = arg3;
        ((api.m8.OverridingUtilTypeSystemContext) self).d = arg4;
        ((api.m8.OverridingUtilTypeSystemContext) self).e = arg5;
        return;
    }

    /** G0(Lm8/m;)Lkotlin/jvm/functions/Function2; */
    public static Object G0(Object arg1) throws Throwable {
        arg1 = ((api.m8.OverridingUtilTypeSystemContext) arg1).e;
        return arg1;
    }

    /** A(LE8/l;)LE8/i; */
    public static Object A(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.u(self, arg1);
        return arg1;
    }

    /** A0(LE8/i;)Z */
    public static int A0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.J(self, arg1);
        return iA1;
    }

    /** B(LE8/i;)LE8/l; */
    public static Object B(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.i(self, arg1);
        return arg1;
    }

    /** B0(LE8/j;)LE8/e; */
    public static Object B0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.e(self, arg1);
        return arg1;
    }

    /** C(LE8/l;)LE8/t; */
    public static Object C(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.z(self, arg1);
        return arg1;
    }

    /** C0(LE8/i;)LE8/i; */
    public static Object C0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E8.TypeSystemContext$o) self).f(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = 1;
                    o0 = ((api.E8.TypeSystemContext$o) self).e(o0, i1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** D(LE8/m;)Ljava/util/Collection; */
    public static Object D(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.l0(self, arg1);
        return arg1;
    }

    /** D0(LE8/d;)Z */
    public static int D0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.T(self, arg1);
        return iA1;
    }

    /** E(LE8/m;)LG7/i; */
    public static Object E(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.r(self, arg1);
        return arg1;
    }

    /** E0(LE8/i;)Z */
    public static int E0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.Q(self, arg1);
        return iA1;
    }

    /** F(LE8/d;)LE8/b; */
    public static Object F(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.k(self, arg1);
        return arg1;
    }

    /** F0(LE8/j;LE8/b;)LE8/j; */
    public static Object F0(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.j(self, arg1, arg2);
        return arg1;
    }

    /** G(LE8/i;)Z */
    public static int G(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E8.TypeSystemContext$o) self).p0(arg1);
                    i0 = ((api.E8.TypeSystemContext$o) self).k(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.E8.TypeSystemContext$o) self).E0(arg1);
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

    /** H(LE8/j;)Z */
    public static int H(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.Y(self, arg1);
        return iA1;
    }

    /** H0(LA8/h0;LA8/h0;)Z */
    public static int H0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m8.OverridingUtilTypeSystemContext) self).b;
                    i0 = ((api.B8.KotlinTypeChecker$a) o0).a(arg1, arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.m8.OverridingUtilTypeSystemContext) self).a;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.A8.TypeConstructor.class);
                    o3 = ((api.m8.OverridingUtilTypeSystemContext) self).a;
                    o3 = ((api.java.util.Map) o3).get(arg2);
                    o3 = bridge.Runtime.cast(o3, api.A8.TypeConstructor.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg2);
                    if (iA2 != 0) { block = 10; continue; }
                case 6:
                    if (o3 == null) { block = 9; continue; }
                case 7:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o3, arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = i2;
                case 10:
                    return i1;
            }
        }
    }

    /** I(LE8/i;)LE8/j; */
    public static Object I(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E8.TypeSystemContext$o) self).w(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E8.TypeSystemContext$o) self).g(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.E8.TypeSystemContext$o) self).f(arg1);
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** I0(ZZ)LA8/g0; */
    public static Object I0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m8.OverridingUtilTypeSystemContext) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.m8.OverridingUtilTypeSystemContext) self).c;
                    o1 = ((api.m8.OverridingUtilTypeSystemContext) self).d;
                    oA1 = api.B8.ClassicTypeCheckerState.a(arg1, arg2, self, o1, o0);
                    return oA1;
                case 2:
                    o4 = ((api.m8.OverridingUtilTypeSystemContext) self).d;
                    o5 = ((api.m8.OverridingUtilTypeSystemContext) self).c;
                    o6 = api.m8.OverridingUtilTypeSystemContext$a.$allocate();
                    o0 = o6;
                    i1 = arg1;
                    i2 = arg2;
                    o3 = self;
                    ((api.m8.OverridingUtilTypeSystemContext$a) o0).$init(i1, i2, o3, o4, o5);
                    return o6;
            }
        }
    }

    /** J(LE8/i;)Z */
    public static int J(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.O(self, arg1);
        return iA1;
    }

    /** K(LE8/n;LE8/m;)Z */
    public static int K(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.C(self, arg1, arg2);
        return iA1;
    }

    /** L(LE8/j;)LA8/g0$c; */
    public static Object L(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.k0(self, arg1);
        return arg1;
    }

    /** M(LE8/j;)Ljava/util/Collection; */
    public static Object M(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.i0(self, arg1);
        return arg1;
    }

    /** N(LE8/m;I)LE8/n; */
    public static Object N(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.p(self, arg1, arg2);
        return arg1;
    }

    /** O(LE8/i;)Z */
    public static int O(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.E8.TypeSystemContext$o) self).f(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E8.TypeSystemContext$o) self).a(arg1);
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

    /** P(LE8/m;)Z */
    public static int P(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.M(self, arg1);
        return iA1;
    }

    /** Q(LE8/m;)I */
    public static int Q(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.h0(self, arg1);
        return iA1;
    }

    /** R(LE8/i;)Z */
    public static int R(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E8.TypeSystemContext$o) self).I(arg1);
                    i0 = ((api.E8.TypeSystemContext$o) self).n(o0);
                    arg1 = ((api.E8.TypeSystemContext$o) self).h(arg1);
                    iA1 = ((api.E8.TypeSystemContext$o) self).n(arg1);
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

    /** S(LE8/i;)Ljava/util/List; */
    public static Object S(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.n(self, arg1);
        return arg1;
    }

    /** T(LE8/m;)LG7/i; */
    public static Object T(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.s(self, arg1);
        return arg1;
    }

    /** U(Ljava/util/List;)LE8/i; */
    public static Object U(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.E(self, arg1);
        return arg1;
    }

    /** V(LE8/i;Li8/c;)Z */
    public static int V(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.B(self, arg1, arg2);
        return iA1;
    }

    /** W(LE8/l;)Z */
    public static int W(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.X(self, arg1);
        return iA1;
    }

    /** X(LE8/i;I)LE8/l; */
    public static Object X(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.m(self, arg1, arg2);
        return arg1;
    }

    /** Y(LE8/j;)Z */
    public static int Y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.E8.TypeSystemContext$o) self).c(arg1);
        iA1 = ((api.E8.TypeSystemContext$o) self).c0(arg1);
        return iA1;
    }

    /** Z(LE8/d;)Z */
    public static int Z(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.R(self, arg1);
        return iA1;
    }

    /** a(LE8/j;)LE8/d; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.d(self, arg1);
        return arg1;
    }

    /** a0(LE8/m;)Ljava/util/List; */
    public static Object a0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.q(self, arg1);
        return arg1;
    }

    /** b(LE8/g;)LE8/j; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.o0(self, arg1);
        return arg1;
    }

    /** b0(LE8/n;)LE8/i; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.t(self, arg1);
        return arg1;
    }

    /** c(LE8/j;)LE8/m; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.n0(self, arg1);
        return arg1;
    }

    /** c0(LE8/m;)Z */
    public static int c0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.L(self, arg1);
        return iA1;
    }

    /** d(LE8/j;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.V(self, arg1);
        return iA1;
    }

    /** d0(LE8/m;)Z */
    public static int d0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.H(self, arg1);
        return iA1;
    }

    /** e(LE8/j;Z)LE8/j; */
    public static Object e(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.q0(self, arg1, arg2);
        return arg1;
    }

    /** e0(LE8/i;)Z */
    public static int e0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.E8.TypeSystemContext$o) self).f(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E8.TypeSystemContext$o) self).B0(arg1);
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

    /** f(LE8/i;)LE8/j; */
    public static Object f(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.h(self, arg1);
        return arg1;
    }

    /** f0(LE8/d;)LE8/c; */
    public static Object f0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.m0(self, arg1);
        return arg1;
    }

    /** g(LE8/g;)LE8/j; */
    public static Object g(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.c0(self, arg1);
        return arg1;
    }

    /** g0(LE8/i;)Z */
    public static int g0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.E8.TypeSystemContext$o) self).w(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E8.TypeSystemContext$o) self).q0(arg1);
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

    /** h(LE8/i;)LE8/j; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E8.TypeSystemContext$o) self).w(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E8.TypeSystemContext$o) self).b(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.E8.TypeSystemContext$o) self).f(arg1);
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** h0(LE8/m;)Z */
    public static int h0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.K(self, arg1);
        return iA1;
    }

    /** i(LE8/m;)Li8/d; */
    public static Object i(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.o(self, arg1);
        return arg1;
    }

    /** i0(LE8/k;)I */
    public static int i0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.E8.TypeSystemContext$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.E8.TypeSystemContext$i.class);
                    iA1 = ((api.E8.TypeSystemContext$o) self).m0(arg1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.E8.a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.E8.a.class);
                    iA1 = ((api.E8.a) arg1).size();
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

    /** j(LE8/i;)LE8/i; */
    public static Object j(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.e0(self, arg1);
        return arg1;
    }

    /** j0(LE8/i;)Z */
    public static int j0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.U(self, arg1);
        return iA1;
    }

    /** k(LE8/m;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.P(self, arg1);
        return iA1;
    }

    /** k0(LE8/j;)LE8/k; */
    public static Object k0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.c(self, arg1);
        return arg1;
    }

    /** l(LE8/j;LE8/j;)LE8/i; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.l(self, arg1, arg2);
        return arg1;
    }

    /** l0(LE8/j;)Z */
    public static int l0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.Z(self, arg1);
        return iA1;
    }

    /** m(LE8/m;LE8/m;)Z */
    public static int m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c1";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "c2";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg1 instanceof api.A8.TypeConstructor ? 1 : 0);
                    o1 = "Failed requirement.";
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i0 = (arg2 instanceof api.A8.TypeConstructor ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 2:
                    i0 = api.B8.ClassicTypeSystemContext$a.a(self, arg1, arg2);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.TypeConstructor.class);
                    arg2 = bridge.Runtime.cast(arg2, api.A8.TypeConstructor.class);
                    iA1 = ((api.m8.OverridingUtilTypeSystemContext) self).H0(arg1, arg2);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m0(LE8/i;)I */
    public static int m0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.b(self, arg1);
        return iA1;
    }

    /** n(LE8/j;)Z */
    public static int n(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.N(self, arg1);
        return iA1;
    }

    /** n0(LE8/s;)LE8/n; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.v(self, arg1);
        return arg1;
    }

    /** o(LE8/j;LE8/j;)Z */
    public static int o(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.D(self, arg1, arg2);
        return iA1;
    }

    /** o0(LE8/j;I)LE8/l; */
    public static Object o0(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.E8.TypeSystemContext$o) self).m0(arg1);
                    if (arg2 >= i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.E8.TypeSystemContext$o) self).X(arg1, arg2);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** p(LE8/e;)LE8/j; */
    public static Object p(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.g0(self, arg1);
        return arg1;
    }

    /** p0(LE8/i;)LE8/m; */
    public static Object p0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E8.TypeSystemContext$o) self).f(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E8.TypeSystemContext$o) self).I(arg1);
                case 2:
                    arg1 = ((api.E8.TypeSystemContext$o) self).c(o0);
                    return arg1;
            }
        }
    }

    /** q(LE8/m;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.I(self, arg1);
        return iA1;
    }

    /** q0(LE8/g;)LE8/f; */
    public static Object q0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.f(self, arg1);
        return arg1;
    }

    /** r(LE8/j;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.S(self, arg1);
        return iA1;
    }

    /** r0(LE8/i;)Z */
    public static int r0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.E8.TypeSystemContext$j ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.E8.TypeSystemContext$j.class);
                    iA1 = ((api.E8.TypeSystemContext$o) self).n(arg1);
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

    /** s(LE8/i;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.a0(self, arg1);
        return iA1;
    }

    /** s0(LE8/m;)Z */
    public static int s0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.G(self, arg1);
        return iA1;
    }

    /** t(LE8/i;Z)LE8/i; */
    public static Object t(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.p0(self, arg1, arg2);
        return arg1;
    }

    /** t0(LE8/d;)LE8/i; */
    public static Object t0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.d0(self, arg1);
        return arg1;
    }

    /** u(LE8/k;I)LE8/l; */
    public static Object u(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.E8.TypeSystemContext$j ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.E8.TypeSystemContext$i.class);
                    arg1 = ((api.E8.TypeSystemContext$o) self).X(arg1, arg2);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.E8.a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.E8.a.class);
                    arg1 = ((api.java.util.AbstractList) arg1).get(arg2);
                    oA2 = "get(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.E8.TypeSystemContext$l.class);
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

    /** u0(LE8/j;)Z */
    public static int u0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.E8.TypeSystemContext$o) self).c(arg1);
        iA1 = ((api.E8.TypeSystemContext$o) self).s0(arg1);
        return iA1;
    }

    /** v(LE8/m;)Z */
    public static int v(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.F(self, arg1);
        return iA1;
    }

    /** v0(LE8/m;)Z */
    public static int v0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.B8.ClassicTypeSystemContext$a.b0(self, arg1);
        return iA1;
    }

    /** w(LE8/i;)LE8/g; */
    public static Object w(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.g(self, arg1);
        return arg1;
    }

    /** w0(LE8/n;)LE8/t; */
    public static Object w0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.A(self, arg1);
        return arg1;
    }

    /** x(LE8/n;)Ljava/util/List; */
    public static Object x(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.y(self, arg1);
        return arg1;
    }

    /** x0(LE8/j;)LE8/j; */
    public static Object x0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E8.TypeSystemContext$o) self).B0(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.E8.TypeSystemContext$o) self).p(o0);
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

    /** y(LE8/i;)LE8/i; */
    public static Object y(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.x(self, arg1);
        return arg1;
    }

    /** y0(LE8/m;)LE8/n; */
    public static Object y0(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.w(self, arg1);
        return arg1;
    }

    /** z(LE8/c;)LE8/l; */
    public static Object z(Object self, Object arg1) throws Throwable {
        arg1 = api.B8.ClassicTypeSystemContext$a.j0(self, arg1);
        return arg1;
    }

    /** z0(LE8/j;LE8/m;)Ljava/util/List; */
    public static Object z0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "constructor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }
}
