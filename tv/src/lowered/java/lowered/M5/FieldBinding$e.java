package lowered.M5;

/** FieldBinding.kt (M5.a$e) */
public final class FieldBinding$e {
    /** Ljava/lang/reflect/Method; */
    public Object e;

    /** <init>(Ljava/lang/reflect/Method;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.M5.FieldBinding$e) self).e = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.M5.FieldBinding$e) self).e;
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
        ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        ((api.M5.FieldBinding$e) self).a(arg1, arg2);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
