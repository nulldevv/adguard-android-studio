package androidx.concurrent.futures;

/** AbstractResolvableFuture.java */
final class AbstractResolvableFuture$Waiter {
    static final androidx.concurrent.futures.AbstractResolvableFuture$Waiter TOMBSTONE;
    volatile androidx.concurrent.futures.AbstractResolvableFuture$Waiter next;
    volatile Thread thread;

    static {
        androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter = new androidx.concurrent.futures.AbstractResolvableFuture$Waiter(false);
        TOMBSTONE = waiter;
    }

    public AbstractResolvableFuture$Waiter() {
        androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper atomicHelper = androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
        Thread thread = Thread.currentThread();
        atomicHelper.putThread(this, thread);
    }

    public AbstractResolvableFuture$Waiter(boolean flag) {}

    public void setNext(androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter) {
        androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper atomicHelper = androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
        atomicHelper.putNext(this, waiter);
    }

    public void unpark() {
        Thread thread2 = this.thread;
        if (thread2 == null) {
            return;
        }
        this.thread = null;
        java.util.concurrent.locks.LockSupport.unpark(thread2);
    }
}
