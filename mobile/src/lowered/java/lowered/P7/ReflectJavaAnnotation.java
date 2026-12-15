package lowered.P7;

/** ReflectJavaAnnotation.kt (P7.e) */
public final class ReflectJavaAnnotation {
    /** Ljava/lang/annotation/Annotation; */
    public Object a;

    /** <init>(Ljava/lang/annotation/Annotation;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "annotation";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.P7.ReflectJavaElement) self).$init();
        ((api.P7.ReflectJavaAnnotation) self).a = arg1;
        return;
    }

    /** Q()Ljava/lang/annotation/Annotation; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaAnnotation) self).a;
        return o0;
    }

    /** R()LP7/l; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.P7.ReflectJavaClass$l.$allocate();
        o1 = ((api.P7.ReflectJavaAnnotation) self).a;
        o1 = api.s7.JvmClassMapping.a(o1);
        o1 = api.s7.JvmClassMapping.b(o1);
        ((api.P7.ReflectJavaClass$l) o0).$init(o1);
        return o0;
    }

    /** a()LZ7/g; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaAnnotation) self).R();
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.P7.ReflectJavaAnnotation ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.P7.ReflectJavaAnnotation) self).a;
                    arg1 = bridge.Runtime.cast(arg1, api.P7.ReflectJavaAnnotation.class);
                    arg1 = ((api.P7.ReflectJavaAnnotation) arg1).a;
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** getArguments()Ljava/util/Collection; */
    public static Object getArguments(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ReflectJavaAnnotation) self).a;
                    o0 = api.s7.JvmClassMapping.a(o0);
                    o0 = api.s7.JvmClassMapping.b(o0);
                    o0 = ((api.java.lang.Class) o0).getDeclaredMethods();
                    o1 = "getDeclaredMethods(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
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
                    o6 = ((api.P7.ReflectJavaAnnotation) self).a;
                    i7 = 0;
                    o7 = null;
                    o6 = ((api.java.lang.reflect.Method) o4).invoke(o6, o7);
                    o7 = "invoke(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    o4 = ((api.java.lang.reflect.Method) o4).getName();
                    o4 = api.i8.Name.j(o4);
                    o4 = ((api.P7.ReflectJavaAnnotationArguments$a) o5).a(o6, o4);
                    ((api.java.util.Collection) o1).add(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.P7.ReflectJavaAnnotation) self).a;
        i0 = api.java.lang.System.identityHashCode(o0);
        return i0;
    }

    /** j()Li8/b; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaAnnotation) self).a;
        o0 = api.s7.JvmClassMapping.a(o0);
        o0 = api.s7.JvmClassMapping.b(o0);
        o0 = api.P7.d.a(o0);
        return o0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.P7.ReflectJavaAnnotation.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P7.ReflectJavaAnnotation) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** x()Z */
    public static int x(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
