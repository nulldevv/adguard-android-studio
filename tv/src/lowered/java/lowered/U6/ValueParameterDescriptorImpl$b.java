package lowered.U6;

/** ValueParameterDescriptorImpl.kt (U6.L$b) */
public final class ValueParameterDescriptorImpl$b {
    /** Lm6/g; */
    public Object t;

    /** <init>(LR6/a;LR6/k0;ILS6/g;Lq7/f;LI7/G;ZZZLI7/G;LR6/b0;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null;
        o0 = "containingDeclaration";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "annotations";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
        o0 = "outType";
        api.kotlin.jvm.internal.Intrinsics.f(arg6, o0);
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.f(arg11, o0);
        o0 = "destructuringVariables";
        api.kotlin.jvm.internal.Intrinsics.f(arg12, o0);
        ((api.U6.ValueParameterDescriptorImpl) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11);
        arg1 = api.m6.h.a(arg12);
        ((api.U6.ValueParameterDescriptorImpl$b) self).t = arg1;
        return;
    }

    /** K0()Ljava/util/List; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ValueParameterDescriptorImpl$b) self).t;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** c0(LR6/a;Lq7/f;I)LR6/k0; */
    public static Object c0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "newOwner";
        o2 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        o0 = "newName";
        o6 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
        o0 = api.U6.ValueParameterDescriptorImpl$b.$allocate();
        o5 = ((api.S6.AnnotatedImpl) self).getAnnotations();
        o1 = "<get-annotations>(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o5, o1);
        o7 = ((api.U6.VariableDescriptorImpl) self).getType();
        o1 = "getType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o7, o1);
        i8 = ((api.U6.ValueParameterDescriptorImpl) self).q0();
        i9 = ((api.U6.ValueParameterDescriptorImpl) self).Y();
        i10 = ((api.U6.ValueParameterDescriptorImpl) self).V();
        o11 = ((api.U6.ValueParameterDescriptorImpl) self).g0();
        o12 = api.R6.SourceElement.a;
        o1 = "NO_SOURCE";
        api.kotlin.jvm.internal.Intrinsics.e(o12, o1);
        o13 = api.U6.ValueParameterDescriptorImpl$b$a.$allocate();
        o14 = self;
        ((api.U6.ValueParameterDescriptorImpl$b$a) o13).$init(self);
        i3 = 0;
        o3 = null;
        o1 = o0;
        i4 = arg3;
        ((api.U6.ValueParameterDescriptorImpl$b) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12, o13);
        return o0;
    }
}
