package lowered.m8;

/** inlineClassesUtils.kt (m8.h) */
public final class h {
    /** Li8/c; */
    public static Object a;
    /** Li8/b; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.FqName.$allocate();
        o1 = "kotlin.jvm.JvmInline";
        ((api.i8.FqName) o0).$init(o1);
        api.m8.h.a = o0;
        o0 = api.i8.ClassId.m(o0);
        o1 = "topLevel(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.m8.h.b = o0;
        return;
    }

    /** a(LJ7/a;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.J7.PropertyGetterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.PropertyGetterDescriptor.class);
                    arg1 = ((api.J7.PropertyAccessorDescriptor) arg1).v0();
                    o0 = "getCorrespondingProperty(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    iA0 = api.m8.h.f(arg1);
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

    /** b(LJ7/m;)Z */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    arg1 = ((api.J7.ClassDescriptor) arg1).t0();
                    iA0 = (arg1 instanceof api.J7.InlineClassRepresentation ? 1 : 0);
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

    /** c(LA8/G;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = api.m8.h.b(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** d(LJ7/m;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    arg1 = ((api.J7.ClassDescriptor) arg1).t0();
                    iA0 = (arg1 instanceof api.J7.MultiFieldValueClassRepresentation ? 1 : 0);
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

    /** e(LJ7/l0;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.CallableDescriptor) arg1).e0();
                    if (o0 != null) { block = 9; continue; }
                case 1:
                    o0 = ((api.J7.ValueDescriptor) arg1).b();
                    i1 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    block = 4; continue;
                case 3:
                    o0 = o2;
                case 4:
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = api.q8.DescriptorUtils.n(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.J7.InlineClassRepresentation) o0).d();
                case 7:
                    arg1 = ((api.J7.Named) arg1).getName();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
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

    /** f(LJ7/l0;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.CallableDescriptor) arg1).e0();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.J7.ValueDescriptor) arg1).b();
                    i1 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.J7.ClassDescriptor) o0).t0();
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    arg1 = ((api.J7.Named) arg1).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    iA0 = ((api.J7.ValueClassRepresentation) o0).a(arg1);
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

    /** g(LJ7/m;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.m8.h.b(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.m8.h.d(arg1);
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

    /** h(LA8/G;)Z */
    public static int h(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = api.m8.h.g(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** i(LA8/G;)Z */
    public static int i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A8.KotlinType$G) arg1).J0();
                    o0 = ((api.A8.TypeConstructor) o0).r();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = api.m8.h.d(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = api.B8.NewKotlinTypeChecker$q.a;
                    iA0 = ((api.B8.NewKotlinTypeChecker$q) o0).E0(arg1);
                    if (iA0 != 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** j(LA8/G;)LA8/G; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.m8.h.k(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.A8.TypeSubstitutor.f(arg1);
                    o1 = api.A8.Variance.INVARIANT;
                    arg1 = ((api.A8.TypeSubstitutor) arg1).p(o0, o1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** k(LA8/G;)LA8/G; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = api.q8.DescriptorUtils.n(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.J7.InlineClassRepresentation) arg1).e();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$O.class);
                case 6:
                    return o1;
            }
        }
    }
}
