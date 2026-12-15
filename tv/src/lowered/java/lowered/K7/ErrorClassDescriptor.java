package lowered.K7;

/** ErrorClassDescriptor.kt (K7.a) */
public final class ErrorClassDescriptor {

    /** <init>(Lq7/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i3 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.K7.ErrorUtils.a;
        o2 = ((api.K7.ErrorUtils) o0).i();
        o4 = api.R6.Modality.OPEN;
        o5 = api.R6.ClassKind.CLASS;
        o6 = api.n6.q.m();
        o10 = api.R6.SourceElement.a;
        i8 = 0;
        o8 = null;
        o9 = api.H7.LockBasedStorageManager.e;
        o1 = self;
        o3 = arg1;
        o7 = o10;
        ((api.U6.ClassDescriptorImpl) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
        arg1 = api.S6.Annotations$g.b;
        arg1 = ((api.S6.Annotations$a$g$a) arg1).b();
        i1 = 1;
        arg1 = api.U6.ClassConstructorDescriptorImpl.k1(self, arg1, i1, o10);
        o1 = api.n6.q.m();
        o2 = api.R6.DescriptorVisibilities.d;
        ((api.U6.ClassConstructorDescriptorImpl) arg1).n1(o1, o2);
        o1 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
        o1 = api.K7.ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        o2 = ((api.U6.DeclarationDescriptorImpl) arg1).getName();
        o2 = ((api.q7.Name) o2).$toString();
        o3 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        o3 = "";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3};
        o1 = api.K7.ErrorUtils.b(o1, o2);
        o2 = api.K7.ErrorType.$allocate();
        o6 = api.K7.ErrorTypeKind.ERROR_CLASS;
        i3 = 0;
        o3 = null;
        o4 = new api.java.lang.String[i3];
        o4 = ((api.K7.ErrorUtils) o0).e(o6, o4);
        o9 = new api.java.lang.String[i3];
        i10 = 24;
        i11 = 0;
        o11 = null;
        i7 = 0;
        o7 = null;
        o3 = o2;
        o5 = o1;
        ((api.K7.ErrorType) o3).$init(o4, o5, o6, o7, i8, o9, i10, o11);
        ((api.U6.FunctionDescriptorImpl) arg1).d1(o2);
        o0 = api.n6.V.c(arg1);
        ((api.U6.ClassDescriptorImpl) self).H0(o1, o0, arg1);
        return;
    }

    /** E(LI7/o0;LJ7/g;)LB7/h; */
    public static Object E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "typeSubstitution";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.K7.ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        o0 = ((api.U6.AbstractClassDescriptor) self).getName();
        o0 = ((api.q7.Name) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        arg1 = ((api.java.lang.Object) arg1).$toString();
        arg1 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) arg1};
        arg1 = api.K7.ErrorUtils.b(arg2, arg1);
        return arg1;
    }

    /** G0(LI7/q0;)LR6/e; */
    public static Object G0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "substitutor";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return self;
    }

    /** c(LI7/q0;)LR6/n; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.K7.ErrorClassDescriptor) self).G0(arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U6.AbstractClassDescriptor) self).getName();
        o0 = ((api.q7.Name) o0).e();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }
}
