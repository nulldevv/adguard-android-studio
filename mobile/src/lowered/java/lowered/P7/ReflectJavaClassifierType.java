package lowered.P7;

/** ReflectJavaClassifierType.kt (P7.n) */
public final class ReflectJavaClassifierType {
    /** Ljava/lang/reflect/Type; */
    public Object b;
    /** LZ7/i; */
    public Object c;

    /** <init>(Ljava/lang/reflect/Type;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reflectType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    ((api.P7.ReflectJavaType) self).$init();
                    ((api.P7.ReflectJavaClassifierType) self).b = arg1;
                    arg1 = ((api.P7.ReflectJavaClassifierType) self).Q();
                    i0 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.P7.ReflectJavaClass$l.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    ((api.P7.ReflectJavaClass$l) o0).$init(arg1);
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.reflect.TypeVariable ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.P7.ReflectJavaTypeParameter.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.TypeVariable.class);
                    ((api.P7.ReflectJavaTypeParameter) o0).$init(arg1);
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.reflect.ParameterizedType ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = api.P7.ReflectJavaClass$l.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.ParameterizedType.class);
                    arg1 = ((api.java.lang.reflect.ParameterizedType) arg1).getRawType();
                    o1 = "null cannot be cast to non-null type java.lang.Class<*>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    ((api.P7.ReflectJavaClass$l) o0).$init(arg1);
                case 6:
                    ((api.P7.ReflectJavaClassifierType) self).c = o0;
                    return;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Not a classifier type (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = "): ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** A()Ljava/lang/String; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Type not found: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.P7.ReflectJavaClassifierType) self).Q();
        ((api.java.lang.StringBuilder) o1).append$2(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** F()Ljava/util/List; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ReflectJavaClassifierType) self).Q();
                    o0 = api.P7.d.c(o0);
                    o1 = api.P7.ReflectJavaType.a;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.reflect.Type.class);
                    o3 = ((api.P7.ReflectJavaType$a) o1).a(o3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    return o2;
            }
        }
    }

    /** Q()Ljava/lang/reflect/Type; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaClassifierType) self).b;
        return o0;
    }

    /** e()LZ7/i; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaClassifierType) self).c;
        return o0;
    }

    /** f(Li8/c;)LZ7/a; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** getAnnotations()Ljava/util/Collection; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.f7.q.m();
        return o0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** r()Ljava/lang/String; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaClassifierType) self).Q();
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ReflectJavaClassifierType) self).Q();
                    i1 = (o0 instanceof api.java.lang.Class ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    o0 = ((api.java.lang.Class) o0).getTypeParameters();
                    o1 = "getTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 1;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = i1;
                    block = 4; continue;
                case 3:
                    i0 = i2;
                case 4:
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i2 = i1;
                case 6:
                    return i2;
            }
        }
    }
}
