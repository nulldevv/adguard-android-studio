package com.fasterxml.jackson.core.p278io;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class MergedStream extends InputStream {

    /* JADX INFO: renamed from: _b */
    private byte[] f11532_b;
    private final IOContext _ctxt;
    private final int _end;
    private final InputStream _in;
    private int _ptr;

    public MergedStream(IOContext iOContext, InputStream inputStream, byte[] bArr, int i9, int i10) {
        this._ctxt = iOContext;
        this._in = inputStream;
        this.f11532_b = bArr;
        this._ptr = i9;
        this._end = i10;
    }

    private void _free() {
        byte[] bArr = this.f11532_b;
        if (bArr != null) {
            this.f11532_b = null;
            IOContext iOContext = this._ctxt;
            if (iOContext != null) {
                iOContext.releaseReadIOBuffer(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f11532_b != null ? this._end - this._ptr : this._in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        _free();
        this._in.close();
    }

    @Override // java.io.InputStream
    public void mark(int i9) {
        if (this.f11532_b == null) {
            this._in.mark(i9);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f11532_b == null && this._in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f11532_b;
        if (bArr == null) {
            return this._in.read();
        }
        int i9 = this._ptr;
        int i10 = i9 + 1;
        this._ptr = i10;
        int i11 = bArr[i9] & 255;
        if (i10 >= this._end) {
            _free();
        }
        return i11;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        if (this.f11532_b == null) {
            this._in.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j9) {
        long j10;
        if (this.f11532_b != null) {
            int i9 = this._end;
            int i10 = this._ptr;
            j10 = i9 - i10;
            if (j10 > j9) {
                this._ptr = i10 + ((int) j9);
                return j9;
            }
            _free();
            j9 -= j10;
        } else {
            j10 = 0;
        }
        return j9 > 0 ? j10 + this._in.skip(j9) : j10;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        byte[] bArr2 = this.f11532_b;
        if (bArr2 != null) {
            int i11 = this._end;
            int i12 = this._ptr;
            int i13 = i11 - i12;
            if (i10 > i13) {
                i10 = i13;
            }
            System.arraycopy(bArr2, i12, bArr, i9, i10);
            int i14 = this._ptr + i10;
            this._ptr = i14;
            if (i14 >= this._end) {
                _free();
            }
            return i10;
        }
        return this._in.read(bArr, i9, i10);
    }
}
