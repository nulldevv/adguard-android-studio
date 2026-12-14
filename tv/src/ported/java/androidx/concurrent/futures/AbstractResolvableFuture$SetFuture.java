package androidx.concurrent.futures;

/** AbstractResolvableFuture.java */
final class AbstractResolvableFuture$SetFuture implements Runnable {
    final W4.a future;
    final androidx.concurrent.futures.AbstractResolvableFuture owner;

    public AbstractResolvableFuture$SetFuture(androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture, W4.a item) {
        this.owner = abstractResolvableFuture;
        this.future = item;
    }

    public void run() {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.owner;
        Object object = abstractResolvableFuture.value;
        if (object == this) {
            W4.a item = this.future;
            Object object2 = androidx.concurrent.futures.AbstractResolvableFuture.getFutureValue(item);
            androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper atomicHelper = androidx.concurrent.futures.AbstractResolvableFuture.ATOMIC_HELPER;
            androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture2 = this.owner;
            boolean flag = atomicHelper.casValue(abstractResolvableFuture2, (Object) this, object2);
            if (!flag) {
                return;
            }
            androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture3 = this.owner;
            androidx.concurrent.futures.AbstractResolvableFuture.complete(abstractResolvableFuture3);
            return;
        }
    }
}
