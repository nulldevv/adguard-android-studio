package lowered.X6;

/** ReflectJavaPrimitiveType.kt (X6.x) */
public final class ReflectJavaPrimitiveType {
    /** Ljava/lang/Class; */
    public Object b;
    /** Ljava/util/Collection; */
    public Object c;
    public boolean d;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "reflectType";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.X6.ReflectJavaType) self).$init();
        ((api.X6.ReflectJavaPrimitiveType) self).b = arg1;
        arg1 = api.n6.q.m();
        ((api.X6.ReflectJavaPrimitiveType) self).c = arg1;
        return;
    }

    /** Q()Ljava/lang/reflect/Type; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaPrimitiveType) self).R();
        return o0;
    }

    /** R()Ljava/lang/Class; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaPrimitiveType) self).b;
        return o0;
    }

    /** getAnnotations()Ljava/util/Collection; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaPrimitiveType) self).c;
        return o0;
    }

    /** getType()LO6/i; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaPrimitiveType) self).R();
                    o1 = api.java.lang.Void.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.X6.ReflectJavaPrimitiveType) self).R();
                    o0 = ((api.java.lang.Class) o0).getName();
                    o0 = api.z7.JvmPrimitiveType.get(o0);
                    o0 = ((api.z7.JvmPrimitiveType) o0).getPrimitiveType();
                case 3:
                    return o0;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X6.ReflectJavaPrimitiveType) self).d;
        return i0;
    }
}
