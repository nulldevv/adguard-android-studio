package androidx.work.impl.utils.futures;

/** AbstractFuture.java */
final class AbstractFuture$Waiter {
    static final androidx.work.impl.utils.futures.AbstractFuture$Waiter TOMBSTONE;
    volatile androidx.work.impl.utils.futures.AbstractFuture$Waiter next;
    volatile Thread thread;

    static {
        androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter = new androidx.work.impl.utils.futures.AbstractFuture$Waiter(false);
        TOMBSTONE = waiter;
    }

    public AbstractFuture$Waiter() {
        androidx.work.impl.utils.futures.AbstractFuture$AtomicHelper atomicHelper = androidx.work.impl.utils.futures.AbstractFuture.ATOMIC_HELPER;
        Thread thread = Thread.currentThread();
        atomicHelper.putThread(this, thread);
    }

    public AbstractFuture$Waiter(boolean flag) {}

    public void setNext(androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter) {
        androidx.work.impl.utils.futures.AbstractFuture$AtomicHelper atomicHelper = androidx.work.impl.utils.futures.AbstractFuture.ATOMIC_HELPER;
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
