package com.fasterxml.jackson.core.util;

import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public final class ByteArrayBuilder extends OutputStream {
    static final int DEFAULT_BLOCK_ARRAY_SIZE = 40;
    private static final int INITIAL_BLOCK_SIZE = 500;
    private static final int MAX_BLOCK_SIZE = 131072;
    public static final byte[] NO_BYTES = new byte[0];
    private final BufferRecycler _bufferRecycler;
    private byte[] _currBlock;
    private int _currBlockPtr;
    private final LinkedList<byte[]> _pastBlocks;
    private int _pastLen;

    public ByteArrayBuilder() {
        this((BufferRecycler) null);
    }

    private void _allocMore() {
        int length = this._pastLen + this._currBlock.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this._pastLen = length;
        int iMax = Math.max(length >> 1, 1000);
        if (iMax > 131072) {
            iMax = 131072;
        }
        this._pastBlocks.add(this._currBlock);
        this._currBlock = new byte[iMax];
        this._currBlockPtr = 0;
    }

    public static ByteArrayBuilder fromInitial(byte[] bArr, int i9) {
        return new ByteArrayBuilder(null, bArr, i9);
    }

    public void append(int i9) {
        if (this._currBlockPtr >= this._currBlock.length) {
            _allocMore();
        }
        byte[] bArr = this._currBlock;
        int i10 = this._currBlockPtr;
        this._currBlockPtr = i10 + 1;
        bArr[i10] = (byte) i9;
    }

    public void appendFourBytes(int i9) {
        int i10 = this._currBlockPtr;
        int i11 = i10 + 3;
        byte[] bArr = this._currBlock;
        if (i11 >= bArr.length) {
            append(i9 >> 24);
            append(i9 >> 16);
            append(i9 >> 8);
            append(i9);
            return;
        }
        bArr[i10] = (byte) (i9 >> 24);
        bArr[i10 + 1] = (byte) (i9 >> 16);
        bArr[i10 + 2] = (byte) (i9 >> 8);
        this._currBlockPtr = i10 + 4;
        bArr[i10 + 3] = (byte) i9;
    }

    public void appendThreeBytes(int i9) {
        int i10 = this._currBlockPtr;
        int i11 = i10 + 2;
        byte[] bArr = this._currBlock;
        if (i11 >= bArr.length) {
            append(i9 >> 16);
            append(i9 >> 8);
            append(i9);
        } else {
            bArr[i10] = (byte) (i9 >> 16);
            bArr[i10 + 1] = (byte) (i9 >> 8);
            this._currBlockPtr = i10 + 3;
            bArr[i10 + 2] = (byte) i9;
        }
    }

    public void appendTwoBytes(int i9) {
        int i10 = this._currBlockPtr;
        int i11 = i10 + 1;
        byte[] bArr = this._currBlock;
        if (i11 >= bArr.length) {
            append(i9 >> 8);
            append(i9);
        } else {
            bArr[i10] = (byte) (i9 >> 8);
            this._currBlockPtr = i10 + 2;
            bArr[i10 + 1] = (byte) i9;
        }
    }

    public byte[] completeAndCoalesce(int i9) {
        this._currBlockPtr = i9;
        return toByteArray();
    }

    public byte[] finishCurrentSegment() {
        _allocMore();
        return this._currBlock;
    }

    public byte[] getCurrentSegment() {
        return this._currBlock;
    }

    public int getCurrentSegmentLength() {
        return this._currBlockPtr;
    }

    public void release() {
        byte[] bArr;
        reset();
        BufferRecycler bufferRecycler = this._bufferRecycler;
        if (bufferRecycler == null || (bArr = this._currBlock) == null) {
            return;
        }
        bufferRecycler.releaseByteBuffer(2, bArr);
        this._currBlock = null;
    }

    public void reset() {
        this._pastLen = 0;
        this._currBlockPtr = 0;
        if (this._pastBlocks.isEmpty()) {
            return;
        }
        this._pastBlocks.clear();
    }

    public byte[] resetAndGetFirstSegment() {
        reset();
        return this._currBlock;
    }

    public void setCurrentSegmentLength(int i9) {
        this._currBlockPtr = i9;
    }

    public int size() {
        return this._pastLen + this._currBlockPtr;
    }

    public byte[] toByteArray() {
        int i9 = this._pastLen + this._currBlockPtr;
        if (i9 == 0) {
            return NO_BYTES;
        }
        byte[] bArr = new byte[i9];
        int i10 = 0;
        for (byte[] bArr2 : this._pastBlocks) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i10, length);
            i10 += length;
        }
        System.arraycopy(this._currBlock, 0, bArr, i10, this._currBlockPtr);
        int i11 = i10 + this._currBlockPtr;
        if (i11 == i9) {
            if (!this._pastBlocks.isEmpty()) {
                reset();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i9 + ", copied " + i11 + " bytes");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler) {
        this(bufferRecycler, 500);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i9, int i10) {
        while (true) {
            int iMin = Math.min(this._currBlock.length - this._currBlockPtr, i10);
            if (iMin > 0) {
                System.arraycopy(bArr, i9, this._currBlock, this._currBlockPtr, iMin);
                i9 += iMin;
                this._currBlockPtr += iMin;
                i10 -= iMin;
            }
            if (i10 <= 0) {
                return;
            } else {
                _allocMore();
            }
        }
    }

    public ByteArrayBuilder(int i9) {
        this(null, i9);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler, int i9) {
        this._pastBlocks = new LinkedList<>();
        this._bufferRecycler = bufferRecycler;
        this._currBlock = bufferRecycler == null ? new byte[i9 > 131072 ? 131072 : i9] : bufferRecycler.allocByteBuffer(2);
    }

    @Override // java.io.OutputStream
    public void write(int i9) {
        append(i9);
    }

    private ByteArrayBuilder(BufferRecycler bufferRecycler, byte[] bArr, int i9) {
        this._pastBlocks = new LinkedList<>();
        this._bufferRecycler = null;
        this._currBlock = bArr;
        this._currBlockPtr = i9;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }
}
