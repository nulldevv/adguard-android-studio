package lowered.W7;

/** JvmPackageScope.kt (W7.d$a) */
public final class JvmPackageScope$a {
    /** LW7/d; */
    public Object e;

    /** <init>(LW7/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.W7.JvmPackageScope$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()[Lt8/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.JvmPackageScope$a) self).e;
                    o0 = api.W7.JvmPackageScope.i(o0);
                    o0 = ((api.W7.LazyJavaPackageFragment) o0).K0();
                    o0 = ((api.java.util.Map) o0).values();
                    o1 = ((api.W7.JvmPackageScope$a) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.b8.KotlinJvmBinaryClass.class);
                    o4 = api.W7.JvmPackageScope.h(o1);
                    o4 = ((api.V7.g) o4).a();
                    o4 = ((api.V7.b) o4).b();
                    o5 = api.W7.JvmPackageScope.i(o1);
                    o3 = ((api.b8.DeserializedDescriptorResolver) o4).b(o5, o3);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    o0 = api.J8.a.b(o2);
                    i1 = 0;
                    o1 = null;
                    o1 = new api.t8.MemberScope$h[i1];
                    o0 = ((api.java.util.Collection) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.t8.MemberScope$h[].class);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.JvmPackageScope$a) self).a();
        return o0;
    }
}
