package lowered.J7;

/** SourceElement.java (J7.b0) */
public abstract class SourceElement {
    /** LJ7/b0; */
    public static Object a;

    /** a()LJ7/c0; */
    public abstract Object a();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.J7.SourceElement$a.$allocate();
        ((api.J7.SourceElement$a) o0).$init();
        api.J7.SourceElement.a = o0;
        return;
    }
}
