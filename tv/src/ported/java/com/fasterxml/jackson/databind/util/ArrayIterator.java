package com.fasterxml.jackson.databind.util;

/** ArrayIterator.java */
public class ArrayIterator implements java.util.Iterator, Iterable {
    private final Object[] _a;
    private int _index;

    public ArrayIterator(Object[] array) {
        this._a = array;
        this._index = 0;
    }

    public boolean hasNext() {
        int value = this._index;
        Object[] array = this._a;
        int length = array.length;
        if (value >= length) {
            return false;
        }
        return true;
    }

    public java.util.Iterator iterator() {
        return this;
    }

    public Object next() {
        int value = this._index;
        Object[] array = this._a;
        int length = array.length;
        if (value >= length) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        int value2 = (value + 1);
        this._index = value2;
        return array[value];
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
