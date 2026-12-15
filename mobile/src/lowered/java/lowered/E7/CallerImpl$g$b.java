package lowered.E7;

/** CallerImpl.kt (E7.f$g$b) */
public final class CallerImpl$g$b {

    /** <init>(Ljava/lang/reflect/Field;Z)V */
    public static void initialize(Object self, Object field, int notNull) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "field";
        api.kotlin.jvm.internal.Intrinsics.g(field, o0);
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.E7.CallerImpl$g) self).$init(field, notNull, i0, o1);
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        ((api.E7.CallerImpl$g) self).b(args);
        o0 = ((api.E7.CallerImpl) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
        i1 = 0;
        o1 = null;
        args = api.f7.i.f0(args);
        ((api.java.lang.reflect.Field) o0).set(o1, args);
        args = api.e7.Unit.a;
        return args;
    }
}
