package lowered.M6;

/** M6.f$g$a */
public final class f$g$a {
    /** Ljava/lang/Object; */
    public Object g;

    /** <init>(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "field";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.M6.f$g) self).$init(arg1, arg2, i0, o1);
        ((api.M6.f$g$a) self).g = arg3;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "args";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.M6.f$g) self).b(arg1);
        o0 = ((api.M6.f) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
        o1 = ((api.M6.f$g$a) self).g;
        arg1 = api.n6.i.I(arg1);
        ((api.java.lang.reflect.Field) o0).set(o1, arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
