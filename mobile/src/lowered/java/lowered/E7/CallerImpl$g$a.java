package lowered.E7;

/** CallerImpl.kt (E7.f$g$a) */
public final class CallerImpl$g$a {
    /** Ljava/lang/Object; */
    public Object boundReceiver;

    /** <init>(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V */
    public static void initialize(Object self, Object field, int notNull, Object boundReceiver) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "field";
        api.kotlin.jvm.internal.Intrinsics.g(field, o0);
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.E7.CallerImpl$g) self).$init(field, notNull, i0, o1);
        ((api.E7.CallerImpl$g$a) self).boundReceiver = boundReceiver;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        ((api.E7.CallerImpl$g) self).b(args);
        o0 = ((api.E7.CallerImpl) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
        o1 = ((api.E7.CallerImpl$g$a) self).boundReceiver;
        args = api.f7.i.I(args);
        ((api.java.lang.reflect.Field) o0).set(o1, args);
        args = api.e7.Unit.a;
        return args;
    }
}
