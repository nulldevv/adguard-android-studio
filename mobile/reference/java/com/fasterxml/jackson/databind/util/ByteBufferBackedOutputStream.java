package com.fasterxml.jackson.databind.util;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class ByteBufferBackedOutputStream extends OutputStream {

    /* JADX INFO: renamed from: _b */
    protected final ByteBuffer f25939_b;

    public ByteBufferBackedOutputStream(ByteBuffer byteBuffer) {
        this.f25939_b = byteBuffer;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.f25939_b.put((byte) i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.f25939_b.put(bArr, i10, i11);
    }
}
