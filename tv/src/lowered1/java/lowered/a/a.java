package lowered.a;

/** a.a */
public final class a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/StackTraceElement; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Exception.$allocate();
        ((api.java.lang.Exception) o0).$init();
        o1 = api.a.c.class;
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        o0 = api.a.b.a(o0, o1);
        return o0;
    }
}
