package androidx.concurrent.futures;

/** AbstractResolvableFuture.java */
abstract class AbstractResolvableFuture$AtomicHelper {
    private AbstractResolvableFuture$AtomicHelper() {}

    public AbstractResolvableFuture$AtomicHelper(androidx.concurrent.futures.AbstractResolvableFuture$1 item) {
        this();
    }

    public abstract boolean casListeners(androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture, androidx.concurrent.futures.AbstractResolvableFuture$Listener listener, androidx.concurrent.futures.AbstractResolvableFuture$Listener listener2);

    public abstract boolean casValue(androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture, Object object, Object object2);

    public abstract boolean casWaiters(androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture, androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter, androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter2);

    public abstract void putNext(androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter, androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter2);

    public abstract void putThread(androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter, Thread thread);
}
