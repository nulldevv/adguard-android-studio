package com.fasterxml.jackson.core.util;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public class BufferRecycler {
    public static final int BYTE_BASE64_CODEC_BUFFER = 3;
    public static final int BYTE_READ_IO_BUFFER = 0;
    public static final int BYTE_WRITE_CONCAT_BUFFER = 2;
    public static final int BYTE_WRITE_ENCODING_BUFFER = 1;
    public static final int CHAR_CONCAT_BUFFER = 1;
    public static final int CHAR_NAME_COPY_BUFFER = 3;
    public static final int CHAR_TEXT_BUFFER = 2;
    public static final int CHAR_TOKEN_BUFFER = 0;
    protected final AtomicReferenceArray<byte[]> _byteBuffers;
    protected final AtomicReferenceArray<char[]> _charBuffers;
    private static final int[] BYTE_BUFFER_LENGTHS = {8000, 8000, 2000, 2000};
    private static final int[] CHAR_BUFFER_LENGTHS = {4000, 4000, 200, 200};

    public BufferRecycler() {
        this(4, 4);
    }

    public final byte[] allocByteBuffer(int i9) {
        return allocByteBuffer(i9, 0);
    }

    public final char[] allocCharBuffer(int i9) {
        return allocCharBuffer(i9, 0);
    }

    public byte[] balloc(int i9) {
        return new byte[i9];
    }

    public int byteBufferLength(int i9) {
        return BYTE_BUFFER_LENGTHS[i9];
    }

    public char[] calloc(int i9) {
        return new char[i9];
    }

    public int charBufferLength(int i9) {
        return CHAR_BUFFER_LENGTHS[i9];
    }

    public void releaseByteBuffer(int i9, byte[] bArr) {
        this._byteBuffers.set(i9, bArr);
    }

    public void releaseCharBuffer(int i9, char[] cArr) {
        this._charBuffers.set(i9, cArr);
    }

    public BufferRecycler(int i9, int i10) {
        this._byteBuffers = new AtomicReferenceArray<>(i9);
        this._charBuffers = new AtomicReferenceArray<>(i10);
    }

    public byte[] allocByteBuffer(int i9, int i10) {
        int iByteBufferLength = byteBufferLength(i9);
        if (i10 < iByteBufferLength) {
            i10 = iByteBufferLength;
        }
        byte[] andSet = this._byteBuffers.getAndSet(i9, null);
        return (andSet == null || andSet.length < i10) ? balloc(i10) : andSet;
    }

    public char[] allocCharBuffer(int i9, int i10) {
        int iCharBufferLength = charBufferLength(i9);
        if (i10 < iCharBufferLength) {
            i10 = iCharBufferLength;
        }
        char[] andSet = this._charBuffers.getAndSet(i9, null);
        return (andSet == null || andSet.length < i10) ? calloc(i10) : andSet;
    }
}
