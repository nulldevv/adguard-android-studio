package lowered.E7;

/** ErrorReporter.java (E7.r) */
public abstract class ErrorReporter {
    /** LE7/r; */
    public static Object a;

    /** a(LR6/e;Ljava/util/List;)V */
    public abstract void a(Object arg1, Object arg2);

    /** b(LR6/b;)V */
    public abstract void b(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.E7.ErrorReporter$a.$allocate();
        ((api.E7.ErrorReporter$a) o0).$init();
        api.E7.ErrorReporter.a = o0;
        return;
    }
}
