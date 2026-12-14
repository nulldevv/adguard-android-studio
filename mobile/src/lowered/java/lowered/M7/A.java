package lowered.M7;

/** M7.A */
public abstract class A {
    /** LM7/A$a; */
    public static Object a;

    /** a(LM7/x;Li8/c;Lz8/n;)LJ7/Q; */
    public abstract Object a(Object arg1, Object arg2, Object arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.M7.A$a.a;
        api.M7.A.a = o0;
        return;
    }
}
