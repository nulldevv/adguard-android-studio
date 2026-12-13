package io.sentry;

import java.util.Queue;

/* JADX INFO: renamed from: io.sentry.T2, reason: use source file name */
/* JADX INFO: compiled from: SynchronizedQueue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
    public SynchronizedQueue(Queue<E> queue) {
        super(queue);
    }

    /* JADX INFO: renamed from: c */
    public static <E> SynchronizedQueue<E> m16195c(Queue<E> queue) {
        return new SynchronizedQueue<>(queue);
    }

    @Override // io.sentry.SynchronizedCollection
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Queue<E> mo16176a() {
        return (Queue) super.mo16176a();
    }

    @Override // java.util.Queue
    public E element() {
        E eElement;
        synchronized (this.f14238i) {
            eElement = mo16176a().element();
        }
        return eElement;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.f14238i) {
            zEquals = mo16176a().equals(obj);
        }
        return zEquals;
    }

    @Override // java.util.Collection
    public int hashCode() {
        int iHashCode;
        synchronized (this.f14238i) {
            iHashCode = mo16176a().hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Queue
    public boolean offer(E e9) {
        boolean zOffer;
        synchronized (this.f14238i) {
            zOffer = mo16176a().offer(e9);
        }
        return zOffer;
    }

    @Override // java.util.Queue
    public E peek() {
        E ePeek;
        synchronized (this.f14238i) {
            ePeek = mo16176a().peek();
        }
        return ePeek;
    }

    @Override // java.util.Queue
    public E poll() {
        E ePoll;
        synchronized (this.f14238i) {
            ePoll = mo16176a().poll();
        }
        return ePoll;
    }

    @Override // java.util.Queue
    public E remove() {
        E eRemove;
        synchronized (this.f14238i) {
            eRemove = mo16176a().remove();
        }
        return eRemove;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        Object[] array;
        synchronized (this.f14238i) {
            array = mo16176a().toArray();
        }
        return array;
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        T[] tArr2;
        synchronized (this.f14238i) {
            tArr2 = (T[]) mo16176a().toArray(tArr);
        }
        return tArr2;
    }
}
