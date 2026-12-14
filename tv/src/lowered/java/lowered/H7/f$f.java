package lowered.H7;

/** H7.f$f */
public abstract class f$f {
    /** LH7/f$f; */
    public static Object a;

    /** a(Ljava/lang/Throwable;)Ljava/lang/RuntimeException; */
    public abstract Object a(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.H7.f$f$a.$allocate();
        ((api.H7.f$f$a) o0).$init();
        api.H7.f$f.a = o0;
        return;
    }
}
