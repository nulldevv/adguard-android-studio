package lowered.R6;

/** SourceElement.java (R6.b0) */
public abstract class SourceElement {
    /** LR6/b0; */
    public static Object a;

    /** a()LR6/c0; */
    public abstract Object a();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.R6.SourceElement$a.$allocate();
        ((api.R6.SourceElement$a) o0).$init();
        api.R6.SourceElement.a = o0;
        return;
    }
}
