package androidx.work.impl.utils.futures;

/** AbstractFuture.java */
final class AbstractFuture$SafeAtomicHelper extends androidx.work.impl.utils.futures.AbstractFuture$AtomicHelper {
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater listenersUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater valueUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waiterNextUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waiterThreadUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waitersUpdater;

    public AbstractFuture$SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super((androidx.work.impl.utils.futures.AbstractFuture$1) null);
        this.waiterThreadUpdater = atomicReferenceFieldUpdater;
        this.waiterNextUpdater = atomicReferenceFieldUpdater2;
        this.waitersUpdater = atomicReferenceFieldUpdater3;
        this.listenersUpdater = atomicReferenceFieldUpdater4;
        this.valueUpdater = atomicReferenceFieldUpdater5;
    }

    public boolean casListeners(androidx.work.impl.utils.futures.AbstractFuture abstractFuture, androidx.work.impl.utils.futures.AbstractFuture$Listener listener, androidx.work.impl.utils.futures.AbstractFuture$Listener listener2) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.listenersUpdater;
        return androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) abstractFuture, (Object) listener, (Object) listener2);
    }

    public boolean casValue(androidx.work.impl.utils.futures.AbstractFuture abstractFuture, Object object, Object object2) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.valueUpdater;
        return androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) abstractFuture, object, object2);
    }

    public boolean casWaiters(androidx.work.impl.utils.futures.AbstractFuture abstractFuture, androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter, androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter2) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.waitersUpdater;
        return androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) abstractFuture, (Object) waiter, (Object) waiter2);
    }

    public void putNext(androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter, androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter2) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.waiterNextUpdater;
        atomicReferenceFieldUpdater.lazySet((Object) waiter, (Object) waiter2);
    }

    public void putThread(androidx.work.impl.utils.futures.AbstractFuture$Waiter waiter, Thread thread) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.waiterThreadUpdater;
        atomicReferenceFieldUpdater.lazySet((Object) waiter, (Object) thread);
    }
}
