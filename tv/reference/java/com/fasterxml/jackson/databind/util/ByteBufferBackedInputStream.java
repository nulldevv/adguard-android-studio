package com.fasterxml.jackson.databind.util;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class ByteBufferBackedInputStream extends InputStream {

    /* JADX INFO: renamed from: _b */
    protected final ByteBuffer f11551_b;

    public ByteBufferBackedInputStream(ByteBuffer byteBuffer) {
        this.f11551_b = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f11551_b.remaining();
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f11551_b.hasRemaining()) {
            return this.f11551_b.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        if (!this.f11551_b.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i10, this.f11551_b.remaining());
        this.f11551_b.get(bArr, i9, iMin);
        return iMin;
    }
}
