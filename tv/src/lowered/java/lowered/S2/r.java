package lowered.S2;

/** S2.r */
public abstract class r {
    /** LS2/r$a; */
    public static Object a;

    /** a(Ljava/lang/String;)LS2/r; */
    public abstract Object a(String arg1);

    /** b(Z)LS2/r; */
    public abstract Object b(boolean arg1);

    /** c(Ljava/lang/String;)LS2/r; */
    public abstract Object c(String arg1);

    /** d(Ljava/lang/String;Ljava/lang/String;)LS2/r; */
    public abstract Object d(String arg1, String arg2);

    /** e(I)LS2/r; */
    public abstract Object e(int arg1);

    /** f(I)LS2/r; */
    public abstract Object f(int arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.S2.r$a.a;
        api.S2.r.a = o0;
        return;
    }
}
