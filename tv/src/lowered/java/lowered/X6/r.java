package lowered.X6;

/** X6.r */
public final class r {
    /** Ljava/lang/reflect/Field; */
    public Object a;

    /** <init>(Ljava/lang/reflect/Field;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "member";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.X6.t) self).$init();
        ((api.X6.r) self).a = arg1;
        return;
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X6.r) self).T();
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
        o0 = ((api.X6.r) self).T();
        return o0;
    }

    /** T()Ljava/lang/reflect/Field; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.r) self).a;
        return o0;
    }

    /** U()LX6/z; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.X6.z.a;
        o1 = ((api.X6.r) self).T();
        o1 = ((api.java.lang.reflect.Field) o1).getGenericType();
        o2 = "getGenericType(...)";
        api.kotlin.jvm.internal.p.e(o1, o2);
        o0 = ((api.X6.z$a) o0).a(o1);
        return o0;
    }

    /** getType()Lh7/x; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.r) self).U();
        return o0;
    }
}
