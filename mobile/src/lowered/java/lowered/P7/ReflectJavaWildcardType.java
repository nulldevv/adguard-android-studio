package lowered.P7;

/** ReflectJavaWildcardType.kt (P7.C) */
public final class ReflectJavaWildcardType {
    /** Ljava/lang/reflect/WildcardType; */
    public Object b;
    /** Ljava/util/Collection; */
    public Object c;
    public boolean d;

    /** <init>(Ljava/lang/reflect/WildcardType;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "reflectType";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.P7.ReflectJavaType) self).$init();
        ((api.P7.ReflectJavaWildcardType) self).b = arg1;
        arg1 = api.f7.q.m();
        ((api.P7.ReflectJavaWildcardType) self).c = arg1;
        return;
    }

    /** D()LZ7/x; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaWildcardType) self).R();
        return o0;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.P7.ReflectJavaWildcardType) self).S();
        o0 = ((api.java.lang.reflect.WildcardType) o0).getUpperBounds();
        o1 = "getUpperBounds(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = api.f7.i.J(o0);
        o1 = api.java.lang.Object.class;
        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
        i0 = i0 ^ 1;
        return i0;
    }

    /** Q()Ljava/lang/reflect/Type; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaWildcardType) self).S();
        return o0;
    }

    /** R()LP7/z; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ReflectJavaWildcardType) self).S();
                    o0 = ((api.java.lang.reflect.WildcardType) o0).getUpperBounds();
                    o1 = ((api.P7.ReflectJavaWildcardType) self).S();
                    o1 = ((api.java.lang.reflect.WildcardType) o1).getLowerBounds();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 1;
                    if (i2 > i3) { block = 9; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 > i3) { block = 9; continue; }
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    o0 = api.P7.ReflectJavaType.a;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = api.f7.i.k0(o1);
                    o2 = "single(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Type.class);
                    o0 = ((api.P7.ReflectJavaType$a) o0).a(o1);
                    block = 8; continue;
                case 4:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != i3) { block = 7; continue; }
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = api.f7.i.k0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type.class);
                    o1 = api.java.lang.Object.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = api.P7.ReflectJavaType.a;
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o0 = ((api.P7.ReflectJavaType$a) o1).a(o0);
                    block = 8; continue;
                case 7:
                    o0 = o2;
                case 8:
                    return o0;
                case 9:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Wildcard types with many bounds are not yet supported: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.P7.ReflectJavaWildcardType) self).S();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** S()Ljava/lang/reflect/WildcardType; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaWildcardType) self).b;
        return o0;
    }

    /** getAnnotations()Ljava/util/Collection; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaWildcardType) self).c;
        return o0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.P7.ReflectJavaWildcardType) self).d;
        return i0;
    }
}
