package lowered.y7;

/** DescriptorUtils.kt (y7.c) */
public final class DescriptorUtils {
    /** Lq7/f; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "value";
        o0 = api.q7.Name.j(o0);
        o1 = "identifier(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.y7.DescriptorUtils.a = o0;
        return;
    }

    /** a(LR6/k0;)Ljava/lang/Iterable; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.y7.DescriptorUtils.d(arg1);
        return arg1;
    }

    /** b(ZLR6/b;)Ljava/lang/Iterable; */
    public static Object b(int arg1, Object arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.y7.DescriptorUtils.g(arg1, arg2);
        return oA0;
    }

    /** c(LR6/k0;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.n6.q.e(arg1);
        o0 = api.y7.a.a;
        o1 = api.y7.DescriptorUtils$a.e;
        arg1 = api.S7.DFS.e(arg1, o0, o1);
        o0 = "ifAny(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA0;
    }

    /** d(LR6/k0;)Ljava/lang/Iterable; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.R6.ValueParameterDescriptor) arg1).e();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.ValueParameterDescriptor.class);
                    o1 = ((api.R6.ValueParameterDescriptor) o1).a();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** e(LR6/b;ZLkotlin/jvm/functions/Function1;)LR6/b; */
    public static Object e(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "predicate";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.kotlin.jvm.internal.Ref$F.$allocate();
        ((api.kotlin.jvm.internal.Ref$F) o0).$init();
        arg1 = api.n6.q.e(arg1);
        o1 = api.y7.b.$allocate();
        ((api.y7.b) o1).$init(arg2);
        oA1 = api.y7.DescriptorUtils$b.$allocate();
        ((api.y7.DescriptorUtils$b) oA1).$init(o0, arg3);
        arg1 = api.S7.DFS.b(arg1, o1, oA1);
        arg1 = bridge.Runtime.cast(arg1, api.R6.CallableMemberDescriptor.class);
        return arg1;
    }

    /** f(LR6/b;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)LR6/b; */
    public static Object f(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg1 = api.y7.DescriptorUtils.e(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** g(ZLR6/b;)Ljava/lang/Iterable; */
    public static Object g(int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.R6.CallableMemberDescriptor) arg2).a();
                    block = 4; continue;
                case 3:
                    arg2 = o0;
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.R6.CallableMemberDescriptor) arg2).e();
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.n6.q.m();
                case 8:
                    return o0;
            }
        }
    }

    /** h(LR6/m;)Lq7/c; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.y7.DescriptorUtils.m(arg1);
                    i0 = ((api.q7.FqNameUnsafe) arg1).f();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.q7.FqNameUnsafe) arg1).l();
                case 5:
                    return o1;
            }
        }
    }

    /** i(LS6/c;)LR6/e; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.S6.AnnotationDescriptor) arg1).getType();
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** j(LR6/m;)LO6/h; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.y7.DescriptorUtils.p(arg1);
        arg1 = ((api.R6.ModuleDescriptor) arg1).n();
        return arg1;
    }

    /** k(LR6/h;)Lq7/b; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o1 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
                    if (o1 == null) { block = 7; continue; }
                case 2:
                    i2 = (o1 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.q7.ClassId.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.R6.PackageFragmentDescriptor.class);
                    o1 = ((api.R6.PackageFragmentDescriptor) o1).d();
                    arg1 = ((api.R6.Named) arg1).getName();
                    ((api.q7.ClassId) o0).$init(o1, arg1);
                    block = 7; continue;
                case 4:
                    i2 = (o1 instanceof api.R6.ClassifierDescriptorWithTypeParameters ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.R6.ClassifierDescriptor.class);
                    o1 = api.y7.DescriptorUtils.k(o1);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.R6.Named) arg1).getName();
                    o0 = ((api.q7.ClassId) o1).d(arg1);
                case 7:
                    return o0;
            }
        }
    }

    /** l(LR6/m;)Lq7/c; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.u7.DescriptorUtils.n(arg1);
        o0 = "getFqNameSafe(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** m(LR6/m;)Lq7/d; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.u7.DescriptorUtils.m(arg1);
        o0 = "getFqName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** n(LR6/e;)LR6/z; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R6.ClassDescriptor) arg1).x0();
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    i1 = (arg1 instanceof api.R6.InlineClassRepresentation ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.R6.InlineClassRepresentation.class);
                case 5:
                    return o0;
            }
        }
    }

    /** o(LR6/H;)LJ7/g; */
    public static Object o(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.J7.KotlinTypeRefiner$h.a();
                    arg1 = ((api.R6.ModuleDescriptor) arg1).w(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.KotlinTypeRefiner$p.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.J7.KotlinTypeRefiner$p) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.J7.KotlinTypeRefiner$x.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    i0 = (arg1 instanceof api.J7.KotlinTypeRefiner$a$x$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.KotlinTypeRefiner$a$x$a.class);
                    arg1 = ((api.J7.KotlinTypeRefiner$a$x$a) arg1).b();
                    block = 6; continue;
                case 5:
                    arg1 = api.J7.KotlinTypeRefiner$a$g$a.a;
                case 6:
                    return arg1;
            }
        }
    }

    /** p(LR6/m;)LR6/H; */
    public static Object p(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.u7.DescriptorUtils.g(arg1);
        o0 = "getContainingModule(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        return arg1;
    }

    /** q(LR6/e;)LR6/I; */
    public static Object q(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.R6.ClassDescriptor) arg1).x0();
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    i1 = (arg1 instanceof api.R6.MultiFieldValueClassRepresentation ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.R6.MultiFieldValueClassRepresentation.class);
                case 5:
                    return o0;
            }
        }
    }

    /** r(LR6/m;)LU7/h; */
    public static Object r(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.y7.DescriptorUtils.s(arg1);
        i0 = 1;
        arg1 = api.U7.k.n(arg1, i0);
        return arg1;
    }

    /** s(LR6/m;)LU7/h; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.y7.DescriptorUtils$c.e;
        arg1 = api.U7.k.i(arg1, o0);
        return arg1;
    }

    /** t(LR6/b;)LR6/b; */
    public static Object t(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.R6.PropertyAccessorDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PropertyAccessorDescriptor.class);
                    arg1 = ((api.R6.PropertyAccessorDescriptor) arg1).z0();
                    o0 = "getCorrespondingProperty(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                case 2:
                    return arg1;
            }
        }
    }

    /** u(LR6/e;)LR6/e; */
    public static Object u(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.R6.ClassDescriptor) arg1).r();
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).o();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
                    i1 = api.O6.KotlinBuiltIns.b0(o0);
                    if (i1 != 0) { block = 1; continue; }
                case 3:
                    o0 = ((api.I7.KotlinType$G) o0).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i1 = api.u7.DescriptorUtils.w(o0);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    arg1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, arg1);
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    return o0;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** v(LR6/H;)Z */
    public static int v(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.J7.KotlinTypeRefiner$h.a();
                    arg1 = ((api.R6.ModuleDescriptor) arg1).w(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.KotlinTypeRefiner$p.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.J7.KotlinTypeRefiner$p) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.J7.KotlinTypeRefiner$x.class);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    iA0 = ((api.J7.KotlinTypeRefiner$x) arg1).a();
                    i1 = 1;
                    if (iA0 != i1) { block = 4; continue; }
                case 3:
                    i0 = i1;
                case 4:
                    return i0;
            }
        }
    }

    /** w(LR6/H;Lq7/c;LZ6/b;)LR6/e; */
    public static Object w(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "topLevelClassFqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "location";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    ((api.q7.FqName) arg2).d();
                    o0 = ((api.q7.FqName) arg2).e();
                    o1 = "parent(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    arg1 = ((api.R6.ModuleDescriptor) arg1).r0(o0);
                    arg1 = ((api.R6.PackageViewDescriptor) arg1).o();
                    arg2 = ((api.q7.FqName) arg2).g();
                    o0 = "shortName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    arg1 = ((api.B7.ResolutionScope) arg1).e(arg2, arg3);
                    iA1 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
