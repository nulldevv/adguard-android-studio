package lowered.P8;

/** P8.N0 */
public final class N0 {
    /** LP8/N0$a; */
    public static Object i;
    public boolean e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P8.N0$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P8.N0$a) o0).$init(o1);
        api.P8.N0.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.P8.N0.i;
        ((api.j7.a) self).$init(o0);
        return;
    }
}
