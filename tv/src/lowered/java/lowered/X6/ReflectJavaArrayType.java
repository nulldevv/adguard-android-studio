package lowered.X6;

/** ReflectJavaArrayType.kt (X6.k) */
public final class ReflectJavaArrayType {
    /** Ljava/lang/reflect/Type; */
    public Object b;
    /** LX6/z; */
    public Object c;
    /** Ljava/util/Collection; */
    public Object d;
    public boolean e;

    /** <init>(Ljava/lang/reflect/Type;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reflectType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.X6.ReflectJavaType) self).$init();
                    ((api.X6.ReflectJavaArrayType) self).b = arg1;
                    arg1 = ((api.X6.ReflectJavaArrayType) self).Q();
                    i0 = (arg1 instanceof api.java.lang.reflect.GenericArrayType ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.X6.ReflectJavaType.a;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.GenericArrayType.class);
                    arg1 = ((api.java.lang.reflect.GenericArrayType) arg1).getGenericComponentType();
                    o1 = "getGenericComponentType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = ((api.X6.ReflectJavaType$a) o0).a(arg1);
                    block = 5; continue;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = api.X6.ReflectJavaType.a;
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    o1 = "getComponentType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = ((api.X6.ReflectJavaType$a) o0).a(arg1);
                case 5:
                    ((api.X6.ReflectJavaArrayType) self).c = arg1;
                    arg1 = api.n6.q.m();
                    ((api.X6.ReflectJavaArrayType) self).d = arg1;
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Not an array type (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.X6.ReflectJavaArrayType) self).Q();
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "): ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.X6.ReflectJavaArrayType) self).Q();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** Q()Ljava/lang/reflect/Type; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaArrayType) self).b;
        return o0;
    }

    /** R()LX6/z; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaArrayType) self).c;
        return o0;
    }

    /** getAnnotations()Ljava/util/Collection; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaArrayType) self).d;
        return o0;
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X6.ReflectJavaArrayType) self).e;
        return i0;
    }

    /** q()Lh7/x; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaArrayType) self).R();
        return o0;
    }
}
