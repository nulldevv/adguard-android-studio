package lowered.P3;

/** P3.r */
public abstract class r {
    /** LP3/r$a; */
    public static Object a;

    /** a(Ljava/lang/String;)LP3/r; */
    public abstract Object a(String arg1);

    /** b(Z)LP3/r; */
    public abstract Object b(boolean arg1);

    /** c(Ljava/lang/String;)LP3/r; */
    public abstract Object c(String arg1);

    /** d(Ljava/lang/String;Ljava/lang/String;)LP3/r; */
    public abstract Object d(String arg1, String arg2);

    /** e(I)LP3/r; */
    public abstract Object e(int arg1);

    /** f(I)LP3/r; */
    public abstract Object f(int arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.P3.r$a.a;
        api.P3.r.a = o0;
        return;
    }
}
