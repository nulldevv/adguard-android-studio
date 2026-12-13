package io.sentry;

import java.util.Queue;

/* JADX INFO: renamed from: io.sentry.T2, reason: use source file name */
/* JADX INFO: compiled from: SynchronizedQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
    public SynchronizedQueue(Queue<E> queue) {
        super(queue);
    }

    /* JADX INFO: renamed from: c */
    public static <E> SynchronizedQueue<E> m30375c(Queue<E> queue) {
        return new SynchronizedQueue<>(queue);
    }

    @Override // io.sentry.SynchronizedCollection
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Queue<E> mo30356a() {
        return (Queue) super.mo30356a();
    }

    @Override // java.util.Queue
    public E element() {
        E eElement;
        synchronized (this.f34090i) {
            eElement = mo30356a().element();
        }
        return eElement;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.f34090i) {
            zEquals = mo30356a().equals(obj);
        }
        return zEquals;
    }

    @Override // java.util.Collection
    public int hashCode() {
        int iHashCode;
        synchronized (this.f34090i) {
            iHashCode = mo30356a().hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        boolean zOffer;
        synchronized (this.f34090i) {
            zOffer = mo30356a().offer(e10);
        }
        return zOffer;
    }

    @Override // java.util.Queue
    public E peek() {
        E ePeek;
        synchronized (this.f34090i) {
            ePeek = mo30356a().peek();
        }
        return ePeek;
    }

    @Override // java.util.Queue
    public E poll() {
        E ePoll;
        synchronized (this.f34090i) {
            ePoll = mo30356a().poll();
        }
        return ePoll;
    }

    @Override // java.util.Queue
    public E remove() {
        E eRemove;
        synchronized (this.f34090i) {
            eRemove = mo30356a().remove();
        }
        return eRemove;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        Object[] array;
        synchronized (this.f34090i) {
            array = mo30356a().toArray();
        }
        return array;
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        T[] tArr2;
        synchronized (this.f34090i) {
            tArr2 = (T[]) mo30356a().toArray(tArr);
        }
        return tArr2;
    }
}
