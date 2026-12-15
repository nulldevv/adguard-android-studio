package lowered.u7;

/** inlineClassesUtils.kt (u7.h) */
public final class h {
    /** Lq7/c; */
    public static Object a;
    /** Lq7/b; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q7.FqName.$allocate();
        o1 = "kotlin.jvm.JvmInline";
        ((api.q7.FqName) o0).$init(o1);
        api.u7.h.a = o0;
        o0 = api.q7.ClassId.m(o0);
        o1 = "topLevel(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.u7.h.b = o0;
        return;
    }

    /** a(LR6/a;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.R6.PropertyGetterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PropertyGetterDescriptor.class);
                    arg1 = ((api.R6.PropertyAccessorDescriptor) arg1).z0();
                    o0 = "getCorrespondingProperty(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    iA0 = api.u7.h.f(arg1);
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

    /** b(LR6/m;)Z */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).x0();
                    iA0 = (arg1 instanceof api.R6.InlineClassRepresentation ? 1 : 0);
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

    /** c(LI7/G;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = api.u7.h.b(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** d(LR6/m;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).x0();
                    iA0 = (arg1 instanceof api.R6.MultiFieldValueClassRepresentation ? 1 : 0);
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

    /** e(LR6/l0;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.R6.CallableDescriptor) arg1).h0();
                    if (o0 != null) { block = 9; continue; }
                case 1:
                    o0 = ((api.R6.ValueDescriptor) arg1).b();
                    i1 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    block = 4; continue;
                case 3:
                    o0 = o2;
                case 4:
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = api.y7.DescriptorUtils.n(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.R6.InlineClassRepresentation) o0).d();
                case 7:
                    arg1 = ((api.R6.Named) arg1).getName();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(o2, arg1);
                    if (iA0 == 0) { block = 9; continue; }
                case 8:
                    iA0 = 1;
                    block = 10; continue;
                case 9:
                    iA0 = 0;
                    arg1 = null;
                case 10:
                    return iA0;
            }
        }
    }

    /** f(LR6/l0;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.R6.CallableDescriptor) arg1).h0();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.R6.ValueDescriptor) arg1).b();
                    i1 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.R6.ClassDescriptor) o0).x0();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    arg1 = ((api.R6.Named) arg1).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    iA0 = ((api.R6.ValueClassRepresentation) o0).a(arg1);
                    i0 = 1;
                    if (iA0 != i0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return i0;
            }
        }
    }

    /** g(LR6/m;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = api.u7.h.b(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.u7.h.d(arg1);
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

    /** h(LI7/G;)Z */
    public static int h(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = api.u7.h.g(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** i(LI7/G;)Z */
    public static int i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = api.u7.h.d(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.J7.NewKotlinTypeChecker$q.a;
                    iA0 = ((api.J7.NewKotlinTypeChecker$q) o0).c0(arg1);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** j(LI7/G;)LI7/G; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.u7.h.k(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.I7.TypeSubstitutor.f(arg1);
                    o1 = api.I7.Variance.INVARIANT;
                    arg1 = ((api.I7.TypeSubstitutor) arg1).p(o0, o1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** k(LI7/G;)LI7/G; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = api.y7.DescriptorUtils.n(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.R6.InlineClassRepresentation) arg1).e();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$O.class);
                case 6:
                    return o1;
            }
        }
    }
}
