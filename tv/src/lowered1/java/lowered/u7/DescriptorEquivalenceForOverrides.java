package lowered.u7;

/** DescriptorEquivalenceForOverrides.kt (u7.d) */
public final class DescriptorEquivalenceForOverrides {
    /** Lu7/d; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.u7.DescriptorEquivalenceForOverrides.$allocate();
        ((api.u7.DescriptorEquivalenceForOverrides) o0).$init();
        api.u7.DescriptorEquivalenceForOverrides.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(ZLR6/a;LR6/a;LI7/h0;LI7/h0;)Z */
    public static int a(int arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = api.u7.DescriptorEquivalenceForOverrides.d(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** c(Lu7/d;LR6/a;LR6/a;ZZZLJ7/g;ILjava/lang/Object;)Z */
    public static int c(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, oA5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 8;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 1;
                case 2:
                    i4 = arg5;
                    arg5 = arg8 & 16;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    arg6 = 0;
                    oA5 = null;
                case 4:
                    i5 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    i3 = arg4;
                    o6 = arg7;
                    iA0 = ((api.u7.DescriptorEquivalenceForOverrides) o0).b(o1, o2, i3, i4, i5, o6);
                    return iA0;
            }
        }
    }

    /** d(ZLR6/a;LR6/a;LI7/h0;LI7/h0;)Z */
    public static int d(int arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$a";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "$b";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "c1";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    o0 = "c2";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg4, arg5);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg4 = ((api.I7.TypeConstructor) arg4).q();
                    arg5 = ((api.I7.TypeConstructor) arg5).q();
                    i0 = (arg4 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    i0 = (arg5 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.u7.DescriptorEquivalenceForOverrides.a;
                    arg4 = bridge.Runtime.cast(arg4, api.R6.TypeParameterDescriptor.class);
                    arg5 = bridge.Runtime.cast(arg5, api.R6.TypeParameterDescriptor.class);
                    o1 = api.u7.DescriptorEquivalenceForOverrides$b.$allocate();
                    ((api.u7.DescriptorEquivalenceForOverrides$b) o1).$init(arg2, arg3);
                    arg1 = ((api.u7.DescriptorEquivalenceForOverrides) o0).i(arg4, arg5, arg1, o1);
                    return arg1;
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
            }
        }
    }

    /** g(Lu7/d;LR6/m;LR6/m;ZZILjava/lang/Object;)Z */
    public static int g(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 1;
                case 2:
                    iA0 = ((api.u7.DescriptorEquivalenceForOverrides) arg1).f(arg2, arg3, arg4, arg5);
                    return iA0;
            }
        }
    }

    /** j(Lu7/d;LR6/g0;LR6/g0;ZLkotlin/jvm/functions/Function2;ILjava/lang/Object;)Z */
    public static int j(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = api.u7.DescriptorEquivalenceForOverrides$c.e;
                case 2:
                    iA0 = ((api.u7.DescriptorEquivalenceForOverrides) arg1).i(arg2, arg3, arg4, arg5);
                    return iA0;
            }
        }
    }

    /** b(LR6/a;LR6/a;ZZZLJ7/g;)Z */
    public static int b(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "a";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "b";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.Intrinsics.f(arg6, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.R6.Named) arg1).getName();
                    o2 = ((api.R6.Named) arg2).getName();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    if (arg4 == 0) { block = 9; continue; }
                case 5:
                    arg4 = (arg1 instanceof api.R6.MemberDescriptor ? 1 : 0);
                    if (arg4 == 0) { block = 9; continue; }
                case 6:
                    arg4 = (arg2 instanceof api.R6.MemberDescriptor ? 1 : 0);
                    if (arg4 == 0) { block = 9; continue; }
                case 7:
                    oA4 = arg1;
                    oA4 = bridge.Runtime.cast(oA4, api.R6.MemberDescriptor.class);
                    arg4 = ((api.R6.MemberDescriptor) oA4).I();
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.R6.MemberDescriptor.class);
                    i0 = ((api.R6.MemberDescriptor) o0).I();
                    if (arg4 == i0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    oA4 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
                    o0 = ((api.R6.DeclarationDescriptorNonRoot) arg2).b();
                    arg4 = api.kotlin.jvm.internal.Intrinsics.a(oA4, o0);
                    if (arg4 == 0) { block = 14; continue; }
                case 10:
                    if (arg3 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    oA4 = ((api.u7.DescriptorEquivalenceForOverrides) self).l(arg1);
                    o0 = ((api.u7.DescriptorEquivalenceForOverrides) self).l(arg2);
                    arg4 = api.kotlin.jvm.internal.Intrinsics.a(oA4, o0);
                    if (arg4 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    arg4 = api.u7.DescriptorUtils.E(arg1);
                    if (arg4 != 0) { block = 24; continue; }
                case 15:
                    arg4 = api.u7.DescriptorUtils.E(arg2);
                    if (arg4 == 0) { block = 17; continue; }
                case 16:
                    block = 24; continue;
                case 17:
                    oA4 = api.u7.DescriptorEquivalenceForOverrides$a.e;
                    arg4 = ((api.u7.DescriptorEquivalenceForOverrides) self).k(arg1, arg2, oA4, arg3);
                    if (arg4 != 0) { block = 19; continue; }
                case 18:
                    return i2;
                case 19:
                    oA4 = api.u7.c.$allocate();
                    ((api.u7.c) oA4).$init(arg3, arg1, arg2);
                    oA3 = api.u7.OverridingUtil.i(arg6, oA4);
                    oA4 = "create(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(oA3, oA4);
                    arg4 = arg5 ^ 1;
                    iA6 = 0;
                    arg6 = null;
                    oA4 = ((api.u7.OverridingUtil) oA3).E(arg1, arg2, arg6, arg4);
                    oA4 = ((api.u7.OverridingUtil$i) oA4).c();
                    o0 = api.u7.OverridingUtil$i$a.OVERRIDABLE;
                    if (oA4 != o0) { block = 22; continue; }
                case 20:
                    arg4 = arg5 ^ 1;
                    arg1 = ((api.u7.OverridingUtil) oA3).E(arg2, arg1, arg6, arg4);
                    arg1 = ((api.u7.OverridingUtil$i) arg1).c();
                    if (arg1 != o0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i1 = i2;
                case 23:
                    return i1;
                case 24:
                    return i2;
            }
        }
    }

    /** e(LR6/e;LR6/e;)Z */
    public static int e(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.R6.ClassifierDescriptor) arg1).h();
        arg2 = ((api.R6.ClassifierDescriptor) arg2).h();
        iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
        return iA1;
    }

    /** f(LR6/m;LR6/m;ZZ)Z */
    public static int f(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg2 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg2 = bridge.Runtime.cast(arg2, api.R6.ClassDescriptor.class);
                    iA1 = ((api.u7.DescriptorEquivalenceForOverrides) self).e(arg1, arg2);
                    block = 13; continue;
                case 3:
                    i0 = (arg1 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = (arg2 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.R6.TypeParameterDescriptor.class);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.R6.TypeParameterDescriptor.class);
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = self;
                    i4 = arg3;
                    iA1 = api.u7.DescriptorEquivalenceForOverrides.j(o1, o2, o3, i4, o5, i6, o7);
                    block = 13; continue;
                case 6:
                    i0 = (arg1 instanceof api.R6.CallableDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    i0 = (arg2 instanceof api.R6.CallableDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.R6.CallableDescriptor.class);
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.R6.CallableDescriptor.class);
                    o7 = api.J7.KotlinTypeRefiner$a$g$a.a;
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    i4 = arg3;
                    i5 = arg4;
                    iA1 = api.u7.DescriptorEquivalenceForOverrides.c(o1, o2, o3, i4, i5, i6, o7, i8, o9);
                    block = 13; continue;
                case 9:
                    arg3 = (arg1 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
                    if (arg3 == 0) { block = 12; continue; }
                case 10:
                    arg3 = (arg2 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
                    if (arg3 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PackageFragmentDescriptor.class);
                    arg1 = ((api.R6.PackageFragmentDescriptor) arg1).d();
                    arg2 = bridge.Runtime.cast(arg2, api.R6.PackageFragmentDescriptor.class);
                    arg2 = ((api.R6.PackageFragmentDescriptor) arg2).d();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    block = 13; continue;
                case 12:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                case 13:
                    return iA1;
            }
        }
    }

    /** h(LR6/g0;LR6/g0;Z)Z */
    public static int h(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        o0 = "a";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "b";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        i4 = arg3;
        iA1 = api.u7.DescriptorEquivalenceForOverrides.j(o1, o2, o3, i4, o5, i6, o7);
        return iA1;
    }

    /** i(LR6/g0;LR6/g0;ZLkotlin/jvm/functions/Function2;)Z */
    public static int i(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "a";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "b";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "equivalentCallables";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
                    o2 = ((api.R6.DeclarationDescriptorNonRoot) arg2).b();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg3 = ((api.u7.DescriptorEquivalenceForOverrides) self).k(arg1, arg2, arg4, arg3);
                    if (arg3 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    iA1 = ((api.R6.TypeParameterDescriptor) arg1).f();
                    iA2 = ((api.R6.TypeParameterDescriptor) arg2).f();
                    if (iA1 != iA2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
            }
        }
    }

    /** k(LR6/m;LR6/m;Lkotlin/jvm/functions/Function2;Z)Z */
    public static int k(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.R6.DeclarationDescriptor) arg1).b();
                    o2 = ((api.R6.DeclarationDescriptor) arg2).b();
                    iA1 = (o1 instanceof api.R6.CallableMemberDescriptor ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    iA1 = (o2 instanceof api.R6.CallableMemberDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    i3 = arg4;
                    iA1 = api.u7.DescriptorEquivalenceForOverrides.g(o0, o1, o2, i3, i4, i5, o6);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.kotlin.jvm.functions.Function2) arg3).invoke(o1, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                case 5:
                    return iA1;
            }
        }
    }

    /** l(LR6/a;)LR6/b0; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.CallableMemberDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.R6.CallableMemberDescriptor.class);
                    o1 = ((api.R6.CallableMemberDescriptor) o0).j();
                    o2 = api.R6.CallableMemberDescriptor$a.FAKE_OVERRIDE;
                    if (o1 == o2) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = ((api.R6.CallableMemberDescriptor) o0).e();
                    o0 = "getOverriddenDescriptors(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    arg1 = api.n6.q.N0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.CallableMemberDescriptor.class);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    block = 0; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    arg1 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    return arg1;
            }
        }
    }
}
