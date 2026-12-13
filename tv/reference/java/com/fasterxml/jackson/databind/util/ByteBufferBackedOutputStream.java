package com.fasterxml.jackson.databind.util;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class ByteBufferBackedOutputStream extends OutputStream {

    /* JADX INFO: renamed from: _b */
    protected final ByteBuffer f11552_b;

    public ByteBufferBackedOutputStream(ByteBuffer byteBuffer) {
        this.f11552_b = byteBuffer;
    }

    @Override // java.io.OutputStream
    public void write(int i9) {
        this.f11552_b.put((byte) i9);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i9, int i10) {
        this.f11552_b.put(bArr, i9, i10);
    }
}
