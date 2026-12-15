package lowered.w8;

/** DeserializedPackageFragmentImpl.kt (w8.p) */
public final class DeserializedPackageFragmentImpl {
    /** Lf8/a; */
    public Object o;
    /** Ly8/f; */
    public Object p;
    /** Lf8/d; */
    public Object q;
    /** Lw8/z; */
    public Object r;
    /** Ld8/m; */
    public Object s;
    /** Lt8/h; */
    public Object t;

    /** <init>(Li8/c;Lz8/n;LJ7/H;Ld8/m;Lf8/a;Ly8/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "metadataVersion";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        ((api.w8.DeserializedPackageFragment) self).$init(arg1, arg2, arg3);
        ((api.w8.DeserializedPackageFragmentImpl) self).o = arg5;
        ((api.w8.DeserializedPackageFragmentImpl) self).p = arg6;
        arg1 = api.f8.NameResolverImpl.$allocate();
        arg2 = ((api.d8.ProtoBuf$m) arg4).O();
        arg3 = "getStrings(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
        arg3 = ((api.d8.ProtoBuf$m) arg4).N();
        arg6 = "getQualifiedNames(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, arg6);
        ((api.f8.NameResolverImpl) arg1).$init(arg2, arg3);
        ((api.w8.DeserializedPackageFragmentImpl) self).q = arg1;
        arg2 = api.w8.ProtoBasedClassDataFinder.$allocate();
        arg3 = api.w8.DeserializedPackageFragmentImpl$a.$allocate();
        ((api.w8.DeserializedPackageFragmentImpl$a) arg3).$init(self);
        ((api.w8.ProtoBasedClassDataFinder) arg2).$init(arg4, arg1, arg5, arg3);
        ((api.w8.DeserializedPackageFragmentImpl) self).r = arg2;
        ((api.w8.DeserializedPackageFragmentImpl) self).s = arg4;
        return;
    }

    /** J0(Lw8/p;)Ly8/f; */
    public static Object J0(Object arg1) throws Throwable {
        arg1 = ((api.w8.DeserializedPackageFragmentImpl) arg1).p;
        return arg1;
    }

    /** G0()Lw8/h; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.DeserializedPackageFragmentImpl) self).K0();
        return o0;
    }

    /** I0(Lw8/k;)V */
    public static void I0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "components";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.w8.DeserializedPackageFragmentImpl) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.w8.DeserializedPackageFragmentImpl) self).s = o1;
                    o1 = api.y8.DeserializedPackageMemberScope.$allocate();
                    o4 = ((api.d8.ProtoBuf$m) o0).M();
                    o0 = "getPackage(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o5 = ((api.w8.DeserializedPackageFragmentImpl) self).q;
                    o6 = ((api.w8.DeserializedPackageFragmentImpl) self).o;
                    o7 = ((api.w8.DeserializedPackageFragmentImpl) self).p;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "scope of ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o9 = ((api.java.lang.StringBuilder) o0).$toString();
                    o10 = api.w8.DeserializedPackageFragmentImpl$b.$allocate();
                    ((api.w8.DeserializedPackageFragmentImpl$b) o10).$init(self);
                    o2 = o1;
                    o3 = self;
                    o8 = arg1;
                    ((api.y8.DeserializedPackageMemberScope) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10);
                    ((api.w8.DeserializedPackageFragmentImpl) self).t = o1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Repeated call to DeserializedPackageFragmentImpl::initialize";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** K0()Lw8/z; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.DeserializedPackageFragmentImpl) self).r;
        return o0;
    }

    /** p()Lt8/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w8.DeserializedPackageFragmentImpl) self).t;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "_memberScope";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }
}
