package lowered.W7;

/** LazyJavaClassDescriptor.kt (W7.f$c) */
public final class LazyJavaClassDescriptor$c {
    /** LW7/f; */
    public Object e;

    /** <init>(LW7/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.W7.LazyJavaClassDescriptor$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.W7.LazyJavaClassDescriptor$c) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W7.LazyJavaClassDescriptor$c) self).e;
                    o0 = ((api.W7.LazyJavaClassDescriptor) o0).M0();
                    o0 = ((api.Z7.z) o0).getTypeParameters();
                    o1 = ((api.W7.LazyJavaClassDescriptor$c) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.Z7.y.class);
                    o4 = api.W7.LazyJavaClassDescriptor.I0(o1);
                    o4 = ((api.V7.g) o4).f();
                    o4 = ((api.V7.k) o4).a(o3);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 4:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = "Parameter ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o3 = " surely belongs to class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o1 = ((api.W7.LazyJavaClassDescriptor) o1).M0();
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ", so it must be resolved";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    return o2;
            }
        }
    }
}
