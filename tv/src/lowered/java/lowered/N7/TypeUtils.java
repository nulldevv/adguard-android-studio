package lowered.N7;

/** TypeUtils.kt (N7.a) */
public final class TypeUtils {

    /** a(LI7/G;)LI7/l0; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.I7.TypeProjectionImpl.$allocate();
        ((api.I7.TypeProjectionImpl) o0).$init(arg1);
        return o0;
    }

    /** b(LI7/G;Lkotlin/jvm/functions/Function1;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        iA0 = api.I7.TypeUtils.c(arg1, arg2);
        return iA0;
    }

    /** c(LI7/G;LI7/h0;Ljava/util/Set;)Z */
    public static int c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i2 = (o0 instanceof api.R6.ClassifierDescriptorWithTypeParameters ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassifierDescriptorWithTypeParameters.class);
                    block = 5; continue;
                case 4:
                    o0 = o3;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.R6.ClassifierDescriptorWithTypeParameters) o0).t();
                    block = 8; continue;
                case 7:
                    o0 = o3;
                case 8:
                    arg1 = ((api.I7.KotlinType$G) arg1).H0();
                    arg1 = api.n6.q.g1(arg1);
                    i2 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.Collection.class);
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    i1 = i4;
                    block = 23; continue;
                case 11:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.n6.IndexedValue.class);
                    i5 = ((api.n6.IndexedValue) o2).a();
                    o2 = ((api.n6.IndexedValue) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.I7.TypeProjection.class);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o5 = api.n6.q.p0(o0, i5);
                    o5 = bridge.Runtime.cast(o5, api.R6.TypeParameterDescriptor.class);
                    block = 16; continue;
                case 15:
                    o5 = o3;
                case 16:
                    if (o5 == null) { block = 20; continue; }
                case 17:
                    if (arg3 == null) { block = 20; continue; }
                case 18:
                    i5 = ((api.java.util.Set) arg3).contains(o5);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    block = 12; continue;
                case 20:
                    i5 = ((api.I7.TypeProjection) o2).b();
                    if (i5 == 0) { block = 22; continue; }
                case 21:
                    block = 12; continue;
                case 22:
                    o2 = ((api.I7.TypeProjection) o2).getType();
                    o5 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o5);
                    i2 = api.N7.TypeUtils.c(o2, arg2, arg3);
                    if (i2 == 0) { block = 12; continue; }
                case 23:
                    return i1;
            }
        }
    }

    /** d(LI7/G;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.N7.TypeUtils$a.e;
        iA0 = api.N7.TypeUtils.b(arg1, o0);
        return iA0;
    }

    /** e(LI7/G;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.N7.TypeUtils$b.e;
        iA0 = api.I7.TypeUtils.c(arg1, o0);
        return iA0;
    }

    /** f(LI7/G;LI7/x0;LR6/g0;)LI7/l0; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "projectionKind";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.I7.TypeProjectionImpl.$allocate();
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.R6.TypeParameterDescriptor) arg3).m();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    if (arg3 != arg2) { block = 5; continue; }
                case 4:
                    arg2 = api.I7.Variance.INVARIANT;
                case 5:
                    ((api.I7.TypeProjectionImpl) o0).$init(arg2, arg1);
                    return o0;
            }
        }
    }

    /** g(LI7/G;Ljava/util/Set;)Ljava/util/Set; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        api.N7.TypeUtils.h(arg1, arg1, o0, arg2);
        return o0;
    }

    /** h(LI7/G;LI7/G;Ljava/util/Set;Ljava/util/Set;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i1 = (o0 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    o1 = ((api.I7.KotlinType$G) arg2).J0();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o1);
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    ((api.java.util.Collection) arg3).add(o0);
                    block = 28; continue;
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.R6.TypeParameterDescriptor.class);
                    arg1 = ((api.R6.TypeParameterDescriptor) o0).getUpperBounds();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 28; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    api.N7.TypeUtils.h(o0, arg2, arg3, arg4);
                    block = 4; continue;
                case 6:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i1 = (o0 instanceof api.R6.ClassifierDescriptorWithTypeParameters ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassifierDescriptorWithTypeParameters.class);
                    block = 9; continue;
                case 8:
                    o0 = o2;
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.R6.ClassifierDescriptorWithTypeParameters) o0).t();
                    block = 12; continue;
                case 11:
                    o0 = o2;
                case 12:
                    arg1 = ((api.I7.KotlinType$G) arg1).H0();
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 13:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 28; continue; }
                case 14:
                    i3 = i1 + 1;
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.I7.TypeProjection.class);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = api.n6.q.p0(o0, i1);
                    o1 = bridge.Runtime.cast(o1, api.R6.TypeParameterDescriptor.class);
                    block = 17; continue;
                case 16:
                    o1 = o2;
                case 17:
                    if (o1 == null) { block = 21; continue; }
                case 18:
                    if (arg4 == null) { block = 21; continue; }
                case 19:
                    i1 = ((api.java.util.Set) arg4).contains(o1);
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    block = 27; continue;
                case 21:
                    i1 = ((api.I7.TypeProjection) o4).b();
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    block = 27; continue;
                case 23:
                    o1 = ((api.I7.TypeProjection) o4).getType();
                    o1 = ((api.I7.KotlinType$G) o1).J0();
                    o1 = ((api.I7.TypeConstructor) o1).q();
                    i1 = api.n6.q.b0(arg3, o1);
                    if (i1 != 0) { block = 27; continue; }
                case 24:
                    o1 = ((api.I7.TypeProjection) o4).getType();
                    o1 = ((api.I7.KotlinType$G) o1).J0();
                    o5 = ((api.I7.KotlinType$G) arg2).J0();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o5);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    o1 = ((api.I7.TypeProjection) o4).getType();
                    o4 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    api.N7.TypeUtils.h(o1, arg2, arg3, arg4);
                case 27:
                    i1 = i3;
                    block = 13; continue;
                case 28:
                    return;
            }
        }
    }

    /** i(LI7/G;)LO6/h; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.I7.KotlinType$G) arg1).J0();
        arg1 = ((api.I7.TypeConstructor) arg1).n();
        o0 = "getBuiltIns(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** j(LR6/g0;)LI7/G; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.R6.TypeParameterDescriptor) arg1).getUpperBounds();
                    o1 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    ((api.java.util.Collection) o0).isEmpty();
                    o0 = ((api.R6.TypeParameterDescriptor) arg1).getUpperBounds();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.I7.KotlinType$G.class);
                    o4 = ((api.I7.KotlinType$G) o4).J0();
                    o4 = ((api.I7.TypeConstructor) o4).q();
                    i5 = (o4 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o3 = o4;
                    o3 = bridge.Runtime.cast(o3, api.R6.ClassDescriptor.class);
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o4 = ((api.R6.ClassDescriptor) o3).j();
                    o5 = api.R6.ClassKind.INTERFACE;
                    if (o4 == o5) { block = 1; continue; }
                case 7:
                    o3 = ((api.R6.ClassDescriptor) o3).j();
                    o4 = api.R6.ClassKind.ANNOTATION_CLASS;
                    if (o3 == o4) { block = 1; continue; }
                case 8:
                    o3 = o2;
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.I7.KotlinType$G.class);
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.R6.TypeParameterDescriptor) arg1).getUpperBounds();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = api.n6.q.m0(arg1);
                    o0 = "first(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.I7.KotlinType$G.class);
                case 11:
                    return o3;
            }
        }
    }

    /** k(LR6/g0;)Z */
    public static int k(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        o0 = "typeParameter";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 6;
        iA0 = api.N7.TypeUtils.m(arg1, o0, o0, i1, o0);
        return iA0;
    }

    /** l(LR6/g0;LI7/h0;Ljava/util/Set;)Z */
    public static int l(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeParameter";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.R6.TypeParameterDescriptor) arg1).getUpperBounds();
                    o1 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$G.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o3 = ((api.R6.ClassifierDescriptor) arg1).r();
                    o3 = ((api.I7.KotlinType$G) o3).J0();
                    i3 = api.N7.TypeUtils.c(o1, o3, arg3);
                    if (i3 == 0) { block = 4; continue; }
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.I7.KotlinType$G) o1).J0();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, arg2);
                    if (i1 == 0) { block = 4; continue; }
                case 8:
                    i2 = 1;
                case 9:
                    return i2;
            }
        }
    }

    /** m(LR6/g0;LI7/h0;Ljava/util/Set;ILjava/lang/Object;)Z */
    public static int m(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    iA0 = api.N7.TypeUtils.l(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }

    /** n(LI7/G;)Z */
    public static int n(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA0 = api.O6.KotlinBuiltIns.f0(arg1);
        return iA0;
    }

    /** o(LI7/G;)Z */
    public static int o(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA0 = api.O6.KotlinBuiltIns.n0(arg1);
        return iA0;
    }

    /** p(LI7/G;)Z */
    public static int p(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.I7.StubTypes$e ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.I7.SpecialTypes$p ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.SpecialTypes$p.class);
                    arg1 = ((api.I7.SpecialTypes$p) arg1).V0();
                    iA0 = (arg1 instanceof api.I7.StubTypes$e ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                case 6:
                    return iA0;
            }
        }
    }

    /** q(LI7/G;)Z */
    public static int q(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.I7.StubTypes$X ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.I7.SpecialTypes$p ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.SpecialTypes$p.class);
                    arg1 = ((api.I7.SpecialTypes$p) arg1).V0();
                    iA0 = (arg1 instanceof api.I7.StubTypes$X ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                case 6:
                    return iA0;
            }
        }
    }

    /** r(LI7/G;LI7/G;)Z */
    public static int r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "superType";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.J7.KotlinTypeChecker.a;
        iA0 = ((api.J7.KotlinTypeChecker) o0).c(arg1, arg2);
        return iA0;
    }

    /** s(LR6/h;)Z */
    public static int s(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.TypeParameterDescriptor.class);
                    arg1 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
                    iA0 = (arg1 instanceof api.R6.TypeAliasDescriptor ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** t(LI7/G;)Z */
    public static int t(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA0 = api.I7.TypeUtils.m(arg1);
        return iA0;
    }

    /** u(LI7/G;)Z */
    public static int u(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.K7.ErrorType ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.K7.ErrorType.class);
                    arg1 = ((api.K7.ErrorType) arg1).T0();
                    iA0 = ((api.K7.ErrorTypeKind) arg1).isUnresolved();
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** v(LI7/G;)LI7/G; */
    public static Object v(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.I7.TypeUtils.n(arg1);
        o0 = "makeNotNullable(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** w(LI7/G;)LI7/G; */
    public static Object w(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.I7.TypeUtils.o(arg1);
        o0 = "makeNullable(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** x(LI7/G;LS6/g;)LI7/G; */
    public static Object x(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "newAnnotations";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.I7.KotlinType$G) arg1).getAnnotations();
                    i0 = ((api.S6.Annotations$g) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.S6.Annotations$g) arg2).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    o0 = ((api.I7.KotlinType$G) arg1).M0();
                    arg1 = ((api.I7.KotlinType$G) arg1).I0();
                    arg1 = api.I7.TypeAttributes$e0.a(arg1, arg2);
                    arg1 = ((api.I7.KotlinType$w0) o0).P0(arg1);
                    return arg1;
            }
        }
    }

    /** y(LI7/G;)LI7/G; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).M0();
                    i0 = (arg1 instanceof api.I7.KotlinType$A ? 1 : 0);
                    i1 = 2;
                    i2 = 10;
                    o3 = "getParameters(...)";
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$A.class);
                    o5 = ((api.I7.KotlinType$A) o0).R0();
                    o6 = ((api.I7.KotlinType$G) o5).J0();
                    o6 = ((api.I7.TypeConstructor) o6).getParameters();
                    i6 = ((api.java.util.List) o6).isEmpty();
                    if (i6 != 0) { block = 8; continue; }
                case 2:
                    o6 = ((api.I7.KotlinType$G) o5).J0();
                    o6 = ((api.I7.TypeConstructor) o6).q();
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o6 = ((api.I7.KotlinType$G) o5).J0();
                    o6 = ((api.I7.TypeConstructor) o6).getParameters();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o3);
                    o7 = api.java.util.ArrayList.$allocate();
                    i8 = api.n6.q.x(o6, i2);
                    ((api.java.util.ArrayList) o7).$init(i8);
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 5:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 7; continue; }
                case 6:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o8 = bridge.Runtime.cast(o8, api.R6.TypeParameterDescriptor.class);
                    o9 = api.I7.StarProjectionImpl$V.$allocate();
                    ((api.I7.StarProjectionImpl$V) o9).$init(o8);
                    ((api.java.util.Collection) o7).add(o9);
                    block = 5; continue;
                case 7:
                    o5 = api.I7.TypeSubstitution$p0.f(o5, o7, o4, i1, o4);
                case 8:
                    o0 = ((api.I7.KotlinType$A) o0).S0();
                    o6 = ((api.I7.KotlinType$G) o0).J0();
                    o6 = ((api.I7.TypeConstructor) o6).getParameters();
                    i6 = ((api.java.util.List) o6).isEmpty();
                    if (i6 != 0) { block = 15; continue; }
                case 9:
                    o6 = ((api.I7.KotlinType$G) o0).J0();
                    o6 = ((api.I7.TypeConstructor) o6).q();
                    if (o6 != null) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    o6 = ((api.I7.KotlinType$G) o0).J0();
                    o6 = ((api.I7.TypeConstructor) o6).getParameters();
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(o6, i2);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o2 = ((api.java.lang.Iterable) o6).iterator();
                case 12:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o6 = bridge.Runtime.cast(o6, api.R6.TypeParameterDescriptor.class);
                    o7 = api.I7.StarProjectionImpl$V.$allocate();
                    ((api.I7.StarProjectionImpl$V) o7).$init(o6);
                    ((api.java.util.Collection) o3).add(o7);
                    block = 12; continue;
                case 14:
                    o0 = api.I7.TypeSubstitution$p0.f(o0, o3, o4, i1, o4);
                case 15:
                    o0 = api.I7.KotlinTypeFactory$H.d(o5, o0);
                    block = 24; continue;
                case 16:
                    i0 = (arg1 instanceof api.I7.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 17:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$O.class);
                    o5 = ((api.I7.KotlinType$G) o0).J0();
                    o5 = ((api.I7.TypeConstructor) o5).getParameters();
                    i5 = ((api.java.util.List) o5).isEmpty();
                    if (i5 != 0) { block = 24; continue; }
                case 18:
                    o5 = ((api.I7.KotlinType$G) o0).J0();
                    o5 = ((api.I7.TypeConstructor) o5).q();
                    if (o5 != null) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    o5 = ((api.I7.KotlinType$G) o0).J0();
                    o5 = ((api.I7.TypeConstructor) o5).getParameters();
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(o5, i2);
                    ((api.java.util.ArrayList) o3).$init(i2);
                    o2 = ((api.java.lang.Iterable) o5).iterator();
                case 21:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.R6.TypeParameterDescriptor.class);
                    o6 = api.I7.StarProjectionImpl$V.$allocate();
                    ((api.I7.StarProjectionImpl$V) o6).$init(o5);
                    ((api.java.util.Collection) o3).add(o6);
                    block = 21; continue;
                case 23:
                    o0 = api.I7.TypeSubstitution$p0.f(o0, o3, o4, i1, o4);
                case 24:
                    arg1 = api.I7.TypeWithEnhancement$v0.b(o0, arg1);
                    return arg1;
                case 25:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** z(LI7/G;)Z */
    public static int z(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.N7.TypeUtils$c.e;
        iA0 = api.N7.TypeUtils.b(arg1, o0);
        return iA0;
    }
}
