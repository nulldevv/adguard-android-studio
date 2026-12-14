package lowered.J7;

/** J7.b0 */
public abstract class b0 {
    /** LJ7/b0; */
    public static Object a;

    /** a()LJ7/c0; */
    public abstract Object a();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.J7.b0$a.$allocate();
        ((api.J7.b0$a) o0).$init();
        api.J7.b0.a = o0;
        return;
    }
}
