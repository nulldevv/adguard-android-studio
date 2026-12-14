package androidx.concurrent.futures;

/** AbstractResolvableFuture.java */
final class AbstractResolvableFuture$Listener {
    static final androidx.concurrent.futures.AbstractResolvableFuture$Listener TOMBSTONE;
    final java.util.concurrent.Executor executor;
    androidx.concurrent.futures.AbstractResolvableFuture$Listener next;
    final Runnable task;

    static {
        androidx.concurrent.futures.AbstractResolvableFuture$Listener listener = new androidx.concurrent.futures.AbstractResolvableFuture$Listener((Runnable) null, (java.util.concurrent.Executor) null);
        TOMBSTONE = listener;
    }

    public AbstractResolvableFuture$Listener(Runnable runnable, java.util.concurrent.Executor executor) {
        this.task = runnable;
        this.executor = executor;
    }
}
