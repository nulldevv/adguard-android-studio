package lowered.P7;

/** ReflectJavaAnnotationArguments.kt (P7.j) */
public final class ReflectJavaAnnotationArguments$j {
    /** [Ljava/lang/Object; */
    public Object[] c;

    /** <init>(Li8/f;[Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "values";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = 0;
        o0 = null;
        ((api.P7.ReflectJavaAnnotationArguments$f) self).$init(arg1, o0);
        ((api.P7.ReflectJavaAnnotationArguments$j) self).c = arg2;
        return;
    }

    /** e()Ljava/util/List; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ReflectJavaAnnotationArguments$j) self).c;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.P7.ReflectJavaAnnotationArguments$f.b;
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    i6 = 0;
                    o6 = null;
                    o4 = ((api.P7.ReflectJavaAnnotationArguments$a) o5).a(o4, o6);
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }
}
