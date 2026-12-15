package lowered.X6;

/** ReflectJavaField.kt (X6.r) */
public final class ReflectJavaField {
    /** Ljava/lang/reflect/Field; */
    public Object a;

    /** <init>(Ljava/lang/reflect/Field;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "member";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.X6.ReflectJavaMember$t) self).$init();
        ((api.X6.ReflectJavaField) self).a = arg1;
        return;
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X6.ReflectJavaField) self).T();
        i0 = ((api.java.lang.reflect.Field) o0).isEnumConstant();
        return i0;
    }

    /** O()Z */
    public static int O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** R()Ljava/lang/reflect/Member; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaField) self).T();
        return o0;
    }

    /** T()Ljava/lang/reflect/Field; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaField) self).a;
        return o0;
    }

    /** U()LX6/z; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.X6.ReflectJavaType.a;
        o1 = ((api.X6.ReflectJavaField) self).T();
        o1 = ((api.java.lang.reflect.Field) o1).getGenericType();
        o2 = "getGenericType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o0 = ((api.X6.ReflectJavaType$a) o0).a(o1);
        return o0;
    }

    /** getType()Lh7/x; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaField) self).U();
        return o0;
    }
}
