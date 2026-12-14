package androidx.work.impl.utils.futures;

/** AbstractFuture.java */
abstract class AbstractFuture$AtomicHelper {
    private AbstractFuture$AtomicHelper() {}

    public AbstractFuture$AtomicHelper(androidx.work.impl.utils.futures.AbstractFuture$1 item) {
        this();
    }

    public abstract boolean casListeners(androidx.work.impl.utils.futures.AbstractFuture abstractFuture, androidx.work.impl.utils.futures.AbstractFuture$Listener listener, androidx.work.impl.utils.futures.AbstractFuture$Listener listener2);

    public abstract boolean casValue(androidx.work.impl.utils.futures.AbstractFuture abstractFuture, Object object, Object object2);

    public abstract boolean casWaiters(androidx.work.impl.utils.futures.AbstractFuture abstractFuture, androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter, androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter2);

    public abstract void putNext(androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter, androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter2);

    public abstract void putThread(androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter, Thread thread);
}
