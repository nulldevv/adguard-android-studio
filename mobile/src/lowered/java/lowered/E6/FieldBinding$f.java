package lowered.E6;

/** FieldBinding.kt (E6.a$f) */
public final class FieldBinding$f {
    /** Ljava/lang/reflect/Field; */
    public Object e;

    /** <init>(Ljava/lang/reflect/Field;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E6.FieldBinding$f) self).e = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E6.FieldBinding$f) self).e;
        ((api.java.lang.reflect.Field) o0).set(arg1, arg2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        ((api.E6.FieldBinding$f) self).a(arg1, arg2);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
