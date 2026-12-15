package lowered.I7;

/** JvmBuiltInClassDescriptorFactory.kt (I7.e$a) */
public final class JvmBuiltInClassDescriptorFactory$a {
    /** LI7/e$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.I7.JvmBuiltInClassDescriptorFactory$a.$allocate();
        ((api.I7.JvmBuiltInClassDescriptorFactory$a) o0).$init();
        api.I7.JvmBuiltInClassDescriptorFactory$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(LJ7/H;)LG7/b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "module";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.I7.JvmBuiltInClassDescriptorFactory.g();
                    arg1 = ((api.J7.ModuleDescriptor) arg1).n0(o0);
                    arg1 = ((api.J7.PackageViewDescriptor) arg1).H();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.G7.BuiltInsPackageFragment ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = api.f7.q.l0(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.G7.BuiltInsPackageFragment.class);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J7.ModuleDescriptor.class);
        arg1 = ((api.I7.JvmBuiltInClassDescriptorFactory$a) self).a(arg1);
        return arg1;
    }
}
