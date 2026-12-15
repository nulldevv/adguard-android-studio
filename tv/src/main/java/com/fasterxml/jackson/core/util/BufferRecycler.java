package com.fasterxml.jackson.core.util;

import java.util.concurrent.atomic.AtomicReferenceArray;

public class BufferRecycler {
    public static final int BYTE_BASE64_CODEC_BUFFER = 3;
    private static final int[] BYTE_BUFFER_LENGTHS = new int[]{8000, 8000, 2000, 2000};
    public static final int BYTE_READ_IO_BUFFER = 0;
    public static final int BYTE_WRITE_CONCAT_BUFFER = 2;
    public static final int BYTE_WRITE_ENCODING_BUFFER = 1;
    private static final int[] CHAR_BUFFER_LENGTHS = new int[]{4000, 4000, 200, 200};
    public static final int CHAR_CONCAT_BUFFER = 1;
    public static final int CHAR_NAME_COPY_BUFFER = 3;
    public static final int CHAR_TEXT_BUFFER = 2;
    public static final int CHAR_TOKEN_BUFFER = 0;
    protected final AtomicReferenceArray _byteBuffers;
    protected final AtomicReferenceArray _charBuffers;

    public BufferRecycler() {
        this(4, 4);
    }

    public BufferRecycler(int number, int number2) {
        this._byteBuffers = new AtomicReferenceArray(number);
        this._charBuffers = new AtomicReferenceArray(number2);
    }

    public final byte[] allocByteBuffer(int number) {
        return this.allocByteBuffer(number, 0);
    }

    public byte[] allocByteBuffer(int number, int number2) {
        int number3 = this.byteBufferLength(number);
        int number4 = number2;
        if (number2 < number3) {
            number4 = number3;
        }

        byte[] bytes = (byte[])this._byteBuffers.getAndSet(number, null);
        return bytes != null && bytes.length >= number4 ? bytes : this.balloc(number4);
    }

    public final char[] allocCharBuffer(int number) {
        return this.allocCharBuffer(number, 0);
    }

    public char[] allocCharBuffer(int number, int number2) {
        int number3 = this.charBufferLength(number);
        int number4 = number2;
        if (number2 < number3) {
            number4 = number3;
        }

        char[] characters = (char[])this._charBuffers.getAndSet(number, null);
        return characters != null && characters.length >= number4 ? characters : this.calloc(number4);
    }

    public byte[] balloc(int number) {
        return new byte[number];
    }

    public int byteBufferLength(int number) {
        return BYTE_BUFFER_LENGTHS[number];
    }

    public char[] calloc(int number) {
        return new char[number];
    }

    public int charBufferLength(int number) {
        return CHAR_BUFFER_LENGTHS[number];
    }

    public void releaseByteBuffer(int number, byte[] bytes) {
        this._byteBuffers.set(number, bytes);
    }

    public void releaseCharBuffer(int number, char[] characters) {
        this._charBuffers.set(number, characters);
    }
}
