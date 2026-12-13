package com.fasterxml.jackson.core.json;

import androidx.core.internal.view.SupportMenu;
import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.p278io.CharTypes;
import com.fasterxml.jackson.core.p278io.CharacterEscapes;
import com.fasterxml.jackson.core.p278io.IOContext;
import com.fasterxml.jackson.core.p278io.NumberOutput;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class WriterBasedJsonGenerator extends JsonGeneratorImpl {
    protected static final char[] HEX_CHARS = CharTypes.copyHexChars();
    protected static final int SHORT_WRITE = 32;
    protected char[] _copyBuffer;
    protected SerializableString _currentEscape;
    protected char[] _entityBuffer;
    protected char[] _outputBuffer;
    protected int _outputEnd;
    protected int _outputHead;
    protected int _outputTail;
    protected char _quoteChar;
    protected final Writer _writer;

    @Deprecated
    public WriterBasedJsonGenerator(IOContext iOContext, int i9, ObjectCodec objectCodec, Writer writer) {
        this(iOContext, i9, objectCodec, writer, '\"');
    }

    private char[] _allocateCopyBuffer() {
        if (this._copyBuffer == null) {
            this._copyBuffer = this._ioContext.allocNameCopyBuffer(2000);
        }
        return this._copyBuffer;
    }

    private char[] _allocateEntityBuffer() {
        char[] cArr = {CoreConstants.ESCAPE_CHAR, 0, CoreConstants.ESCAPE_CHAR, 'u', '0', '0', 0, 0, CoreConstants.ESCAPE_CHAR, 'u', 0, 0, 0, 0};
        this._entityBuffer = cArr;
        return cArr;
    }

    private void _appendCharacterEscape(char c9, int i9) throws IOException {
        String value;
        int i10;
        if (i9 >= 0) {
            if (this._outputTail + 2 > this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr = this._outputBuffer;
            int i11 = this._outputTail;
            cArr[i11] = CoreConstants.ESCAPE_CHAR;
            this._outputTail = i11 + 2;
            cArr[i11 + 1] = (char) i9;
            return;
        }
        if (i9 == -2) {
            SerializableString serializableString = this._currentEscape;
            if (serializableString == null) {
                value = this._characterEscapes.getEscapeSequence(c9).getValue();
            } else {
                value = serializableString.getValue();
                this._currentEscape = null;
            }
            int length = value.length();
            if (this._outputTail + length > this._outputEnd) {
                _flushBuffer();
                if (length > this._outputEnd) {
                    this._writer.write(value);
                    return;
                }
            }
            value.getChars(0, length, this._outputBuffer, this._outputTail);
            this._outputTail += length;
            return;
        }
        if (this._outputTail + 5 >= this._outputEnd) {
            _flushBuffer();
        }
        int i12 = this._outputTail;
        char[] cArr2 = this._outputBuffer;
        cArr2[i12] = CoreConstants.ESCAPE_CHAR;
        int i13 = i12 + 2;
        cArr2[i12 + 1] = 'u';
        if (c9 > 255) {
            int i14 = c9 >> '\b';
            int i15 = i12 + 3;
            char[] cArr3 = HEX_CHARS;
            cArr2[i13] = cArr3[(i14 & 255) >> 4];
            i10 = i12 + 4;
            cArr2[i15] = cArr3[i14 & 15];
            c9 = (char) (c9 & 255);
        } else {
            int i16 = i12 + 3;
            cArr2[i13] = '0';
            i10 = i12 + 4;
            cArr2[i16] = '0';
        }
        char[] cArr4 = HEX_CHARS;
        cArr2[i10] = cArr4[c9 >> 4];
        cArr2[i10 + 1] = cArr4[c9 & 15];
        this._outputTail = i10 + 2;
    }

    private void _prependOrWriteCharacterEscape(char c9, int i9) throws IOException {
        String value;
        int i10;
        if (i9 >= 0) {
            int i11 = this._outputTail;
            if (i11 >= 2) {
                int i12 = i11 - 2;
                this._outputHead = i12;
                char[] cArr = this._outputBuffer;
                cArr[i12] = CoreConstants.ESCAPE_CHAR;
                cArr[i11 - 1] = (char) i9;
                return;
            }
            char[] cArr_allocateEntityBuffer = this._entityBuffer;
            if (cArr_allocateEntityBuffer == null) {
                cArr_allocateEntityBuffer = _allocateEntityBuffer();
            }
            this._outputHead = this._outputTail;
            cArr_allocateEntityBuffer[1] = (char) i9;
            this._writer.write(cArr_allocateEntityBuffer, 0, 2);
            return;
        }
        if (i9 == -2) {
            SerializableString serializableString = this._currentEscape;
            if (serializableString == null) {
                value = this._characterEscapes.getEscapeSequence(c9).getValue();
            } else {
                value = serializableString.getValue();
                this._currentEscape = null;
            }
            int length = value.length();
            int i13 = this._outputTail;
            if (i13 < length) {
                this._outputHead = i13;
                this._writer.write(value);
                return;
            } else {
                int i14 = i13 - length;
                this._outputHead = i14;
                value.getChars(0, length, this._outputBuffer, i14);
                return;
            }
        }
        int i15 = this._outputTail;
        if (i15 < 6) {
            char[] cArr_allocateEntityBuffer2 = this._entityBuffer;
            if (cArr_allocateEntityBuffer2 == null) {
                cArr_allocateEntityBuffer2 = _allocateEntityBuffer();
            }
            this._outputHead = this._outputTail;
            if (c9 <= 255) {
                char[] cArr2 = HEX_CHARS;
                cArr_allocateEntityBuffer2[6] = cArr2[c9 >> 4];
                cArr_allocateEntityBuffer2[7] = cArr2[c9 & 15];
                this._writer.write(cArr_allocateEntityBuffer2, 2, 6);
                return;
            }
            int i16 = c9 >> '\b';
            char[] cArr3 = HEX_CHARS;
            cArr_allocateEntityBuffer2[10] = cArr3[(i16 & 255) >> 4];
            cArr_allocateEntityBuffer2[11] = cArr3[i16 & 15];
            cArr_allocateEntityBuffer2[12] = cArr3[(c9 & 255) >> 4];
            cArr_allocateEntityBuffer2[13] = cArr3[c9 & 15];
            this._writer.write(cArr_allocateEntityBuffer2, 8, 6);
            return;
        }
        char[] cArr4 = this._outputBuffer;
        int i17 = i15 - 6;
        this._outputHead = i17;
        cArr4[i17] = CoreConstants.ESCAPE_CHAR;
        cArr4[i15 - 5] = 'u';
        if (c9 > 255) {
            int i18 = c9 >> '\b';
            char[] cArr5 = HEX_CHARS;
            cArr4[i15 - 4] = cArr5[(i18 & 255) >> 4];
            i10 = i15 - 3;
            cArr4[i10] = cArr5[i18 & 15];
            c9 = (char) (c9 & 255);
        } else {
            cArr4[i15 - 4] = '0';
            i10 = i15 - 3;
            cArr4[i10] = '0';
        }
        char[] cArr6 = HEX_CHARS;
        cArr4[i10 + 1] = cArr6[c9 >> 4];
        cArr4[i10 + 2] = cArr6[c9 & 15];
    }

    private int _readMore(InputStream inputStream, byte[] bArr, int i9, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i9 < i10) {
            bArr[i12] = bArr[i9];
            i12++;
            i9++;
        }
        int iMin = Math.min(i11, bArr.length);
        do {
            int i13 = iMin - i12;
            if (i13 == 0) {
                break;
            }
            int i14 = inputStream.read(bArr, i12, i13);
            if (i14 < 0) {
                return i12;
            }
            i12 += i14;
        } while (i12 < 3);
        return i12;
    }

    private final void _writeFieldNameTail(SerializableString serializableString) throws IOException {
        char[] cArrAsQuotedChars = serializableString.asQuotedChars();
        writeRaw(cArrAsQuotedChars, 0, cArrAsQuotedChars.length);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = this._quoteChar;
    }

    private void _writeLongString(String str) throws IOException {
        _flushBuffer();
        int length = str.length();
        int i9 = 0;
        while (true) {
            int i10 = this._outputEnd;
            if (i9 + i10 > length) {
                i10 = length - i9;
            }
            int i11 = i9 + i10;
            str.getChars(i9, i11, this._outputBuffer, 0);
            if (this._characterEscapes != null) {
                _writeSegmentCustom(i10);
            } else {
                int i12 = this._maximumNonEscapedChar;
                if (i12 != 0) {
                    _writeSegmentASCII(i10, i12);
                } else {
                    _writeSegment(i10);
                }
            }
            if (i11 >= length) {
                return;
            } else {
                i9 = i11;
            }
        }
    }

    private final void _writeNull() throws IOException {
        if (this._outputTail + 4 >= this._outputEnd) {
            _flushBuffer();
        }
        int i9 = this._outputTail;
        char[] cArr = this._outputBuffer;
        cArr[i9] = 'n';
        cArr[i9 + 1] = 'u';
        cArr[i9 + 2] = 'l';
        cArr[i9 + 3] = 'l';
        this._outputTail = i9 + 4;
    }

    private void _writeQuotedInt(int i9) throws IOException {
        if (this._outputTail + 13 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i10 = this._outputTail;
        int i11 = i10 + 1;
        this._outputTail = i11;
        cArr[i10] = this._quoteChar;
        int iOutputInt = NumberOutput.outputInt(i9, cArr, i11);
        char[] cArr2 = this._outputBuffer;
        this._outputTail = iOutputInt + 1;
        cArr2[iOutputInt] = this._quoteChar;
    }

    private void _writeQuotedLong(long j9) throws IOException {
        if (this._outputTail + 23 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        int i10 = i9 + 1;
        this._outputTail = i10;
        cArr[i9] = this._quoteChar;
        int iOutputLong = NumberOutput.outputLong(j9, cArr, i10);
        char[] cArr2 = this._outputBuffer;
        this._outputTail = iOutputLong + 1;
        cArr2[iOutputLong] = this._quoteChar;
    }

    private void _writeQuotedRaw(String str) throws IOException {
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = this._quoteChar;
        writeRaw(str);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr2[i10] = this._quoteChar;
    }

    private void _writeQuotedShort(short s9) throws IOException {
        if (this._outputTail + 8 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        int i10 = i9 + 1;
        this._outputTail = i10;
        cArr[i9] = this._quoteChar;
        int iOutputInt = NumberOutput.outputInt(s9, cArr, i10);
        char[] cArr2 = this._outputBuffer;
        this._outputTail = iOutputInt + 1;
        cArr2[iOutputInt] = this._quoteChar;
    }

    private void _writeSegment(int i9) throws IOException {
        char[] cArr;
        char c9;
        int[] iArr = this._outputEscapes;
        int length = iArr.length;
        int i10 = 0;
        int i_prependOrWriteCharacterEscape = 0;
        while (i10 < i9) {
            do {
                cArr = this._outputBuffer;
                c9 = cArr[i10];
                if (c9 < length && iArr[c9] != 0) {
                    break;
                } else {
                    i10++;
                }
            } while (i10 < i9);
            int i11 = i10 - i_prependOrWriteCharacterEscape;
            if (i11 > 0) {
                this._writer.write(cArr, i_prependOrWriteCharacterEscape, i11);
                if (i10 >= i9) {
                    return;
                }
            }
            i10++;
            i_prependOrWriteCharacterEscape = _prependOrWriteCharacterEscape(this._outputBuffer, i10, i9, c9, iArr[c9]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d A[PHI: r4
  0x001d: PHI (r4v5 int) = (r4v2 int), (r4v6 int) binds: [B:9:0x0019, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    private void _writeSegmentASCII(int i9, int i10) throws IOException {
        char[] cArr;
        char c9;
        int[] iArr = this._outputEscapes;
        int iMin = Math.min(iArr.length, i10 + 1);
        int i11 = 0;
        int i_prependOrWriteCharacterEscape = 0;
        int i12 = 0;
        while (i11 < i9) {
            do {
                cArr = this._outputBuffer;
                c9 = cArr[i11];
                if (c9 < iMin) {
                    i12 = iArr[c9];
                    if (i12 != 0) {
                        break;
                    } else {
                        i11++;
                    }
                } else {
                    if (c9 > i10) {
                        i12 = -1;
                        break;
                    }
                    i11++;
                }
            } while (i11 < i9);
            int i13 = i11 - i_prependOrWriteCharacterEscape;
            if (i13 > 0) {
                this._writer.write(cArr, i_prependOrWriteCharacterEscape, i13);
                if (i11 >= i9) {
                    return;
                }
            }
            i11++;
            i_prependOrWriteCharacterEscape = _prependOrWriteCharacterEscape(this._outputBuffer, i11, i9, c9, i12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[PHI: r6
  0x0031: PHI (r6v6 int) = (r6v2 int), (r6v7 int) binds: [B:15:0x002d, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    private void _writeSegmentCustom(int i9) throws IOException {
        char c9;
        int[] iArr = this._outputEscapes;
        int i10 = this._maximumNonEscapedChar;
        if (i10 < 1) {
            i10 = SupportMenu.USER_MASK;
        }
        int iMin = Math.min(iArr.length, i10 + 1);
        CharacterEscapes characterEscapes = this._characterEscapes;
        int i11 = 0;
        int i_prependOrWriteCharacterEscape = 0;
        int i12 = 0;
        while (i11 < i9) {
            do {
                c9 = this._outputBuffer[i11];
                if (c9 < iMin) {
                    i12 = iArr[c9];
                    if (i12 != 0) {
                        break;
                    } else {
                        i11++;
                    }
                } else {
                    if (c9 > i10) {
                        i12 = -1;
                        break;
                    }
                    SerializableString escapeSequence = characterEscapes.getEscapeSequence(c9);
                    this._currentEscape = escapeSequence;
                    if (escapeSequence != null) {
                        i12 = -2;
                        break;
                    }
                    i11++;
                }
            } while (i11 < i9);
            int i13 = i11 - i_prependOrWriteCharacterEscape;
            if (i13 > 0) {
                this._writer.write(this._outputBuffer, i_prependOrWriteCharacterEscape, i13);
                if (i11 >= i9) {
                    return;
                }
            }
            i11++;
            i_prependOrWriteCharacterEscape = _prependOrWriteCharacterEscape(this._outputBuffer, i11, i9, c9, i12);
        }
    }

    private void _writeString(String str) throws IOException {
        int length = str.length();
        int i9 = this._outputEnd;
        if (length > i9) {
            _writeLongString(str);
            return;
        }
        if (this._outputTail + length > i9) {
            _flushBuffer();
        }
        str.getChars(0, length, this._outputBuffer, this._outputTail);
        if (this._characterEscapes != null) {
            _writeStringCustom(length);
            return;
        }
        int i10 = this._maximumNonEscapedChar;
        if (i10 != 0) {
            _writeStringASCII(length, i10);
        } else {
            _writeString2(length);
        }
    }

    private void _writeString2(SerializableString serializableString) throws IOException {
        char[] cArrAsQuotedChars = serializableString.asQuotedChars();
        int length = cArrAsQuotedChars.length;
        if (length < 32) {
            if (length > this._outputEnd - this._outputTail) {
                _flushBuffer();
            }
            System.arraycopy(cArrAsQuotedChars, 0, this._outputBuffer, this._outputTail, length);
            this._outputTail += length;
        } else {
            _flushBuffer();
            this._writer.write(cArrAsQuotedChars, 0, length);
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = this._quoteChar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:22:0x002a A[SYNTHETIC] */
    private void _writeStringASCII(int i9, int i10) throws IOException {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = this._outputTail + i9;
        int[] iArr = this._outputEscapes;
        int iMin = Math.min(iArr.length, i10 + 1);
        while (this._outputTail < i15) {
            do {
                char[] cArr = this._outputBuffer;
                int i16 = this._outputTail;
                char c9 = cArr[i16];
                if (c9 < iMin) {
                    i11 = iArr[c9];
                    if (i11 != 0) {
                        i12 = this._outputHead;
                        i13 = i16 - i12;
                        if (i13 > 0) {
                            this._writer.write(cArr, i12, i13);
                        }
                        this._outputTail++;
                        _prependOrWriteCharacterEscape(c9, i11);
                    }
                    i14 = i16 + 1;
                    this._outputTail = i14;
                } else {
                    if (c9 > i10) {
                        i11 = -1;
                        i12 = this._outputHead;
                        i13 = i16 - i12;
                        if (i13 > 0) {
                            this._writer.write(cArr, i12, i13);
                        }
                        this._outputTail++;
                        _prependOrWriteCharacterEscape(c9, i11);
                    }
                    i14 = i16 + 1;
                    this._outputTail = i14;
                }
            } while (i14 < i15);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[SYNTHETIC] */
    private void _writeStringCustom(int i9) throws IOException {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = this._outputTail + i9;
        int[] iArr = this._outputEscapes;
        int i15 = this._maximumNonEscapedChar;
        if (i15 < 1) {
            i15 = SupportMenu.USER_MASK;
        }
        int iMin = Math.min(iArr.length, i15 + 1);
        CharacterEscapes characterEscapes = this._characterEscapes;
        while (this._outputTail < i14) {
            do {
                char c9 = this._outputBuffer[this._outputTail];
                if (c9 < iMin) {
                    i10 = iArr[c9];
                    if (i10 != 0) {
                        int i16 = this._outputTail;
                        i11 = this._outputHead;
                        i12 = i16 - i11;
                        if (i12 > 0) {
                            this._writer.write(this._outputBuffer, i11, i12);
                        }
                        this._outputTail++;
                        _prependOrWriteCharacterEscape(c9, i10);
                    }
                    i13 = this._outputTail + 1;
                    this._outputTail = i13;
                } else {
                    if (c9 > i15) {
                        i10 = -1;
                    } else {
                        SerializableString escapeSequence = characterEscapes.getEscapeSequence(c9);
                        this._currentEscape = escapeSequence;
                        if (escapeSequence != null) {
                            i10 = -2;
                        }
                        i13 = this._outputTail + 1;
                        this._outputTail = i13;
                    }
                    int i17 = this._outputTail;
                    i11 = this._outputHead;
                    i12 = i17 - i11;
                    if (i12 > 0) {
                        this._writer.write(this._outputBuffer, i11, i12);
                    }
                    this._outputTail++;
                    _prependOrWriteCharacterEscape(c9, i10);
                }
            } while (i13 < i14);
            return;
        }
    }

    private void writeRawLong(String str) throws IOException {
        int i9 = this._outputEnd;
        int i10 = this._outputTail;
        int i11 = i9 - i10;
        str.getChars(0, i11, this._outputBuffer, i10);
        this._outputTail += i11;
        _flushBuffer();
        int length = str.length() - i11;
        while (true) {
            int i12 = this._outputEnd;
            if (length <= i12) {
                str.getChars(i11, i11 + length, this._outputBuffer, 0);
                this._outputHead = 0;
                this._outputTail = length;
                return;
            } else {
                int i13 = i11 + i12;
                str.getChars(i11, i13, this._outputBuffer, 0);
                this._outputHead = 0;
                this._outputTail = i12;
                _flushBuffer();
                length -= i12;
                i11 = i13;
            }
        }
    }

    public void _flushBuffer() throws IOException {
        int i9 = this._outputTail;
        int i10 = this._outputHead;
        int i11 = i9 - i10;
        if (i11 > 0) {
            this._outputHead = 0;
            this._outputTail = 0;
            this._writer.write(this._outputBuffer, i10, i11);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase
    public void _releaseBuffers() {
        char[] cArr = this._outputBuffer;
        if (cArr != null) {
            this._outputBuffer = null;
            this._ioContext.releaseConcatBuffer(cArr);
        }
        char[] cArr2 = this._copyBuffer;
        if (cArr2 != null) {
            this._copyBuffer = null;
            this._ioContext.releaseNameCopyBuffer(cArr2);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase
    public final void _verifyValueWrite(String str) throws IOException {
        char c9;
        int iWriteValue = this._writeContext.writeValue();
        if (this._cfgPrettyPrinter != null) {
            _verifyPrettyValueWrite(str, iWriteValue);
            return;
        }
        if (iWriteValue == 1) {
            c9 = CoreConstants.COMMA_CHAR;
        } else {
            if (iWriteValue != 2) {
                if (iWriteValue != 3) {
                    if (iWriteValue != 5) {
                        return;
                    }
                    _reportCantWriteValueExpectName(str);
                    return;
                } else {
                    SerializableString serializableString = this._rootValueSeparator;
                    if (serializableString != null) {
                        writeRaw(serializableString.getValue());
                        return;
                    }
                    return;
                }
            }
            c9 = CoreConstants.COLON_CHAR;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = c9;
    }

    public final void _writeBinary(Base64Variant base64Variant, byte[] bArr, int i9, int i10) throws IOException {
        int iEncodeBase64Chunk;
        int i11 = i10 - 3;
        int i12 = this._outputEnd - 6;
        int maxLineLength = base64Variant.getMaxLineLength();
        loop0: while (true) {
            int i13 = maxLineLength >> 2;
            do {
                if (i9 > i11) {
                    break loop0;
                }
                if (this._outputTail > i12) {
                    _flushBuffer();
                }
                int i14 = i9 + 2;
                int i15 = ((bArr[i9 + 1] & 255) | (bArr[i9] << 8)) << 8;
                i9 += 3;
                iEncodeBase64Chunk = base64Variant.encodeBase64Chunk(i15 | (bArr[i14] & 255), this._outputBuffer, this._outputTail);
                this._outputTail = iEncodeBase64Chunk;
                i13--;
            } while (i13 > 0);
            char[] cArr = this._outputBuffer;
            cArr[iEncodeBase64Chunk] = CoreConstants.ESCAPE_CHAR;
            this._outputTail = iEncodeBase64Chunk + 2;
            cArr[iEncodeBase64Chunk + 1] = 'n';
            maxLineLength = base64Variant.getMaxLineLength();
        }
        int i16 = i10 - i9;
        if (i16 > 0) {
            if (this._outputTail > i12) {
                _flushBuffer();
            }
            int i17 = i9 + 1;
            int i18 = bArr[i9] << 16;
            if (i16 == 2) {
                i18 |= (bArr[i17] & 255) << 8;
            }
            this._outputTail = base64Variant.encodeBase64Partial(i18, i16, this._outputBuffer, this._outputTail);
        }
    }

    public final void _writeFieldName(String str, boolean z9) throws IOException {
        if (this._cfgPrettyPrinter != null) {
            _writePPFieldName(str, z9);
            return;
        }
        if (this._outputTail + 1 >= this._outputEnd) {
            _flushBuffer();
        }
        if (z9) {
            char[] cArr = this._outputBuffer;
            int i9 = this._outputTail;
            this._outputTail = i9 + 1;
            cArr[i9] = CoreConstants.COMMA_CHAR;
        }
        if (this._cfgUnqNames) {
            _writeString(str);
            return;
        }
        char[] cArr2 = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr2[i10] = this._quoteChar;
        _writeString(str);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr3 = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        cArr3[i11] = this._quoteChar;
    }

    public final void _writePPFieldName(String str, boolean z9) throws IOException {
        if (z9) {
            this._cfgPrettyPrinter.writeObjectEntrySeparator(this);
        } else {
            this._cfgPrettyPrinter.beforeObjectEntries(this);
        }
        if (this._cfgUnqNames) {
            _writeString(str);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = this._quoteChar;
        _writeString(str);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr2[i10] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public boolean canWriteFormattedNumbers() {
        return true;
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this._outputBuffer != null && isEnabled(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                JsonStreamContext outputContext = getOutputContext();
                if (!outputContext.inArray()) {
                    if (!outputContext.inObject()) {
                        break;
                    } else {
                        writeEndObject();
                    }
                } else {
                    writeEndArray();
                }
            }
        }
        _flushBuffer();
        this._outputHead = 0;
        this._outputTail = 0;
        if (this._writer != null) {
            if (this._ioContext.isResourceManaged() || isEnabled(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                this._writer.close();
            } else if (isEnabled(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                this._writer.flush();
            }
        }
        _releaseBuffers();
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
        _flushBuffer();
        if (this._writer == null || !isEnabled(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this._writer.flush();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public int getOutputBuffered() {
        return Math.max(0, this._outputTail - this._outputHead);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public Object getOutputTarget() {
        return this._writer;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeBinary(Base64Variant base64Variant, byte[] bArr, int i9, int i10) throws IOException {
        _verifyValueWrite("write a binary value");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        cArr[i11] = this._quoteChar;
        _writeBinary(base64Variant, bArr, i9, i10 + i9);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i12 = this._outputTail;
        this._outputTail = i12 + 1;
        cArr2[i12] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeBoolean(boolean z9) throws IOException {
        int i9;
        _verifyValueWrite("write a boolean value");
        if (this._outputTail + 5 >= this._outputEnd) {
            _flushBuffer();
        }
        int i10 = this._outputTail;
        char[] cArr = this._outputBuffer;
        if (z9) {
            cArr[i10] = 't';
            cArr[i10 + 1] = 'r';
            cArr[i10 + 2] = 'u';
            i9 = i10 + 3;
            cArr[i9] = 'e';
        } else {
            cArr[i10] = 'f';
            cArr[i10 + 1] = 'a';
            cArr[i10 + 2] = 'l';
            cArr[i10 + 3] = 's';
            i9 = i10 + 4;
            cArr[i9] = 'e';
        }
        this._outputTail = i9 + 1;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeEndArray() throws IOException {
        if (!this._writeContext.inArray()) {
            _reportError("Current context not Array but " + this._writeContext.typeDesc());
        }
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeEndArray(this, this._writeContext.getEntryCount());
        } else {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr = this._outputBuffer;
            int i9 = this._outputTail;
            this._outputTail = i9 + 1;
            cArr[i9] = ']';
        }
        this._writeContext = this._writeContext.clearAndGetParent();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeEndObject() throws IOException {
        if (!this._writeContext.inObject()) {
            _reportError("Current context not Object but " + this._writeContext.typeDesc());
        }
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeEndObject(this, this._writeContext.getEntryCount());
        } else {
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr = this._outputBuffer;
            int i9 = this._outputTail;
            this._outputTail = i9 + 1;
            cArr[i9] = CoreConstants.CURLY_RIGHT;
        }
        this._writeContext = this._writeContext.clearAndGetParent();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeFieldName(String str) throws IOException {
        int iWriteFieldName = this._writeContext.writeFieldName(str);
        if (iWriteFieldName == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        _writeFieldName(str, iWriteFieldName == 1);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNull() throws IOException {
        _verifyValueWrite("write a null");
        _writeNull();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(short s9) throws IOException {
        _verifyValueWrite("write a number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedShort(s9);
            return;
        }
        if (this._outputTail + 6 >= this._outputEnd) {
            _flushBuffer();
        }
        this._outputTail = NumberOutput.outputInt(s9, this._outputBuffer, this._outputTail);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(String str) throws IOException {
        int length = str.length();
        int i9 = this._outputEnd - this._outputTail;
        if (i9 == 0) {
            _flushBuffer();
            i9 = this._outputEnd - this._outputTail;
        }
        if (i9 < length) {
            writeRawLong(str);
        } else {
            str.getChars(0, length, this._outputBuffer, this._outputTail);
            this._outputTail += length;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRawUTF8String(byte[] bArr, int i9, int i10) {
        _reportUnsupportedOperation();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeStartArray() throws IOException {
        _verifyValueWrite("start an array");
        this._writeContext = this._writeContext.createChildArrayContext();
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartArray(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = '[';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeStartObject() throws IOException {
        _verifyValueWrite("start an object");
        this._writeContext = this._writeContext.createChildObjectContext();
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartObject(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = CoreConstants.CURLY_LEFT;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeString(String str) throws IOException {
        _verifyValueWrite("write a string");
        if (str == null) {
            _writeNull();
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = this._quoteChar;
        _writeString(str);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr2[i10] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeUTF8String(byte[] bArr, int i9, int i10) {
        _reportUnsupportedOperation();
    }

    public WriterBasedJsonGenerator(IOContext iOContext, int i9, ObjectCodec objectCodec, Writer writer, char c9) {
        super(iOContext, i9, objectCodec);
        this._writer = writer;
        char[] cArrAllocConcatBuffer = iOContext.allocConcatBuffer();
        this._outputBuffer = cArrAllocConcatBuffer;
        this._outputEnd = cArrAllocConcatBuffer.length;
        this._quoteChar = c9;
        if (c9 != '\"') {
            this._outputEscapes = CharTypes.get7BitOutputEscapes(c9);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    public void writeFieldName(SerializableString serializableString) throws IOException {
        int iWriteFieldName = this._writeContext.writeFieldName(serializableString.getValue());
        if (iWriteFieldName == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        _writeFieldName(serializableString, iWriteFieldName == 1);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(int i9) throws IOException {
        _verifyValueWrite("write a number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedInt(i9);
            return;
        }
        if (this._outputTail + 11 >= this._outputEnd) {
            _flushBuffer();
        }
        this._outputTail = NumberOutput.outputInt(i9, this._outputBuffer, this._outputTail);
    }

    private void _writeQuotedRaw(char[] cArr, int i9, int i10) throws IOException {
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        cArr2[i11] = this._quoteChar;
        writeRaw(cArr, i9, i10);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr3 = this._outputBuffer;
        int i12 = this._outputTail;
        this._outputTail = i12 + 1;
        cArr3[i12] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(String str, int i9, int i10) throws IOException {
        int i11 = this._outputEnd - this._outputTail;
        if (i11 < i10) {
            _flushBuffer();
            i11 = this._outputEnd - this._outputTail;
        }
        if (i11 >= i10) {
            str.getChars(i9, i9 + i10, this._outputBuffer, this._outputTail);
            this._outputTail += i10;
        } else {
            writeRawLong(str.substring(i9, i10 + i9));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeStartArray(Object obj) throws IOException {
        _verifyValueWrite("start an array");
        this._writeContext = this._writeContext.createChildArrayContext(obj);
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartArray(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = '[';
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    public void writeStartObject(Object obj) throws IOException {
        _verifyValueWrite("start an object");
        this._writeContext = this._writeContext.createChildObjectContext(obj);
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartObject(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = CoreConstants.CURLY_LEFT;
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    public int writeBinary(Base64Variant base64Variant, InputStream inputStream, int i9) throws IOException {
        _verifyValueWrite("write a binary value");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr[i10] = this._quoteChar;
        byte[] bArrAllocBase64Buffer = this._ioContext.allocBase64Buffer();
        try {
            if (i9 < 0) {
                i9 = _writeBinary(base64Variant, inputStream, bArrAllocBase64Buffer);
            } else {
                int i_writeBinary = _writeBinary(base64Variant, inputStream, bArrAllocBase64Buffer, i9);
                if (i_writeBinary > 0) {
                    _reportError("Too few bytes available: missing " + i_writeBinary + " bytes (out of " + i9 + ")");
                }
            }
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
            if (this._outputTail >= this._outputEnd) {
                _flushBuffer();
            }
            char[] cArr2 = this._outputBuffer;
            int i11 = this._outputTail;
            this._outputTail = i11 + 1;
            cArr2[i11] = this._quoteChar;
            return i9;
        } catch (Throwable th) {
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
            throw th;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeString(Reader reader, int i9) throws IOException {
        _verifyValueWrite("write a string");
        if (reader == null) {
            _reportError("null reader");
        }
        int i10 = i9 >= 0 ? i9 : Integer.MAX_VALUE;
        if (this._outputTail + i9 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        cArr[i11] = this._quoteChar;
        char[] cArr_allocateCopyBuffer = _allocateCopyBuffer();
        while (i10 > 0) {
            int i12 = reader.read(cArr_allocateCopyBuffer, 0, Math.min(i10, cArr_allocateCopyBuffer.length));
            if (i12 <= 0) {
                break;
            }
            if (this._outputTail + i9 >= this._outputEnd) {
                _flushBuffer();
            }
            _writeString(cArr_allocateCopyBuffer, 0, i12);
            i10 -= i12;
        }
        if (this._outputTail + i9 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i13 = this._outputTail;
        this._outputTail = i13 + 1;
        cArr2[i13] = this._quoteChar;
        if (i10 <= 0 || i9 < 0) {
            return;
        }
        _reportError("Didn't read enough from reader");
    }

    private void _writeString(char[] cArr, int i9, int i10) throws IOException {
        if (this._characterEscapes != null) {
            _writeStringCustom(cArr, i9, i10);
            return;
        }
        int i11 = this._maximumNonEscapedChar;
        if (i11 != 0) {
            _writeStringASCII(cArr, i9, i10, i11);
            return;
        }
        int i12 = i10 + i9;
        int[] iArr = this._outputEscapes;
        int length = iArr.length;
        while (i9 < i12) {
            int i13 = i9;
            do {
                char c9 = cArr[i13];
                if (c9 < length && iArr[c9] != 0) {
                    break;
                } else {
                    i13++;
                }
            } while (i13 < i12);
            int i14 = i13 - i9;
            if (i14 < 32) {
                if (this._outputTail + i14 > this._outputEnd) {
                    _flushBuffer();
                }
                if (i14 > 0) {
                    System.arraycopy(cArr, i9, this._outputBuffer, this._outputTail, i14);
                    this._outputTail += i14;
                }
            } else {
                _flushBuffer();
                this._writer.write(cArr, i9, i14);
            }
            if (i13 >= i12) {
                return;
            }
            i9 = i13 + 1;
            char c10 = cArr[i13];
            _appendCharacterEscape(c10, iArr[c10]);
        }
    }

    private void _writeString2(int i9) throws IOException {
        int i10;
        int i11 = this._outputTail + i9;
        int[] iArr = this._outputEscapes;
        int length = iArr.length;
        while (this._outputTail < i11) {
            do {
                char[] cArr = this._outputBuffer;
                int i12 = this._outputTail;
                char c9 = cArr[i12];
                if (c9 < length && iArr[c9] != 0) {
                    int i13 = this._outputHead;
                    int i14 = i12 - i13;
                    if (i14 > 0) {
                        this._writer.write(cArr, i13, i14);
                    }
                    char[] cArr2 = this._outputBuffer;
                    int i15 = this._outputTail;
                    this._outputTail = i15 + 1;
                    char c10 = cArr2[i15];
                    _prependOrWriteCharacterEscape(c10, iArr[c10]);
                } else {
                    i10 = i12 + 1;
                    this._outputTail = i10;
                }
            } while (i10 < i11);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b A[PHI: r2
  0x001b: PHI (r2v6 int) = (r2v3 int), (r2v7 int) binds: [B:10:0x0017, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    private void _writeStringASCII(char[] cArr, int i9, int i10, int i11) throws IOException {
        char c9;
        int i12 = i10 + i9;
        int[] iArr = this._outputEscapes;
        int iMin = Math.min(iArr.length, i11 + 1);
        int i13 = 0;
        while (i9 < i12) {
            int i14 = i9;
            do {
                c9 = cArr[i14];
                if (c9 < iMin) {
                    i13 = iArr[c9];
                    if (i13 != 0) {
                        break;
                    } else {
                        i14++;
                    }
                } else {
                    if (c9 > i11) {
                        i13 = -1;
                        break;
                    }
                    i14++;
                }
            } while (i14 < i12);
            int i15 = i14 - i9;
            if (i15 < 32) {
                if (this._outputTail + i15 > this._outputEnd) {
                    _flushBuffer();
                }
                if (i15 > 0) {
                    System.arraycopy(cArr, i9, this._outputBuffer, this._outputTail, i15);
                    this._outputTail += i15;
                }
            } else {
                _flushBuffer();
                this._writer.write(cArr, i9, i15);
            }
            if (i14 >= i12) {
                return;
            }
            i9 = i14 + 1;
            _appendCharacterEscape(c9, i13);
        }
    }

    public final void _writePPFieldName(SerializableString serializableString, boolean z9) throws IOException {
        if (z9) {
            this._cfgPrettyPrinter.writeObjectEntrySeparator(this);
        } else {
            this._cfgPrettyPrinter.beforeObjectEntries(this);
        }
        char[] cArrAsQuotedChars = serializableString.asQuotedChars();
        if (this._cfgUnqNames) {
            writeRaw(cArrAsQuotedChars, 0, cArrAsQuotedChars.length);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = this._quoteChar;
        writeRaw(cArrAsQuotedChars, 0, cArrAsQuotedChars.length);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr2[i10] = this._quoteChar;
    }

    public final void _writeFieldName(SerializableString serializableString, boolean z9) throws IOException {
        if (this._cfgPrettyPrinter != null) {
            _writePPFieldName(serializableString, z9);
            return;
        }
        if (this._outputTail + 1 >= this._outputEnd) {
            _flushBuffer();
        }
        if (z9) {
            char[] cArr = this._outputBuffer;
            int i9 = this._outputTail;
            this._outputTail = i9 + 1;
            cArr[i9] = CoreConstants.COMMA_CHAR;
        }
        if (this._cfgUnqNames) {
            char[] cArrAsQuotedChars = serializableString.asQuotedChars();
            writeRaw(cArrAsQuotedChars, 0, cArrAsQuotedChars.length);
            return;
        }
        char[] cArr2 = this._outputBuffer;
        int i10 = this._outputTail;
        int i11 = i10 + 1;
        this._outputTail = i11;
        cArr2[i10] = this._quoteChar;
        int iAppendQuoted = serializableString.appendQuoted(cArr2, i11);
        if (iAppendQuoted < 0) {
            _writeFieldNameTail(serializableString);
            return;
        }
        int i12 = this._outputTail + iAppendQuoted;
        this._outputTail = i12;
        if (i12 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr3 = this._outputBuffer;
        int i13 = this._outputTail;
        this._outputTail = i13 + 1;
        cArr3[i13] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(long j9) throws IOException {
        _verifyValueWrite("write a number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedLong(j9);
            return;
        }
        if (this._outputTail + 21 >= this._outputEnd) {
            _flushBuffer();
        }
        this._outputTail = NumberOutput.outputLong(j9, this._outputBuffer, this._outputTail);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(SerializableString serializableString) throws IOException {
        int iAppendUnquoted = serializableString.appendUnquoted(this._outputBuffer, this._outputTail);
        if (iAppendUnquoted < 0) {
            writeRaw(serializableString.getValue());
        } else {
            this._outputTail += iAppendUnquoted;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[PHI: r4
  0x002f: PHI (r4v6 int) = (r4v2 int), (r4v7 int) binds: [B:16:0x002b, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    private void _writeStringCustom(char[] cArr, int i9, int i10) throws IOException {
        char c9;
        int i11 = i10 + i9;
        int[] iArr = this._outputEscapes;
        int i12 = this._maximumNonEscapedChar;
        if (i12 < 1) {
            i12 = SupportMenu.USER_MASK;
        }
        int iMin = Math.min(iArr.length, i12 + 1);
        CharacterEscapes characterEscapes = this._characterEscapes;
        int i13 = 0;
        while (i9 < i11) {
            int i14 = i9;
            do {
                c9 = cArr[i14];
                if (c9 < iMin) {
                    i13 = iArr[c9];
                    if (i13 != 0) {
                        break;
                    } else {
                        i14++;
                    }
                } else {
                    if (c9 > i12) {
                        i13 = -1;
                        break;
                    }
                    SerializableString escapeSequence = characterEscapes.getEscapeSequence(c9);
                    this._currentEscape = escapeSequence;
                    if (escapeSequence != null) {
                        i13 = -2;
                        break;
                    }
                    i14++;
                }
            } while (i14 < i11);
            int i15 = i14 - i9;
            if (i15 < 32) {
                if (this._outputTail + i15 > this._outputEnd) {
                    _flushBuffer();
                }
                if (i15 > 0) {
                    System.arraycopy(cArr, i9, this._outputBuffer, this._outputTail, i15);
                    this._outputTail += i15;
                }
            } else {
                _flushBuffer();
                this._writer.write(cArr, i9, i15);
            }
            if (i14 >= i11) {
                return;
            }
            i9 = i14 + 1;
            _appendCharacterEscape(c9, i13);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeStartArray(Object obj, int i9) throws IOException {
        _verifyValueWrite("start an array");
        this._writeContext = this._writeContext.createChildArrayContext(obj);
        PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
        if (prettyPrinter != null) {
            prettyPrinter.writeStartArray(this);
            return;
        }
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i10 = this._outputTail;
        this._outputTail = i10 + 1;
        cArr[i10] = '[';
    }

    public final int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i9) throws IOException {
        int i_readMore;
        int i10 = this._outputEnd - 6;
        int i11 = 2;
        int i12 = -3;
        int i13 = i9;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i14 = 0;
        int i_readMore2 = 0;
        while (i13 > 2) {
            if (i14 > i12) {
                i_readMore2 = _readMore(inputStream, bArr, i14, i_readMore2, i13);
                if (i_readMore2 < 3) {
                    i14 = 0;
                    break;
                }
                i12 = i_readMore2 - 3;
                i14 = 0;
            }
            if (this._outputTail > i10) {
                _flushBuffer();
            }
            int i15 = i14 + 2;
            int i16 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
            i14 += 3;
            i13 -= 3;
            int iEncodeBase64Chunk = base64Variant.encodeBase64Chunk(i16 | (bArr[i15] & 255), this._outputBuffer, this._outputTail);
            this._outputTail = iEncodeBase64Chunk;
            maxLineLength--;
            if (maxLineLength <= 0) {
                char[] cArr = this._outputBuffer;
                cArr[iEncodeBase64Chunk] = CoreConstants.ESCAPE_CHAR;
                this._outputTail = iEncodeBase64Chunk + 2;
                cArr[iEncodeBase64Chunk + 1] = 'n';
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (i13 <= 0 || (i_readMore = _readMore(inputStream, bArr, i14, i_readMore2, i13)) <= 0) {
            return i13;
        }
        if (this._outputTail > i10) {
            _flushBuffer();
        }
        int i17 = bArr[0] << 16;
        if (1 < i_readMore) {
            i17 |= (bArr[1] & 255) << 8;
        } else {
            i11 = 1;
        }
        this._outputTail = base64Variant.encodeBase64Partial(i17, i11, this._outputBuffer, this._outputTail);
        return i13 - i11;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(char[] cArr, int i9, int i10) throws IOException {
        if (i10 < 32) {
            if (i10 > this._outputEnd - this._outputTail) {
                _flushBuffer();
            }
            System.arraycopy(cArr, i9, this._outputBuffer, this._outputTail, i10);
            this._outputTail += i10;
            return;
        }
        _flushBuffer();
        this._writer.write(cArr, i9, i10);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(BigInteger bigInteger) throws IOException {
        _verifyValueWrite("write a number");
        if (bigInteger == null) {
            _writeNull();
        } else if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(bigInteger.toString());
        } else {
            writeRaw(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeRaw(char c9) throws IOException {
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        this._outputTail = i9 + 1;
        cArr[i9] = c9;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(double d9) throws IOException {
        if (!this._cfgNumbersAsStrings && (!NumberOutput.notFinite(d9) || !isEnabled(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS))) {
            _verifyValueWrite("write a number");
            writeRaw(String.valueOf(d9));
        } else {
            writeString(String.valueOf(d9));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeString(char[] cArr, int i9, int i10) throws IOException {
        _verifyValueWrite("write a string");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i11 = this._outputTail;
        this._outputTail = i11 + 1;
        cArr2[i11] = this._quoteChar;
        _writeString(cArr, i9, i10);
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr3 = this._outputBuffer;
        int i12 = this._outputTail;
        this._outputTail = i12 + 1;
        cArr3[i12] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(float f9) throws IOException {
        if (!this._cfgNumbersAsStrings && (!NumberOutput.notFinite(f9) || !isEnabled(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS))) {
            _verifyValueWrite("write a number");
            writeRaw(String.valueOf(f9));
        } else {
            writeString(String.valueOf(f9));
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    public void writeString(SerializableString serializableString) throws IOException {
        _verifyValueWrite("write a string");
        if (this._outputTail >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr = this._outputBuffer;
        int i9 = this._outputTail;
        int i10 = i9 + 1;
        this._outputTail = i10;
        cArr[i9] = this._quoteChar;
        int iAppendQuoted = serializableString.appendQuoted(cArr, i10);
        if (iAppendQuoted < 0) {
            _writeString2(serializableString);
            return;
        }
        int i11 = this._outputTail + iAppendQuoted;
        this._outputTail = i11;
        if (i11 >= this._outputEnd) {
            _flushBuffer();
        }
        char[] cArr2 = this._outputBuffer;
        int i12 = this._outputTail;
        this._outputTail = i12 + 1;
        cArr2[i12] = this._quoteChar;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(BigDecimal bigDecimal) throws IOException {
        _verifyValueWrite("write a number");
        if (bigDecimal == null) {
            _writeNull();
        } else if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(_asString(bigDecimal));
        } else {
            writeRaw(_asString(bigDecimal));
        }
    }

    public final int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException {
        int i9 = this._outputEnd - 6;
        int i10 = 2;
        int i11 = -3;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i12 = 0;
        int i_readMore = 0;
        int i13 = 0;
        while (true) {
            if (i12 > i11) {
                i_readMore = _readMore(inputStream, bArr, i12, i_readMore, bArr.length);
                if (i_readMore < 3) {
                    break;
                }
                i11 = i_readMore - 3;
                i12 = 0;
            }
            if (this._outputTail > i9) {
                _flushBuffer();
            }
            int i14 = i12 + 2;
            int i15 = ((bArr[i12 + 1] & 255) | (bArr[i12] << 8)) << 8;
            i12 += 3;
            i13 += 3;
            int iEncodeBase64Chunk = base64Variant.encodeBase64Chunk(i15 | (bArr[i14] & 255), this._outputBuffer, this._outputTail);
            this._outputTail = iEncodeBase64Chunk;
            maxLineLength--;
            if (maxLineLength <= 0) {
                char[] cArr = this._outputBuffer;
                cArr[iEncodeBase64Chunk] = CoreConstants.ESCAPE_CHAR;
                this._outputTail = iEncodeBase64Chunk + 2;
                cArr[iEncodeBase64Chunk + 1] = 'n';
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (i_readMore <= 0) {
            return i13;
        }
        if (this._outputTail > i9) {
            _flushBuffer();
        }
        int i16 = bArr[0] << 16;
        if (1 < i_readMore) {
            i16 |= (bArr[1] & 255) << 8;
        } else {
            i10 = 1;
        }
        int i17 = i13 + i10;
        this._outputTail = base64Variant.encodeBase64Partial(i16, i10, this._outputBuffer, this._outputTail);
        return i17;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(String str) throws IOException {
        _verifyValueWrite("write a number");
        if (str == null) {
            _writeNull();
        } else if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(str);
        } else {
            writeRaw(str);
        }
    }

    private int _prependOrWriteCharacterEscape(char[] cArr, int i9, int i10, char c9, int i11) throws IOException {
        String value;
        int i12;
        if (i11 >= 0) {
            if (i9 > 1 && i9 < i10) {
                int i13 = i9 - 2;
                cArr[i13] = CoreConstants.ESCAPE_CHAR;
                cArr[i9 - 1] = (char) i11;
                return i13;
            }
            char[] cArr_allocateEntityBuffer = this._entityBuffer;
            if (cArr_allocateEntityBuffer == null) {
                cArr_allocateEntityBuffer = _allocateEntityBuffer();
            }
            cArr_allocateEntityBuffer[1] = (char) i11;
            this._writer.write(cArr_allocateEntityBuffer, 0, 2);
            return i9;
        }
        if (i11 == -2) {
            SerializableString serializableString = this._currentEscape;
            if (serializableString == null) {
                value = this._characterEscapes.getEscapeSequence(c9).getValue();
            } else {
                value = serializableString.getValue();
                this._currentEscape = null;
            }
            int length = value.length();
            if (i9 >= length && i9 < i10) {
                int i14 = i9 - length;
                value.getChars(0, length, cArr, i14);
                return i14;
            }
            this._writer.write(value);
            return i9;
        }
        if (i9 > 5 && i9 < i10) {
            cArr[i9 - 6] = CoreConstants.ESCAPE_CHAR;
            int i15 = i9 - 4;
            cArr[i9 - 5] = 'u';
            if (c9 > 255) {
                int i16 = c9 >> '\b';
                int i17 = i9 - 3;
                char[] cArr2 = HEX_CHARS;
                cArr[i15] = cArr2[(i16 & 255) >> 4];
                i12 = i9 - 2;
                cArr[i17] = cArr2[i16 & 15];
                c9 = (char) (c9 & 255);
            } else {
                int i18 = i9 - 3;
                cArr[i15] = '0';
                i12 = i9 - 2;
                cArr[i18] = '0';
            }
            char[] cArr3 = HEX_CHARS;
            cArr[i12] = cArr3[c9 >> 4];
            cArr[i12 + 1] = cArr3[c9 & 15];
            return i12 - 4;
        }
        char[] cArr_allocateEntityBuffer2 = this._entityBuffer;
        if (cArr_allocateEntityBuffer2 == null) {
            cArr_allocateEntityBuffer2 = _allocateEntityBuffer();
        }
        this._outputHead = this._outputTail;
        if (c9 > 255) {
            int i19 = c9 >> '\b';
            char[] cArr4 = HEX_CHARS;
            cArr_allocateEntityBuffer2[10] = cArr4[(i19 & 255) >> 4];
            cArr_allocateEntityBuffer2[11] = cArr4[i19 & 15];
            cArr_allocateEntityBuffer2[12] = cArr4[(c9 & 255) >> 4];
            cArr_allocateEntityBuffer2[13] = cArr4[c9 & 15];
            this._writer.write(cArr_allocateEntityBuffer2, 8, 6);
            return i9;
        }
        char[] cArr5 = HEX_CHARS;
        cArr_allocateEntityBuffer2[6] = cArr5[c9 >> 4];
        cArr_allocateEntityBuffer2[7] = cArr5[c9 & 15];
        this._writer.write(cArr_allocateEntityBuffer2, 2, 6);
        return i9;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void writeNumber(char[] cArr, int i9, int i10) throws IOException {
        _verifyValueWrite("write a number");
        if (this._cfgNumbersAsStrings) {
            _writeQuotedRaw(cArr, i9, i10);
        } else {
            writeRaw(cArr, i9, i10);
        }
    }
}
