package lowered.O7;

/** CapturedTypeApproximation.kt (O7.b) */
public final class b {

    /** a(LI7/G;)LO7/a; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = api.I7.D.b(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.I7.D.c(arg1);
                    o0 = api.O7.b.a(o0);
                    o1 = api.I7.D.d(arg1);
                    o1 = api.O7.b.a(o1);
                    o2 = api.O7.a.$allocate();
                    o3 = ((api.O7.a) o0).c();
                    o3 = bridge.Runtime.cast(o3, api.I7.KotlinType$G.class);
                    o3 = api.I7.D.c(o3);
                    o4 = ((api.O7.a) o1).c();
                    o4 = bridge.Runtime.cast(o4, api.I7.KotlinType$G.class);
                    o4 = api.I7.D.d(o4);
                    o3 = api.I7.KotlinTypeFactory$H.d(o3, o4);
                    o3 = api.I7.TypeWithEnhancement$v0.b(o3, arg1);
                    o0 = ((api.O7.a) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
                    o0 = api.I7.D.c(o0);
                    o1 = ((api.O7.a) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$G.class);
                    o1 = api.I7.D.d(o1);
                    o0 = api.I7.KotlinTypeFactory$H.d(o0, o1);
                    arg1 = api.I7.TypeWithEnhancement$v0.b(o0, arg1);
                    ((api.O7.a) o2).$init(o3, arg1);
                    return o2;
                case 2:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    i1 = api.v7.CapturedTypeConstructor$d.d(arg1);
                    o2 = "getNothingType(...)";
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.v7.b.class);
                    o0 = ((api.v7.b) o0).b();
                    o1 = ((api.I7.TypeProjection) o0).getType();
                    o3 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    o1 = api.O7.b.b(o1, arg1);
                    o3 = ((api.I7.TypeProjection) o0).a();
                    o4 = api.O7.CapturedTypeApproximation$a.a;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o4)[i3];
                    i4 = 2;
                    if (i3 == i4) { block = 7; continue; }
                case 4:
                    i4 = 3;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    o0 = api.O7.a.$allocate();
                    o3 = api.N7.TypeUtils.i(arg1);
                    o3 = ((api.O6.KotlinBuiltIns) o3).H();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o2);
                    arg1 = api.O7.b.b(o3, arg1);
                    ((api.O7.a) o0).$init(arg1, o1);
                    block = 8; continue;
                case 6:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Only nontrivial projections should have been captured, not: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.AssertionError) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.O7.a.$allocate();
                    arg1 = api.N7.TypeUtils.i(arg1);
                    arg1 = ((api.O6.KotlinBuiltIns) arg1).I();
                    o2 = "getNullableAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    ((api.O7.a) o0).$init(o1, arg1);
                case 8:
                    return o0;
                case 9:
                    o1 = ((api.I7.KotlinType$G) arg1).H0();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 27; continue; }
                case 10:
                    o1 = ((api.I7.KotlinType$G) arg1).H0();
                    i1 = ((api.java.util.List) o1).size();
                    o3 = ((api.I7.TypeConstructor) o0).getParameters();
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    block = 27; continue;
                case 12:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = ((api.I7.KotlinType$G) arg1).H0();
                    o0 = ((api.I7.TypeConstructor) o0).getParameters();
                    o5 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o5);
                    o0 = api.n6.q.h1(o4, o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.m6.Tuples$n.class);
                    o5 = ((api.m6.Tuples$n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.I7.TypeProjection.class);
                    o4 = ((api.m6.Tuples$n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.R6.TypeParameterDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o4 = api.O7.b.g(o5, o4);
                    i5 = ((api.I7.TypeProjection) o5).b();
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    ((api.java.util.ArrayList) o1).add(o4);
                    ((api.java.util.ArrayList) o3).add(o4);
                    block = 13; continue;
                case 16:
                    o4 = api.O7.b.d(o4);
                    o5 = ((api.O7.a) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.O7.CapturedTypeApproximation$c.class);
                    o4 = ((api.O7.a) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.O7.CapturedTypeApproximation$c.class);
                    ((api.java.util.ArrayList) o1).add(o5);
                    ((api.java.util.ArrayList) o3).add(o4);
                    block = 13; continue;
                case 17:
                    i0 = ((api.java.util.Collection) o1).isEmpty();
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    block = 23; continue;
                case 19:
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 20:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 23; continue; }
                case 21:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.O7.CapturedTypeApproximation$c.class);
                    i5 = ((api.O7.CapturedTypeApproximation$c) o5).d();
                    i6 = 1;
                    i5 = i5 ^ i6;
                    if (i5 == 0) { block = 20; continue; }
                case 22:
                    i4 = i6;
                case 23:
                    o0 = api.O7.a.$allocate();
                    if (i4 == 0) { block = 25; continue; }
                case 24:
                    o1 = api.N7.TypeUtils.i(arg1);
                    o1 = ((api.O6.KotlinBuiltIns) o1).H();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    block = 26; continue;
                case 25:
                    o1 = api.O7.b.e(arg1, o1);
                case 26:
                    arg1 = api.O7.b.e(arg1, o3);
                    ((api.O7.a) o0).$init(o1, arg1);
                    return o0;
                case 27:
                    o0 = api.O7.a.$allocate();
                    ((api.O7.a) o0).$init(arg1, arg1);
                    return o0;
            }
        }
    }

    /** b(LI7/G;LI7/G;)LI7/G; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.I7.KotlinType$G) arg2).K0();
        arg1 = api.I7.TypeUtils.q(arg1, iA1);
        arg2 = "makeNullableIfNeeded(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
        return arg1;
    }

    /** c(LI7/l0;Z)LI7/l0; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = ((api.I7.TypeProjection) arg1).b();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = ((api.I7.TypeProjection) arg1).getType();
                    o1 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.O7.CapturedTypeApproximation$b.e;
                    i1 = api.I7.TypeUtils.c(o0, o1);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    o1 = ((api.I7.TypeProjection) arg1).a();
                    o2 = "getProjectionKind(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = api.I7.Variance.OUT_VARIANCE;
                    if (o1 != o2) { block = 8; continue; }
                case 7:
                    arg1 = api.O7.b.a(o0);
                    oA1 = api.I7.TypeProjectionImpl.$allocate();
                    arg1 = ((api.O7.a) arg1).d();
                    arg1 = bridge.Runtime.cast(arg1, api.I7.KotlinType$G.class);
                    ((api.I7.TypeProjectionImpl) oA1).$init(o1, arg1);
                    return oA1;
                case 8:
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.O7.b.a(o0);
                    arg1 = ((api.O7.a) arg1).c();
                    arg1 = bridge.Runtime.cast(arg1, api.I7.KotlinType$G.class);
                    oA1 = api.I7.TypeProjectionImpl.$allocate();
                    ((api.I7.TypeProjectionImpl) oA1).$init(o1, arg1);
                    return oA1;
                case 10:
                    arg1 = api.O7.b.f(arg1);
                    return arg1;
            }
        }
    }

    /** d(LO7/c;)LO7/a; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.O7.CapturedTypeApproximation$c) arg1).a();
        o0 = api.O7.b.a(o0);
        o1 = ((api.O7.a) o0).a();
        o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$G.class);
        o0 = ((api.O7.a) o0).b();
        o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
        o2 = ((api.O7.CapturedTypeApproximation$c) arg1).b();
        o2 = api.O7.b.a(o2);
        o3 = ((api.O7.a) o2).a();
        o3 = bridge.Runtime.cast(o3, api.I7.KotlinType$G.class);
        o2 = ((api.O7.a) o2).b();
        o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$G.class);
        o4 = api.O7.a.$allocate();
        o5 = api.O7.CapturedTypeApproximation$c.$allocate();
        o6 = ((api.O7.CapturedTypeApproximation$c) arg1).c();
        ((api.O7.CapturedTypeApproximation$c) o5).$init(o6, o0, o3);
        o0 = api.O7.CapturedTypeApproximation$c.$allocate();
        arg1 = ((api.O7.CapturedTypeApproximation$c) arg1).c();
        ((api.O7.CapturedTypeApproximation$c) o0).$init(arg1, o1, o2);
        ((api.O7.a) o4).$init(o5, o0);
        return o4;
    }

    /** e(LI7/G;Ljava/util/List;)LI7/G; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.KotlinType$G) arg1).H0();
                    ((api.java.util.List) o0).size();
                    ((api.java.util.List) arg2).size();
                    o2 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.n6.q.x(arg2, i0);
                    ((api.java.util.ArrayList) o2).$init(i0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.O7.CapturedTypeApproximation$c.class);
                    o0 = api.O7.b.h(o0);
                    ((api.java.util.Collection) o2).add(o0);
                    block = 1; continue;
                case 3:
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    arg1 = api.I7.TypeSubstitution$p0.e(o1, o2, o3, o4, i5, o6);
                    return arg1;
            }
        }
    }

    /** f(LI7/l0;)LI7/l0; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O7.b$c.$allocate();
        ((api.O7.b$c) o0).$init();
        o0 = api.I7.TypeSubstitutor.g(o0);
        o1 = "create(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        arg1 = ((api.I7.TypeSubstitutor) o0).t(arg1);
        return arg1;
    }

    /** g(LI7/l0;LR6/g0;)LO7/c; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.TypeParameterDescriptor) arg2).m();
                    o0 = api.I7.TypeSubstitutor.c(o0, arg1);
                    o1 = api.O7.CapturedTypeApproximation$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    o2 = "getType(...)";
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.O7.CapturedTypeApproximation$c.$allocate();
                    o1 = api.y7.DescriptorUtils.j(arg2);
                    o1 = ((api.O6.KotlinBuiltIns) o1).H();
                    o3 = "getNothingType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    arg1 = ((api.I7.TypeProjection) arg1).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    ((api.O7.CapturedTypeApproximation$c) o0).$init(arg2, o1, arg1);
                    block = 7; continue;
                case 4:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o0 = api.O7.CapturedTypeApproximation$c.$allocate();
                    arg1 = ((api.I7.TypeProjection) arg1).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    o1 = api.y7.DescriptorUtils.j(arg2);
                    o1 = ((api.O6.KotlinBuiltIns) o1).I();
                    o2 = "getNullableAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    ((api.O7.CapturedTypeApproximation$c) o0).$init(arg2, arg1, o1);
                    block = 7; continue;
                case 6:
                    o0 = api.O7.CapturedTypeApproximation$c.$allocate();
                    o1 = ((api.I7.TypeProjection) arg1).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    arg1 = ((api.I7.TypeProjection) arg1).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    ((api.O7.CapturedTypeApproximation$c) o0).$init(arg2, o1, arg1);
                case 7:
                    return o0;
            }
        }
    }

    /** h(LO7/c;)LI7/l0; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.O7.CapturedTypeApproximation$c) arg1).d();
                    o0 = ((api.O7.CapturedTypeApproximation$c) arg1).a();
                    o1 = ((api.O7.CapturedTypeApproximation$c) arg1).b();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.O7.CapturedTypeApproximation$c) arg1).c();
                    o0 = ((api.R6.TypeParameterDescriptor) o0).m();
                    o1 = api.I7.Variance.IN_VARIANCE;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.O7.CapturedTypeApproximation$c) arg1).a();
                    i0 = api.O6.KotlinBuiltIns.n0(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.O7.CapturedTypeApproximation$c) arg1).c();
                    o0 = ((api.R6.TypeParameterDescriptor) o0).m();
                    if (o0 == o1) { block = 6; continue; }
                case 5:
                    o0 = api.I7.TypeProjectionImpl.$allocate();
                    o1 = api.I7.Variance.OUT_VARIANCE;
                    o1 = api.O7.b.i(arg1, o1);
                    arg1 = ((api.O7.CapturedTypeApproximation$c) arg1).b();
                    ((api.I7.TypeProjectionImpl) o0).$init(o1, arg1);
                    block = 10; continue;
                case 6:
                    o0 = ((api.O7.CapturedTypeApproximation$c) arg1).b();
                    i0 = api.O6.KotlinBuiltIns.p0(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.I7.TypeProjectionImpl.$allocate();
                    o1 = api.O7.b.i(arg1, o1);
                    arg1 = ((api.O7.CapturedTypeApproximation$c) arg1).a();
                    ((api.I7.TypeProjectionImpl) o0).$init(o1, arg1);
                    block = 10; continue;
                case 8:
                    o0 = api.I7.TypeProjectionImpl.$allocate();
                    o1 = api.I7.Variance.OUT_VARIANCE;
                    o1 = api.O7.b.i(arg1, o1);
                    arg1 = ((api.O7.CapturedTypeApproximation$c) arg1).b();
                    ((api.I7.TypeProjectionImpl) o0).$init(o1, arg1);
                    block = 10; continue;
                case 9:
                    o0 = api.I7.TypeProjectionImpl.$allocate();
                    arg1 = ((api.O7.CapturedTypeApproximation$c) arg1).a();
                    ((api.I7.TypeProjectionImpl) o0).$init(arg1);
                case 10:
                    return o0;
            }
        }
    }

    /** i(LO7/c;LI7/x0;)LI7/x0; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.O7.CapturedTypeApproximation$c) arg1).c();
                    arg1 = ((api.R6.TypeParameterDescriptor) arg1).m();
                    if (arg2 != arg1) { block = 2; continue; }
                case 1:
                    arg2 = api.I7.Variance.INVARIANT;
                case 2:
                    return arg2;
            }
        }
    }
}
