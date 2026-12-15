package lowered.U6;

/** EmptyPackageFragmentDesciptor.kt (U6.m) */
public final class EmptyPackageFragmentDesciptor {

    /** <init>(LR6/H;Lq7/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.U6.PackageFragmentDescriptorImpl) self).$init(arg1, arg2);
        return;
    }

    /** G0()LB7/h$b; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.B7.MemberScope$b$h$b.b;
        return o0;
    }

    /** o()LB7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.EmptyPackageFragmentDesciptor) self).G0();
        return o0;
    }
}
