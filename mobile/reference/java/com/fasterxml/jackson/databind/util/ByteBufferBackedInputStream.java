package com.fasterxml.jackson.databind.util;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class ByteBufferBackedInputStream extends InputStream {

    /* JADX INFO: renamed from: _b */
    protected final ByteBuffer f25938_b;

    public ByteBufferBackedInputStream(ByteBuffer byteBuffer) {
        this.f25938_b = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f25938_b.remaining();
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f25938_b.hasRemaining()) {
            return this.f25938_b.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (!this.f25938_b.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i11, this.f25938_b.remaining());
        this.f25938_b.get(bArr, i10, iMin);
        return iMin;
    }
}
