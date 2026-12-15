package lowered.P7;

/** ReflectJavaAnnotationOwner.kt (P7.i) */
public final class ReflectJavaAnnotationOwner$i {

    /** a([Ljava/lang/annotation/Annotation;Li8/c;)LP7/e; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 0;
                    o2 = null;
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i1];
                    o4 = api.s7.JvmClassMapping.a(o3);
                    o4 = api.s7.JvmClassMapping.b(o4);
                    o4 = api.P7.d.a(o4);
                    o4 = ((api.i8.ClassId) o4).b();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, arg2);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o3 = o2;
                case 6:
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    o2 = api.P7.ReflectJavaAnnotation.$allocate();
                    ((api.P7.ReflectJavaAnnotation) o2).$init(o3);
                case 8:
                    return o2;
            }
        }
    }

    /** b([Ljava/lang/annotation/Annotation;)Ljava/util/List; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = api.P7.ReflectJavaAnnotation.$allocate();
                    ((api.P7.ReflectJavaAnnotation) o4).$init(o3);
                    ((api.java.util.Collection) o0).add(o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
