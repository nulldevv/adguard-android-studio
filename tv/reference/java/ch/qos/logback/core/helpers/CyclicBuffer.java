package ch.qos.logback.core.helpers;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CyclicBuffer<E> {

    /* JADX INFO: renamed from: ea */
    E[] f8637ea;
    int first;
    int last;
    int maxSize;
    int numElems;

    public CyclicBuffer(int i9) {
        if (i9 >= 1) {
            init(i9);
            return;
        }
        throw new IllegalArgumentException("The maxSize argument (" + i9 + ") is not a positive integer.");
    }

    private void init(int i9) {
        this.maxSize = i9;
        this.f8637ea = (E[]) new Object[i9];
        this.first = 0;
        this.last = 0;
        this.numElems = 0;
    }

    public void add(E e9) {
        E[] eArr = this.f8637ea;
        int i9 = this.last;
        eArr[i9] = e9;
        int i10 = i9 + 1;
        this.last = i10;
        int i11 = this.maxSize;
        if (i10 == i11) {
            this.last = 0;
        }
        int i12 = this.numElems;
        if (i12 < i11) {
            this.numElems = i12 + 1;
            return;
        }
        int i13 = this.first + 1;
        this.first = i13;
        if (i13 == i11) {
            this.first = 0;
        }
    }

    public List<E> asList() {
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < length(); i9++) {
            arrayList.add(get(i9));
        }
        return arrayList;
    }

    public void clear() {
        init(this.maxSize);
    }

    public E get() {
        int i9 = this.numElems;
        if (i9 <= 0) {
            return null;
        }
        this.numElems = i9 - 1;
        E[] eArr = this.f8637ea;
        int i10 = this.first;
        E e9 = eArr[i10];
        eArr[i10] = null;
        int i11 = i10 + 1;
        this.first = i11;
        if (i11 == this.maxSize) {
            this.first = 0;
        }
        return e9;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public int length() {
        return this.numElems;
    }

    public void resize(int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("Negative array size [" + i9 + "] not allowed.");
        }
        int i10 = this.numElems;
        if (i9 == i10) {
            return;
        }
        E[] eArr = (E[]) new Object[i9];
        if (i9 < i10) {
            i10 = i9;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            E[] eArr2 = this.f8637ea;
            int i12 = this.first;
            eArr[i11] = eArr2[i12];
            eArr2[i12] = null;
            int i13 = i12 + 1;
            this.first = i13;
            if (i13 == this.numElems) {
                this.first = 0;
            }
        }
        this.f8637ea = eArr;
        this.first = 0;
        this.numElems = i10;
        this.maxSize = i9;
        if (i10 == i9) {
            this.last = 0;
        } else {
            this.last = i10;
        }
    }

    public CyclicBuffer(CyclicBuffer<E> cyclicBuffer) {
        int i9 = cyclicBuffer.maxSize;
        this.maxSize = i9;
        E[] eArr = (E[]) new Object[i9];
        this.f8637ea = eArr;
        System.arraycopy(cyclicBuffer.f8637ea, 0, eArr, 0, i9);
        this.last = cyclicBuffer.last;
        this.first = cyclicBuffer.first;
        this.numElems = cyclicBuffer.numElems;
    }

    public E get(int i9) {
        if (i9 < 0 || i9 >= this.numElems) {
            return null;
        }
        return this.f8637ea[(this.first + i9) % this.maxSize];
    }
}
