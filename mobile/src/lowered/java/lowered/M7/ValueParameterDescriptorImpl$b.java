package lowered.M7;

/** ValueParameterDescriptorImpl.kt (M7.L$b) */
public final class ValueParameterDescriptorImpl$b {
    /** Le7/g; */
    public Object t;

    /** <init>(LJ7/a;LJ7/k0;ILK7/g;Li8/f;LA8/G;ZZZLA8/G;LJ7/b0;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null;
        o0 = "containingDeclaration";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "annotations";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        o0 = "outType";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(arg11, o0);
        o0 = "destructuringVariables";
        api.kotlin.jvm.internal.Intrinsics.g(arg12, o0);
        ((api.M7.ValueParameterDescriptorImpl) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11);
        arg1 = api.e7.h.b(arg12);
        ((api.M7.ValueParameterDescriptorImpl$b) self).t = arg1;
        return;
    }

    /** B0(LJ7/a;Li8/f;I)LJ7/k0; */
    public static Object B0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "newOwner";
        o2 = arg1;
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "newName";
        o6 = arg2;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = api.M7.ValueParameterDescriptorImpl$b.$allocate();
        o5 = ((api.K7.AnnotatedImpl) self).getAnnotations();
        o1 = "<get-annotations>(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o1);
        o7 = ((api.M7.VariableDescriptorImpl) self).getType();
        o1 = "getType(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o1);
        i8 = ((api.M7.ValueParameterDescriptorImpl) self).m0();
        i9 = ((api.M7.ValueParameterDescriptorImpl) self).W();
        i10 = ((api.M7.ValueParameterDescriptorImpl) self).U();
        o11 = ((api.M7.ValueParameterDescriptorImpl) self).d0();
        o12 = api.J7.SourceElement.a;
        o1 = "NO_SOURCE";
        api.kotlin.jvm.internal.Intrinsics.f(o12, o1);
        o13 = api.M7.ValueParameterDescriptorImpl$b$a.$allocate();
        o14 = self;
        ((api.M7.ValueParameterDescriptorImpl$b$a) o13).$init(self);
        i3 = 0;
        o3 = null;
        o1 = o0;
        i4 = arg3;
        ((api.M7.ValueParameterDescriptorImpl$b) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12, o13);
        return o0;
    }

    /** K0()Ljava/util/List; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.ValueParameterDescriptorImpl$b) self).t;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }
}
