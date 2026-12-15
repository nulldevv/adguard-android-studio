package lowered.a7;

/** specialBuiltinMembers.kt (a7.H) */
public final class H {

    /** a(LR6/b;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.a7.H.d(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** b(LR6/b;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "callableMemberDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.a7.H.c(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    arg1 = api.y7.DescriptorUtils.t(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = (arg1 instanceof api.R6.PropertyDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.a7.ClassicBuiltinSpecialProperties.a;
                    o0 = ((api.a7.ClassicBuiltinSpecialProperties) o0).a(arg1);
                    block = 8; continue;
                case 5:
                    i1 = (arg1 instanceof api.R6.SimpleFunctionDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = api.a7.e.o;
                    arg1 = bridge.Runtime.cast(arg1, api.R6.SimpleFunctionDescriptor.class);
                    arg1 = ((api.a7.e) o1).i(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.q7.Name) arg1).e();
                case 8:
                    return o0;
            }
        }
    }

    /** c(LR6/b;)LR6/b; */
    public static Object c(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.O6.KotlinBuiltIns.g0(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.a7.H.d(arg1);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** d(LR6/b;)LR6/b; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.a7.SpecialGenericSignatures.a;
                    o0 = ((api.a7.SpecialGenericSignatures$a) o0).g();
                    o1 = ((api.R6.Named) arg1).getName();
                    i0 = ((api.java.util.List) o0).contains(o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = api.a7.BuiltinSpecialProperties$g.a;
                    o0 = ((api.a7.BuiltinSpecialProperties$g) o0).d();
                    o2 = api.y7.DescriptorUtils.t(arg1);
                    o2 = ((api.R6.Named) o2).getName();
                    i0 = ((api.java.util.Set) o0).contains(o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    i0 = (arg1 instanceof api.R6.PropertyDescriptor ? 1 : 0);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = (arg1 instanceof api.R6.PropertyAccessorDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.a7.H$a.e;
                    o1 = api.y7.DescriptorUtils.f(arg1, i3, o0, i2, o1);
                    block = 9; continue;
                case 7:
                    i0 = (arg1 instanceof api.R6.SimpleFunctionDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.a7.H$b.e;
                    o1 = api.y7.DescriptorUtils.f(arg1, i3, o0, i2, o1);
                case 9:
                    return o1;
            }
        }
    }

    /** e(LR6/b;)LR6/b; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.a7.H.d(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.a7.f.o;
                    o1 = ((api.R6.Named) arg1).getName();
                    o2 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i0 = ((api.a7.f) o0).l(o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = api.a7.H$c.e;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.y7.DescriptorUtils.f(arg1, i3, o0, i2, o1);
                    return arg1;
            }
        }
    }

    /** f(LR6/e;LR6/a;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "specialCallableDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg2 = ((api.R6.DeclarationDescriptorNonRoot) arg2).b();
                    o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.R6.ClassDescriptor.class);
                    arg2 = ((api.R6.ClassDescriptor) arg2).r();
                    o0 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    arg1 = api.u7.DescriptorUtils.s(arg1);
                case 1:
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    i0 = (arg1 instanceof api.c7.JavaClassDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.R6.ClassDescriptor) arg1).r();
                    o0 = api.J7.TypeCheckingProcedure.b(o0, arg2);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    iA0 = api.O6.KotlinBuiltIns.g0(arg1);
                    iA0 = iA0 ^ 1;
                    return iA0;
                case 5:
                    arg1 = api.u7.DescriptorUtils.s(arg1);
                    block = 1; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** g(LR6/b;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.y7.DescriptorUtils.t(arg1);
        arg1 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
        iA0 = (arg1 instanceof api.c7.JavaClassDescriptor ? 1 : 0);
        return iA0;
    }

    /** h(LR6/b;)Z */
    public static int h(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = api.a7.H.g(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.O6.KotlinBuiltIns.g0(arg1);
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
}
