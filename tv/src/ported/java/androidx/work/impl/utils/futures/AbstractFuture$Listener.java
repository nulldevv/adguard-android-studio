package androidx.work.impl.utils.futures;

/** AbstractFuture.java */
final class AbstractFuture$Listener {
    static final androidx.work.impl.utils.futures.AbstractFuture$Listener TOMBSTONE;
    final java.util.concurrent.Executor executor;
    androidx.work.impl.utils.futures.AbstractFuture$Listener next;
    final Runnable task;

    static {
        androidx.work.impl.utils.futures.AbstractFuture$Listener listener = new androidx.work.impl.utils.futures.AbstractFuture$Listener((Runnable) null, (java.util.concurrent.Executor) null);
        TOMBSTONE = listener;
    }

    public AbstractFuture$Listener(Runnable runnable, java.util.concurrent.Executor executor) {
        this.task = runnable;
        this.executor = executor;
    }
}
