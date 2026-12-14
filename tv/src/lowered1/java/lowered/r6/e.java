package lowered.r6;

/** r6.e */
public abstract class e {
    /** Lr6/e$b; */
    public static Object h;

    /** interceptContinuation(Lr6/d;)Lr6/d; */
    public abstract Object interceptContinuation(Object arg1);

    /** releaseInterceptedContinuation(Lr6/d;)V */
    public abstract void releaseInterceptedContinuation(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.r6.e$b.e;
        api.r6.e.h = o0;
        return;
    }
}
