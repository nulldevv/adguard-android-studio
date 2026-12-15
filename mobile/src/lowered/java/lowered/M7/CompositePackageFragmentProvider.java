package lowered.M7;

/** CompositePackageFragmentProvider.kt (M7.i) */
public final class CompositePackageFragmentProvider {
    /** Ljava/util/List; */
    public Object a;
    public String b;

    /** <init>(Ljava/util/List;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "providers";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "debugName";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M7.CompositePackageFragmentProvider) self).a = arg1;
        ((api.M7.CompositePackageFragmentProvider) self).b = arg2;
        ((api.java.util.List) arg1).size();
        arg1 = api.f7.q.d1(arg1);
        ((api.java.util.Set) arg1).size();
        return;
    }

    /** a(Li8/c;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.M7.CompositePackageFragmentProvider) self).a;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.PackageFragmentProvider$M.class);
                    api.J7.PackageFragmentProvider$O.a(o2, arg1, o0);
                    block = 1; continue;
                case 3:
                    arg1 = api.f7.q.Z0(o0);
                    return arg1;
            }
        }
    }

    /** b(Li8/c;Ljava/util/Collection;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "packageFragments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.M7.CompositePackageFragmentProvider) self).a;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.PackageFragmentProvider$M.class);
                    api.J7.PackageFragmentProvider$O.a(o1, arg1, arg2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(Li8/c;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.M7.CompositePackageFragmentProvider) self).a;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.J7.PackageFragmentProvider$M.class);
                    i1 = api.J7.PackageFragmentProvider$O.b(o1, arg1);
                    if (i1 != 0) { block = 4; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    return i2;
            }
        }
    }

    /** l(Li8/c;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameFilter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    o1 = ((api.M7.CompositePackageFragmentProvider) self).a;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.PackageFragmentProvider$M.class);
                    o2 = ((api.J7.PackageFragmentProvider$M) o2).l(arg1, arg2);
                    ((api.java.util.AbstractCollection) o0).addAll(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.CompositePackageFragmentProvider) self).b;
        return o0;
    }
}
