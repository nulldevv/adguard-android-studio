package lowered.U6;

/** PackageFragmentDescriptorImpl.kt (U6.z) */
public final class PackageFragmentDescriptorImpl {
    /** Lq7/c; */
    public Object l;
    public String m;

    /** <init>(LR6/H;Lq7/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.S6.Annotations$g.b;
        o0 = ((api.S6.Annotations$a$g$a) o0).b();
        o1 = ((api.q7.FqName) arg2).h();
        o2 = api.R6.SourceElement.a;
        ((api.U6.DeclarationDescriptorNonRootImpl) self).$init(arg1, o0, o1, o2);
        ((api.U6.PackageFragmentDescriptorImpl) self).l = arg2;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "package ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg2);
        arg2 = " of ";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.U6.PackageFragmentDescriptorImpl) self).m = arg1;
        return;
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "visitor";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.R6.DeclarationDescriptorVisitor) arg1).b(self, arg2);
        return arg1;
    }

    /** b()LR6/H; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U6.DeclarationDescriptorNonRootImpl) self).$parent$b();
        o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor";
        api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.R6.ModuleDescriptor.class);
        return o0;
    }

    /** b()LR6/m; */
    public static Object b$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PackageFragmentDescriptorImpl) self).b();
        return o0;
    }

    /** d()Lq7/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PackageFragmentDescriptorImpl) self).l;
        return o0;
    }

    /** getSource()LR6/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.R6.SourceElement.a;
        o1 = "NO_SOURCE";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PackageFragmentDescriptorImpl) self).m;
        return o0;
    }
}
