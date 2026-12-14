package com.fasterxml.jackson.databind.util;

/** ByteBufferBackedOutputStream.java */
public class ByteBufferBackedOutputStream extends java.io.OutputStream {
    protected final java.nio.ByteBuffer _b;

    public ByteBufferBackedOutputStream(java.nio.ByteBuffer byteBuffer) {
        super();
        this._b = byteBuffer;
    }

    public void write(int value) {
        java.nio.ByteBuffer byteBuffer = this._b;
        byte value2 = (byte) value;
        byteBuffer.put(value2);
    }

    public void write(byte[] array, int value, int value2) {
        java.nio.ByteBuffer byteBuffer = this._b;
        byteBuffer.put(array, value, value2);
    }
}
