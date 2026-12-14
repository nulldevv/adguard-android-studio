package androidx.core.os;

/** ExecutorCompat.java */
public final class ExecutorCompat {
    private ExecutorCompat() {}

    public static java.util.concurrent.Executor create(android.os.Handler handler) {
        androidx.core.os.ExecutorCompat$HandlerExecutor handlerExecutor = new androidx.core.os.ExecutorCompat$HandlerExecutor(handler);
        return handlerExecutor;
    }
}
