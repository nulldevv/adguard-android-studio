package lowered.j7;

/** j7.e */
public abstract class e {
    /** Lj7/e$b; */
    public static Object h;

    /** interceptContinuation(Lj7/d;)Lj7/d; */
    public abstract Object interceptContinuation(Object arg1);

    /** releaseInterceptedContinuation(Lj7/d;)V */
    public abstract void releaseInterceptedContinuation(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.j7.e$b.e;
        api.j7.e.h = o0;
        return;
    }
}
