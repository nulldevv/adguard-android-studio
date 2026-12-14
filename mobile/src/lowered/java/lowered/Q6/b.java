package lowered.Q6;

/** Q6.b */
public abstract class b {

    /** dispose()V */
    public abstract void dispose();

    /** d(Ljava/lang/Runnable;)LQ6/b; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "run is null";
        api.java.util.Objects.requireNonNull(arg1, o0);
        o0 = api.Q6.e.$allocate();
        ((api.Q6.e) o0).$init(arg1);
        return o0;
    }

    /** e()LQ6/b; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.T6.b.INSTANCE;
        return o0;
    }
}
