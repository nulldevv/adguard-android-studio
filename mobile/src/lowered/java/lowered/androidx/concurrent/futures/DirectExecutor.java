package lowered.androidx.concurrent.futures;

/** DirectExecutor.java (androidx.concurrent.futures.DirectExecutor) */
public final class DirectExecutor {
    /** [Landroidx/concurrent/futures/DirectExecutor; */
    public static Object[] $VALUES;
    /** Landroidx/concurrent/futures/DirectExecutor; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.concurrent.futures.DirectExecutor.$allocate();
        o1 = "INSTANCE";
        i2 = 0;
        o2 = null;
        ((api.androidx.concurrent.futures.DirectExecutor) o0).$init(o1, i2);
        api.androidx.concurrent.futures.DirectExecutor.INSTANCE = o0;
        o0 = new api.androidx.concurrent.futures.DirectExecutor[] {(api.androidx.concurrent.futures.DirectExecutor) o0};
        api.androidx.concurrent.futures.DirectExecutor.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/concurrent/futures/DirectExecutor; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.concurrent.futures.DirectExecutor.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.concurrent.futures.DirectExecutor.class);
        return arg1;
    }

    /** values()[Landroidx/concurrent/futures/DirectExecutor; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.concurrent.futures.DirectExecutor.$VALUES;
        o0 = ((api.arrays.api_androidx_concurrent_futures_DirectExecutor$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.concurrent.futures.DirectExecutor[].class);
        return o0;
    }

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Runnable) arg1).run();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "DirectExecutor";
        return o0;
    }
}
