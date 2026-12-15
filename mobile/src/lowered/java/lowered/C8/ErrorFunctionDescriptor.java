package lowered.C8;

/** ErrorFunctionDescriptor.kt (C8.c) */
public final class ErrorFunctionDescriptor {

    /** <init>(LJ7/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i3 = 0, i9 = 0, i10 = 0;
        o0 = "containingDeclaration";
        o2 = arg1;
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = api.K7.Annotations$g.a;
        o4 = ((api.K7.Annotations$a$g$a) o0).b();
        o0 = api.C8.ErrorEntity.ERROR_FUNCTION;
        o0 = ((api.C8.ErrorEntity) o0).getDebugText();
        o5 = api.i8.Name.m(o0);
        o6 = api.J7.CallableMemberDescriptor$a.DECLARATION;
        o7 = api.J7.SourceElement.a;
        i3 = 0;
        o3 = null;
        o1 = self;
        ((api.M7.SimpleFunctionDescriptorImpl) o1).$init(o2, o3, o4, o5, o6, o7);
        o11 = api.f7.q.m();
        o12 = api.f7.q.m();
        o13 = api.f7.q.m();
        o0 = api.C8.ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.String[i1];
        o14 = api.C8.ErrorUtils.d(o0, o1);
        o15 = api.J7.Modality.OPEN;
        o16 = api.J7.DescriptorVisibilities.e;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        o8 = self;
        ((api.M7.SimpleFunctionDescriptorImpl) o8).k1(o9, o10, o11, o12, o13, o14, o15, o16);
        return;
    }

    /** C0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/b; */
    public static Object C0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.C8.ErrorFunctionDescriptor) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** H0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/y; */
    public static Object H0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.C8.ErrorFunctionDescriptor) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg2 = "newOwner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = "kind";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = "annotations";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, arg1);
        arg1 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, arg1);
        return self;
    }

    /** h1(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/a0; */
    public static Object h1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object oA5 = null;
        oA5 = "newOwner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, oA5);
        arg1 = "modality";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "visibility";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = "kind";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg1);
        return self;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** r0(Ljava/util/Collection;)V */
    public static void r0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "overriddenDescriptors";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        return;
    }

    /** s()LJ7/y$a; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.C8.ErrorFunctionDescriptor$a.$allocate();
        ((api.C8.ErrorFunctionDescriptor$a) o0).$init(self);
        return o0;
    }

    /** v(LJ7/a$a;)Ljava/lang/Object; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }
}
