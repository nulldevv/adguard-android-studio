package lowered.E6;

/** FieldBinding.kt (E6.a$h) */
public final class FieldBinding$h {
    /** LE6/a; */
    public Object e;

    /** <init>(LE6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E6.FieldBinding$h) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/squareup/wire/m;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "instance";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.E6.FieldBinding$h) self).e;
        o0 = api.E6.FieldBinding.p(o0);
        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message.class);
        arg1 = ((api.E6.FieldBinding$h) self).a(arg1);
        return arg1;
    }
}
