package com.fasterxml.jackson.databind.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class ArrayIterator<T> implements Iterator<T>, Iterable<T> {

    /* JADX INFO: renamed from: _a */
    private final T[] f25937_a;
    private int _index = 0;

    public ArrayIterator(T[] tArr) {
        this.f25937_a = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this._index < this.f25937_a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        int i10 = this._index;
        T[] tArr = this.f25937_a;
        if (i10 >= tArr.length) {
            throw new NoSuchElementException();
        }
        this._index = i10 + 1;
        return tArr[i10];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this;
    }
}
