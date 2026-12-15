package lowered.J7;

/** PackageFragmentProviderImpl.kt (J7.N) */
public final class PackageFragmentProviderImpl {
    /** Ljava/util/Collection; */
    public Object a;

    /** <init>(Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "packageFragments";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J7.PackageFragmentProviderImpl) self).a = arg1;
        return;
    }

    /** a(Li8/c;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.PackageFragmentProviderImpl) self).a;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.J7.PackageFragmentDescriptor.class);
                    o3 = ((api.J7.PackageFragmentDescriptor) o3).d();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, arg1);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** b(Li8/c;Ljava/util/Collection;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "packageFragments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.J7.PackageFragmentProviderImpl) self).a;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.J7.PackageFragmentDescriptor.class);
                    o2 = ((api.J7.PackageFragmentDescriptor) o2).d();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) arg2).add(o1);
                    block = 1; continue;
                case 4:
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
                    o0 = ((api.J7.PackageFragmentProviderImpl) self).a;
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
                    o1 = bridge.Runtime.cast(o1, api.J7.PackageFragmentDescriptor.class);
                    o1 = ((api.J7.PackageFragmentDescriptor) o1).d();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (i1 == 0) { block = 4; continue; }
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
        Object o0 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "nameFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = ((api.J7.PackageFragmentProviderImpl) self).a;
        arg2 = api.f7.q.Z(arg2);
        o0 = api.J7.PackageFragmentProviderImpl$a.e;
        arg2 = api.M8.k.y(arg2, o0);
        o0 = api.J7.PackageFragmentProviderImpl$b.$allocate();
        ((api.J7.PackageFragmentProviderImpl$b) o0).$init(arg1);
        arg1 = api.M8.k.o(arg2, o0);
        arg1 = api.M8.k.F(arg1);
        return arg1;
    }
}
