package W4;

/** ListenableFuture.java */
public interface a extends java.util.concurrent.Future {
    void addListener(Runnable runnable, java.util.concurrent.Executor executor);
}
