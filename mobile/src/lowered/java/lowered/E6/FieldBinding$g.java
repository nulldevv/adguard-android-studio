package lowered.E6;

/** FieldBinding.kt (E6.a$g) */
public final class FieldBinding$g {
    /** Ljava/lang/reflect/Method; */
    public Object e;

    /** <init>(Ljava/lang/reflect/Method;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E6.FieldBinding$g) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/squareup/wire/m;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "instance";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E6.FieldBinding$g) self).e;
        i1 = 0;
        o1 = null;
        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message.class);
        arg1 = ((api.E6.FieldBinding$g) self).a(arg1);
        return arg1;
    }
}
