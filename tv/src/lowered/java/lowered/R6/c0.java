package lowered.R6;

/** SourceFile.java (R6.c0) */
public abstract class c0 {
    /** LR6/c0; */
    public static Object a;

    /** getName()Ljava/lang/String; */
    public abstract String getName();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.R6.c0$a.$allocate();
        ((api.R6.c0$a) o0).$init();
        api.R6.c0.a = o0;
        return;
    }
}
