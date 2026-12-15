package lowered.M7;

/** PackageFragmentDescriptorImpl.kt (M7.z) */
public final class PackageFragmentDescriptorImpl {
    /** Li8/c; */
    public Object l;
    public String m;

    /** <init>(LJ7/H;Li8/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.K7.Annotations$g.a;
        o0 = ((api.K7.Annotations$a$g$a) o0).b();
        o1 = ((api.i8.FqName) arg2).h();
        o2 = api.J7.SourceElement.a;
        ((api.M7.DeclarationDescriptorNonRootImpl) self).$init(arg1, o0, o1, o2);
        ((api.M7.PackageFragmentDescriptorImpl) self).l = arg2;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "package ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg2);
        arg2 = " of ";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.M7.PackageFragmentDescriptorImpl) self).m = arg1;
        return;
    }

    /** b()LJ7/H; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M7.DeclarationDescriptorNonRootImpl) self).$parent$b();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.ModuleDescriptor.class);
        return o0;
    }

    /** b()LJ7/m; */
    public static Object b$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.PackageFragmentDescriptorImpl) self).b();
        return o0;
    }

    /** d()Li8/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.PackageFragmentDescriptorImpl) self).l;
        return o0;
    }

    /** getSource()LJ7/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J7.SourceElement.a;
        o1 = "NO_SOURCE";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "visitor";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.J7.DeclarationDescriptorVisitor) arg1).i(self, arg2);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.PackageFragmentDescriptorImpl) self).m;
        return o0;
    }
}
