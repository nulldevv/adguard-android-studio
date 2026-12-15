package lowered.X6;

/** ReflectJavaTypeParameter.kt (X6.A) */
public final class ReflectJavaTypeParameter {
    /** Ljava/lang/reflect/TypeVariable; */
    public Object a;

    /** <init>(Ljava/lang/reflect/TypeVariable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "typeVariable";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.X6.ReflectJavaElement) self).$init();
        ((api.X6.ReflectJavaTypeParameter) self).a = arg1;
        return;
    }

    /** Q()Ljava/util/List; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaTypeParameter) self).a;
                    o0 = ((api.java.lang.reflect.TypeVariable) o0).getBounds();
                    o1 = "getBounds(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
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
                    o5 = api.X6.ReflectJavaClassifierType.$allocate();
                    ((api.X6.ReflectJavaClassifierType) o5).$init(o4);
                    ((api.java.util.Collection) o1).add(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.n6.q.O0(o1);
                    o0 = bridge.Runtime.cast(o0, api.X6.ReflectJavaClassifierType.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.X6.ReflectJavaClassifierType) o0).Q();
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o2 = api.java.lang.Object.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.n6.q.m();
                    return o0;
                case 8:
                    return o1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X6.ReflectJavaTypeParameter ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.X6.ReflectJavaTypeParameter) self).a;
                    arg1 = bridge.Runtime.cast(arg1, api.X6.ReflectJavaTypeParameter.class);
                    arg1 = ((api.X6.ReflectJavaTypeParameter) arg1).a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg1);
                    if (iA1 == 0) { block = 3; continue; }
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

    /** f(Lq7/c;)LX6/e; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.X6.ReflectJavaAnnotationOwner$h) self).y();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.reflect.AnnotatedElement) o0).getDeclaredAnnotations();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.X6.ReflectJavaAnnotationOwner$i.a(o0, arg1);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** f(Lq7/c;)Lh7/a; */
    public static Object f$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X6.ReflectJavaAnnotationOwner$h) self).f(arg1);
        return arg1;
    }

    /** getAnnotations()Ljava/util/Collection; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaAnnotationOwner$h) self).getAnnotations();
        return o0;
    }

    /** getAnnotations()Ljava/util/List; */
    public static Object getAnnotations$2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaAnnotationOwner$h) self).y();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.reflect.AnnotatedElement) o0).getDeclaredAnnotations();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.X6.ReflectJavaAnnotationOwner$i.b(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.n6.q.m();
                case 4:
                    return o0;
            }
        }
    }

    /** getName()Lq7/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X6.ReflectJavaTypeParameter) self).a;
        o0 = ((api.java.lang.reflect.TypeVariable) o0).getName();
        o0 = api.q7.Name.j(o0);
        o1 = "identifier(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** getUpperBounds()Ljava/util/Collection; */
    public static Object getUpperBounds(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaTypeParameter) self).Q();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X6.ReflectJavaTypeParameter) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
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
        o1 = api.X6.ReflectJavaTypeParameter.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X6.ReflectJavaTypeParameter) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** y()Ljava/lang/reflect/AnnotatedElement; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaTypeParameter) self).a;
                    i1 = (o0 instanceof api.java.lang.reflect.AnnotatedElement ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.AnnotatedElement.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }
}
