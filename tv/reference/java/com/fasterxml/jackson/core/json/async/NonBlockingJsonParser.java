package com.fasterxml.jackson.core.json.async;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.async.ByteArrayFeeder;
import com.fasterxml.jackson.core.base.GeneratorBase;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.p278io.CharTypes;
import com.fasterxml.jackson.core.p278io.IOContext;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.fasterxml.jackson.core.util.VersionUtil;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class NonBlockingJsonParser extends NonBlockingJsonParserBase implements ByteArrayFeeder {
    protected byte[] _inputBuffer;
    protected int _origBufferLen;
    private static final int FEAT_MASK_TRAILING_COMMA = JsonParser.Feature.ALLOW_TRAILING_COMMA.getMask();
    private static final int FEAT_MASK_LEADING_ZEROS = JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS.getMask();
    private static final int FEAT_MASK_ALLOW_MISSING = JsonParser.Feature.ALLOW_MISSING_VALUES.getMask();
    private static final int FEAT_MASK_ALLOW_SINGLE_QUOTES = JsonParser.Feature.ALLOW_SINGLE_QUOTES.getMask();
    private static final int FEAT_MASK_ALLOW_UNQUOTED_NAMES = JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES.getMask();
    private static final int FEAT_MASK_ALLOW_JAVA_COMMENTS = JsonParser.Feature.ALLOW_COMMENTS.getMask();
    private static final int FEAT_MASK_ALLOW_YAML_COMMENTS = JsonParser.Feature.ALLOW_YAML_COMMENTS.getMask();
    private static final int[] _icUTF8 = CharTypes.getInputCodeUtf8();
    protected static final int[] _icLatin1 = CharTypes.getInputCodeLatin1();

    public NonBlockingJsonParser(IOContext iOContext, int i9, ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
        super(iOContext, i9, byteQuadsCanonicalizer);
        this._inputBuffer = ParserMinimalBase.NO_BYTES;
    }

    private final int _decodeCharEscape() {
        return this._inputEnd - this._inputPtr < 5 ? _decodeSplitEscaped(0, -1) : _decodeFastCharEscape();
    }

    private final int _decodeFastCharEscape() {
        byte[] bArr = this._inputBuffer;
        int i9 = this._inputPtr;
        int i10 = i9 + 1;
        this._inputPtr = i10;
        byte b9 = bArr[i9];
        if (b9 == 34 || b9 == 47 || b9 == 92) {
            return (char) b9;
        }
        if (b9 == 98) {
            return 8;
        }
        if (b9 == 102) {
            return 12;
        }
        if (b9 == 110) {
            return 10;
        }
        if (b9 == 114) {
            return 13;
        }
        if (b9 == 116) {
            return 9;
        }
        if (b9 != 117) {
            return _handleUnrecognizedCharacterEscape((char) b9);
        }
        this._inputPtr = i9 + 2;
        byte b10 = bArr[i10];
        int iCharToHex = CharTypes.charToHex(b10);
        if (iCharToHex >= 0) {
            byte[] bArr2 = this._inputBuffer;
            int i11 = this._inputPtr;
            this._inputPtr = i11 + 1;
            b10 = bArr2[i11];
            int iCharToHex2 = CharTypes.charToHex(b10);
            if (iCharToHex2 >= 0) {
                int i12 = (iCharToHex << 4) | iCharToHex2;
                byte[] bArr3 = this._inputBuffer;
                int i13 = this._inputPtr;
                this._inputPtr = i13 + 1;
                byte b11 = bArr3[i13];
                int iCharToHex3 = CharTypes.charToHex(b11);
                if (iCharToHex3 >= 0) {
                    int i14 = (i12 << 4) | iCharToHex3;
                    byte[] bArr4 = this._inputBuffer;
                    int i15 = this._inputPtr;
                    this._inputPtr = i15 + 1;
                    b11 = bArr4[i15];
                    int iCharToHex4 = CharTypes.charToHex(b11);
                    if (iCharToHex4 >= 0) {
                        return (i14 << 4) | iCharToHex4;
                    }
                }
                b10 = b11;
            }
        }
        _reportUnexpectedChar(b10 & 255, "expected a hex-digit for character escape sequence");
        return -1;
    }

    private int _decodeSplitEscaped(int i9, int i10) {
        int i11 = this._inputPtr;
        int i12 = this._inputEnd;
        if (i11 >= i12) {
            this._quoted32 = i9;
            this._quotedDigits = i10;
            return -1;
        }
        byte[] bArr = this._inputBuffer;
        int i13 = i11 + 1;
        this._inputPtr = i13;
        byte b9 = bArr[i11];
        if (i10 == -1) {
            if (b9 == 34 || b9 == 47 || b9 == 92) {
                return b9;
            }
            if (b9 == 98) {
                return 8;
            }
            if (b9 == 102) {
                return 12;
            }
            if (b9 == 110) {
                return 10;
            }
            if (b9 == 114) {
                return 13;
            }
            if (b9 == 116) {
                return 9;
            }
            if (b9 != 117) {
                return _handleUnrecognizedCharacterEscape((char) b9);
            }
            i10 = 0;
            if (i13 >= i12) {
                this._quotedDigits = 0;
                this._quoted32 = 0;
                return -1;
            }
            this._inputPtr = i11 + 2;
            b9 = bArr[i13];
        }
        int i14 = b9 & 255;
        while (true) {
            int iCharToHex = CharTypes.charToHex(i14);
            if (iCharToHex < 0) {
                _reportUnexpectedChar(i14 & 255, "expected a hex-digit for character escape sequence");
            }
            i9 = (i9 << 4) | iCharToHex;
            i10++;
            if (i10 == 4) {
                return i9;
            }
            int i15 = this._inputPtr;
            if (i15 >= this._inputEnd) {
                this._quotedDigits = i10;
                this._quoted32 = i9;
                return -1;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i15 + 1;
            i14 = bArr2[i15] & 255;
        }
    }

    private final boolean _decodeSplitMultiByte(int i9, int i10, boolean z9) {
        if (i10 == 1) {
            int i_decodeSplitEscaped = _decodeSplitEscaped(0, -1);
            if (i_decodeSplitEscaped < 0) {
                this._minorState = 41;
                return false;
            }
            this._textBuffer.append((char) i_decodeSplitEscaped);
            return true;
        }
        if (i10 == 2) {
            if (!z9) {
                this._minorState = 42;
                this._pending32 = i9;
                return false;
            }
            byte[] bArr = this._inputBuffer;
            int i11 = this._inputPtr;
            this._inputPtr = i11 + 1;
            this._textBuffer.append((char) _decodeUTF8_2(i9, bArr[i11]));
            return true;
        }
        if (i10 == 3) {
            int i12 = i9 & 15;
            if (z9) {
                byte[] bArr2 = this._inputBuffer;
                int i13 = this._inputPtr;
                this._inputPtr = i13 + 1;
                return _decodeSplitUTF8_3(i12, 1, bArr2[i13]);
            }
            this._minorState = 43;
            this._pending32 = i12;
            this._pendingBytes = 1;
            return false;
        }
        if (i10 != 4) {
            if (i9 < 32) {
                _throwUnquotedSpace(i9, "string value");
            } else {
                _reportInvalidChar(i9);
            }
            this._textBuffer.append((char) i9);
            return true;
        }
        int i14 = i9 & 7;
        if (z9) {
            byte[] bArr3 = this._inputBuffer;
            int i15 = this._inputPtr;
            this._inputPtr = i15 + 1;
            return _decodeSplitUTF8_4(i14, 1, bArr3[i15]);
        }
        this._pending32 = i14;
        this._pendingBytes = 1;
        this._minorState = 44;
        return false;
    }

    private final boolean _decodeSplitUTF8_3(int i9, int i10, int i11) {
        if (i10 == 1) {
            if ((i11 & 192) != 128) {
                _reportInvalidOther(i11 & 255, this._inputPtr);
            }
            i9 = (i9 << 6) | (i11 & 63);
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 43;
                this._pending32 = i9;
                this._pendingBytes = 2;
                return false;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i12 + 1;
            i11 = bArr[i12];
        }
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & 255, this._inputPtr);
        }
        this._textBuffer.append((char) ((i9 << 6) | (i11 & 63)));
        return true;
    }

    private final boolean _decodeSplitUTF8_4(int i9, int i10, int i11) {
        if (i10 == 1) {
            if ((i11 & 192) != 128) {
                _reportInvalidOther(i11 & 255, this._inputPtr);
            }
            i9 = (i9 << 6) | (i11 & 63);
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._minorState = 44;
                this._pending32 = i9;
                this._pendingBytes = 2;
                return false;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i12 + 1;
            i11 = bArr[i12];
            i10 = 2;
        }
        if (i10 == 2) {
            if ((i11 & 192) != 128) {
                _reportInvalidOther(i11 & 255, this._inputPtr);
            }
            i9 = (i9 << 6) | (i11 & 63);
            int i13 = this._inputPtr;
            if (i13 >= this._inputEnd) {
                this._minorState = 44;
                this._pending32 = i9;
                this._pendingBytes = 3;
                return false;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i13 + 1;
            i11 = bArr2[i13];
        }
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & 255, this._inputPtr);
        }
        int i14 = ((i9 << 6) | (i11 & 63)) - 65536;
        this._textBuffer.append((char) ((i14 >> 10) | GeneratorBase.SURR1_FIRST));
        this._textBuffer.append((char) ((i14 & 1023) | GeneratorBase.SURR2_FIRST));
        return true;
    }

    private final int _decodeUTF8_2(int i9, int i10) {
        if ((i10 & 192) != 128) {
            _reportInvalidOther(i10 & 255, this._inputPtr);
        }
        return ((i9 & 31) << 6) | (i10 & 63);
    }

    private final int _decodeUTF8_3(int i9, int i10, int i11) {
        int i12 = i9 & 15;
        if ((i10 & 192) != 128) {
            _reportInvalidOther(i10 & 255, this._inputPtr);
        }
        int i13 = (i12 << 6) | (i10 & 63);
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & 255, this._inputPtr);
        }
        return (i13 << 6) | (i11 & 63);
    }

    private final int _decodeUTF8_4(int i9, int i10, int i11, int i12) {
        if ((i10 & 192) != 128) {
            _reportInvalidOther(i10 & 255, this._inputPtr);
        }
        int i13 = ((i9 & 7) << 6) | (i10 & 63);
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & 255, this._inputPtr);
        }
        int i14 = (i13 << 6) | (i11 & 63);
        if ((i12 & 192) != 128) {
            _reportInvalidOther(i12 & 255, this._inputPtr);
        }
        return ((i14 << 6) | (i12 & 63)) - 65536;
    }

    private final String _fastParseName() {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i9 = this._inputPtr;
        int i10 = i9 + 1;
        int i11 = bArr[i9] & 255;
        if (iArr[i11] != 0) {
            if (i11 != 34) {
                return null;
            }
            this._inputPtr = i10;
            return "";
        }
        int i12 = i9 + 2;
        int i13 = bArr[i10] & 255;
        if (iArr[i13] != 0) {
            if (i13 != 34) {
                return null;
            }
            this._inputPtr = i12;
            return _findName(i11, 1);
        }
        int i14 = i13 | (i11 << 8);
        int i15 = i9 + 3;
        int i16 = bArr[i12] & 255;
        if (iArr[i16] != 0) {
            if (i16 != 34) {
                return null;
            }
            this._inputPtr = i15;
            return _findName(i14, 2);
        }
        int i17 = (i14 << 8) | i16;
        int i18 = i9 + 4;
        int i19 = bArr[i15] & 255;
        if (iArr[i19] != 0) {
            if (i19 != 34) {
                return null;
            }
            this._inputPtr = i18;
            return _findName(i17, 3);
        }
        int i20 = (i17 << 8) | i19;
        int i21 = i9 + 5;
        int i22 = bArr[i18] & 255;
        if (iArr[i22] == 0) {
            this._quad1 = i20;
            return _parseMediumName(i21, i22);
        }
        if (i22 != 34) {
            return null;
        }
        this._inputPtr = i21;
        return _findName(i20, 4);
    }

    private JsonToken _finishAposName(int i9, int i10, int i11) {
        int[] iArrGrowArrayBy = this._quadBuffer;
        int[] iArr = _icLatin1;
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._quadLength = i9;
                this._pending32 = i10;
                this._pendingBytes = i11;
                this._minorState = 9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i12 + 1;
            int i_decodeCharEscape = bArr[i12] & 255;
            if (i_decodeCharEscape == 39) {
                if (i11 > 0) {
                    if (i9 >= iArrGrowArrayBy.length) {
                        iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                        this._quadBuffer = iArrGrowArrayBy;
                    }
                    iArrGrowArrayBy[i9] = NonBlockingJsonParserBase._padLastQuad(i10, i11);
                    i9++;
                } else if (i9 == 0) {
                    return _fieldComplete("");
                }
                String strFindName = this._symbols.findName(iArrGrowArrayBy, i9);
                if (strFindName == null) {
                    strFindName = _addName(iArrGrowArrayBy, i9, i11);
                }
                return _fieldComplete(strFindName);
            }
            if (i_decodeCharEscape != 34 && iArr[i_decodeCharEscape] != 0) {
                if (i_decodeCharEscape != 92) {
                    _throwUnquotedSpace(i_decodeCharEscape, Action.NAME_ATTRIBUTE);
                } else {
                    i_decodeCharEscape = _decodeCharEscape();
                    if (i_decodeCharEscape < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 9;
                        this._quadLength = i9;
                        this._pending32 = i10;
                        this._pendingBytes = i11;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i_decodeCharEscape > 127) {
                    int i13 = 0;
                    if (i11 >= 4) {
                        if (i9 >= iArrGrowArrayBy.length) {
                            iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                            this._quadBuffer = iArrGrowArrayBy;
                        }
                        iArrGrowArrayBy[i9] = i10;
                        i9++;
                        i10 = 0;
                        i11 = 0;
                    }
                    if (i_decodeCharEscape < 2048) {
                        i10 = (i10 << 8) | (i_decodeCharEscape >> 6) | 192;
                        i11++;
                    } else {
                        int i14 = (i10 << 8) | (i_decodeCharEscape >> 12) | 224;
                        int i15 = i11 + 1;
                        if (i15 >= 4) {
                            if (i9 >= iArrGrowArrayBy.length) {
                                iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                                this._quadBuffer = iArrGrowArrayBy;
                            }
                            iArrGrowArrayBy[i9] = i14;
                            i9++;
                            i15 = 0;
                        } else {
                            i13 = i14;
                        }
                        i10 = (i13 << 8) | ((i_decodeCharEscape >> 6) & 63) | 128;
                        i11 = i15 + 1;
                    }
                    i_decodeCharEscape = (i_decodeCharEscape & 63) | 128;
                }
            }
            if (i11 < 4) {
                i11++;
                i10 = (i10 << 8) | i_decodeCharEscape;
            } else {
                if (i9 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                iArrGrowArrayBy[i9] = i10;
                i9++;
                i10 = i_decodeCharEscape;
                i11 = 1;
            }
        }
    }

    private final JsonToken _finishAposString() {
        int[] iArr = _icUTF8;
        byte[] bArr = this._inputBuffer;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i9 = this._inputPtr;
        int i10 = this._inputEnd - 5;
        while (i9 < this._inputEnd) {
            int i11 = 0;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            int iMin = Math.min(this._inputEnd, (bufferWithoutReset.length - currentSegmentSize) + i9);
            while (i9 < iMin) {
                int i12 = i9 + 1;
                int i_decodeFastCharEscape = bArr[i9] & 255;
                int i13 = iArr[i_decodeFastCharEscape];
                if (i13 != 0 && i_decodeFastCharEscape != 34) {
                    if (i12 < i10) {
                        if (i13 == 1) {
                            this._inputPtr = i12;
                            i_decodeFastCharEscape = _decodeFastCharEscape();
                            i9 = this._inputPtr;
                        } else if (i13 == 2) {
                            i9 += 2;
                            i_decodeFastCharEscape = _decodeUTF8_2(i_decodeFastCharEscape, this._inputBuffer[i12]);
                        } else if (i13 == 3) {
                            byte[] bArr2 = this._inputBuffer;
                            int i14 = i9 + 2;
                            i9 += 3;
                            i_decodeFastCharEscape = _decodeUTF8_3(i_decodeFastCharEscape, bArr2[i12], bArr2[i14]);
                        } else if (i13 != 4) {
                            if (i_decodeFastCharEscape < 32) {
                                _throwUnquotedSpace(i_decodeFastCharEscape, "string value");
                            } else {
                                _reportInvalidChar(i_decodeFastCharEscape);
                            }
                            i9 = i12;
                        } else {
                            byte[] bArr3 = this._inputBuffer;
                            byte b9 = bArr3[i12];
                            int i15 = i9 + 3;
                            byte b10 = bArr3[i9 + 2];
                            i9 += 4;
                            int i_decodeUTF8_4 = _decodeUTF8_4(i_decodeFastCharEscape, b9, b10, bArr3[i15]);
                            int i16 = currentSegmentSize + 1;
                            bufferWithoutReset[currentSegmentSize] = (char) ((i_decodeUTF8_4 >> 10) | GeneratorBase.SURR1_FIRST);
                            if (i16 >= bufferWithoutReset.length) {
                                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                                currentSegmentSize = 0;
                            } else {
                                currentSegmentSize = i16;
                            }
                            i_decodeFastCharEscape = (i_decodeUTF8_4 & 1023) | GeneratorBase.SURR2_FIRST;
                        }
                        if (currentSegmentSize >= bufferWithoutReset.length) {
                            bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                        } else {
                            i11 = currentSegmentSize;
                        }
                        currentSegmentSize = i11 + 1;
                        bufferWithoutReset[i11] = (char) i_decodeFastCharEscape;
                        break;
                    }
                    this._inputPtr = i12;
                    this._textBuffer.setCurrentLength(currentSegmentSize);
                    if (_decodeSplitMultiByte(i_decodeFastCharEscape, iArr[i_decodeFastCharEscape], i12 < this._inputEnd)) {
                        bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
                        currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                        i9 = this._inputPtr;
                        break;
                    }
                    this._minorStateAfterSplit = 45;
                    JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken;
                    return jsonToken;
                }
                if (i_decodeFastCharEscape == 39) {
                    this._inputPtr = i12;
                    this._textBuffer.setCurrentLength(currentSegmentSize);
                    return _valueComplete(JsonToken.VALUE_STRING);
                }
                bufferWithoutReset[currentSegmentSize] = (char) i_decodeFastCharEscape;
                currentSegmentSize++;
                i9 = i12;
            }
        }
        this._inputPtr = i9;
        this._minorState = 45;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this._currToken = jsonToken2;
        return jsonToken2;
    }

    private final JsonToken _finishBOM(int i9) {
        while (true) {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._pending32 = i9;
                this._minorState = 1;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i10 + 1;
            int i11 = bArr[i10] & 255;
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 == 3) {
                        this._currInputProcessed -= 3;
                        return _startDocument(i11);
                    }
                } else if (i11 != 191) {
                    _reportError("Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM", Integer.valueOf(i11));
                }
            } else if (i11 != 187) {
                _reportError("Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM", Integer.valueOf(i11));
            }
            i9++;
        }
    }

    private final JsonToken _finishCComment(int i9, boolean z9) {
        while (true) {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._minorState = z9 ? 52 : 53;
                this._pending32 = i9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            int i11 = i10 + 1;
            this._inputPtr = i11;
            int i12 = bArr[i10] & 255;
            if (i12 < 32) {
                if (i12 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i11;
                } else if (i12 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = i11;
                } else if (i12 != 9) {
                    _throwInvalidSpace(i12);
                }
            } else if (i12 == 42) {
                z9 = true;
            } else if (i12 == 47 && z9) {
                return _startAfterComment(i9);
            }
            z9 = false;
        }
    }

    private final JsonToken _finishCppComment(int i9) {
        while (true) {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._minorState = 54;
                this._pending32 = i9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            int i11 = i10 + 1;
            this._inputPtr = i11;
            int i12 = bArr[i10] & 255;
            if (i12 < 32) {
                if (i12 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i11;
                } else if (i12 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = i11;
                } else if (i12 != 9) {
                    _throwInvalidSpace(i12);
                }
                return _startAfterComment(i9);
            }
        }
    }

    private final JsonToken _finishHashComment(int i9) {
        if ((this._features & FEAT_MASK_ALLOW_YAML_COMMENTS) == 0) {
            _reportUnexpectedChar(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        }
        while (true) {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._minorState = 55;
                this._pending32 = i9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            int i11 = i10 + 1;
            this._inputPtr = i11;
            int i12 = bArr[i10] & 255;
            if (i12 < 32) {
                if (i12 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i11;
                } else if (i12 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = i11;
                } else if (i12 != 9) {
                    _throwInvalidSpace(i12);
                }
                return _startAfterComment(i9);
            }
        }
    }

    private final JsonToken _finishRegularString() {
        int[] iArr = _icUTF8;
        byte[] bArr = this._inputBuffer;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i9 = this._inputPtr;
        int i10 = this._inputEnd - 5;
        while (i9 < this._inputEnd) {
            int i11 = 0;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                currentSegmentSize = 0;
            }
            int iMin = Math.min(this._inputEnd, (bufferWithoutReset.length - currentSegmentSize) + i9);
            while (i9 < iMin) {
                int i12 = i9 + 1;
                int i_decodeFastCharEscape = bArr[i9] & 255;
                int i13 = iArr[i_decodeFastCharEscape];
                if (i13 != 0) {
                    if (i_decodeFastCharEscape != 34) {
                        if (i12 < i10) {
                            if (i13 == 1) {
                                this._inputPtr = i12;
                                i_decodeFastCharEscape = _decodeFastCharEscape();
                                i9 = this._inputPtr;
                            } else if (i13 == 2) {
                                i9 += 2;
                                i_decodeFastCharEscape = _decodeUTF8_2(i_decodeFastCharEscape, this._inputBuffer[i12]);
                            } else if (i13 == 3) {
                                byte[] bArr2 = this._inputBuffer;
                                int i14 = i9 + 2;
                                i9 += 3;
                                i_decodeFastCharEscape = _decodeUTF8_3(i_decodeFastCharEscape, bArr2[i12], bArr2[i14]);
                            } else if (i13 != 4) {
                                if (i_decodeFastCharEscape < 32) {
                                    _throwUnquotedSpace(i_decodeFastCharEscape, "string value");
                                } else {
                                    _reportInvalidChar(i_decodeFastCharEscape);
                                }
                                i9 = i12;
                            } else {
                                byte[] bArr3 = this._inputBuffer;
                                byte b9 = bArr3[i12];
                                int i15 = i9 + 3;
                                byte b10 = bArr3[i9 + 2];
                                i9 += 4;
                                int i_decodeUTF8_4 = _decodeUTF8_4(i_decodeFastCharEscape, b9, b10, bArr3[i15]);
                                int i16 = currentSegmentSize + 1;
                                bufferWithoutReset[currentSegmentSize] = (char) ((i_decodeUTF8_4 >> 10) | GeneratorBase.SURR1_FIRST);
                                if (i16 >= bufferWithoutReset.length) {
                                    bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                                    currentSegmentSize = 0;
                                } else {
                                    currentSegmentSize = i16;
                                }
                                i_decodeFastCharEscape = (i_decodeUTF8_4 & 1023) | GeneratorBase.SURR2_FIRST;
                            }
                            if (currentSegmentSize >= bufferWithoutReset.length) {
                                bufferWithoutReset = this._textBuffer.finishCurrentSegment();
                            } else {
                                i11 = currentSegmentSize;
                            }
                            currentSegmentSize = i11 + 1;
                            bufferWithoutReset[i11] = (char) i_decodeFastCharEscape;
                            break;
                        }
                        this._inputPtr = i12;
                        this._textBuffer.setCurrentLength(currentSegmentSize);
                        if (_decodeSplitMultiByte(i_decodeFastCharEscape, iArr[i_decodeFastCharEscape], i12 < this._inputEnd)) {
                            bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
                            currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                            i9 = this._inputPtr;
                            break;
                        }
                        this._minorStateAfterSplit = 40;
                        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken;
                        return jsonToken;
                    }
                    this._inputPtr = i12;
                    this._textBuffer.setCurrentLength(currentSegmentSize);
                    return _valueComplete(JsonToken.VALUE_STRING);
                }
                bufferWithoutReset[currentSegmentSize] = (char) i_decodeFastCharEscape;
                currentSegmentSize++;
                i9 = i12;
            }
        }
        this._inputPtr = i9;
        this._minorState = 40;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this._currToken = jsonToken2;
        return jsonToken2;
    }

    private JsonToken _finishUnquotedName(int i9, int i10, int i11) {
        int[] iArrGrowArrayBy = this._quadBuffer;
        int[] inputCodeUtf8JsNames = CharTypes.getInputCodeUtf8JsNames();
        while (true) {
            int i12 = this._inputPtr;
            if (i12 >= this._inputEnd) {
                this._quadLength = i9;
                this._pending32 = i10;
                this._pendingBytes = i11;
                this._minorState = 10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            int i13 = this._inputBuffer[i12] & 255;
            if (inputCodeUtf8JsNames[i13] != 0) {
                if (i11 > 0) {
                    if (i9 >= iArrGrowArrayBy.length) {
                        iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                        this._quadBuffer = iArrGrowArrayBy;
                    }
                    iArrGrowArrayBy[i9] = i10;
                    i9++;
                }
                String strFindName = this._symbols.findName(iArrGrowArrayBy, i9);
                if (strFindName == null) {
                    strFindName = _addName(iArrGrowArrayBy, i9, i11);
                }
                return _fieldComplete(strFindName);
            }
            this._inputPtr = i12 + 1;
            if (i11 < 4) {
                i11++;
                i10 = (i10 << 8) | i13;
            } else {
                if (i9 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                iArrGrowArrayBy[i9] = i10;
                i10 = i13;
                i11 = 1;
                i9++;
            }
        }
    }

    private JsonToken _handleOddName(int i9) {
        if (i9 != 35) {
            if (i9 != 39) {
                if (i9 == 47) {
                    return _startSlashComment(4);
                }
                if (i9 == 93) {
                    return _closeArrayScope();
                }
            } else if ((this._features & FEAT_MASK_ALLOW_SINGLE_QUOTES) != 0) {
                return _finishAposName(0, 0, 0);
            }
        } else if ((this._features & FEAT_MASK_ALLOW_YAML_COMMENTS) != 0) {
            return _finishHashComment(4);
        }
        if ((this._features & FEAT_MASK_ALLOW_UNQUOTED_NAMES) == 0) {
            _reportUnexpectedChar((char) i9, "was expecting double-quote to start field name");
        }
        if (CharTypes.getInputCodeUtf8JsNames()[i9] != 0) {
            _reportUnexpectedChar(i9, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        return _finishUnquotedName(0, i9, 1);
    }

    private final JsonToken _parseEscapedName(int i9, int i10, int i11) {
        int i12;
        int[] iArrGrowArrayBy = this._quadBuffer;
        int[] iArr = _icLatin1;
        while (true) {
            int i13 = this._inputPtr;
            if (i13 >= this._inputEnd) {
                this._quadLength = i9;
                this._pending32 = i10;
                this._pendingBytes = i11;
                this._minorState = 7;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i13 + 1;
            int i_decodeCharEscape = bArr[i13] & 255;
            if (iArr[i_decodeCharEscape] == 0) {
                if (i11 < 4) {
                    i11++;
                    i10 = (i10 << 8) | i_decodeCharEscape;
                } else {
                    if (i9 >= iArrGrowArrayBy.length) {
                        int[] iArrGrowArrayBy2 = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                        this._quadBuffer = iArrGrowArrayBy2;
                        iArrGrowArrayBy = iArrGrowArrayBy2;
                    }
                    i12 = i9 + 1;
                    iArrGrowArrayBy[i9] = i10;
                    i9 = i12;
                    i10 = i_decodeCharEscape;
                    i11 = 1;
                }
            } else {
                if (i_decodeCharEscape == 34) {
                    if (i11 > 0) {
                        if (i9 >= iArrGrowArrayBy.length) {
                            iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                            this._quadBuffer = iArrGrowArrayBy;
                        }
                        iArrGrowArrayBy[i9] = NonBlockingJsonParserBase._padLastQuad(i10, i11);
                        i9++;
                    } else if (i9 == 0) {
                        return _fieldComplete("");
                    }
                    String strFindName = this._symbols.findName(iArrGrowArrayBy, i9);
                    if (strFindName == null) {
                        strFindName = _addName(iArrGrowArrayBy, i9, i11);
                    }
                    return _fieldComplete(strFindName);
                }
                if (i_decodeCharEscape != 92) {
                    _throwUnquotedSpace(i_decodeCharEscape, Action.NAME_ATTRIBUTE);
                } else {
                    i_decodeCharEscape = _decodeCharEscape();
                    if (i_decodeCharEscape < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 7;
                        this._quadLength = i9;
                        this._pending32 = i10;
                        this._pendingBytes = i11;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i9 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                if (i_decodeCharEscape > 127) {
                    int i14 = 0;
                    if (i11 >= 4) {
                        iArrGrowArrayBy[i9] = i10;
                        i9++;
                        i10 = 0;
                        i11 = 0;
                    }
                    if (i_decodeCharEscape < 2048) {
                        i10 = (i10 << 8) | (i_decodeCharEscape >> 6) | 192;
                        i11++;
                    } else {
                        int i15 = (i10 << 8) | (i_decodeCharEscape >> 12) | 224;
                        int i16 = i11 + 1;
                        if (i16 >= 4) {
                            iArrGrowArrayBy[i9] = i15;
                            i9++;
                            i16 = 0;
                        } else {
                            i14 = i15;
                        }
                        i10 = (i14 << 8) | ((i_decodeCharEscape >> 6) & 63) | 128;
                        i11 = i16 + 1;
                    }
                    i_decodeCharEscape = (i_decodeCharEscape & 63) | 128;
                }
                if (i11 < 4) {
                    i11++;
                    i10 = (i10 << 8) | i_decodeCharEscape;
                } else {
                    i12 = i9 + 1;
                    iArrGrowArrayBy[i9] = i10;
                    i9 = i12;
                    i10 = i_decodeCharEscape;
                    i11 = 1;
                }
            }
        }
    }

    private final String _parseMediumName(int i9, int i10) {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i11 = i9 + 1;
        int i12 = bArr[i9] & 255;
        if (iArr[i12] != 0) {
            if (i12 != 34) {
                return null;
            }
            this._inputPtr = i11;
            return _findName(this._quad1, i10, 1);
        }
        int i13 = (i10 << 8) | i12;
        int i14 = i9 + 2;
        int i15 = bArr[i11] & 255;
        if (iArr[i15] != 0) {
            if (i15 != 34) {
                return null;
            }
            this._inputPtr = i14;
            return _findName(this._quad1, i13, 2);
        }
        int i16 = (i13 << 8) | i15;
        int i17 = i9 + 3;
        int i18 = bArr[i14] & 255;
        if (iArr[i18] != 0) {
            if (i18 != 34) {
                return null;
            }
            this._inputPtr = i17;
            return _findName(this._quad1, i16, 3);
        }
        int i19 = (i16 << 8) | i18;
        int i20 = i9 + 4;
        int i21 = bArr[i17] & 255;
        if (iArr[i21] == 0) {
            return _parseMediumName2(i20, i21, i19);
        }
        if (i21 != 34) {
            return null;
        }
        this._inputPtr = i20;
        return _findName(this._quad1, i19, 4);
    }

    private final String _parseMediumName2(int i9, int i10, int i11) {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i12 = i9 + 1;
        int i13 = bArr[i9] & 255;
        if (iArr[i13] != 0) {
            if (i13 != 34) {
                return null;
            }
            this._inputPtr = i12;
            return _findName(this._quad1, i11, i10, 1);
        }
        int i14 = (i10 << 8) | i13;
        int i15 = i9 + 2;
        int i16 = bArr[i12] & 255;
        if (iArr[i16] != 0) {
            if (i16 != 34) {
                return null;
            }
            this._inputPtr = i15;
            return _findName(this._quad1, i11, i14, 2);
        }
        int i17 = (i14 << 8) | i16;
        int i18 = i9 + 3;
        int i19 = bArr[i15] & 255;
        if (iArr[i19] != 0) {
            if (i19 != 34) {
                return null;
            }
            this._inputPtr = i18;
            return _findName(this._quad1, i11, i17, 3);
        }
        int i20 = (i17 << 8) | i19;
        int i21 = i9 + 4;
        if ((bArr[i18] & 255) != 34) {
            return null;
        }
        this._inputPtr = i21;
        return _findName(this._quad1, i11, i20, 4);
    }

    private final int _skipWS(int i9) {
        do {
            if (i9 != 32) {
                if (i9 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i9 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i9 != 9) {
                    _throwInvalidSpace(i9);
                }
            }
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._currToken = JsonToken.NOT_AVAILABLE;
                return 0;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i10 + 1;
            i9 = bArr[i10] & 255;
        } while (i9 <= 32);
        return i9;
    }

    private final JsonToken _startAfterComment(int i9) {
        int i10 = this._inputPtr;
        if (i10 >= this._inputEnd) {
            this._minorState = i9;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i10 + 1;
        int i11 = bArr[i10] & 255;
        if (i9 == 4) {
            return _startFieldName(i11);
        }
        if (i9 == 5) {
            return _startFieldNameAfterComma(i11);
        }
        switch (i9) {
            case 12:
                return _startValue(i11);
            case 13:
                return _startValueExpectComma(i11);
            case 14:
                return _startValueExpectColon(i11);
            case 15:
                return _startValueAfterComma(i11);
            default:
                VersionUtil.throwInternal();
                return null;
        }
    }

    private final JsonToken _startDocument(int i9) {
        int i10 = i9 & 255;
        if (i10 == 239 && this._minorState != 1) {
            return _finishBOM(1);
        }
        while (i10 <= 32) {
            if (i10 != 32) {
                if (i10 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i10 == 13) {
                    this._currInputRowAlt++;
                    this._currInputRowStart = this._inputPtr;
                } else if (i10 != 9) {
                    _throwInvalidSpace(i10);
                }
            }
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._minorState = 3;
                if (this._closed) {
                    return null;
                }
                return this._endOfInput ? _eofAsNextToken() : JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i11 + 1;
            i10 = bArr[i11] & 255;
        }
        return _startValue(i10);
    }

    private final JsonToken _startFieldName(int i9) {
        String str_fastParseName;
        if (i9 <= 32 && (i9 = _skipWS(i9)) <= 0) {
            this._minorState = 4;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i9 != 34) {
            return i9 == 125 ? _closeObjectScope() : _handleOddName(i9);
        }
        return (this._inputPtr + 13 > this._inputEnd || (str_fastParseName = _fastParseName()) == null) ? _parseEscapedName(0, 0, 0) : _fieldComplete(str_fastParseName);
    }

    private final JsonToken _startFieldNameAfterComma(int i9) {
        String str_fastParseName;
        if (i9 <= 32 && (i9 = _skipWS(i9)) <= 0) {
            this._minorState = 5;
            return this._currToken;
        }
        if (i9 != 44) {
            if (i9 == 125) {
                return _closeObjectScope();
            }
            if (i9 == 35) {
                return _finishHashComment(5);
            }
            if (i9 == 47) {
                return _startSlashComment(5);
            }
            _reportUnexpectedChar(i9, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
        }
        int i10 = this._inputPtr;
        if (i10 >= this._inputEnd) {
            this._minorState = 4;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i_skipWS = this._inputBuffer[i10];
        this._inputPtr = i10 + 1;
        if (i_skipWS <= 32 && (i_skipWS = _skipWS(i_skipWS)) <= 0) {
            this._minorState = 4;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i_skipWS != 34) {
            return (i_skipWS != 125 || (this._features & FEAT_MASK_TRAILING_COMMA) == 0) ? _handleOddName(i_skipWS) : _closeObjectScope();
        }
        return (this._inputPtr + 13 > this._inputEnd || (str_fastParseName = _fastParseName()) == null) ? _parseEscapedName(0, 0, 0) : _fieldComplete(str_fastParseName);
    }

    private final JsonToken _startSlashComment(int i9) {
        if ((this._features & FEAT_MASK_ALLOW_JAVA_COMMENTS) == 0) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int i10 = this._inputPtr;
        if (i10 >= this._inputEnd) {
            this._pending32 = i9;
            this._minorState = 51;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i10 + 1;
        byte b9 = bArr[i10];
        if (b9 == 42) {
            return _finishCComment(i9, false);
        }
        if (b9 == 47) {
            return _finishCppComment(i9);
        }
        _reportUnexpectedChar(b9 & 255, "was expecting either '*' or '/' for a comment");
        return null;
    }

    private final JsonToken _startValue(int i9) {
        if (i9 <= 32 && (i9 = _skipWS(i9)) <= 0) {
            this._minorState = 12;
            return this._currToken;
        }
        _updateTokenLocation();
        this._parsingContext.expectComma();
        if (i9 == 34) {
            return _startString();
        }
        if (i9 == 35) {
            return _finishHashComment(12);
        }
        if (i9 == 91) {
            return _startArrayScope();
        }
        if (i9 == 93) {
            return _closeArrayScope();
        }
        if (i9 == 102) {
            return _startFalseToken();
        }
        if (i9 == 110) {
            return _startNullToken();
        }
        if (i9 == 116) {
            return _startTrueToken();
        }
        if (i9 == 123) {
            return _startObjectScope();
        }
        if (i9 == 125) {
            return _closeObjectScope();
        }
        switch (i9) {
            case 45:
                return _startNegativeNumber();
            case 46:
                if (isEnabled(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature())) {
                    return _startFloatThatStartsWithPeriod();
                }
                break;
            case 47:
                return _startSlashComment(12);
            case 48:
                return _startNumberLeadingZero();
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
                return _startPositiveNumber(i9);
        }
        return _startUnexpectedValue(false, i9);
    }

    private final JsonToken _startValueAfterComma(int i9) {
        if (i9 <= 32 && (i9 = _skipWS(i9)) <= 0) {
            this._minorState = 15;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i9 == 34) {
            return _startString();
        }
        if (i9 == 35) {
            return _finishHashComment(15);
        }
        if (i9 == 45) {
            return _startNegativeNumber();
        }
        if (i9 == 91) {
            return _startArrayScope();
        }
        if (i9 != 93) {
            if (i9 == 102) {
                return _startFalseToken();
            }
            if (i9 == 110) {
                return _startNullToken();
            }
            if (i9 == 116) {
                return _startTrueToken();
            }
            if (i9 == 123) {
                return _startObjectScope();
            }
            if (i9 != 125) {
                switch (i9) {
                    case 47:
                        return _startSlashComment(15);
                    case 48:
                        return _startNumberLeadingZero();
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    case 50:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    case 53:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    case SyslogConstants.LOG_NEWS /* 56 */:
                    case 57:
                        return _startPositiveNumber(i9);
                }
            }
            if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0) {
                return _closeObjectScope();
            }
        } else if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0) {
            return _closeArrayScope();
        }
        return _startUnexpectedValue(true, i9);
    }

    private final JsonToken _startValueExpectColon(int i9) {
        if (i9 <= 32 && (i9 = _skipWS(i9)) <= 0) {
            this._minorState = 14;
            return this._currToken;
        }
        if (i9 != 58) {
            if (i9 == 47) {
                return _startSlashComment(14);
            }
            if (i9 == 35) {
                return _finishHashComment(14);
            }
            _reportUnexpectedChar(i9, "was expecting a colon to separate field name and value");
        }
        int i10 = this._inputPtr;
        if (i10 >= this._inputEnd) {
            this._minorState = 12;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i_skipWS = this._inputBuffer[i10];
        this._inputPtr = i10 + 1;
        if (i_skipWS <= 32 && (i_skipWS = _skipWS(i_skipWS)) <= 0) {
            this._minorState = 12;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i_skipWS == 34) {
            return _startString();
        }
        if (i_skipWS == 35) {
            return _finishHashComment(12);
        }
        if (i_skipWS == 45) {
            return _startNegativeNumber();
        }
        if (i_skipWS == 91) {
            return _startArrayScope();
        }
        if (i_skipWS == 102) {
            return _startFalseToken();
        }
        if (i_skipWS == 110) {
            return _startNullToken();
        }
        if (i_skipWS == 116) {
            return _startTrueToken();
        }
        if (i_skipWS == 123) {
            return _startObjectScope();
        }
        switch (i_skipWS) {
            case 47:
                return _startSlashComment(12);
            case 48:
                return _startNumberLeadingZero();
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
                return _startPositiveNumber(i_skipWS);
            default:
                return _startUnexpectedValue(false, i_skipWS);
        }
    }

    private final JsonToken _startValueExpectComma(int i9) {
        if (i9 <= 32 && (i9 = _skipWS(i9)) <= 0) {
            this._minorState = 13;
            return this._currToken;
        }
        if (i9 != 44) {
            if (i9 == 93) {
                return _closeArrayScope();
            }
            if (i9 == 125) {
                return _closeObjectScope();
            }
            if (i9 == 47) {
                return _startSlashComment(13);
            }
            if (i9 == 35) {
                return _finishHashComment(13);
            }
            _reportUnexpectedChar(i9, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
        }
        this._parsingContext.expectComma();
        int i10 = this._inputPtr;
        if (i10 >= this._inputEnd) {
            this._minorState = 15;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i_skipWS = this._inputBuffer[i10];
        this._inputPtr = i10 + 1;
        if (i_skipWS <= 32 && (i_skipWS = _skipWS(i_skipWS)) <= 0) {
            this._minorState = 15;
            return this._currToken;
        }
        _updateTokenLocation();
        if (i_skipWS == 34) {
            return _startString();
        }
        if (i_skipWS == 35) {
            return _finishHashComment(15);
        }
        if (i_skipWS == 45) {
            return _startNegativeNumber();
        }
        if (i_skipWS == 91) {
            return _startArrayScope();
        }
        if (i_skipWS != 93) {
            if (i_skipWS == 102) {
                return _startFalseToken();
            }
            if (i_skipWS == 110) {
                return _startNullToken();
            }
            if (i_skipWS == 116) {
                return _startTrueToken();
            }
            if (i_skipWS == 123) {
                return _startObjectScope();
            }
            if (i_skipWS != 125) {
                switch (i_skipWS) {
                    case 47:
                        return _startSlashComment(15);
                    case 48:
                        return _startNumberLeadingZero();
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                    case 50:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                    case 53:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                    case SyslogConstants.LOG_NEWS /* 56 */:
                    case 57:
                        return _startPositiveNumber(i_skipWS);
                }
            }
            if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0) {
                return _closeObjectScope();
            }
        } else if ((this._features & FEAT_MASK_TRAILING_COMMA) != 0) {
            return _closeArrayScope();
        }
        return _startUnexpectedValue(true, i_skipWS);
    }

    @Override // com.fasterxml.jackson.core.base.ParserBase
    public char _decodeEscaped() {
        VersionUtil.throwInternal();
        return ' ';
    }

    public JsonToken _finishErrorToken() {
        do {
            int i9 = this._inputPtr;
            if (i9 >= this._inputEnd) {
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i9 + 1;
            char c9 = (char) bArr[i9];
            if (!Character.isJavaIdentifierPart(c9)) {
                break;
            }
            this._textBuffer.append(c9);
        } while (this._textBuffer.size() < 256);
        return _reportErrorToken(this._textBuffer.contentsAsString());
    }

    public JsonToken _finishErrorTokenWithEOF() {
        return _reportErrorToken(this._textBuffer.contentsAsString());
    }

    public final JsonToken _finishFieldWithEscape() {
        int i9;
        int i10;
        int i_decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
        if (i_decodeSplitEscaped < 0) {
            this._minorState = 8;
            return JsonToken.NOT_AVAILABLE;
        }
        int i11 = this._quadLength;
        int[] iArr = this._quadBuffer;
        if (i11 >= iArr.length) {
            this._quadBuffer = ParserBase.growArrayBy(iArr, 32);
        }
        int i12 = this._pending32;
        int i13 = this._pendingBytes;
        int i14 = 1;
        if (i_decodeSplitEscaped > 127) {
            int i15 = 0;
            if (i13 >= 4) {
                int[] iArr2 = this._quadBuffer;
                int i16 = this._quadLength;
                this._quadLength = i16 + 1;
                iArr2[i16] = i12;
                i12 = 0;
                i13 = 0;
            }
            if (i_decodeSplitEscaped < 2048) {
                i9 = i12 << 8;
                i10 = (i_decodeSplitEscaped >> 6) | 192;
            } else {
                int i17 = (i12 << 8) | (i_decodeSplitEscaped >> 12) | 224;
                i13++;
                if (i13 >= 4) {
                    int[] iArr3 = this._quadBuffer;
                    int i18 = this._quadLength;
                    this._quadLength = i18 + 1;
                    iArr3[i18] = i17;
                    i13 = 0;
                } else {
                    i15 = i17;
                }
                i9 = i15 << 8;
                i10 = ((i_decodeSplitEscaped >> 6) & 63) | 128;
            }
            i12 = i9 | i10;
            i13++;
            i_decodeSplitEscaped = (i_decodeSplitEscaped & 63) | 128;
        }
        if (i13 < 4) {
            i14 = 1 + i13;
            i_decodeSplitEscaped |= i12 << 8;
        } else {
            int[] iArr4 = this._quadBuffer;
            int i19 = this._quadLength;
            this._quadLength = i19 + 1;
            iArr4[i19] = i12;
        }
        return this._minorStateAfterSplit == 9 ? _finishAposName(this._quadLength, i_decodeSplitEscaped, i14) : _parseEscapedName(this._quadLength, i_decodeSplitEscaped, i14);
    }

    public JsonToken _finishFloatExponent(boolean z9, int i9) {
        if (z9) {
            this._minorState = 32;
            if (i9 == 45 || i9 == 43) {
                this._textBuffer.append((char) i9);
                int i10 = this._inputPtr;
                if (i10 >= this._inputEnd) {
                    this._minorState = 32;
                    this._expLength = 0;
                    return JsonToken.NOT_AVAILABLE;
                }
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i10 + 1;
                i9 = bArr[i10];
            }
        }
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        int i11 = this._expLength;
        while (i9 >= 48 && i9 <= 57) {
            i11++;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.expandCurrentSegment();
            }
            int i12 = currentSegmentSize + 1;
            bufferWithoutReset[currentSegmentSize] = (char) i9;
            int i13 = this._inputPtr;
            if (i13 >= this._inputEnd) {
                this._textBuffer.setCurrentLength(i12);
                this._expLength = i11;
                return JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i13 + 1;
            i9 = bArr2[i13];
            currentSegmentSize = i12;
        }
        int i14 = i9 & 255;
        if (i11 == 0) {
            reportUnexpectedNumberChar(i14, "Exponent indicator not followed by a digit");
        }
        this._inputPtr--;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        this._expLength = i11;
        return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
    }

    public JsonToken _finishFloatFraction() {
        byte b9;
        int i9 = this._fractLength;
        char[] bufferWithoutReset = this._textBuffer.getBufferWithoutReset();
        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
        while (true) {
            byte[] bArr = this._inputBuffer;
            int i10 = this._inputPtr;
            this._inputPtr = i10 + 1;
            b9 = bArr[i10];
            if (b9 < 48 || b9 > 57) {
                break;
            }
            i9++;
            if (currentSegmentSize >= bufferWithoutReset.length) {
                bufferWithoutReset = this._textBuffer.expandCurrentSegment();
            }
            int i11 = currentSegmentSize + 1;
            bufferWithoutReset[currentSegmentSize] = (char) b9;
            if (this._inputPtr >= this._inputEnd) {
                this._textBuffer.setCurrentLength(i11);
                this._fractLength = i9;
                return JsonToken.NOT_AVAILABLE;
            }
            currentSegmentSize = i11;
        }
        if (i9 == 0) {
            reportUnexpectedNumberChar(b9, "Decimal point not followed by a digit");
        }
        this._fractLength = i9;
        this._textBuffer.setCurrentLength(currentSegmentSize);
        if (b9 != 101 && b9 != 69) {
            this._inputPtr--;
            this._textBuffer.setCurrentLength(currentSegmentSize);
            this._expLength = 0;
            return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
        }
        this._textBuffer.append((char) b9);
        this._expLength = 0;
        int i12 = this._inputPtr;
        if (i12 >= this._inputEnd) {
            this._minorState = 31;
            return JsonToken.NOT_AVAILABLE;
        }
        this._minorState = 32;
        byte[] bArr2 = this._inputBuffer;
        this._inputPtr = i12 + 1;
        return _finishFloatExponent(true, bArr2[i12] & 255);
    }

    public JsonToken _finishKeywordToken(String str, int i9, JsonToken jsonToken) {
        int length = str.length();
        while (true) {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._pending32 = i9;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            byte b9 = this._inputBuffer[i10];
            if (i9 == length) {
                if (b9 >= 48 && b9 != 93 && b9 != 125) {
                    break;
                }
                return _valueComplete(jsonToken);
            }
            if (b9 != str.charAt(i9)) {
                break;
            }
            i9++;
            this._inputPtr++;
        }
        this._minorState = 50;
        this._textBuffer.resetWithCopy(str, 0, i9);
        return _finishErrorToken();
    }

    public JsonToken _finishKeywordTokenWithEOF(String str, int i9, JsonToken jsonToken) {
        if (i9 == str.length()) {
            this._currToken = jsonToken;
            return jsonToken;
        }
        this._textBuffer.resetWithCopy(str, 0, i9);
        return _finishErrorTokenWithEOF();
    }

    public JsonToken _finishNonStdToken(int i9, int i10) {
        String str_nonStdToken = _nonStdToken(i9);
        int length = str_nonStdToken.length();
        while (true) {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._nonStdTokenType = i9;
                this._pending32 = i10;
                this._minorState = 19;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b9 = this._inputBuffer[i11];
            if (i10 == length) {
                if (b9 >= 48 && b9 != 93 && b9 != 125) {
                    break;
                }
                return _valueNonStdNumberComplete(i9);
            }
            if (b9 != str_nonStdToken.charAt(i10)) {
                break;
            }
            i10++;
            this._inputPtr++;
        }
        this._minorState = 50;
        this._textBuffer.resetWithCopy(str_nonStdToken, 0, i10);
        return _finishErrorToken();
    }

    public JsonToken _finishNonStdTokenWithEOF(int i9, int i10) {
        String str_nonStdToken = _nonStdToken(i9);
        if (i10 == str_nonStdToken.length()) {
            return _valueNonStdNumberComplete(i9);
        }
        this._textBuffer.resetWithCopy(str_nonStdToken, 0, i10);
        return _finishErrorTokenWithEOF();
    }

    public JsonToken _finishNumberIntegralPart(char[] cArr, int i9) {
        int i10 = this._numberNegative ? -1 : 0;
        while (true) {
            int i11 = this._inputPtr;
            if (i11 >= this._inputEnd) {
                this._minorState = 26;
                this._textBuffer.setCurrentLength(i9);
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            int i12 = this._inputBuffer[i11] & 255;
            if (i12 < 48) {
                if (i12 != 46) {
                    break;
                }
                this._intLength = i10 + i9;
                this._inputPtr = i11 + 1;
                return _startFloat(cArr, i9, i12);
            }
            if (i12 > 57) {
                if (i12 != 101 && i12 != 69) {
                    break;
                }
                this._intLength = i10 + i9;
                this._inputPtr = i11 + 1;
                return _startFloat(cArr, i9, i12);
            }
            this._inputPtr = i11 + 1;
            if (i9 >= cArr.length) {
                cArr = this._textBuffer.expandCurrentSegment();
            }
            cArr[i9] = (char) i12;
            i9++;
        }
        this._intLength = i10 + i9;
        this._textBuffer.setCurrentLength(i9);
        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
    }

    public JsonToken _finishNumberLeadingNegZeroes() {
        int i9;
        do {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._minorState = 25;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i10 + 1;
            i9 = bArr[i10] & 255;
            if (i9 < 48) {
                if (i9 == 46) {
                    char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    cArrEmptyAndGetCurrentSegment[0] = CoreConstants.DASH_CHAR;
                    cArrEmptyAndGetCurrentSegment[1] = '0';
                    this._intLength = 1;
                    return _startFloat(cArrEmptyAndGetCurrentSegment, 2, i9);
                }
            } else if (i9 > 57) {
                if (i9 == 101 || i9 == 69) {
                    char[] cArrEmptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    cArrEmptyAndGetCurrentSegment2[0] = CoreConstants.DASH_CHAR;
                    cArrEmptyAndGetCurrentSegment2[1] = '0';
                    this._intLength = 1;
                    return _startFloat(cArrEmptyAndGetCurrentSegment2, 2, i9);
                }
                if (i9 != 93 && i9 != 125) {
                    reportUnexpectedNumberChar(i9, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if ((this._features & FEAT_MASK_LEADING_ZEROS) == 0) {
                reportInvalidNumber("Leading zeroes not allowed");
            }
            this._inputPtr--;
            return _valueCompleteInt(0, "0");
        } while (i9 == 48);
        char[] cArrEmptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment3[0] = CoreConstants.DASH_CHAR;
        cArrEmptyAndGetCurrentSegment3[1] = (char) i9;
        this._intLength = 1;
        return _finishNumberIntegralPart(cArrEmptyAndGetCurrentSegment3, 2);
    }

    public JsonToken _finishNumberLeadingZeroes() {
        int i9;
        do {
            int i10 = this._inputPtr;
            if (i10 >= this._inputEnd) {
                this._minorState = 24;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i10 + 1;
            i9 = bArr[i10] & 255;
            if (i9 < 48) {
                if (i9 == 46) {
                    char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    cArrEmptyAndGetCurrentSegment[0] = '0';
                    this._intLength = 1;
                    return _startFloat(cArrEmptyAndGetCurrentSegment, 1, i9);
                }
            } else if (i9 > 57) {
                if (i9 == 101 || i9 == 69) {
                    char[] cArrEmptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    cArrEmptyAndGetCurrentSegment2[0] = '0';
                    this._intLength = 1;
                    return _startFloat(cArrEmptyAndGetCurrentSegment2, 1, i9);
                }
                if (i9 != 93 && i9 != 125) {
                    reportUnexpectedNumberChar(i9, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if ((this._features & FEAT_MASK_LEADING_ZEROS) == 0) {
                reportInvalidNumber("Leading zeroes not allowed");
            }
            this._inputPtr--;
            return _valueCompleteInt(0, "0");
        } while (i9 == 48);
        char[] cArrEmptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment3[0] = (char) i9;
        this._intLength = 1;
        return _finishNumberIntegralPart(cArrEmptyAndGetCurrentSegment3, 1);
    }

    public JsonToken _finishNumberMinus(int i9) {
        if (i9 <= 48) {
            if (i9 == 48) {
                return _finishNumberLeadingNegZeroes();
            }
            reportUnexpectedNumberChar(i9, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i9 > 57) {
            if (i9 == 73) {
                return _finishNonStdToken(3, 2);
            }
            reportUnexpectedNumberChar(i9, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment[0] = CoreConstants.DASH_CHAR;
        cArrEmptyAndGetCurrentSegment[1] = (char) i9;
        this._intLength = 1;
        return _finishNumberIntegralPart(cArrEmptyAndGetCurrentSegment, 2);
    }

    public final JsonToken _finishToken() {
        int i9 = this._minorState;
        if (i9 == 1) {
            return _finishBOM(this._pending32);
        }
        if (i9 == 4) {
            byte[] bArr = this._inputBuffer;
            int i10 = this._inputPtr;
            this._inputPtr = i10 + 1;
            return _startFieldName(bArr[i10] & 255);
        }
        if (i9 == 5) {
            byte[] bArr2 = this._inputBuffer;
            int i11 = this._inputPtr;
            this._inputPtr = i11 + 1;
            return _startFieldNameAfterComma(bArr2[i11] & 255);
        }
        switch (i9) {
            case 7:
                return _parseEscapedName(this._quadLength, this._pending32, this._pendingBytes);
            case 8:
                return _finishFieldWithEscape();
            case 9:
                return _finishAposName(this._quadLength, this._pending32, this._pendingBytes);
            case 10:
                return _finishUnquotedName(this._quadLength, this._pending32, this._pendingBytes);
            default:
                switch (i9) {
                    case 12:
                        byte[] bArr3 = this._inputBuffer;
                        int i12 = this._inputPtr;
                        this._inputPtr = i12 + 1;
                        return _startValue(bArr3[i12] & 255);
                    case 13:
                        byte[] bArr4 = this._inputBuffer;
                        int i13 = this._inputPtr;
                        this._inputPtr = i13 + 1;
                        return _startValueExpectComma(bArr4[i13] & 255);
                    case 14:
                        byte[] bArr5 = this._inputBuffer;
                        int i14 = this._inputPtr;
                        this._inputPtr = i14 + 1;
                        return _startValueExpectColon(bArr5[i14] & 255);
                    case 15:
                        byte[] bArr6 = this._inputBuffer;
                        int i15 = this._inputPtr;
                        this._inputPtr = i15 + 1;
                        return _startValueAfterComma(bArr6[i15] & 255);
                    case 16:
                        return _finishKeywordToken("null", this._pending32, JsonToken.VALUE_NULL);
                    case 17:
                        return _finishKeywordToken("true", this._pending32, JsonToken.VALUE_TRUE);
                    case 18:
                        return _finishKeywordToken("false", this._pending32, JsonToken.VALUE_FALSE);
                    case 19:
                        return _finishNonStdToken(this._nonStdTokenType, this._pending32);
                    default:
                        switch (i9) {
                            case 23:
                                byte[] bArr7 = this._inputBuffer;
                                int i16 = this._inputPtr;
                                this._inputPtr = i16 + 1;
                                return _finishNumberMinus(bArr7[i16] & 255);
                            case 24:
                                return _finishNumberLeadingZeroes();
                            case 25:
                                return _finishNumberLeadingNegZeroes();
                            case 26:
                                return _finishNumberIntegralPart(this._textBuffer.getBufferWithoutReset(), this._textBuffer.getCurrentSegmentSize());
                            default:
                                switch (i9) {
                                    case 30:
                                        return _finishFloatFraction();
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                        byte[] bArr8 = this._inputBuffer;
                                        int i17 = this._inputPtr;
                                        this._inputPtr = i17 + 1;
                                        return _finishFloatExponent(true, bArr8[i17] & 255);
                                    case 32:
                                        byte[] bArr9 = this._inputBuffer;
                                        int i18 = this._inputPtr;
                                        this._inputPtr = i18 + 1;
                                        return _finishFloatExponent(false, bArr9[i18] & 255);
                                    default:
                                        switch (i9) {
                                            case 40:
                                                return _finishRegularString();
                                            case 41:
                                                int i_decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
                                                if (i_decodeSplitEscaped < 0) {
                                                    return JsonToken.NOT_AVAILABLE;
                                                }
                                                this._textBuffer.append((char) i_decodeSplitEscaped);
                                                return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case 42:
                                                TextBuffer textBuffer = this._textBuffer;
                                                int i19 = this._pending32;
                                                byte[] bArr10 = this._inputBuffer;
                                                int i20 = this._inputPtr;
                                                this._inputPtr = i20 + 1;
                                                textBuffer.append((char) _decodeUTF8_2(i19, bArr10[i20]));
                                                return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                            case 43:
                                                int i21 = this._pending32;
                                                int i22 = this._pendingBytes;
                                                byte[] bArr11 = this._inputBuffer;
                                                int i23 = this._inputPtr;
                                                this._inputPtr = i23 + 1;
                                                if (_decodeSplitUTF8_3(i21, i22, bArr11[i23])) {
                                                    return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                                }
                                                return JsonToken.NOT_AVAILABLE;
                                            case 44:
                                                int i24 = this._pending32;
                                                int i25 = this._pendingBytes;
                                                byte[] bArr12 = this._inputBuffer;
                                                int i26 = this._inputPtr;
                                                this._inputPtr = i26 + 1;
                                                if (_decodeSplitUTF8_4(i24, i25, bArr12[i26])) {
                                                    return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                                }
                                                return JsonToken.NOT_AVAILABLE;
                                            case 45:
                                                return _finishAposString();
                                            default:
                                                switch (i9) {
                                                    case 50:
                                                        return _finishErrorToken();
                                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                                        return _startSlashComment(this._pending32);
                                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                                        return _finishCComment(this._pending32, true);
                                                    case 53:
                                                        return _finishCComment(this._pending32, false);
                                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                                        return _finishCppComment(this._pending32);
                                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                                                        return _finishHashComment(this._pending32);
                                                    default:
                                                        VersionUtil.throwInternal();
                                                        return null;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final JsonToken _finishTokenWithEOF() {
        JsonToken jsonToken = this._currToken;
        int i9 = this._minorState;
        if (i9 == 3) {
            return _eofAsNextToken();
        }
        if (i9 == 12) {
            return _eofAsNextToken();
        }
        if (i9 == 50) {
            return _finishErrorTokenWithEOF();
        }
        switch (i9) {
            case 16:
                return _finishKeywordTokenWithEOF("null", this._pending32, JsonToken.VALUE_NULL);
            case 17:
                return _finishKeywordTokenWithEOF("true", this._pending32, JsonToken.VALUE_TRUE);
            case 18:
                return _finishKeywordTokenWithEOF("false", this._pending32, JsonToken.VALUE_FALSE);
            case 19:
                return _finishNonStdTokenWithEOF(this._nonStdTokenType, this._pending32);
            default:
                switch (i9) {
                    case 24:
                    case 25:
                        return _valueCompleteInt(0, "0");
                    case 26:
                        int currentSegmentSize = this._textBuffer.getCurrentSegmentSize();
                        if (this._numberNegative) {
                            currentSegmentSize--;
                        }
                        this._intLength = currentSegmentSize;
                        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
                    default:
                        switch (i9) {
                            case 30:
                                this._expLength = 0;
                                return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                _reportInvalidEOF(": was expecting fraction after exponent marker", JsonToken.VALUE_NUMBER_FLOAT);
                                _reportInvalidEOF(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                return _eofAsNextToken();
                            case 32:
                                return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
                            default:
                                switch (i9) {
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                    case 53:
                                        _reportInvalidEOF(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                        break;
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                                        break;
                                    default:
                                        _reportInvalidEOF(": was expecting rest of token (internal state: " + this._minorState + ")", this._currToken);
                                        return jsonToken;
                                }
                                return _eofAsNextToken();
                        }
                }
        }
    }

    public JsonToken _reportErrorToken(String str) {
        _reportError("Unrecognized token '%s': was expecting %s", this._textBuffer.contentsAsString(), _validJsonTokenList());
        return JsonToken.NOT_AVAILABLE;
    }

    public JsonToken _startAposString() {
        int i9 = this._inputPtr;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int iMin = Math.min(this._inputEnd, cArrEmptyAndGetCurrentSegment.length + i9);
        byte[] bArr = this._inputBuffer;
        int i10 = 0;
        while (i9 < iMin) {
            int i11 = bArr[i9] & 255;
            if (i11 == 39) {
                this._inputPtr = i9 + 1;
                this._textBuffer.setCurrentLength(i10);
                return _valueComplete(JsonToken.VALUE_STRING);
            }
            if (iArr[i11] != 0) {
                break;
            }
            i9++;
            cArrEmptyAndGetCurrentSegment[i10] = (char) i11;
            i10++;
        }
        this._textBuffer.setCurrentLength(i10);
        this._inputPtr = i9;
        return _finishAposString();
    }

    public JsonToken _startFalseToken() {
        int i9;
        int i10 = this._inputPtr;
        if (i10 + 4 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i11 = i10 + 1;
            if (bArr[i10] == 97) {
                int i12 = i10 + 2;
                if (bArr[i11] == 108) {
                    int i13 = i10 + 3;
                    if (bArr[i12] == 115) {
                        int i14 = i10 + 4;
                        if (bArr[i13] == 101 && ((i9 = bArr[i14] & 255) < 48 || i9 == 93 || i9 == 125)) {
                            this._inputPtr = i14;
                            return _valueComplete(JsonToken.VALUE_FALSE);
                        }
                    }
                }
            }
        }
        this._minorState = 18;
        return _finishKeywordToken("false", 1, JsonToken.VALUE_FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00ee -> B:40:0x009a). Please report as a decompilation issue!!! */
    public JsonToken _startFloat(char[] cArr, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        byte b9;
        int i14 = 0;
        if (i10 == 46) {
            if (i9 >= cArr.length) {
                cArr = this._textBuffer.expandCurrentSegment();
            }
            cArr[i9] = CoreConstants.DOT;
            i9++;
            i12 = 0;
            while (true) {
                int i15 = this._inputPtr;
                if (i15 >= this._inputEnd) {
                    this._textBuffer.setCurrentLength(i9);
                    this._minorState = 30;
                    this._fractLength = i12;
                    JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken;
                    return jsonToken;
                }
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i15 + 1;
                b9 = bArr[i15];
                if (b9 < 48 || b9 > 57) {
                    break;
                }
                if (i9 >= cArr.length) {
                    cArr = this._textBuffer.expandCurrentSegment();
                }
                cArr[i9] = (char) b9;
                i12++;
                i9++;
            }
            i11 = b9 & 255;
            if (i12 == 0) {
                reportUnexpectedNumberChar(i11, "Decimal point not followed by a digit");
            }
        } else {
            i11 = i10;
            i12 = 0;
        }
        this._fractLength = i12;
        if (i11 == 101 || i11 == 69) {
            if (i9 >= cArr.length) {
                cArr = this._textBuffer.expandCurrentSegment();
            }
            int i16 = i9 + 1;
            cArr[i9] = (char) i11;
            int i17 = this._inputPtr;
            if (i17 >= this._inputEnd) {
                this._textBuffer.setCurrentLength(i16);
                this._minorState = 31;
                this._expLength = 0;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i17 + 1;
            byte b10 = bArr2[i17];
            if (b10 == 45 || b10 == 43) {
                if (i16 >= cArr.length) {
                    cArr = this._textBuffer.expandCurrentSegment();
                }
                i9 += 2;
                cArr[i16] = (char) b10;
                int i18 = this._inputPtr;
                if (i18 >= this._inputEnd) {
                    this._textBuffer.setCurrentLength(i9);
                    this._minorState = 32;
                    this._expLength = 0;
                    JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken3;
                    return jsonToken3;
                }
                byte[] bArr3 = this._inputBuffer;
                this._inputPtr = i18 + 1;
                b10 = bArr3[i18];
            } else {
                i9 = i16;
            }
            if (b10 >= 48 || b10 > 57) {
                i13 = b10 & 255;
                if (i14 == 0) {
                    reportUnexpectedNumberChar(i13, "Exponent indicator not followed by a digit");
                }
            } else {
                i14++;
                if (i9 >= cArr.length) {
                    cArr = this._textBuffer.expandCurrentSegment();
                }
                i16 = i9 + 1;
                cArr[i9] = (char) b10;
                int i19 = this._inputPtr;
                if (i19 >= this._inputEnd) {
                    this._textBuffer.setCurrentLength(i16);
                    this._minorState = 32;
                    this._expLength = i14;
                    JsonToken jsonToken4 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken4;
                    return jsonToken4;
                }
                byte[] bArr4 = this._inputBuffer;
                this._inputPtr = i19 + 1;
                b10 = bArr4[i19];
                i9 = i16;
                if (b10 >= 48) {
                }
                i13 = b10 & 255;
                if (i14 == 0) {
                    reportUnexpectedNumberChar(i13, "Exponent indicator not followed by a digit");
                }
            }
        }
        this._inputPtr--;
        this._textBuffer.setCurrentLength(i9);
        this._expLength = i14;
        return _valueComplete(JsonToken.VALUE_NUMBER_FLOAT);
    }

    public JsonToken _startFloatThatStartsWithPeriod() {
        this._numberNegative = false;
        this._intLength = 0;
        return _startFloat(this._textBuffer.emptyAndGetCurrentSegment(), 0, 46);
    }

    public JsonToken _startNegativeNumber() {
        this._numberNegative = true;
        int i9 = this._inputPtr;
        if (i9 >= this._inputEnd) {
            this._minorState = 23;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i9 + 1;
        int i10 = bArr[i9] & 255;
        int i11 = 2;
        if (i10 <= 48) {
            if (i10 == 48) {
                return _finishNumberLeadingNegZeroes();
            }
            reportUnexpectedNumberChar(i10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i10 > 57) {
            if (i10 == 73) {
                return _finishNonStdToken(3, 2);
            }
            reportUnexpectedNumberChar(i10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment[0] = CoreConstants.DASH_CHAR;
        cArrEmptyAndGetCurrentSegment[1] = (char) i10;
        int i12 = this._inputPtr;
        if (i12 >= this._inputEnd) {
            this._minorState = 26;
            this._textBuffer.setCurrentLength(2);
            this._intLength = 1;
            JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken2;
            return jsonToken2;
        }
        int i13 = this._inputBuffer[i12];
        while (i13 >= 48) {
            if (i13 > 57) {
                if (i13 == 101 || i13 == 69) {
                    this._intLength = i11 - 1;
                    this._inputPtr++;
                    return _startFloat(cArrEmptyAndGetCurrentSegment, i11, i13);
                }
                this._intLength = i11 - 1;
                this._textBuffer.setCurrentLength(i11);
                return _valueComplete(JsonToken.VALUE_NUMBER_INT);
            }
            if (i11 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
            }
            int i14 = i11 + 1;
            cArrEmptyAndGetCurrentSegment[i11] = (char) i13;
            int i15 = this._inputPtr + 1;
            this._inputPtr = i15;
            if (i15 >= this._inputEnd) {
                this._minorState = 26;
                this._textBuffer.setCurrentLength(i14);
                JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken3;
                return jsonToken3;
            }
            i13 = this._inputBuffer[i15] & 255;
            i11 = i14;
        }
        if (i13 == 46) {
            this._intLength = i11 - 1;
            this._inputPtr++;
            return _startFloat(cArrEmptyAndGetCurrentSegment, i11, i13);
        }
        this._intLength = i11 - 1;
        this._textBuffer.setCurrentLength(i11);
        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
    }

    public JsonToken _startNullToken() {
        int i9;
        int i10 = this._inputPtr;
        if (i10 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i11 = i10 + 1;
            if (bArr[i10] == 117) {
                int i12 = i10 + 2;
                if (bArr[i11] == 108) {
                    int i13 = i10 + 3;
                    if (bArr[i12] == 108 && ((i9 = bArr[i13] & 255) < 48 || i9 == 93 || i9 == 125)) {
                        this._inputPtr = i13;
                        return _valueComplete(JsonToken.VALUE_NULL);
                    }
                }
            }
        }
        this._minorState = 16;
        return _finishKeywordToken("null", 1, JsonToken.VALUE_NULL);
    }

    public JsonToken _startNumberLeadingZero() {
        int i9 = this._inputPtr;
        if (i9 >= this._inputEnd) {
            this._minorState = 24;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i10 = i9 + 1;
        int i11 = this._inputBuffer[i9] & 255;
        if (i11 < 48) {
            if (i11 == 46) {
                this._inputPtr = i10;
                this._intLength = 1;
                char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                cArrEmptyAndGetCurrentSegment[0] = '0';
                return _startFloat(cArrEmptyAndGetCurrentSegment, 1, i11);
            }
        } else {
            if (i11 <= 57) {
                return _finishNumberLeadingZeroes();
            }
            if (i11 == 101 || i11 == 69) {
                this._inputPtr = i10;
                this._intLength = 1;
                char[] cArrEmptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                cArrEmptyAndGetCurrentSegment2[0] = '0';
                return _startFloat(cArrEmptyAndGetCurrentSegment2, 1, i11);
            }
            if (i11 != 93 && i11 != 125) {
                reportUnexpectedNumberChar(i11, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
        }
        return _valueCompleteInt(0, "0");
    }

    public JsonToken _startPositiveNumber(int i9) {
        this._numberNegative = false;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment[0] = (char) i9;
        int i10 = this._inputPtr;
        if (i10 >= this._inputEnd) {
            this._minorState = 26;
            this._textBuffer.setCurrentLength(1);
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i11 = this._inputBuffer[i10] & 255;
        int i12 = 1;
        while (i11 >= 48) {
            if (i11 > 57) {
                if (i11 == 101 || i11 == 69) {
                    this._intLength = i12;
                    this._inputPtr++;
                    return _startFloat(cArrEmptyAndGetCurrentSegment, i12, i11);
                }
                this._intLength = i12;
                this._textBuffer.setCurrentLength(i12);
                return _valueComplete(JsonToken.VALUE_NUMBER_INT);
            }
            if (i12 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
            }
            int i13 = i12 + 1;
            cArrEmptyAndGetCurrentSegment[i12] = (char) i11;
            int i14 = this._inputPtr + 1;
            this._inputPtr = i14;
            if (i14 >= this._inputEnd) {
                this._minorState = 26;
                this._textBuffer.setCurrentLength(i13);
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            i11 = this._inputBuffer[i14] & 255;
            i12 = i13;
        }
        if (i11 == 46) {
            this._intLength = i12;
            this._inputPtr++;
            return _startFloat(cArrEmptyAndGetCurrentSegment, i12, i11);
        }
        this._intLength = i12;
        this._textBuffer.setCurrentLength(i12);
        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
    }

    public JsonToken _startString() {
        int i9 = this._inputPtr;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int iMin = Math.min(this._inputEnd, cArrEmptyAndGetCurrentSegment.length + i9);
        byte[] bArr = this._inputBuffer;
        int i10 = 0;
        while (i9 < iMin) {
            int i11 = bArr[i9] & 255;
            if (iArr[i11] != 0) {
                if (i11 != 34) {
                    break;
                }
                this._inputPtr = i9 + 1;
                this._textBuffer.setCurrentLength(i10);
                return _valueComplete(JsonToken.VALUE_STRING);
            }
            i9++;
            cArrEmptyAndGetCurrentSegment[i10] = (char) i11;
            i10++;
        }
        this._textBuffer.setCurrentLength(i10);
        this._inputPtr = i9;
        return _finishRegularString();
    }

    public JsonToken _startTrueToken() {
        int i9;
        int i10 = this._inputPtr;
        if (i10 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i11 = i10 + 1;
            if (bArr[i10] == 114) {
                int i12 = i10 + 2;
                if (bArr[i11] == 117) {
                    int i13 = i10 + 3;
                    if (bArr[i12] == 101 && ((i9 = bArr[i13] & 255) < 48 || i9 == 93 || i9 == 125)) {
                        this._inputPtr = i13;
                        return _valueComplete(JsonToken.VALUE_TRUE);
                    }
                }
            }
        }
        this._minorState = 17;
        return _finishKeywordToken("true", 1, JsonToken.VALUE_TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002d  */
    public JsonToken _startUnexpectedValue(boolean z9, int i9) {
        if (i9 != 39) {
            if (i9 == 73) {
                return _finishNonStdToken(1, 1);
            }
            if (i9 == 78) {
                return _finishNonStdToken(0, 1);
            }
            if (i9 != 93) {
                if (i9 != 125) {
                    if (i9 == 43) {
                        return _finishNonStdToken(2, 1);
                    }
                    if (i9 == 44) {
                        if (!this._parsingContext.inRoot() && (this._features & FEAT_MASK_ALLOW_MISSING) != 0) {
                            this._inputPtr--;
                            return _valueComplete(JsonToken.VALUE_NULL);
                        }
                    }
                }
            } else if (this._parsingContext.inArray()) {
                if (!this._parsingContext.inRoot()) {
                    this._inputPtr--;
                    return _valueComplete(JsonToken.VALUE_NULL);
                }
            }
        } else if ((this._features & FEAT_MASK_ALLOW_SINGLE_QUOTES) != 0) {
            return _startAposString();
        }
        _reportUnexpectedChar(i9, "expected a valid value " + _validJsonValueList());
        return null;
    }

    @Override // com.fasterxml.jackson.core.async.NonBlockingInputFeeder
    public void endOfInput() {
        this._endOfInput = true;
    }

    @Override // com.fasterxml.jackson.core.async.ByteArrayFeeder
    public void feedInput(byte[] bArr, int i9, int i10) {
        int i11 = this._inputPtr;
        int i12 = this._inputEnd;
        if (i11 < i12) {
            _reportError("Still have %d undecoded bytes, should not call 'feedInput'", Integer.valueOf(i12 - i11));
        }
        if (i10 < i9) {
            _reportError("Input end (%d) may not be before start (%d)", Integer.valueOf(i10), Integer.valueOf(i9));
        }
        if (this._endOfInput) {
            _reportError("Already closed, can not feed more input");
        }
        this._currInputProcessed += (long) this._origBufferLen;
        this._currInputRowStart = i9 - (this._inputEnd - this._currInputRowStart);
        this._currBufferStart = i9;
        this._inputBuffer = bArr;
        this._inputPtr = i9;
        this._inputEnd = i10;
        this._origBufferLen = i10 - i9;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public ByteArrayFeeder getNonBlockingInputFeeder() {
        return this;
    }

    @Override // com.fasterxml.jackson.core.async.NonBlockingInputFeeder
    public final boolean needMoreInput() {
        return this._inputPtr >= this._inputEnd && !this._endOfInput;
    }

    @Override // com.fasterxml.jackson.core.base.ParserMinimalBase, com.fasterxml.jackson.core.JsonParser
    public JsonToken nextToken() {
        int i9 = this._inputPtr;
        if (i9 >= this._inputEnd) {
            if (this._closed) {
                return null;
            }
            if (this._endOfInput) {
                return this._currToken == JsonToken.NOT_AVAILABLE ? _finishTokenWithEOF() : _eofAsNextToken();
            }
            return JsonToken.NOT_AVAILABLE;
        }
        if (this._currToken == JsonToken.NOT_AVAILABLE) {
            return _finishToken();
        }
        this._numTypesValid = 0;
        this._tokenInputTotal = this._currInputProcessed + ((long) i9);
        this._binaryValue = null;
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i9 + 1;
        int i10 = bArr[i9] & 255;
        switch (this._majorState) {
            case 0:
                return _startDocument(i10);
            case 1:
                return _startValue(i10);
            case 2:
                return _startFieldName(i10);
            case 3:
                return _startFieldNameAfterComma(i10);
            case 4:
                return _startValueExpectColon(i10);
            case 5:
                return _startValue(i10);
            case 6:
                return _startValueExpectComma(i10);
            default:
                VersionUtil.throwInternal();
                return null;
        }
    }

    @Override // com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase, com.fasterxml.jackson.core.JsonParser
    public int releaseBuffered(OutputStream outputStream) throws IOException {
        int i9 = this._inputEnd;
        int i10 = this._inputPtr;
        int i11 = i9 - i10;
        if (i11 > 0) {
            outputStream.write(this._inputBuffer, i10, i11);
        }
        return i11;
    }
}
