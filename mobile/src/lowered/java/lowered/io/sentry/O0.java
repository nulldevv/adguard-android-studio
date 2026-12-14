package lowered.io.sentry;

/** io.sentry.O0 */
public final class O0 {
    /** Ljava/lang/Class; */
    public Object a;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.O0) self).a = arg1;
        return;
    }

    /** a(Ljava/lang/Class;)Lio/sentry/O0; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.O0.$allocate();
        ((api.io.sentry.O0) o0).$init(arg1);
        return o0;
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.io.sentry.O0) self).a;
        i1 = 0;
        o1 = null;
        o0 = ((api.java.lang.Class) o0).getDeclaredConstructor(o1);
        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o1);
        return o0;
    }
}
