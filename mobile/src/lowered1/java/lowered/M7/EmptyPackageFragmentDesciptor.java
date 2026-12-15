package lowered.M7;

/** EmptyPackageFragmentDesciptor.kt (M7.m) */
public final class EmptyPackageFragmentDesciptor {

    /** <init>(LJ7/H;Li8/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.M7.PackageFragmentDescriptorImpl) self).$init(arg1, arg2);
        return;
    }

    /** G0()Lt8/h$b; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.t8.MemberScope$b$h$b.b;
        return o0;
    }

    /** p()Lt8/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.EmptyPackageFragmentDesciptor) self).G0();
        return o0;
    }
}
