package lowered.e7;

/** LazyJavaAnnotationDescriptor.kt (e7.e$a) */
public final class LazyJavaAnnotationDescriptor$a {
    /** Le7/e; */
    public Object e;

    /** <init>(Le7/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.e7.LazyJavaAnnotationDescriptor$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e7.LazyJavaAnnotationDescriptor$a) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJavaAnnotationDescriptor$a) self).e;
                    o0 = api.e7.LazyJavaAnnotationDescriptor.e(o0);
                    o0 = ((api.h7.a) o0).getArguments();
                    o1 = ((api.e7.LazyJavaAnnotationDescriptor$a) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h7.b.class);
                    o4 = ((api.h7.b) o3).getName();
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    o4 = api.a7.JvmAnnotationNames$B.c;
                case 4:
                    o3 = api.e7.LazyJavaAnnotationDescriptor.f(o1, o3);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o3 = api.m6.Tuples$t.a(o4, o3);
                    block = 7; continue;
                case 6:
                    i3 = 0;
                    o3 = null;
                case 7:
                    if (o3 == null) { block = 1; continue; }
                case 8:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 9:
                    o0 = api.n6.L.s(o2);
                    return o0;
            }
        }
    }
}
