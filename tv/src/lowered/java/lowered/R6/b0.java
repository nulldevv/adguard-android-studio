package lowered.R6;

/** R6.b0 */
public abstract class b0 {
    /** LR6/b0; */
    public static Object a;

    /** a()LR6/c0; */
    public abstract Object a();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.R6.b0$a.$allocate();
        ((api.R6.b0$a) o0).$init();
        api.R6.b0.a = o0;
        return;
    }
}
