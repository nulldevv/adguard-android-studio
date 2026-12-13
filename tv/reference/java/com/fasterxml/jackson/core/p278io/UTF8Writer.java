package com.fasterxml.jackson.core.p278io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class UTF8Writer extends Writer {
    static final int SURR1_FIRST = 55296;
    static final int SURR1_LAST = 56319;
    static final int SURR2_FIRST = 56320;
    static final int SURR2_LAST = 57343;
    private final IOContext _context;
    private OutputStream _out;
    private byte[] _outBuffer;
    private final int _outBufferEnd;
    private int _outPtr;
    private int _surrogate;

    public UTF8Writer(IOContext iOContext, OutputStream outputStream) {
        this._context = iOContext;
        this._out = outputStream;
        byte[] bArrAllocWriteEncodingBuffer = iOContext.allocWriteEncodingBuffer();
        this._outBuffer = bArrAllocWriteEncodingBuffer;
        this._outBufferEnd = bArrAllocWriteEncodingBuffer.length - 4;
        this._outPtr = 0;
    }

    public static void illegalSurrogate(int i9) throws IOException {
        throw new IOException(illegalSurrogateDesc(i9));
    }

    public static String illegalSurrogateDesc(int i9) {
        if (i9 > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i9) + ") to output; max is 0x10FFFF as per RFC 4627";
        }
        if (i9 < 55296) {
            return "Illegal character point (0x" + Integer.toHexString(i9) + ") to output";
        }
        if (i9 <= 56319) {
            return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i9) + ")";
        }
        return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i9) + ")";
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i9 = this._outPtr;
            if (i9 > 0) {
                outputStream.write(this._outBuffer, 0, i9);
                this._outPtr = 0;
            }
            OutputStream outputStream2 = this._out;
            this._out = null;
            byte[] bArr = this._outBuffer;
            if (bArr != null) {
                this._outBuffer = null;
                this._context.releaseWriteEncodingBuffer(bArr);
            }
            outputStream2.close();
            int i10 = this._surrogate;
            this._surrogate = 0;
            if (i10 > 0) {
                illegalSurrogate(i10);
            }
        }
    }

    public int convertSurrogate(int i9) throws IOException {
        int i10 = this._surrogate;
        this._surrogate = 0;
        if (i9 >= 56320 && i9 <= 57343) {
            return ((i10 - 55296) << 10) + 65536 + (i9 - 56320);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(i9) + "; illegal combination");
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i9 = this._outPtr;
            if (i9 > 0) {
                outputStream.write(this._outBuffer, 0, i9);
                this._outPtr = 0;
            }
            this._out.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c9) throws IOException {
        write(c9);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i9, int i10) throws IOException {
        if (i10 < 2) {
            if (i10 == 1) {
                write(cArr[i9]);
                return;
            }
            return;
        }
        if (this._surrogate > 0) {
            i10--;
            write(convertSurrogate(cArr[i9]));
            i9++;
        }
        int i11 = this._outPtr;
        byte[] bArr = this._outBuffer;
        int i12 = this._outBufferEnd;
        int i13 = i10 + i9;
        while (i9 < i13) {
            if (i11 >= i12) {
                this._out.write(bArr, 0, i11);
                i11 = 0;
            }
            int i14 = i9 + 1;
            char c9 = cArr[i9];
            if (c9 < 128) {
                int i15 = i11 + 1;
                bArr[i11] = (byte) c9;
                int i16 = i13 - i14;
                int i17 = i12 - i15;
                if (i16 > i17) {
                    i16 = i17;
                }
                int i18 = i16 + i14;
                while (true) {
                    i9 = i14;
                    i11 = i15;
                    if (i9 >= i18) {
                        continue;
                    } else {
                        i14 = i9 + 1;
                        c9 = cArr[i9];
                        if (c9 < 128) {
                            i15 = i11 + 1;
                            bArr[i11] = (byte) c9;
                        }
                    }
                }
            }
            if (c9 < 2048) {
                int i19 = i11 + 1;
                bArr[i11] = (byte) ((c9 >> 6) | 192);
                i11 += 2;
                bArr[i19] = (byte) ((c9 & '?') | 128);
            } else if (c9 < 55296 || c9 > 57343) {
                bArr[i11] = (byte) ((c9 >> '\f') | 224);
                int i20 = i11 + 2;
                bArr[i11 + 1] = (byte) (((c9 >> 6) & 63) | 128);
                i11 += 3;
                bArr[i20] = (byte) ((c9 & '?') | 128);
            } else {
                if (c9 > 56319) {
                    this._outPtr = i11;
                    illegalSurrogate(c9);
                }
                this._surrogate = c9;
                if (i14 >= i13) {
                    break;
                }
                i9 = i14 + 1;
                int iConvertSurrogate = convertSurrogate(cArr[i14]);
                if (iConvertSurrogate > 1114111) {
                    this._outPtr = i11;
                    illegalSurrogate(iConvertSurrogate);
                }
                bArr[i11] = (byte) ((iConvertSurrogate >> 18) | 240);
                bArr[i11 + 1] = (byte) (((iConvertSurrogate >> 12) & 63) | 128);
                int i21 = i11 + 3;
                bArr[i11 + 2] = (byte) (((iConvertSurrogate >> 6) & 63) | 128);
                i11 += 4;
                bArr[i21] = (byte) ((iConvertSurrogate & 63) | 128);
            }
            i9 = i14;
        }
        this._outPtr = i11;
    }

    @Override // java.io.Writer
    public void write(int i9) throws IOException {
        int i10;
        if (this._surrogate > 0) {
            i9 = convertSurrogate(i9);
        } else if (i9 >= 55296 && i9 <= 57343) {
            if (i9 > 56319) {
                illegalSurrogate(i9);
            }
            this._surrogate = i9;
            return;
        }
        int i11 = this._outPtr;
        if (i11 >= this._outBufferEnd) {
            this._out.write(this._outBuffer, 0, i11);
            this._outPtr = 0;
        }
        if (i9 < 128) {
            byte[] bArr = this._outBuffer;
            int i12 = this._outPtr;
            this._outPtr = i12 + 1;
            bArr[i12] = (byte) i9;
            return;
        }
        int i13 = this._outPtr;
        if (i9 < 2048) {
            byte[] bArr2 = this._outBuffer;
            int i14 = i13 + 1;
            bArr2[i13] = (byte) ((i9 >> 6) | 192);
            i10 = i13 + 2;
            bArr2[i14] = (byte) ((i9 & 63) | 128);
        } else if (i9 <= 65535) {
            byte[] bArr3 = this._outBuffer;
            bArr3[i13] = (byte) ((i9 >> 12) | 224);
            int i15 = i13 + 2;
            bArr3[i13 + 1] = (byte) (((i9 >> 6) & 63) | 128);
            i10 = i13 + 3;
            bArr3[i15] = (byte) ((i9 & 63) | 128);
        } else {
            if (i9 > 1114111) {
                illegalSurrogate(i9);
            }
            byte[] bArr4 = this._outBuffer;
            bArr4[i13] = (byte) ((i9 >> 18) | 240);
            bArr4[i13 + 1] = (byte) (((i9 >> 12) & 63) | 128);
            int i16 = i13 + 3;
            bArr4[i13 + 2] = (byte) (((i9 >> 6) & 63) | 128);
            i10 = i13 + 4;
            bArr4[i16] = (byte) ((i9 & 63) | 128);
        }
        this._outPtr = i10;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    @Override // java.io.Writer
    public void write(String str, int i9, int i10) throws IOException {
        if (i10 < 2) {
            if (i10 == 1) {
                write(str.charAt(i9));
                return;
            }
            return;
        }
        if (this._surrogate > 0) {
            i10--;
            write(convertSurrogate(str.charAt(i9)));
            i9++;
        }
        int i11 = this._outPtr;
        byte[] bArr = this._outBuffer;
        int i12 = this._outBufferEnd;
        int i13 = i10 + i9;
        while (i9 < i13) {
            if (i11 >= i12) {
                this._out.write(bArr, 0, i11);
                i11 = 0;
            }
            int i14 = i9 + 1;
            char cCharAt = str.charAt(i9);
            if (cCharAt < 128) {
                int i15 = i11 + 1;
                bArr[i11] = (byte) cCharAt;
                int i16 = i13 - i14;
                int i17 = i12 - i15;
                if (i16 > i17) {
                    i16 = i17;
                }
                int i18 = i16 + i14;
                while (true) {
                    i9 = i14;
                    i11 = i15;
                    if (i9 >= i18) {
                        continue;
                    } else {
                        i14 = i9 + 1;
                        cCharAt = str.charAt(i9);
                        if (cCharAt < 128) {
                            i15 = i11 + 1;
                            bArr[i11] = (byte) cCharAt;
                        }
                    }
                }
            }
            if (cCharAt < 2048) {
                int i19 = i11 + 1;
                bArr[i11] = (byte) ((cCharAt >> 6) | 192);
                i11 += 2;
                bArr[i19] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                if (cCharAt > 56319) {
                    this._outPtr = i11;
                    illegalSurrogate(cCharAt);
                }
                this._surrogate = cCharAt;
                if (i14 >= i13) {
                    break;
                }
                i9 = i14 + 1;
                int iConvertSurrogate = convertSurrogate(str.charAt(i14));
                if (iConvertSurrogate > 1114111) {
                    this._outPtr = i11;
                    illegalSurrogate(iConvertSurrogate);
                }
                bArr[i11] = (byte) ((iConvertSurrogate >> 18) | 240);
                bArr[i11 + 1] = (byte) (((iConvertSurrogate >> 12) & 63) | 128);
                int i20 = i11 + 3;
                bArr[i11 + 2] = (byte) (((iConvertSurrogate >> 6) & 63) | 128);
                i11 += 4;
                bArr[i20] = (byte) ((iConvertSurrogate & 63) | 128);
            } else {
                bArr[i11] = (byte) ((cCharAt >> '\f') | 224);
                int i21 = i11 + 2;
                bArr[i11 + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                i11 += 3;
                bArr[i21] = (byte) ((cCharAt & '?') | 128);
            }
            i9 = i14;
        }
        this._outPtr = i11;
    }
}
