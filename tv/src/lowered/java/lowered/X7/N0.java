package lowered.X7;

/** X7.N0 */
public final class N0 {
    /** LX7/N0$a; */
    public static Object i;
    public boolean e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X7.N0$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X7.N0$a) o0).$init(o1);
        api.X7.N0.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.X7.N0.i;
        ((api.r6.a) self).$init(o0);
        return;
    }
}
