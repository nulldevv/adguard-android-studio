package io.sentry;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* JADX INFO: renamed from: io.sentry.f, reason: use source file name */
/* JADX INFO: compiled from: CircularFifoQueue.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CircularFifoQueue<E> extends AbstractCollection<E> implements Queue<E>, Serializable {

    /* JADX INFO: renamed from: e */
    public transient E[] f35278e;

    /* JADX INFO: renamed from: i */
    public transient int f35279i;

    /* JADX INFO: renamed from: j */
    public transient int f35280j;

    /* JADX INFO: renamed from: k */
    public transient boolean f35281k;

    /* JADX INFO: renamed from: l */
    public final int f35282l;

    /* JADX INFO: renamed from: io.sentry.f$a */
    /* JADX INFO: compiled from: CircularFifoQueue.java */
    public class a implements Iterator<E> {

        /* JADX INFO: renamed from: e */
        public int f35283e;

        /* JADX INFO: renamed from: i */
        public int f35284i = -1;

        /* JADX INFO: renamed from: j */
        public boolean f35285j;

        public a() {
            this.f35283e = CircularFifoQueue.this.f35279i;
            this.f35285j = CircularFifoQueue.this.f35281k;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35285j || this.f35283e != CircularFifoQueue.this.f35280j;
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f35285j = false;
            int i10 = this.f35283e;
            this.f35284i = i10;
            this.f35283e = CircularFifoQueue.this.m31729m(i10);
            return (E) CircularFifoQueue.this.f35278e[this.f35284i];
        }

        @Override // java.util.Iterator
        public void remove() {
            int i10 = this.f35284i;
            if (i10 == -1) {
                throw new IllegalStateException();
            }
            if (i10 == CircularFifoQueue.this.f35279i) {
                CircularFifoQueue.this.remove();
                this.f35284i = -1;
                return;
            }
            int iM31729m = this.f35284i + 1;
            if (CircularFifoQueue.this.f35279i >= this.f35284i || iM31729m >= CircularFifoQueue.this.f35280j) {
                while (iM31729m != CircularFifoQueue.this.f35280j) {
                    if (iM31729m >= CircularFifoQueue.this.f35282l) {
                        CircularFifoQueue.this.f35278e[iM31729m - 1] = CircularFifoQueue.this.f35278e[0];
                        iM31729m = 0;
                    } else {
                        CircularFifoQueue.this.f35278e[CircularFifoQueue.this.m31728l(iM31729m)] = CircularFifoQueue.this.f35278e[iM31729m];
                        iM31729m = CircularFifoQueue.this.m31729m(iM31729m);
                    }
                }
            } else {
                System.arraycopy(CircularFifoQueue.this.f35278e, iM31729m, CircularFifoQueue.this.f35278e, this.f35284i, CircularFifoQueue.this.f35280j - iM31729m);
            }
            this.f35284i = -1;
            CircularFifoQueue circularFifoQueue = CircularFifoQueue.this;
            circularFifoQueue.f35280j = circularFifoQueue.m31728l(circularFifoQueue.f35280j);
            CircularFifoQueue.this.f35278e[CircularFifoQueue.this.f35280j] = null;
            CircularFifoQueue.this.f35281k = false;
            this.f35283e = CircularFifoQueue.this.m31728l(this.f35283e);
        }
    }

    public CircularFifoQueue() {
        this(32);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Attempted to add null object to queue");
        }
        if (m31730o()) {
            remove();
        }
        E[] eArr = this.f35278e;
        int i10 = this.f35280j;
        int i11 = i10 + 1;
        this.f35280j = i11;
        eArr[i10] = e10;
        if (i11 >= this.f35282l) {
            this.f35280j = 0;
        }
        if (this.f35280j == this.f35279i) {
            this.f35281k = true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f35281k = false;
        this.f35279i = 0;
        this.f35280j = 0;
        Arrays.fill(this.f35278e, (Object) null);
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
    public final int m31728l(int i10) {
        int i11 = i10 - 1;
        return i11 < 0 ? this.f35282l - 1 : i11;
    }

    /* JADX INFO: renamed from: m */
    public final int m31729m(int i10) {
        int i11 = i10 + 1;
        if (i11 >= this.f35282l) {
            return 0;
        }
        return i11;
    }

    /* JADX INFO: renamed from: o */
    public boolean m31730o() {
        return size() == this.f35282l;
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        return add(e10);
    }

    @Override // java.util.Queue
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return this.f35278e[this.f35279i];
    }

    @Override // java.util.Queue
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    @Override // java.util.Queue
    public E remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        E[] eArr = this.f35278e;
        int i10 = this.f35279i;
        E e10 = eArr[i10];
        if (e10 != null) {
            int i11 = i10 + 1;
            this.f35279i = i11;
            eArr[i10] = null;
            if (i11 >= this.f35282l) {
                this.f35279i = 0;
            }
            this.f35281k = false;
        }
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int i10 = this.f35280j;
        int i11 = this.f35279i;
        if (i10 < i11) {
            return (this.f35282l - i11) + i10;
        }
        if (i10 == i11) {
            return this.f35281k ? this.f35282l : 0;
        }
        return i10 - i11;
    }

    public CircularFifoQueue(int i10) {
        this.f35279i = 0;
        this.f35280j = 0;
        this.f35281k = false;
        if (i10 <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        E[] eArr = (E[]) new Object[i10];
        this.f35278e = eArr;
        this.f35282l = eArr.length;
    }
}
