package lowered.M5;

/** FieldBinding.kt (M5.a$c) */
public final class FieldBinding$c {
    /** Ljava/lang/reflect/Field; */
    public Object e;

    /** <init>(Ljava/lang/reflect/Field;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.M5.FieldBinding$c) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/squareup/wire/m$a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.M5.FieldBinding$c) self).e;
        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        arg1 = ((api.M5.FieldBinding$c) self).a(arg1);
        return arg1;
    }
}
