package lowered.E7;

/** E7.f$f$a */
public final class f$f$a {
    /** Ljava/lang/Object; */
    public Object f;

    /** <init>(Ljava/lang/reflect/Field;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "field";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.E7.f$f) self).$init(arg1, i0, o1);
        ((api.E7.f$f$a) self).f = arg2;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "args";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.E7.f) self).b(arg1);
        arg1 = ((api.E7.f) self).getMember();
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.reflect.Field.class);
        o0 = ((api.E7.f$f$a) self).f;
        arg1 = ((api.java.lang.reflect.Field) arg1).get(o0);
        return arg1;
    }
}
