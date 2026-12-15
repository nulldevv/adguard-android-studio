package lowered.J7;

/** SourceFile.java (J7.c0) */
public abstract class c0 {
    /** LJ7/c0; */
    public static Object a;

    /** getName()Ljava/lang/String; */
    public abstract String getName();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.J7.c0$a.$allocate();
        ((api.J7.c0$a) o0).$init();
        api.J7.c0.a = o0;
        return;
    }
}
