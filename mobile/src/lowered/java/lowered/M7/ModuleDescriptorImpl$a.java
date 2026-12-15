package lowered.M7;

/** ModuleDescriptorImpl.kt (M7.x$a) */
public final class ModuleDescriptorImpl$a {
    /** LM7/x; */
    public Object e;

    /** <init>(LM7/x;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.M7.ModuleDescriptorImpl$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LM7/i; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.ModuleDescriptorImpl$a) self).e;
                    o0 = api.M7.ModuleDescriptorImpl$x.A0(o0);
                    o1 = ((api.M7.ModuleDescriptorImpl$a) self).e;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.M7.ModuleDescriptorImpl$v) o0).a();
                    o1 = ((api.M7.ModuleDescriptorImpl$a) self).e;
                    ((api.M7.ModuleDescriptorImpl$x) o1).L0();
                    o1 = ((api.M7.ModuleDescriptorImpl$a) self).e;
                    ((api.java.util.List) o0).contains(o1);
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.M7.ModuleDescriptorImpl$x.class);
                    api.M7.ModuleDescriptorImpl$x.K0(o2);
                    block = 2; continue;
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.M7.ModuleDescriptorImpl$x.class);
                    o2 = api.M7.ModuleDescriptorImpl$x.H0(o2);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 5; continue;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "CompositeProvider@ModuleDescriptor for ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.M7.ModuleDescriptorImpl$a) self).e;
                    o2 = ((api.M7.DeclarationDescriptorImpl) o2).getName();
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = api.M7.CompositePackageFragmentProvider.$allocate();
                    ((api.M7.CompositePackageFragmentProvider) o2).$init(o1, o0);
                    return o2;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Dependencies of module ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = api.M7.ModuleDescriptorImpl$x.G0(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " were not set before querying module content";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.ModuleDescriptorImpl$a) self).a();
        return o0;
    }
}
