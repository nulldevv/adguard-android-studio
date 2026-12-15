package lowered.E7;

/** CallerImpl.kt (E7.f$f$a) */
public final class CallerImpl$f$a {
    /** Ljava/lang/Object; */
    public Object boundReceiver;

    /** <init>(Ljava/lang/reflect/Field;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object field, Object boundReceiver) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "field";
        api.kotlin.jvm.internal.Intrinsics.g(field, o0);
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        ((api.E7.CallerImpl$f) self).$init(field, i0, o1);
        ((api.E7.CallerImpl$f$a) self).boundReceiver = boundReceiver;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        ((api.E7.CallerImpl) self).b(args);
        args = ((api.E7.CallerImpl) self).getMember();
        args = bridge.Runtime.cast(args, api.java.lang.reflect.Field.class);
        o0 = ((api.E7.CallerImpl$f$a) self).boundReceiver;
        args = ((api.java.lang.reflect.Field) args).get(o0);
        return args;
    }
}
