package lowered.E7;

/** DeserializedPackageFragmentImpl.kt (E7.p) */
public final class DeserializedPackageFragmentImpl {
    /** Ln7/a; */
    public Object o;
    /** LG7/f; */
    public Object p;
    /** Ln7/d; */
    public Object q;
    /** LE7/z; */
    public Object r;
    /** Ll7/m; */
    public Object s;
    /** LB7/h; */
    public Object t;

    /** <init>(Lq7/c;LH7/n;LR6/H;Ll7/m;Ln7/a;LG7/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
        o0 = "metadataVersion";
        api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
        ((api.E7.DeserializedPackageFragment) self).$init(arg1, arg2, arg3);
        ((api.E7.DeserializedPackageFragmentImpl) self).o = arg5;
        ((api.E7.DeserializedPackageFragmentImpl) self).p = arg6;
        arg1 = api.n7.NameResolverImpl.$allocate();
        arg2 = ((api.l7.ProtoBuf$m) arg4).O();
        arg3 = "getStrings(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, arg3);
        arg3 = ((api.l7.ProtoBuf$m) arg4).N();
        arg6 = "getQualifiedNames(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg3, arg6);
        ((api.n7.NameResolverImpl) arg1).$init(arg2, arg3);
        ((api.E7.DeserializedPackageFragmentImpl) self).q = arg1;
        arg2 = api.E7.ProtoBasedClassDataFinder.$allocate();
        arg3 = api.E7.DeserializedPackageFragmentImpl$a.$allocate();
        ((api.E7.DeserializedPackageFragmentImpl$a) arg3).$init(self);
        ((api.E7.ProtoBasedClassDataFinder) arg2).$init(arg4, arg1, arg5, arg3);
        ((api.E7.DeserializedPackageFragmentImpl) self).r = arg2;
        ((api.E7.DeserializedPackageFragmentImpl) self).s = arg4;
        return;
    }

    /** J0(LE7/p;)LG7/f; */
    public static Object J0(Object arg1) throws Throwable {
        arg1 = ((api.E7.DeserializedPackageFragmentImpl) arg1).p;
        return arg1;
    }

    /** G0()LE7/h; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.DeserializedPackageFragmentImpl) self).K0();
        return o0;
    }

    /** I0(LE7/k;)V */
    public static void I0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "components";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.E7.DeserializedPackageFragmentImpl) self).s;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.E7.DeserializedPackageFragmentImpl) self).s = o1;
                    o1 = api.G7.DeserializedPackageMemberScope.$allocate();
                    o4 = ((api.l7.ProtoBuf$m) o0).M();
                    o0 = "getPackage(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o0);
                    o5 = ((api.E7.DeserializedPackageFragmentImpl) self).q;
                    o6 = ((api.E7.DeserializedPackageFragmentImpl) self).o;
                    o7 = ((api.E7.DeserializedPackageFragmentImpl) self).p;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "scope of ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o9 = ((api.java.lang.StringBuilder) o0).$toString();
                    o10 = api.E7.DeserializedPackageFragmentImpl$b.$allocate();
                    ((api.E7.DeserializedPackageFragmentImpl$b) o10).$init(self);
                    o2 = o1;
                    o3 = self;
                    o8 = arg1;
                    ((api.G7.DeserializedPackageMemberScope) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10);
                    ((api.E7.DeserializedPackageFragmentImpl) self).t = o1;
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

    /** K0()LE7/z; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E7.DeserializedPackageFragmentImpl) self).r;
        return o0;
    }

    /** o()LB7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.DeserializedPackageFragmentImpl) self).t;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "_memberScope";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }
}
