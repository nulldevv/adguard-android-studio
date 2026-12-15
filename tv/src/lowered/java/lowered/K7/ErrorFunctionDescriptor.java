package lowered.K7;

/** ErrorFunctionDescriptor.kt (K7.c) */
public final class ErrorFunctionDescriptor {

    /** <init>(LR6/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i3 = 0, i9 = 0, i10 = 0;
        o0 = "containingDeclaration";
        o2 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        o0 = api.S6.Annotations$g.b;
        o4 = ((api.S6.Annotations$a$g$a) o0).b();
        o0 = api.K7.ErrorEntity.ERROR_FUNCTION;
        o0 = ((api.K7.ErrorEntity) o0).getDebugText();
        o5 = api.q7.Name.m(o0);
        o6 = api.R6.CallableMemberDescriptor$a.DECLARATION;
        o7 = api.R6.SourceElement.a;
        i3 = 0;
        o3 = null;
        o1 = self;
        ((api.U6.SimpleFunctionDescriptorImpl) o1).$init(o2, o3, o4, o5, o6, o7);
        o11 = api.n6.q.m();
        o12 = api.n6.q.m();
        o13 = api.n6.q.m();
        o0 = api.K7.ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.String[i1];
        o14 = api.K7.ErrorUtils.d(o0, o1);
        o15 = api.R6.Modality.OPEN;
        o16 = api.R6.DescriptorVisibilities.e;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        o8 = self;
        ((api.U6.SimpleFunctionDescriptorImpl) o8).k1(o9, o10, o11, o12, o13, o14, o15, o16);
        return;
    }

    /** H0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/y; */
    public static Object H0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.K7.ErrorFunctionDescriptor) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** I0(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg2 = "newOwner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = "kind";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, arg1);
        arg1 = "annotations";
        api.kotlin.jvm.internal.Intrinsics.f(arg5, arg1);
        arg1 = "source";
        api.kotlin.jvm.internal.Intrinsics.f(arg6, arg1);
        return self;
    }

    /** W(LR6/a$a;)Ljava/lang/Object; */
    public static Object W(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** h1(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/a0; */
    public static Object h1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object oA5 = null;
        oA5 = "newOwner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, oA5);
        arg1 = "modality";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = "visibility";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, arg1);
        arg1 = "kind";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, arg1);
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

    /** s()LR6/y$a; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.K7.ErrorFunctionDescriptor$a.$allocate();
        ((api.K7.ErrorFunctionDescriptor$a) o0).$init(self);
        return o0;
    }

    /** t0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/b; */
    public static Object t0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.K7.ErrorFunctionDescriptor) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** v0(Ljava/util/Collection;)V */
    public static void v0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "overriddenDescriptors";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return;
    }
}
