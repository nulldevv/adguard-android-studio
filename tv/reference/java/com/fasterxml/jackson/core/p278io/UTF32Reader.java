package com.fasterxml.jackson.core.p278io;

import com.fasterxml.jackson.core.base.GeneratorBase;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes2.dex */
public class UTF32Reader extends Reader {
    protected static final int LAST_VALID_UNICODE_CHAR = 1114111;

    /* JADX INFO: renamed from: NC */
    protected static final char f11533NC = 0;
    protected final boolean _bigEndian;
    protected byte[] _buffer;
    protected int _byteCount;
    protected int _charCount;
    protected final IOContext _context;
    protected InputStream _in;
    protected int _length;
    protected final boolean _managedBuffers;
    protected int _ptr;
    protected char _surrogate = 0;
    protected char[] _tmpBuf;

    public UTF32Reader(IOContext iOContext, InputStream inputStream, byte[] bArr, int i9, int i10, boolean z9) {
        this._context = iOContext;
        this._in = inputStream;
        this._buffer = bArr;
        this._ptr = i9;
        this._length = i10;
        this._bigEndian = z9;
        this._managedBuffers = inputStream != null;
    }

    private void freeBuffers() {
        byte[] bArr = this._buffer;
        if (bArr != null) {
            this._buffer = null;
            this._context.releaseReadIOBuffer(bArr);
        }
    }

    private boolean loadMore(int i9) throws IOException {
        int i10;
        this._byteCount += this._length - i9;
        if (i9 > 0) {
            int i11 = this._ptr;
            if (i11 > 0) {
                byte[] bArr = this._buffer;
                System.arraycopy(bArr, i11, bArr, 0, i9);
                this._ptr = 0;
            }
            this._length = i9;
        } else {
            this._ptr = 0;
            InputStream inputStream = this._in;
            int i12 = inputStream == null ? -1 : inputStream.read(this._buffer);
            if (i12 < 1) {
                this._length = 0;
                if (i12 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    return false;
                }
                reportStrangeStream();
            }
            this._length = i12;
        }
        while (true) {
            int i13 = this._length;
            if (i13 >= 4) {
                return true;
            }
            InputStream inputStream2 = this._in;
            if (inputStream2 == null) {
                i10 = -1;
            } else {
                byte[] bArr2 = this._buffer;
                i10 = inputStream2.read(bArr2, i13, bArr2.length - i13);
            }
            if (i10 < 1) {
                if (i10 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    reportUnexpectedEOF(this._length, 4);
                }
                reportStrangeStream();
            }
            this._length += i10;
        }
    }

    private void reportBounds(char[] cArr, int i9, int i10) {
        throw new ArrayIndexOutOfBoundsException("read(buf," + i9 + "," + i10 + "), cbuf[" + cArr.length + "]");
    }

    private void reportInvalid(int i9, int i10, String str) throws CharConversionException {
        int i11 = (this._byteCount + this._ptr) - 1;
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i9) + str + " at char #" + (this._charCount + i10) + ", byte #" + i11 + ")");
    }

    private void reportStrangeStream() throws IOException {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    private void reportUnexpectedEOF(int i9, int i10) throws CharConversionException {
        int i11 = this._byteCount + i9;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i9 + ", needed " + i10 + ", at char #" + this._charCount + ", byte #" + i11 + ")");
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this._in;
        if (inputStream != null) {
            this._in = null;
            freeBuffers();
            inputStream.close();
        }
    }

    @Override // java.io.Reader
    public int read() {
        if (this._tmpBuf == null) {
            this._tmpBuf = new char[1];
        }
        if (read(this._tmpBuf, 0, 1) < 1) {
            return -1;
        }
        return this._tmpBuf[0];
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[LOOP:0: B:24:0x003e->B:42:0x00ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0 A[SYNTHETIC] */
    @Override // java.io.Reader
    public int read(char[] cArr, int i9, int i10) throws CharConversionException {
        int i11;
        int i12;
        int i13;
        int i14;
        if (this._buffer == null) {
            return -1;
        }
        if (i10 < 1) {
            return i10;
        }
        if (i9 < 0 || i9 + i10 > cArr.length) {
            reportBounds(cArr, i9, i10);
        }
        int i15 = i10 + i9;
        char c9 = this._surrogate;
        if (c9 != 0) {
            i11 = i9 + 1;
            cArr[i9] = c9;
            this._surrogate = (char) 0;
        } else {
            int i16 = this._length - this._ptr;
            if (i16 < 4 && !loadMore(i16)) {
                if (i16 == 0) {
                    return -1;
                }
                reportUnexpectedEOF(this._length - this._ptr, 4);
            }
            i11 = i9;
        }
        int i17 = this._length - 4;
        while (i11 < i15) {
            int i18 = this._ptr;
            if (this._bigEndian) {
                byte[] bArr = this._buffer;
                i12 = (bArr[i18] << 8) | (bArr[i18 + 1] & 255);
                i13 = (bArr[i18 + 3] & 255) | ((bArr[i18 + 2] & 255) << 8);
            } else {
                byte[] bArr2 = this._buffer;
                int i19 = (bArr2[i18] & 255) | ((bArr2[i18 + 1] & 255) << 8);
                i12 = (bArr2[i18 + 3] << 8) | (bArr2[i18 + 2] & 255);
                i13 = i19;
            }
            this._ptr = i18 + 4;
            if (i12 != 0) {
                int i20 = 65535 & i12;
                int i21 = i13 | ((i20 - 1) << 16);
                if (i20 > 16) {
                    reportInvalid(i21, i11 - i9, String.format(" (above 0x%08x)", Integer.valueOf(LAST_VALID_UNICODE_CHAR)));
                }
                i14 = i11 + 1;
                cArr[i11] = (char) ((i21 >> 10) + GeneratorBase.SURR1_FIRST);
                int i22 = (i21 & 1023) | GeneratorBase.SURR2_FIRST;
                if (i14 >= i15) {
                    this._surrogate = (char) i21;
                } else {
                    i13 = i22;
                    i11 = i14;
                    i14 = i11 + 1;
                    cArr[i11] = (char) i13;
                    if (this._ptr > i17) {
                        i11 = i14;
                    }
                }
            } else {
                i14 = i11 + 1;
                cArr[i11] = (char) i13;
                if (this._ptr > i17) {
                    i11 = i14;
                }
            }
            i11 = i14;
            break;
        }
        int i23 = i11 - i9;
        this._charCount += i23;
        return i23;
    }
}
