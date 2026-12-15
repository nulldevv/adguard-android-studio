package lowered.G8;

/** CapturedTypeApproximation.kt (G8.b) */
public final class b {

    /** a(LA8/G;)LG8/a; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.A8.D.b(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.A8.D.c(arg1);
                    o0 = api.G8.b.a(o0);
                    o1 = api.A8.D.d(arg1);
                    o1 = api.G8.b.a(o1);
                    o2 = api.G8.a.$allocate();
                    o3 = ((api.G8.a) o0).c();
                    o3 = bridge.Runtime.cast(o3, api.A8.KotlinType$G.class);
                    o3 = api.A8.D.c(o3);
                    o4 = ((api.G8.a) o1).c();
                    o4 = bridge.Runtime.cast(o4, api.A8.KotlinType$G.class);
                    o4 = api.A8.D.d(o4);
                    o3 = api.A8.KotlinTypeFactory$H.d(o3, o4);
                    o3 = api.A8.TypeWithEnhancement$v0.b(o3, arg1);
                    o0 = ((api.G8.a) o0).d();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
                    o0 = api.A8.D.c(o0);
                    o1 = ((api.G8.a) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$G.class);
                    o1 = api.A8.D.d(o1);
                    o0 = api.A8.KotlinTypeFactory$H.d(o0, o1);
                    arg1 = api.A8.TypeWithEnhancement$v0.b(o0, arg1);
                    ((api.G8.a) o2).$init(o3, arg1);
                    return o2;
                case 2:
                    o0 = ((api.A8.KotlinType$G) arg1).J0();
                    i1 = api.n8.CapturedTypeConstructor$d.d(arg1);
                    o2 = "getNothingType(...)";
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.n8.b.class);
                    o0 = ((api.n8.b) o0).b();
                    o1 = ((api.A8.TypeProjection) o0).getType();
                    o3 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o1 = api.G8.b.b(o1, arg1);
                    o3 = ((api.A8.TypeProjection) o0).a();
                    o4 = api.G8.CapturedTypeApproximation$a.a;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o4)[i3];
                    i4 = 2;
                    if (i3 == i4) { block = 7; continue; }
                case 4:
                    i4 = 3;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    o0 = api.G8.a.$allocate();
                    o3 = api.F8.TypeUtils.i(arg1);
                    o3 = ((api.G7.KotlinBuiltIns) o3).H();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    arg1 = api.G8.b.b(o3, arg1);
                    ((api.G8.a) o0).$init(arg1, o1);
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
                    o0 = api.G8.a.$allocate();
                    arg1 = api.F8.TypeUtils.i(arg1);
                    arg1 = ((api.G7.KotlinBuiltIns) arg1).I();
                    o2 = "getNullableAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    ((api.G8.a) o0).$init(o1, arg1);
                case 8:
                    return o0;
                case 9:
                    o1 = ((api.A8.KotlinType$G) arg1).H0();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 27; continue; }
                case 10:
                    o1 = ((api.A8.KotlinType$G) arg1).H0();
                    i1 = ((api.java.util.List) o1).size();
                    o3 = ((api.A8.TypeConstructor) o0).getParameters();
                    i3 = ((api.java.util.List) o3).size();
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    block = 27; continue;
                case 12:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = ((api.A8.KotlinType$G) arg1).H0();
                    o0 = ((api.A8.TypeConstructor) o0).getParameters();
                    o5 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o5);
                    o0 = api.f7.q.h1(o4, o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.A8.TypeProjection.class);
                    o4 = ((api.e7.Tuples$n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.J7.TypeParameterDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o4 = api.G8.b.g(o5, o4);
                    i5 = ((api.A8.TypeProjection) o5).b();
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    ((api.java.util.ArrayList) o1).add(o4);
                    ((api.java.util.ArrayList) o3).add(o4);
                    block = 13; continue;
                case 16:
                    o4 = api.G8.b.d(o4);
                    o5 = ((api.G8.a) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.G8.CapturedTypeApproximation$c.class);
                    o4 = ((api.G8.a) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.G8.CapturedTypeApproximation$c.class);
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
                    o5 = bridge.Runtime.cast(o5, api.G8.CapturedTypeApproximation$c.class);
                    i5 = ((api.G8.CapturedTypeApproximation$c) o5).d();
                    i6 = 1;
                    i5 = i5 ^ i6;
                    if (i5 == 0) { block = 20; continue; }
                case 22:
                    i4 = i6;
                case 23:
                    o0 = api.G8.a.$allocate();
                    if (i4 == 0) { block = 25; continue; }
                case 24:
                    o1 = api.F8.TypeUtils.i(arg1);
                    o1 = ((api.G7.KotlinBuiltIns) o1).H();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 26; continue;
                case 25:
                    o1 = api.G8.b.e(arg1, o1);
                case 26:
                    arg1 = api.G8.b.e(arg1, o3);
                    ((api.G8.a) o0).$init(o1, arg1);
                    return o0;
                case 27:
                    o0 = api.G8.a.$allocate();
                    ((api.G8.a) o0).$init(arg1, arg1);
                    return o0;
            }
        }
    }

    /** b(LA8/G;LA8/G;)LA8/G; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.A8.KotlinType$G) arg2).K0();
        arg1 = api.A8.TypeUtils.q(arg1, iA1);
        arg2 = "makeNullableIfNeeded(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        return arg1;
    }

    /** c(LA8/l0;Z)LA8/l0; */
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
                    i0 = ((api.A8.TypeProjection) arg1).b();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = ((api.A8.TypeProjection) arg1).getType();
                    o1 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.G8.CapturedTypeApproximation$b.e;
                    i1 = api.A8.TypeUtils.c(o0, o1);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    o1 = ((api.A8.TypeProjection) arg1).a();
                    o2 = "getProjectionKind(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.A8.Variance.OUT_VARIANCE;
                    if (o1 != o2) { block = 8; continue; }
                case 7:
                    arg1 = api.G8.b.a(o0);
                    oA1 = api.A8.TypeProjectionImpl.$allocate();
                    arg1 = ((api.G8.a) arg1).d();
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$G.class);
                    ((api.A8.TypeProjectionImpl) oA1).$init(o1, arg1);
                    return oA1;
                case 8:
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.G8.b.a(o0);
                    arg1 = ((api.G8.a) arg1).c();
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$G.class);
                    oA1 = api.A8.TypeProjectionImpl.$allocate();
                    ((api.A8.TypeProjectionImpl) oA1).$init(o1, arg1);
                    return oA1;
                case 10:
                    arg1 = api.G8.b.f(arg1);
                    return arg1;
            }
        }
    }

    /** d(LG8/c;)LG8/a; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.G8.CapturedTypeApproximation$c) arg1).a();
        o0 = api.G8.b.a(o0);
        o1 = ((api.G8.a) o0).a();
        o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$G.class);
        o0 = ((api.G8.a) o0).b();
        o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
        o2 = ((api.G8.CapturedTypeApproximation$c) arg1).b();
        o2 = api.G8.b.a(o2);
        o3 = ((api.G8.a) o2).a();
        o3 = bridge.Runtime.cast(o3, api.A8.KotlinType$G.class);
        o2 = ((api.G8.a) o2).b();
        o2 = bridge.Runtime.cast(o2, api.A8.KotlinType$G.class);
        o4 = api.G8.a.$allocate();
        o5 = api.G8.CapturedTypeApproximation$c.$allocate();
        o6 = ((api.G8.CapturedTypeApproximation$c) arg1).c();
        ((api.G8.CapturedTypeApproximation$c) o5).$init(o6, o0, o3);
        o0 = api.G8.CapturedTypeApproximation$c.$allocate();
        arg1 = ((api.G8.CapturedTypeApproximation$c) arg1).c();
        ((api.G8.CapturedTypeApproximation$c) o0).$init(arg1, o1, o2);
        ((api.G8.a) o4).$init(o5, o0);
        return o4;
    }

    /** e(LA8/G;Ljava/util/List;)LA8/G; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.KotlinType$G) arg1).H0();
                    ((api.java.util.List) o0).size();
                    ((api.java.util.List) arg2).size();
                    o2 = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.f7.q.x(arg2, i0);
                    ((api.java.util.ArrayList) o2).$init(i0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.G8.CapturedTypeApproximation$c.class);
                    o0 = api.G8.b.h(o0);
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
                    arg1 = api.A8.TypeSubstitution$p0.e(o1, o2, o3, o4, i5, o6);
                    return arg1;
            }
        }
    }

    /** f(LA8/l0;)LA8/l0; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G8.b$c.$allocate();
        ((api.G8.b$c) o0).$init();
        o0 = api.A8.TypeSubstitutor.g(o0);
        o1 = "create(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        arg1 = ((api.A8.TypeSubstitutor) o0).t(arg1);
        return arg1;
    }

    /** g(LA8/l0;LJ7/g0;)LG8/c; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J7.TypeParameterDescriptor) arg2).n();
                    o0 = api.A8.TypeSubstitutor.c(o0, arg1);
                    o1 = api.G8.CapturedTypeApproximation$a.a;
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
                    o0 = api.G8.CapturedTypeApproximation$c.$allocate();
                    o1 = api.q8.DescriptorUtils.j(arg2);
                    o1 = ((api.G7.KotlinBuiltIns) o1).H();
                    o3 = "getNothingType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    arg1 = ((api.A8.TypeProjection) arg1).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    ((api.G8.CapturedTypeApproximation$c) o0).$init(arg2, o1, arg1);
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    o0 = api.G8.CapturedTypeApproximation$c.$allocate();
                    arg1 = ((api.A8.TypeProjection) arg1).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    o1 = api.q8.DescriptorUtils.j(arg2);
                    o1 = ((api.G7.KotlinBuiltIns) o1).I();
                    o2 = "getNullableAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.G8.CapturedTypeApproximation$c) o0).$init(arg2, arg1, o1);
                    block = 7; continue;
                case 6:
                    o0 = api.G8.CapturedTypeApproximation$c.$allocate();
                    o1 = ((api.A8.TypeProjection) arg1).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    arg1 = ((api.A8.TypeProjection) arg1).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    ((api.G8.CapturedTypeApproximation$c) o0).$init(arg2, o1, arg1);
                case 7:
                    return o0;
            }
        }
    }

    /** h(LG8/c;)LA8/l0; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.G8.CapturedTypeApproximation$c) arg1).d();
                    o0 = ((api.G8.CapturedTypeApproximation$c) arg1).a();
                    o1 = ((api.G8.CapturedTypeApproximation$c) arg1).b();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.G8.CapturedTypeApproximation$c) arg1).c();
                    o0 = ((api.J7.TypeParameterDescriptor) o0).n();
                    o1 = api.A8.Variance.IN_VARIANCE;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.G8.CapturedTypeApproximation$c) arg1).a();
                    i0 = api.G7.KotlinBuiltIns.n0(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.G8.CapturedTypeApproximation$c) arg1).c();
                    o0 = ((api.J7.TypeParameterDescriptor) o0).n();
                    if (o0 == o1) { block = 6; continue; }
                case 5:
                    o0 = api.A8.TypeProjectionImpl.$allocate();
                    o1 = api.A8.Variance.OUT_VARIANCE;
                    o1 = api.G8.b.i(arg1, o1);
                    arg1 = ((api.G8.CapturedTypeApproximation$c) arg1).b();
                    ((api.A8.TypeProjectionImpl) o0).$init(o1, arg1);
                    block = 10; continue;
                case 6:
                    o0 = ((api.G8.CapturedTypeApproximation$c) arg1).b();
                    i0 = api.G7.KotlinBuiltIns.p0(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.A8.TypeProjectionImpl.$allocate();
                    o1 = api.G8.b.i(arg1, o1);
                    arg1 = ((api.G8.CapturedTypeApproximation$c) arg1).a();
                    ((api.A8.TypeProjectionImpl) o0).$init(o1, arg1);
                    block = 10; continue;
                case 8:
                    o0 = api.A8.TypeProjectionImpl.$allocate();
                    o1 = api.A8.Variance.OUT_VARIANCE;
                    o1 = api.G8.b.i(arg1, o1);
                    arg1 = ((api.G8.CapturedTypeApproximation$c) arg1).b();
                    ((api.A8.TypeProjectionImpl) o0).$init(o1, arg1);
                    block = 10; continue;
                case 9:
                    o0 = api.A8.TypeProjectionImpl.$allocate();
                    arg1 = ((api.G8.CapturedTypeApproximation$c) arg1).a();
                    ((api.A8.TypeProjectionImpl) o0).$init(arg1);
                case 10:
                    return o0;
            }
        }
    }

    /** i(LG8/c;LA8/x0;)LA8/x0; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.G8.CapturedTypeApproximation$c) arg1).c();
                    arg1 = ((api.J7.TypeParameterDescriptor) arg1).n();
                    if (arg2 != arg1) { block = 2; continue; }
                case 1:
                    arg2 = api.A8.Variance.INVARIANT;
                case 2:
                    return arg2;
            }
        }
    }
}
