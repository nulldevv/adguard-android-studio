package lowered.e7;

/** LazyJavaPackageFragment.kt (e7.h$a) */
public final class LazyJavaPackageFragment$a {
    /** Le7/h; */
    public Object e;

    /** <init>(Le7/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.e7.LazyJavaPackageFragment$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaPackageFragment$a) self).invoke();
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
                    o0 = ((api.e7.LazyJavaPackageFragment$a) self).e;
                    o0 = api.e7.LazyJavaPackageFragment.G0(o0);
                    o0 = ((api.d7.g) o0).a();
                    o0 = ((api.d7.b) o0).o();
                    o1 = ((api.e7.LazyJavaPackageFragment$a) self).e;
                    o1 = ((api.U6.PackageFragmentDescriptorImpl) o1).d();
                    o1 = ((api.q7.FqName) o1).b();
                    o2 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = ((api.j7.PackagePartProvider) o0).a(o1);
                    o1 = ((api.e7.LazyJavaPackageFragment$a) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.z7.JvmClassName.d(o3);
                    o4 = ((api.z7.JvmClassName) o4).e();
                    o4 = api.q7.ClassId.m(o4);
                    o5 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o5 = api.e7.LazyJavaPackageFragment.G0(o1);
                    o5 = ((api.d7.g) o5).a();
                    o5 = ((api.d7.b) o5).j();
                    o6 = api.e7.LazyJavaPackageFragment.I0(o1);
                    o4 = api.j7.KotlinClassFinder$s.b(o5, o4, o6);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    o3 = api.m6.Tuples$t.a(o3, o4);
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
                    o0 = api.n6.L.s(o2);
                    return o0;
            }
        }
    }
}
