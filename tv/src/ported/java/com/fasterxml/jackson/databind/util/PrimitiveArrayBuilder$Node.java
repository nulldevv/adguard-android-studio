package com.fasterxml.jackson.databind.util;

/** PrimitiveArrayBuilder.java */
final class PrimitiveArrayBuilder$Node {
    final Object _data;
    final int _dataLength;
    com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node _next;

    public PrimitiveArrayBuilder$Node(Object object, int value) {
        this._data = object;
        this._dataLength = value;
    }

    public int copyData(Object object, int value) {
        Object object2 = this._data;
        int value2 = this._dataLength;
        System.arraycopy(object2, 0, object, value, value2);
        int value3 = this._dataLength;
        return (value + value3);
    }

    public Object getData() {
        return this._data;
    }

    public void linkNext(com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node node) {
        com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node node2 = this._next;
        if (node2 != null) {
            IllegalStateException illegalStateException = new IllegalStateException();
            throw illegalStateException;
        }
        this._next = node;
    }

    public com.fasterxml.jackson.databind.util.PrimitiveArrayBuilder$Node next() {
        return this._next;
    }
}
