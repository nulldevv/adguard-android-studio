package androidx.concurrent.futures;

/** AbstractResolvableFuture.java */
final class AbstractResolvableFuture$SafeAtomicHelper extends androidx.concurrent.futures.AbstractResolvableFuture$AtomicHelper {
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater listenersUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater valueUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waiterNextUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waiterThreadUpdater;
    final java.util.concurrent.atomic.AtomicReferenceFieldUpdater waitersUpdater;

    public AbstractResolvableFuture$SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super((androidx.concurrent.futures.AbstractResolvableFuture$1) null);
        this.waiterThreadUpdater = atomicReferenceFieldUpdater;
        this.waiterNextUpdater = atomicReferenceFieldUpdater2;
        this.waitersUpdater = atomicReferenceFieldUpdater3;
        this.listenersUpdater = atomicReferenceFieldUpdater4;
        this.valueUpdater = atomicReferenceFieldUpdater5;
    }

    public boolean casListeners(androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture, androidx.concurrent.futures.AbstractResolvableFuture$Listener listener, androidx.concurrent.futures.AbstractResolvableFuture$Listener listener2) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.listenersUpdater;
        return androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) abstractResolvableFuture, (Object) listener, (Object) listener2);
    }

    public boolean casValue(androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture, Object object, Object object2) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.valueUpdater;
        return androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) abstractResolvableFuture, object, object2);
    }

    public boolean casWaiters(androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture, androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter, androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter2) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.waitersUpdater;
        return androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, (Object) abstractResolvableFuture, (Object) waiter, (Object) waiter2);
    }

    public void putNext(androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter, androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter2) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.waiterNextUpdater;
        atomicReferenceFieldUpdater.lazySet((Object) waiter, (Object) waiter2);
    }

    public void putThread(androidx.concurrent.futures.AbstractResolvableFuture$Waiter waiter, Thread thread) {
        java.util.concurrent.atomic.AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.waiterThreadUpdater;
        atomicReferenceFieldUpdater.lazySet((Object) waiter, (Object) thread);
    }
}
