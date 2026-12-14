package com.fasterxml.jackson.databind.util;

/** ByteBufferBackedInputStream.java */
public class ByteBufferBackedInputStream extends java.io.InputStream {
    protected final java.nio.ByteBuffer _b;

    public ByteBufferBackedInputStream(java.nio.ByteBuffer byteBuffer) {
        super();
        this._b = byteBuffer;
    }

    public int available() {
        java.nio.ByteBuffer byteBuffer = this._b;
        return ((java.nio.Buffer) byteBuffer).remaining();
    }

    public int read() {
        java.nio.ByteBuffer byteBuffer = this._b;
        boolean flag = ((java.nio.Buffer) byteBuffer).hasRemaining();
        if (!flag) {
            return -1;
        }
        java.nio.ByteBuffer byteBuffer2 = this._b;
        byte value = byteBuffer2.get();
        int value2 = ((int) value & 255);
        return value2;
    }

    public int read(byte[] array, int value, int value2) {
        java.nio.ByteBuffer byteBuffer = this._b;
        boolean flag = ((java.nio.Buffer) byteBuffer).hasRemaining();
        if (flag) {
            java.nio.ByteBuffer byteBuffer2 = this._b;
            int value3 = ((java.nio.Buffer) byteBuffer2).remaining();
            int value4 = Math.min(value2, value3);
            java.nio.ByteBuffer byteBuffer3 = this._b;
            byteBuffer3.get(array, value, value4);
            return value4;
        }
        return -1;
    }
}
