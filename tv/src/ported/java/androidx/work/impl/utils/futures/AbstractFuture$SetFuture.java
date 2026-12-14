package androidx.work.impl.utils.futures;

/** AbstractFuture.java */
final class AbstractFuture$SetFuture implements Runnable {
    final W4.a future;
    final androidx.work.impl.utils.futures.AbstractFuture owner;

    public AbstractFuture$SetFuture(androidx.work.impl.utils.futures.AbstractFuture abstractFuture, W4.a item) {
        this.owner = abstractFuture;
        this.future = item;
    }

    public void run() {
        androidx.work.impl.utils.futures.AbstractFuture abstractFuture = this.owner;
        Object object = abstractFuture.value;
        if (object == this) {
            W4.a item = this.future;
            Object object2 = androidx.work.impl.utils.futures.AbstractFuture.getFutureValue(item);
            androidx.work.impl.utils.futures.AbstractFuture$AtomicHelper atomicHelper = androidx.work.impl.utils.futures.AbstractFuture.ATOMIC_HELPER;
            androidx.work.impl.utils.futures.AbstractFuture abstractFuture2 = this.owner;
            boolean flag = atomicHelper.casValue(abstractFuture2, (Object) this, object2);
            if (!flag) {
                return;
            }
            androidx.work.impl.utils.futures.AbstractFuture abstractFuture3 = this.owner;
            androidx.work.impl.utils.futures.AbstractFuture.complete(abstractFuture3);
            return;
        }
    }
}
