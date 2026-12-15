package lowered.Q6;

/** JvmBuiltInClassDescriptorFactory.kt (Q6.e$a) */
public final class JvmBuiltInClassDescriptorFactory$a {
    /** LQ6/e$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.Q6.JvmBuiltInClassDescriptorFactory$a.$allocate();
        ((api.Q6.JvmBuiltInClassDescriptorFactory$a) o0).$init();
        api.Q6.JvmBuiltInClassDescriptorFactory$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(LR6/H;)LO6/b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "module";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.Q6.JvmBuiltInClassDescriptorFactory.g();
                    arg1 = ((api.R6.ModuleDescriptor) arg1).r0(o0);
                    arg1 = ((api.R6.PackageViewDescriptor) arg1).F();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.O6.BuiltInsPackageFragment ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = api.n6.q.m0(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.O6.BuiltInsPackageFragment.class);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.R6.ModuleDescriptor.class);
        arg1 = ((api.Q6.JvmBuiltInClassDescriptorFactory$a) self).a(arg1);
        return arg1;
    }
}
