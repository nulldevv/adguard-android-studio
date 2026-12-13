package io.sentry;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* JADX INFO: renamed from: io.sentry.f, reason: use source file name */
/* JADX INFO: compiled from: CircularFifoQueue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CircularFifoQueue<E> extends AbstractCollection<E> implements Queue<E>, Serializable {

    /* JADX INFO: renamed from: e */
    public transient E[] f15426e;

    /* JADX INFO: renamed from: i */
    public transient int f15427i;

    /* JADX INFO: renamed from: j */
    public transient int f15428j;

    /* JADX INFO: renamed from: k */
    public transient boolean f15429k;

    /* JADX INFO: renamed from: l */
    public final int f15430l;

    /* JADX INFO: renamed from: io.sentry.f$a */
    /* JADX INFO: compiled from: CircularFifoQueue.java */
    public class a implements Iterator<E> {

        /* JADX INFO: renamed from: e */
        public int f15431e;

        /* JADX INFO: renamed from: i */
        public int f15432i = -1;

        /* JADX INFO: renamed from: j */
        public boolean f15433j;

        public a() {
            this.f15431e = CircularFifoQueue.this.f15427i;
            this.f15433j = CircularFifoQueue.this.f15429k;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15433j || this.f15431e != CircularFifoQueue.this.f15428j;
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f15433j = false;
            int i9 = this.f15431e;
            this.f15432i = i9;
            this.f15431e = CircularFifoQueue.this.m17549p(i9);
            return (E) CircularFifoQueue.this.f15426e[this.f15432i];
        }

        @Override // java.util.Iterator
        public void remove() {
            int i9 = this.f15432i;
            if (i9 == -1) {
                throw new IllegalStateException();
            }
            if (i9 == CircularFifoQueue.this.f15427i) {
                CircularFifoQueue.this.remove();
                this.f15432i = -1;
                return;
            }
            int iM17549p = this.f15432i + 1;
            if (CircularFifoQueue.this.f15427i >= this.f15432i || iM17549p >= CircularFifoQueue.this.f15428j) {
                while (iM17549p != CircularFifoQueue.this.f15428j) {
                    if (iM17549p >= CircularFifoQueue.this.f15430l) {
                        CircularFifoQueue.this.f15426e[iM17549p - 1] = CircularFifoQueue.this.f15426e[0];
                        iM17549p = 0;
                    } else {
                        CircularFifoQueue.this.f15426e[CircularFifoQueue.this.m17548l(iM17549p)] = CircularFifoQueue.this.f15426e[iM17549p];
                        iM17549p = CircularFifoQueue.this.m17549p(iM17549p);
                    }
                }
            } else {
                System.arraycopy(CircularFifoQueue.this.f15426e, iM17549p, CircularFifoQueue.this.f15426e, this.f15432i, CircularFifoQueue.this.f15428j - iM17549p);
            }
            this.f15432i = -1;
            CircularFifoQueue circularFifoQueue = CircularFifoQueue.this;
            circularFifoQueue.f15428j = circularFifoQueue.m17548l(circularFifoQueue.f15428j);
            CircularFifoQueue.this.f15426e[CircularFifoQueue.this.f15428j] = null;
            CircularFifoQueue.this.f15429k = false;
            this.f15431e = CircularFifoQueue.this.m17548l(this.f15431e);
        }
    }

    public CircularFifoQueue() {
        this(32);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e9) {
        if (e9 == null) {
            throw new NullPointerException("Attempted to add null object to queue");
        }
        if (m17550q()) {
            remove();
        }
        E[] eArr = this.f15426e;
        int i9 = this.f15428j;
        int i10 = i9 + 1;
        this.f15428j = i10;
        eArr[i9] = e9;
        if (i10 >= this.f15430l) {
            this.f15428j = 0;
        }
        if (this.f15428j == this.f15427i) {
            this.f15429k = true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f15429k = false;
        this.f15427i = 0;
        this.f15428j = 0;
        Arrays.fill(this.f15426e, (Object) null);
    }

    @Override // java.util.Queue
    public E element() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        return peek();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: l */
    public final int m17548l(int i9) {
        int i10 = i9 - 1;
        return i10 < 0 ? this.f15430l - 1 : i10;
    }

    @Override // java.util.Queue
    public boolean offer(E e9) {
        return add(e9);
    }

    /* JADX INFO: renamed from: p */
    public final int m17549p(int i9) {
        int i10 = i9 + 1;
        if (i10 >= this.f15430l) {
            return 0;
        }
        return i10;
    }

    @Override // java.util.Queue
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return this.f15426e[this.f15427i];
    }

    @Override // java.util.Queue
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    /* JADX INFO: renamed from: q */
    public boolean m17550q() {
        return size() == this.f15430l;
    }

    @Override // java.util.Queue
    public E remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        E[] eArr = this.f15426e;
        int i9 = this.f15427i;
        E e9 = eArr[i9];
        if (e9 != null) {
            int i10 = i9 + 1;
            this.f15427i = i10;
            eArr[i9] = null;
            if (i10 >= this.f15430l) {
                this.f15427i = 0;
            }
            this.f15429k = false;
        }
        return e9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int i9 = this.f15428j;
        int i10 = this.f15427i;
        if (i9 < i10) {
            return (this.f15430l - i10) + i9;
        }
        if (i9 == i10) {
            return this.f15429k ? this.f15430l : 0;
        }
        return i9 - i10;
    }

    public CircularFifoQueue(int i9) {
        this.f15427i = 0;
        this.f15428j = 0;
        this.f15429k = false;
        if (i9 <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        E[] eArr = (E[]) new Object[i9];
        this.f15426e = eArr;
        this.f15430l = eArr.length;
    }
}
