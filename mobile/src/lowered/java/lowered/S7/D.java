package lowered.S7;

/** S7.D */
public abstract class D {
    /** LS7/D$a; */
    public static Object a;

    /** a(Li8/c;)Ljava/lang/Object; */
    public abstract Object a(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.S7.D$a.a;
        api.S7.D.a = o0;
        return;
    }
}
