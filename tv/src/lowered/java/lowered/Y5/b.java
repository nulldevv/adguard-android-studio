package lowered.Y5;

/** Y5.b */
public abstract class b {

    /** dispose()V */
    public abstract void dispose();

    /** d(Ljava/lang/Runnable;)LY5/b; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "run is null";
        api.java.util.Objects.requireNonNull(arg1, o0);
        o0 = api.Y5.e.$allocate();
        ((api.Y5.e) o0).$init(arg1);
        return o0;
    }

    /** e()LY5/b; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.b6.b.INSTANCE;
        return o0;
    }
}
