package lowered.r8;

/** JavaDescriptorResolver.kt (r8.c) */
public final class JavaDescriptorResolver {
    /** LV7/f; */
    public Object a;
    /** LT7/g; */
    public Object b;

    /** <init>(LV7/f;LT7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "packageFragmentProvider";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "javaResolverCache";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.r8.JavaDescriptorResolver) self).a = arg1;
        ((api.r8.JavaDescriptorResolver) self).b = arg2;
        return;
    }

    /** a()LV7/f; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r8.JavaDescriptorResolver) self).a;
        return o0;
    }

    /** b(LZ7/g;)LJ7/e; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "javaClass";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.Z7.g) arg1).d();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.Z7.g) arg1).I();
                    o2 = api.Z7.D.SOURCE;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    arg1 = ((api.r8.JavaDescriptorResolver) self).b;
                    arg1 = ((api.T7.JavaResolverCache) arg1).b(o0);
                    return arg1;
                case 3:
                    o1 = ((api.Z7.g) arg1).m();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 13; continue; }
                case 4:
                    o0 = ((api.r8.JavaDescriptorResolver) self).b(o1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.J7.ClassDescriptor) o0).s0();
                    block = 7; continue;
                case 6:
                    o0 = o2;
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.Z7.t) arg1).getName();
                    o1 = api.R7.LookupLocation$d.FROM_JAVA_LOADER;
                    arg1 = ((api.t8.ResolutionScope) o0).e(arg1, o1);
                    block = 10; continue;
                case 9:
                    arg1 = o2;
                case 10:
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.J7.ClassDescriptor.class);
                case 12:
                    return o2;
                case 13:
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    return o2;
                case 15:
                    o1 = ((api.r8.JavaDescriptorResolver) self).a;
                    o0 = ((api.i8.FqName) o0).e();
                    o3 = "parent(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    o0 = ((api.V7.LazyJavaPackageFragmentProvider) o1).a(o0);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.W7.LazyJavaPackageFragment.class);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o2 = ((api.W7.LazyJavaPackageFragment) o0).J0(arg1);
                case 17:
                    return o2;
            }
        }
    }
}
