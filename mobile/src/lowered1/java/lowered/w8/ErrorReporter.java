package lowered.w8;

/** ErrorReporter.java (w8.r) */
public abstract class ErrorReporter {
    /** Lw8/r; */
    public static Object a;

    /** a(LJ7/e;Ljava/util/List;)V */
    public abstract void a(Object arg1, Object arg2);

    /** b(LJ7/b;)V */
    public abstract void b(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.w8.ErrorReporter$a.$allocate();
        ((api.w8.ErrorReporter$a) o0).$init();
        api.w8.ErrorReporter.a = o0;
        return;
    }
}
