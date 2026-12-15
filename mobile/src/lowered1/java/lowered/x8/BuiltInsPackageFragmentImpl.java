package lowered.x8;

/** BuiltInsPackageFragmentImpl.kt (x8.c) */
public final class BuiltInsPackageFragmentImpl {
    /** Lx8/c$a; */
    public static Object v;
    public boolean u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.x8.BuiltInsPackageFragmentImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.x8.BuiltInsPackageFragmentImpl$a) o0).$init(o1);
        api.x8.BuiltInsPackageFragmentImpl.v = o0;
        return;
    }

    /** <init>(Li8/c;Lz8/n;LJ7/H;Ld8/m;Le8/a;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.w8.DeserializedPackageFragmentImpl) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.x8.BuiltInsPackageFragmentImpl) self).u = arg6;
        return;
    }

    /** <init>(Li8/c;Lz8/n;LJ7/H;Ld8/m;Le8/a;ZLkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        ((api.x8.BuiltInsPackageFragmentImpl) self).$init(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "builtins package fragment for ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.M7.PackageFragmentDescriptorImpl) self).d();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " from ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = api.q8.DescriptorUtils.p(self);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
