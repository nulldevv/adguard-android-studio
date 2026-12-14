package lowered.M5;

/** M5.a$f */
public final class a$f {
    /** Ljava/lang/reflect/Field; */
    public Object e;

    /** <init>(Ljava/lang/reflect/Field;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.M5.a$f) self).e = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.M5.a$f) self).e;
        ((api.java.lang.reflect.Field) o0).set(arg1, arg2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.m$a.class);
        ((api.M5.a$f) self).a(arg1, arg2);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
