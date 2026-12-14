package lowered.E7;

/** E7.f$g$b */
public final class f$g$b {

    /** <init>(Ljava/lang/reflect/Field;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "field";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.E7.f$g) self).$init(arg1, arg2, i0, o1);
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.E7.f$g) self).b(arg1);
        o0 = ((api.E7.f) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
        i1 = 0;
        o1 = null;
        arg1 = api.f7.i.f0(arg1);
        ((api.java.lang.reflect.Field) o0).set(o1, arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
