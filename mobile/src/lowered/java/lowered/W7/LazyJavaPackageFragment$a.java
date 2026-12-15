package lowered.W7;

/** LazyJavaPackageFragment.kt (W7.h$a) */
public final class LazyJavaPackageFragment$a {
    /** LW7/h; */
    public Object e;

    /** <init>(LW7/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.W7.LazyJavaPackageFragment$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaPackageFragment$a) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.LazyJavaPackageFragment$a) self).e;
                    o0 = api.W7.LazyJavaPackageFragment.G0(o0);
                    o0 = ((api.V7.g) o0).a();
                    o0 = ((api.V7.b) o0).o();
                    o1 = ((api.W7.LazyJavaPackageFragment$a) self).e;
                    o1 = ((api.M7.PackageFragmentDescriptorImpl) o1).d();
                    o1 = ((api.i8.FqName) o1).b();
                    o2 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o0 = ((api.b8.PackagePartProvider) o0).a(o1);
                    o1 = ((api.W7.LazyJavaPackageFragment$a) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.r8.JvmClassName.d(o3);
                    o4 = ((api.r8.JvmClassName) o4).e();
                    o4 = api.i8.ClassId.m(o4);
                    o5 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o5 = api.W7.LazyJavaPackageFragment.G0(o1);
                    o5 = ((api.V7.g) o5).a();
                    o5 = ((api.V7.b) o5).j();
                    o6 = api.W7.LazyJavaPackageFragment.I0(o1);
                    o4 = api.b8.KotlinClassFinder$s.b(o5, o4, o6);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    o3 = api.e7.Tuples$t.a(o3, o4);
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (o3 == null) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 7:
                    o0 = api.f7.L.s(o2);
                    return o0;
            }
        }
    }
}
