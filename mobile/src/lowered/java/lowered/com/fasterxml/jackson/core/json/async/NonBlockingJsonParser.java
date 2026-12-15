package lowered.com.fasterxml.jackson.core.json.async;

/** NonBlockingJsonParser.java (com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) */
public final class NonBlockingJsonParser {
    public static int FEAT_MASK_ALLOW_JAVA_COMMENTS;
    public static int FEAT_MASK_ALLOW_MISSING;
    public static int FEAT_MASK_ALLOW_SINGLE_QUOTES;
    public static int FEAT_MASK_ALLOW_UNQUOTED_NAMES;
    public static int FEAT_MASK_ALLOW_YAML_COMMENTS;
    public static int FEAT_MASK_LEADING_ZEROS;
    public static int FEAT_MASK_TRAILING_COMMA;
    /** [I */
    public static int[] _icLatin1;
    /** [I */
    public static int[] _icUTF8;
    /** [B */
    public byte[] _inputBuffer;
    public int _origBufferLen;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_TRAILING_COMMA;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_TRAILING_COMMA = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NUMERIC_LEADING_ZEROS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_LEADING_ZEROS = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_MISSING_VALUES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_MISSING = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_FIELD_NAMES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_UNQUOTED_NAMES = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_COMMENTS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_JAVA_COMMENTS = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_YAML_COMMENTS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_YAML_COMMENTS = i0;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeUtf8();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icUTF8 = o0;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeLatin1();
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icLatin1 = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self).$init(arg1, arg2, arg3);
        arg1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.NO_BYTES;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer = arg1;
        return;
    }

    /** _decodeCharEscape()I */
    public static int _decodeCharEscape(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 - i1;
                    i1 = 5;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = -1;
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitEscaped(i0, i1);
                    return i0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeFastCharEscape();
                    return i0;
            }
        }
    }

    /** _decodeFastCharEscape()I */
    public static int _decodeFastCharEscape(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i3 = ((byte[]) o0)[i1];
                    i4 = 34;
                    if (i3 == i4) { block = 22; continue; }
                case 1:
                    i4 = 47;
                    if (i3 == i4) { block = 22; continue; }
                case 2:
                    i4 = 92;
                    if (i3 == i4) { block = 22; continue; }
                case 3:
                    i4 = 98;
                    if (i3 == i4) { block = 21; continue; }
                case 4:
                    i4 = 102;
                    if (i3 == i4) { block = 20; continue; }
                case 5:
                    i4 = 110;
                    if (i3 == i4) { block = 19; continue; }
                case 6:
                    i4 = 114;
                    if (i3 == i4) { block = 18; continue; }
                case 7:
                    i4 = 116;
                    if (i3 == i4) { block = 17; continue; }
                case 8:
                    i4 = 117;
                    if (i3 == i4) { block = 10; continue; }
                case 9:
                    i0 = (char) i3;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleUnrecognizedCharacterEscape(i0);
                    return i0;
                case 10:
                    i1 = i1 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    i0 = ((byte[]) o0)[i2];
                    i1 = api.com.fasterxml.jackson.core.io.CharTypes.charToHex(i0);
                    if (i1 < 0) { block = 16; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o0)[i2];
                    i2 = api.com.fasterxml.jackson.core.io.CharTypes.charToHex(i0);
                    if (i2 < 0) { block = 16; continue; }
                case 12:
                    i0 = i1 << 4;
                    i0 = i0 | i2;
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i1 = ((byte[]) o1)[i2];
                    i2 = api.com.fasterxml.jackson.core.io.CharTypes.charToHex(i1);
                    if (i2 < 0) { block = 15; continue; }
                case 13:
                    i0 = i0 << 4;
                    i0 = i0 | i2;
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i1 = ((byte[]) o1)[i2];
                    i2 = api.com.fasterxml.jackson.core.io.CharTypes.charToHex(i1);
                    if (i2 < 0) { block = 15; continue; }
                case 14:
                    i0 = i0 << 4;
                    i0 = i0 | i2;
                    return i0;
                case 15:
                    i0 = i1;
                case 16:
                    i0 = i0 & 255;
                    o1 = "expected a hex-digit for character escape sequence";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o1);
                    i0 = -1;
                    return i0;
                case 17:
                    i0 = 9;
                    return i0;
                case 18:
                    i0 = 13;
                    return i0;
                case 19:
                    i0 = 10;
                    return i0;
                case 20:
                    i0 = 12;
                    return i0;
                case 21:
                    i0 = 8;
                    return i0;
                case 22:
                    i0 = (char) i3;
                    return i0;
            }
        }
    }

    /** _decodeSplitEscaped(II)I */
    public static int _decodeSplitEscaped(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = -1;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quoted32 = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quotedDigits = arg2;
                    return i2;
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i5 = ((byte[]) o3)[i0];
                    if (arg2 != i2) { block = 22; continue; }
                case 3:
                    arg2 = 34;
                    if (i5 == arg2) { block = 21; continue; }
                case 4:
                    arg2 = 47;
                    if (i5 == arg2) { block = 21; continue; }
                case 5:
                    arg2 = 92;
                    if (i5 == arg2) { block = 21; continue; }
                case 6:
                    arg2 = 98;
                    if (i5 == arg2) { block = 20; continue; }
                case 7:
                    arg2 = 102;
                    if (i5 == arg2) { block = 19; continue; }
                case 8:
                    arg2 = 110;
                    if (i5 == arg2) { block = 18; continue; }
                case 9:
                    arg2 = 114;
                    if (i5 == arg2) { block = 17; continue; }
                case 10:
                    arg2 = 116;
                    if (i5 == arg2) { block = 16; continue; }
                case 11:
                    arg2 = 117;
                    if (i5 == arg2) { block = 13; continue; }
                case 12:
                    arg1 = (char) i5;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleUnrecognizedCharacterEscape(arg1);
                    return arg1;
                case 13:
                    arg2 = 0;
                    oA2 = null;
                    if (i4 < i1) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quotedDigits = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quoted32 = arg2;
                    return i2;
                case 15:
                    i0 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    i5 = ((byte[]) o3)[i4];
                    block = 22; continue;
                case 16:
                    arg1 = 9;
                    return arg1;
                case 17:
                    arg1 = 13;
                    return arg1;
                case 18:
                    arg1 = 10;
                    return arg1;
                case 19:
                    arg1 = 12;
                    return arg1;
                case 20:
                    arg1 = 8;
                    return arg1;
                case 21:
                    return i5;
                case 22:
                    i0 = i5 & 255;
                case 23:
                    i1 = api.com.fasterxml.jackson.core.io.CharTypes.charToHex(i0);
                    if (i1 >= 0) { block = 25; continue; }
                case 24:
                    i0 = i0 & 255;
                    o3 = "expected a hex-digit for character escape sequence";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o3);
                case 25:
                    i0 = 4;
                    arg1 = arg1 << i0;
                    arg1 = arg1 | i1;
                    arg2 = arg2 + 1;
                    if (arg2 != i0) { block = 27; continue; }
                case 26:
                    return arg1;
                case 27:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 29; continue; }
                case 28:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quotedDigits = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quoted32 = arg1;
                    return i2;
                case 29:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i3 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    block = 23; continue;
            }
        }
    }

    /** _decodeSplitMultiByte(IIZ)Z */
    public static int _decodeSplitMultiByte(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 == i1) { block = 17; continue; }
                case 1:
                    i2 = 2;
                    if (arg2 == i2) { block = 14; continue; }
                case 2:
                    i2 = 3;
                    if (arg2 == i2) { block = 11; continue; }
                case 3:
                    i2 = 4;
                    if (arg2 == i2) { block = 8; continue; }
                case 4:
                    arg2 = 32;
                    if (arg1 >= arg2) { block = 6; continue; }
                case 5:
                    oA2 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(arg1, oA2);
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidChar(arg1);
                case 7:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = (char) arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).append(arg1);
                    return i1;
                case 8:
                    arg1 = arg1 & 7;
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = arg3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    arg2 = ((byte[]) oA2)[arg3];
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitUTF8_4(arg1, i1, arg2);
                    return arg1;
                case 10:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = i1;
                    arg1 = 44;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    return i0;
                case 11:
                    arg1 = arg1 & 15;
                    if (arg3 == 0) { block = 13; continue; }
                case 12:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = arg3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    arg2 = ((byte[]) oA2)[arg3];
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitUTF8_3(arg1, i1, arg2);
                    return arg1;
                case 13:
                    arg2 = 43;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = i1;
                    return i0;
                case 14:
                    if (arg3 == 0) { block = 16; continue; }
                case 15:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = arg3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    arg2 = ((byte[]) oA2)[arg3];
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeUTF8_2(arg1, arg2);
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = (char) arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).append(arg1);
                    return i1;
                case 16:
                    arg2 = 42;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    return i0;
                case 17:
                    arg1 = -1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitEscaped(i0, arg1);
                    if (arg1 >= 0) { block = 19; continue; }
                case 18:
                    arg1 = 41;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    return i0;
                case 19:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = (char) arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).append(arg1);
                    return i1;
            }
        }
    }

    /** _decodeSplitUTF8_3(III)Z */
    public static int _decodeSplitUTF8_3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 128;
                    i1 = 1;
                    if (arg2 != i1) { block = 6; continue; }
                case 1:
                    arg2 = arg3 & 192;
                    if (arg2 == i0) { block = 3; continue; }
                case 2:
                    arg2 = arg3 & 255;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg2, i2);
                case 3:
                    arg1 = arg1 << 6;
                    arg2 = arg3 & 63;
                    arg1 = arg1 | arg2;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg2 < arg3) { block = 5; continue; }
                case 4:
                    arg2 = 43;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    arg1 = 2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = arg1;
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 5:
                    oA3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg3 = ((byte[]) oA3)[arg2];
                case 6:
                    arg2 = arg3 & 192;
                    if (arg2 == i0) { block = 8; continue; }
                case 7:
                    arg2 = arg3 & 255;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg2, i0);
                case 8:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = arg1 << 6;
                    arg3 = arg3 & 63;
                    arg1 = arg1 | arg3;
                    arg1 = (char) arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).append(arg1);
                    return i1;
            }
        }
    }

    /** _decodeSplitUTF8_4(III)Z */
    public static int _decodeSplitUTF8_4(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 44;
                    i2 = 2;
                    i3 = 128;
                    i4 = 1;
                    if (arg2 != i4) { block = 6; continue; }
                case 1:
                    arg2 = arg3 & 192;
                    if (arg2 == i3) { block = 3; continue; }
                case 2:
                    arg2 = arg3 & 255;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg2, i5);
                case 3:
                    arg1 = arg1 << 6;
                    arg2 = arg3 & 63;
                    arg1 = arg1 | arg2;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg2 < arg3) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = i2;
                    return i0;
                case 5:
                    oA3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i5 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    arg3 = ((byte[]) oA3)[arg2];
                    arg2 = i2;
                case 6:
                    if (arg2 != i2) { block = 12; continue; }
                case 7:
                    arg2 = arg3 & 192;
                    if (arg2 == i3) { block = 9; continue; }
                case 8:
                    arg2 = arg3 & 255;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg2, i2);
                case 9:
                    arg1 = arg1 << 6;
                    arg2 = arg3 & 63;
                    arg1 = arg1 | arg2;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg2 < arg3) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    arg1 = 3;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = arg1;
                    return i0;
                case 11:
                    oA3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    arg3 = ((byte[]) oA3)[arg2];
                case 12:
                    arg2 = arg3 & 192;
                    if (arg2 == i3) { block = 14; continue; }
                case 13:
                    arg2 = arg3 & 255;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg2, i0);
                case 14:
                    arg1 = arg1 << 6;
                    arg2 = arg3 & 63;
                    arg1 = arg1 | arg2;
                    arg2 = 0x10000;
                    arg1 = arg1 - arg2;
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg3 = arg1 >> 10;
                    i0 = 55296;
                    arg3 = arg3 | i0;
                    arg3 = (char) arg3;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).append(arg3);
                    arg1 = arg1 & 1023;
                    arg2 = 56320;
                    arg1 = arg1 | arg2;
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = (char) arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).append(arg1);
                    return i4;
            }
        }
    }

    /** _decodeUTF8_2(II)I */
    public static int _decodeUTF8_2(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 & 192;
                    i1 = 128;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = arg2 & 255;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(i0, i1);
                case 2:
                    arg1 = arg1 & 31;
                    arg1 = arg1 << 6;
                    arg2 = arg2 & 63;
                    arg1 = arg1 | arg2;
                    return arg1;
            }
        }
    }

    /** _decodeUTF8_3(III)I */
    public static int _decodeUTF8_3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 15;
                    i0 = arg2 & 192;
                    i1 = 128;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = arg2 & 255;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(i0, i2);
                case 2:
                    arg1 = arg1 << 6;
                    arg2 = arg2 & 63;
                    arg1 = arg1 | arg2;
                    arg2 = arg3 & 192;
                    if (arg2 == i1) { block = 4; continue; }
                case 3:
                    arg2 = arg3 & 255;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg2, i0);
                case 4:
                    arg1 = arg1 << 6;
                    arg2 = arg3 & 63;
                    arg1 = arg1 | arg2;
                    return arg1;
            }
        }
    }

    /** _decodeUTF8_4(IIII)I */
    public static int _decodeUTF8_4(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 & 192;
                    i1 = 128;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = arg2 & 255;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(i0, i2);
                case 2:
                    arg1 = arg1 & 7;
                    arg1 = arg1 << 6;
                    arg2 = arg2 & 63;
                    arg1 = arg1 | arg2;
                    arg2 = arg3 & 192;
                    if (arg2 == i1) { block = 4; continue; }
                case 3:
                    arg2 = arg3 & 255;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg2, i0);
                case 4:
                    arg1 = arg1 << 6;
                    arg2 = arg3 & 63;
                    arg1 = arg1 | arg2;
                    arg2 = arg4 & 192;
                    if (arg2 == i1) { block = 6; continue; }
                case 5:
                    arg2 = arg4 & 255;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg2, arg3);
                case 6:
                    arg1 = arg1 << 6;
                    arg2 = arg4 & 63;
                    arg1 = arg1 | arg2;
                    arg2 = 0x10000;
                    arg1 = arg1 - arg2;
                    return arg1;
            }
        }
    }

    /** _fastParseName()Ljava/lang/String; */
    public static Object _fastParseName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    o1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icLatin1;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    i4 = ((byte[]) o0)[i2];
                    i4 = i4 & 255;
                    i5 = ((int[]) o1)[i4];
                    i6 = 0;
                    o6 = null;
                    i7 = 34;
                    if (i5 != 0) { block = 18; continue; }
                case 1:
                    i5 = i2 + 2;
                    i3 = ((byte[]) o0)[i3];
                    i3 = i3 & 255;
                    i8 = ((int[]) o1)[i3];
                    if (i8 != 0) { block = 15; continue; }
                case 2:
                    i4 = i4 << 8;
                    i3 = i3 | i4;
                    i4 = i2 + 3;
                    i5 = ((byte[]) o0)[i5];
                    i5 = i5 & 255;
                    i8 = ((int[]) o1)[i5];
                    if (i8 != 0) { block = 12; continue; }
                case 3:
                    i3 = i3 << 8;
                    i3 = i3 | i5;
                    i5 = i2 + 4;
                    i4 = ((byte[]) o0)[i4];
                    i4 = i4 & 255;
                    i8 = ((int[]) o1)[i4];
                    if (i8 != 0) { block = 9; continue; }
                case 4:
                    i3 = i3 << 8;
                    i3 = i3 | i4;
                    i2 = i2 + 5;
                    i0 = ((byte[]) o0)[i5];
                    i0 = i0 & 255;
                    i1 = ((int[]) o1)[i0];
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1 = i3;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._parseMediumName(i2, i0);
                    return o0;
                case 6:
                    if (i0 != i7) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = 4;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(i3, i0);
                    return o0;
                case 8:
                    return o6;
                case 9:
                    if (i4 != i7) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i0 = 3;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(i3, i0);
                    return o0;
                case 11:
                    return o6;
                case 12:
                    if (i5 != i7) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i0 = 2;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(i3, i0);
                    return o0;
                case 14:
                    return o6;
                case 15:
                    if (i3 != i7) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i0 = 1;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(i4, i0);
                    return o0;
                case 17:
                    return o6;
                case 18:
                    if (i4 != i7) { block = 20; continue; }
                case 19:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    o0 = "";
                    return o0;
                case 20:
                    return o6;
            }
        }
    }

    /** _finishAposName(III)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishAposName(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    o1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icLatin1;
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i4 = 9;
                    if (i2 < i3) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = arg3;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i4;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 3:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i5 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i2 = ((byte[]) o3)[i2];
                    i2 = i2 & 255;
                    i3 = 39;
                    if (i2 != i3) { block = 13; continue; }
                case 4:
                    if (arg3 <= 0) { block = 8; continue; }
                case 5:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 7; continue; }
                case 6:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, i1);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o0;
                case 7:
                    i1 = arg1 + 1;
                    arg2 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase._padLastQuad(arg2, arg3);
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = i1;
                    block = 10; continue;
                case 8:
                    if (arg1 != 0) { block = 10; continue; }
                case 9:
                    oA1 = "";
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._fieldComplete(oA1);
                    return oA1;
                case 10:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols;
                    oA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) oA2).findName(o0, arg1);
                    if (oA2 != null) { block = 12; continue; }
                case 11:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._addName(o0, arg1, arg3);
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._fieldComplete(oA2);
                    return oA1;
                case 13:
                    i3 = 34;
                    i5 = 4;
                    i6 = 1;
                    if (i2 == i3) { block = 33; continue; }
                case 14:
                    i3 = ((int[]) o1)[i2];
                    if (i3 == 0) { block = 33; continue; }
                case 15:
                    i3 = 92;
                    i7 = 8;
                    if (i2 == i3) { block = 17; continue; }
                case 16:
                    o3 = "name";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i2, o3);
                    block = 19; continue;
                case 17:
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeCharEscape();
                    if (i2 >= 0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i7;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit = i4;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = arg3;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 19:
                    i3 = 127;
                    if (i2 <= i3) { block = 33; continue; }
                case 20:
                    i3 = 0;
                    o3 = null;
                    if (arg3 < i5) { block = 24; continue; }
                case 21:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < arg3) { block = 23; continue; }
                case 22:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, arg3);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o0;
                case 23:
                    arg3 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = arg3;
                    arg2 = i3;
                    arg3 = arg2;
                case 24:
                    i4 = 2048;
                    if (i2 >= i4) { block = 26; continue; }
                case 25:
                    arg2 = arg2 << 8;
                    i3 = i2 >> 6;
                    i3 = i3 | 192;
                    arg2 = arg2 | i3;
                    arg3 = arg3 + 1;
                    block = 32; continue;
                case 26:
                    arg2 = arg2 << 8;
                    i4 = i2 >> 12;
                    i4 = i4 | 224;
                    arg2 = arg2 | i4;
                    arg3 = arg3 + 1;
                    if (arg3 < i5) { block = 30; continue; }
                case 27:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < arg3) { block = 29; continue; }
                case 28:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, arg3);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o0;
                case 29:
                    arg3 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = arg3;
                    arg3 = i3;
                    block = 31; continue;
                case 30:
                    i3 = arg2;
                case 31:
                    arg2 = i3 << 8;
                    i3 = i2 >> 6;
                    i3 = i3 & 63;
                    i3 = i3 | 128;
                    arg2 = arg2 | i3;
                    arg3 = arg3 + i6;
                case 32:
                    i2 = i2 & 63;
                    i2 = i2 | 128;
                case 33:
                    if (arg3 >= i5) { block = 35; continue; }
                case 34:
                    arg3 = arg3 + 1;
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i2;
                    block = 1; continue;
                case 35:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < arg3) { block = 37; continue; }
                case 36:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, arg3);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o0;
                case 37:
                    arg3 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = arg3;
                    arg2 = i2;
                    arg3 = i6;
                    block = 1; continue;
            }
        }
    }

    /** _finishAposString()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishAposString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icUTF8;
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).getBufferWithoutReset();
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o3).getCurrentSegmentSize();
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i5 = i5 + -5;
                case 1:
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i7 = 45;
                    if (i4 < i6) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i7;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i3);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 3:
                    i6 = java.lang.reflect.Array.getLength(o2);
                    i8 = 0;
                    o8 = null;
                    if (i3 < i6) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).finishCurrentSegment();
                    i3 = i8;
                case 5:
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i9 = java.lang.reflect.Array.getLength(o2);
                    i9 = i9 - i3;
                    i9 = i9 + i4;
                    i6 = api.java.lang.Math.min(i6, i9);
                case 6:
                    if (i4 >= i6) { block = 1; continue; }
                case 7:
                    i9 = i4 + 1;
                    i10 = ((byte[]) o1)[i4];
                    i10 = i10 & 255;
                    i11 = ((int[]) o0)[i10];
                    if (i11 == 0) { block = 34; continue; }
                case 8:
                    i12 = 34;
                    if (i10 == i12) { block = 34; continue; }
                case 9:
                    i6 = 1;
                    if (i9 < i5) { block = 15; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).setCurrentLength(i3);
                    i2 = ((int[]) o0)[i10];
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i9 >= i3) { block = 12; continue; }
                case 11:
                    i8 = i6;
                case 12:
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitMultiByte(i10, i2, i8);
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit = i7;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 14:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).getBufferWithoutReset();
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o3).getCurrentSegmentSize();
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    block = 1; continue;
                case 15:
                    if (i11 == i6) { block = 29; continue; }
                case 16:
                    i6 = 2;
                    if (i11 == i6) { block = 28; continue; }
                case 17:
                    i6 = 3;
                    if (i11 == i6) { block = 27; continue; }
                case 18:
                    i6 = 4;
                    if (i11 == i6) { block = 23; continue; }
                case 19:
                    i4 = 32;
                    if (i10 >= i4) { block = 21; continue; }
                case 20:
                    o4 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i10, o4);
                    block = 22; continue;
                case 21:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidChar(i10);
                case 22:
                    i4 = i9;
                    block = 30; continue;
                case 23:
                    o6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i7 = i4 + 2;
                    i9 = ((byte[]) o6)[i9];
                    i11 = i4 + 3;
                    i7 = ((byte[]) o6)[i7];
                    i4 = i4 + 4;
                    i6 = ((byte[]) o6)[i11];
                    i6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeUTF8_4(i10, i9, i7, i6);
                    i7 = i3 + 1;
                    i9 = i6 >> 10;
                    i10 = 55296;
                    i9 = i9 | i10;
                    i9 = (char) i9;
                    ((char[]) o2)[i3] = (char) i9;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i7 < i3) { block = 25; continue; }
                case 24:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).finishCurrentSegment();
                    i3 = i8;
                    block = 26; continue;
                case 25:
                    i3 = i7;
                case 26:
                    i6 = i6 & 1023;
                    i7 = 56320;
                    i10 = i6 | i7;
                    block = 30; continue;
                case 27:
                    o6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i7 = i4 + 2;
                    i9 = ((byte[]) o6)[i9];
                    i4 = i4 + 3;
                    i6 = ((byte[]) o6)[i7];
                    i10 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeUTF8_3(i10, i9, i6);
                    block = 30; continue;
                case 28:
                    o6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = i4 + 2;
                    i6 = ((byte[]) o6)[i9];
                    i10 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeUTF8_2(i10, i6);
                    block = 30; continue;
                case 29:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    i10 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeFastCharEscape();
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                case 30:
                    i6 = java.lang.reflect.Array.getLength(o2);
                    if (i3 < i6) { block = 32; continue; }
                case 31:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).finishCurrentSegment();
                    block = 33; continue;
                case 32:
                    i8 = i3;
                case 33:
                    i3 = i8 + 1;
                    i6 = (char) i10;
                    ((char[]) o2)[i8] = (char) i6;
                    block = 1; continue;
                case 34:
                    i4 = 39;
                    if (i10 != i4) { block = 36; continue; }
                case 35:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i3);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 36:
                    i4 = i3 + 1;
                    i10 = (char) i10;
                    ((char[]) o2)[i3] = (char) i10;
                    i3 = i4;
                    i4 = i9;
                    block = 6; continue;
            }
        }
    }

    /** _finishBOM(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishBOM(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 1;
                    if (i0 >= i1) { block = 11; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i3 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    if (arg1 == i2) { block = 8; continue; }
                case 2:
                    i1 = 2;
                    if (arg1 == i1) { block = 6; continue; }
                case 3:
                    i1 = 3;
                    if (arg1 == i1) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    l1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
                    l3 = 3L;
                    l1 = l1 - l3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed = l1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startDocument(i0);
                    return oA1;
                case 6:
                    i1 = 191;
                    if (i0 == i1) { block = 10; continue; }
                case 7:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o1, o0);
                    block = 10; continue;
                case 8:
                    i1 = 187;
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o1, o0);
                case 10:
                    arg1 = arg1 + 1;
                    block = 0; continue;
                case 11:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
            }
        }
    }

    /** _finishCComment(IZ)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishCComment(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 5; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = 52;
                    block = 4; continue;
                case 3:
                    arg2 = 53;
                case 4:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i1 = 32;
                    i3 = 1;
                    if (i0 >= i1) { block = 12; continue; }
                case 6:
                    arg2 = 10;
                    if (i0 != arg2) { block = 8; continue; }
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    arg2 = arg2 + i3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = arg2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 17; continue;
                case 8:
                    arg2 = 13;
                    if (i0 != arg2) { block = 10; continue; }
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt;
                    arg2 = arg2 + i3;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt = arg2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 17; continue;
                case 10:
                    arg2 = 9;
                    if (i0 == arg2) { block = 17; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                    block = 17; continue;
                case 12:
                    i1 = 42;
                    if (i0 != i1) { block = 14; continue; }
                case 13:
                    arg2 = i3;
                    block = 0; continue;
                case 14:
                    i1 = 47;
                    if (i0 != i1) { block = 17; continue; }
                case 15:
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startAfterComment(arg1);
                    return oA1;
                case 17:
                    arg2 = 0;
                    oA2 = null;
                    block = 0; continue;
            }
        }
    }

    /** _finishCppComment(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishCppComment(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 54;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i1 = 32;
                    if (i0 >= i1) { block = 0; continue; }
                case 3:
                    i1 = 10;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 7; continue;
                case 5:
                    i1 = 13;
                    if (i0 != i1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startAfterComment(arg1);
                    return oA1;
                case 8:
                    i1 = 9;
                    if (i0 == i1) { block = 0; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                    block = 0; continue;
            }
        }
    }

    /** _finishHashComment(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishHashComment(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_YAML_COMMENTS;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 35;
                    o1 = "maybe a (non-standard) comment? (not recognized as one since Feature \'ALLOW_YAML_COMMENTS\' not enabled for parser)";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o1);
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    i0 = 55;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i1 = 32;
                    if (i0 >= i1) { block = 2; continue; }
                case 5:
                    i1 = 10;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 9; continue;
                case 7:
                    i1 = 13;
                    if (i0 != i1) { block = 10; continue; }
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startAfterComment(arg1);
                    return oA1;
                case 10:
                    i1 = 9;
                    if (i0 == i1) { block = 2; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                    block = 2; continue;
            }
        }
    }

    /** _finishRegularString()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishRegularString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icUTF8;
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).getBufferWithoutReset();
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o3).getCurrentSegmentSize();
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i5 = i5 + -5;
                case 1:
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i7 = 40;
                    if (i4 < i6) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i7;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i3);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 3:
                    i6 = java.lang.reflect.Array.getLength(o2);
                    i8 = 0;
                    o8 = null;
                    if (i3 < i6) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).finishCurrentSegment();
                    i3 = i8;
                case 5:
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i9 = java.lang.reflect.Array.getLength(o2);
                    i9 = i9 - i3;
                    i9 = i9 + i4;
                    i6 = api.java.lang.Math.min(i6, i9);
                case 6:
                    if (i4 >= i6) { block = 1; continue; }
                case 7:
                    i9 = i4 + 1;
                    i10 = ((byte[]) o1)[i4];
                    i10 = i10 & 255;
                    i11 = ((int[]) o0)[i10];
                    if (i11 == 0) { block = 35; continue; }
                case 8:
                    i6 = 34;
                    if (i10 != i6) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i3);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 10:
                    i6 = 1;
                    if (i9 < i5) { block = 16; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).setCurrentLength(i3);
                    i2 = ((int[]) o0)[i10];
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i9 >= i3) { block = 13; continue; }
                case 12:
                    i8 = i6;
                case 13:
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitMultiByte(i10, i2, i8);
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit = i7;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 15:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).getBufferWithoutReset();
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o3).getCurrentSegmentSize();
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    block = 1; continue;
                case 16:
                    if (i11 == i6) { block = 30; continue; }
                case 17:
                    i6 = 2;
                    if (i11 == i6) { block = 29; continue; }
                case 18:
                    i6 = 3;
                    if (i11 == i6) { block = 28; continue; }
                case 19:
                    i6 = 4;
                    if (i11 == i6) { block = 24; continue; }
                case 20:
                    i4 = 32;
                    if (i10 >= i4) { block = 22; continue; }
                case 21:
                    o4 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i10, o4);
                    block = 23; continue;
                case 22:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidChar(i10);
                case 23:
                    i4 = i9;
                    block = 31; continue;
                case 24:
                    o6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i7 = i4 + 2;
                    i9 = ((byte[]) o6)[i9];
                    i11 = i4 + 3;
                    i7 = ((byte[]) o6)[i7];
                    i4 = i4 + 4;
                    i6 = ((byte[]) o6)[i11];
                    i6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeUTF8_4(i10, i9, i7, i6);
                    i7 = i3 + 1;
                    i9 = i6 >> 10;
                    i10 = 55296;
                    i9 = i9 | i10;
                    i9 = (char) i9;
                    ((char[]) o2)[i3] = (char) i9;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i7 < i3) { block = 26; continue; }
                case 25:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).finishCurrentSegment();
                    i3 = i8;
                    block = 27; continue;
                case 26:
                    i3 = i7;
                case 27:
                    i6 = i6 & 1023;
                    i7 = 56320;
                    i10 = i6 | i7;
                    block = 31; continue;
                case 28:
                    o6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i7 = i4 + 2;
                    i9 = ((byte[]) o6)[i9];
                    i4 = i4 + 3;
                    i6 = ((byte[]) o6)[i7];
                    i10 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeUTF8_3(i10, i9, i6);
                    block = 31; continue;
                case 29:
                    o6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = i4 + 2;
                    i6 = ((byte[]) o6)[i9];
                    i10 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeUTF8_2(i10, i6);
                    block = 31; continue;
                case 30:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    i10 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeFastCharEscape();
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                case 31:
                    i6 = java.lang.reflect.Array.getLength(o2);
                    if (i3 < i6) { block = 33; continue; }
                case 32:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).finishCurrentSegment();
                    block = 34; continue;
                case 33:
                    i8 = i3;
                case 34:
                    i3 = i8 + 1;
                    i6 = (char) i10;
                    ((char[]) o2)[i8] = (char) i6;
                    block = 1; continue;
                case 35:
                    i4 = i3 + 1;
                    i10 = (char) i10;
                    ((char[]) o2)[i3] = (char) i10;
                    i3 = i4;
                    i4 = i9;
                    block = 6; continue;
            }
        }
    }

    /** _finishUnquotedName(III)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishUnquotedName(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    o1 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeUtf8JsNames();
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = arg3;
                    arg1 = 10;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 3:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i3 = ((byte[]) o3)[i2];
                    i3 = i3 & 255;
                    i4 = ((int[]) o1)[i3];
                    if (i4 == 0) { block = 11; continue; }
                case 4:
                    if (arg3 <= 0) { block = 8; continue; }
                case 5:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 7; continue; }
                case 6:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, i1);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o0;
                case 7:
                    i1 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = i1;
                case 8:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols;
                    oA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) oA2).findName(o0, arg1);
                    if (oA2 != null) { block = 10; continue; }
                case 9:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._addName(o0, arg1, arg3);
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._fieldComplete(oA2);
                    return oA1;
                case 11:
                    i2 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i2 = 4;
                    if (arg3 >= i2) { block = 13; continue; }
                case 12:
                    arg3 = arg3 + 1;
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i3;
                    block = 1; continue;
                case 13:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < arg3) { block = 15; continue; }
                case 14:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, arg3);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o0;
                case 15:
                    arg3 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = 1;
                    arg2 = i3;
                    i5 = arg3;
                    arg3 = arg1;
                    arg1 = i5;
                    block = 1; continue;
            }
        }
    }

    /** _handleOddName(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _handleOddName(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 35;
                    i1 = 4;
                    i2 = 0;
                    o2 = null;
                    if (arg1 == i0) { block = 9; continue; }
                case 1:
                    i0 = 39;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 47;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 93;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeArrayScope();
                    return oA1;
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i1);
                    return oA1;
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposName(i2, i2, i2);
                    return oA1;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i3 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_YAML_COMMENTS;
                    i0 = i0 & i3;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i1);
                    return oA1;
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_UNQUOTED_NAMES;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    i0 = (char) arg1;
                    o1 = "was expecting double-quote to start field name";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o1);
                case 13:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeUtf8JsNames();
                    i0 = ((int[]) o0)[arg1];
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                case 15:
                    i0 = 1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishUnquotedName(i2, arg1, i0);
                    return oA1;
            }
        }
    }

    /** _parseEscapedName(III)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseEscapedName(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null, oA2 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    o1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icLatin1;
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i4 = 7;
                    if (i2 < i3) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = arg3;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i4;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 3:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i5 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i2 = ((byte[]) o3)[i2];
                    i2 = i2 & 255;
                    i3 = ((int[]) o1)[i2];
                    i5 = 4;
                    i6 = 1;
                    if (i3 != 0) { block = 10; continue; }
                case 4:
                    if (arg3 >= i5) { block = 6; continue; }
                case 5:
                    arg3 = arg3 + 1;
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i2;
                    block = 1; continue;
                case 6:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < arg3) { block = 8; continue; }
                case 7:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    oA3 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, arg3);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = oA3;
                    o0 = oA3;
                case 8:
                    arg3 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                case 9:
                    arg1 = arg3;
                    arg2 = i2;
                    arg3 = i6;
                    block = 1; continue;
                case 10:
                    i3 = 34;
                    if (i2 != i3) { block = 20; continue; }
                case 11:
                    if (arg3 <= 0) { block = 15; continue; }
                case 12:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i1) { block = 14; continue; }
                case 13:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, i1);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o0;
                case 14:
                    i1 = arg1 + 1;
                    arg2 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase._padLastQuad(arg2, arg3);
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = i1;
                    block = 17; continue;
                case 15:
                    if (arg1 != 0) { block = 17; continue; }
                case 16:
                    oA1 = "";
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._fieldComplete(oA1);
                    return oA1;
                case 17:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols;
                    oA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) oA2).findName(o0, arg1);
                    if (oA2 != null) { block = 19; continue; }
                case 18:
                    oA2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._addName(o0, arg1, arg3);
                case 19:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._fieldComplete(oA2);
                    return oA1;
                case 20:
                    i3 = 92;
                    i7 = 8;
                    if (i2 == i3) { block = 22; continue; }
                case 21:
                    o3 = "name";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i2, o3);
                    block = 24; continue;
                case 22:
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeCharEscape();
                    if (i2 >= 0) { block = 24; continue; }
                case 23:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i7;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit = i4;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes = arg3;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 24:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i3) { block = 26; continue; }
                case 25:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o0, i3);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o0;
                case 26:
                    i3 = 127;
                    if (i2 <= i3) { block = 36; continue; }
                case 27:
                    i3 = 0;
                    o3 = null;
                    if (arg3 < i5) { block = 29; continue; }
                case 28:
                    arg3 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = arg3;
                    arg2 = i3;
                    arg3 = arg2;
                case 29:
                    i4 = 2048;
                    if (i2 >= i4) { block = 31; continue; }
                case 30:
                    arg2 = arg2 << 8;
                    i3 = i2 >> 6;
                    i3 = i3 | 192;
                    arg2 = arg2 | i3;
                    arg3 = arg3 + 1;
                    block = 35; continue;
                case 31:
                    arg2 = arg2 << 8;
                    i4 = i2 >> 12;
                    i4 = i4 | 224;
                    arg2 = arg2 | i4;
                    arg3 = arg3 + 1;
                    if (arg3 < i5) { block = 33; continue; }
                case 32:
                    arg3 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = arg3;
                    arg3 = i3;
                    block = 34; continue;
                case 33:
                    i3 = arg2;
                case 34:
                    arg2 = i3 << 8;
                    i3 = i2 >> 6;
                    i3 = i3 & 63;
                    i3 = i3 | 128;
                    arg2 = arg2 | i3;
                    arg3 = arg3 + i6;
                case 35:
                    i2 = i2 & 63;
                    i2 = i2 | 128;
                case 36:
                    if (arg3 >= i5) { block = 38; continue; }
                case 37:
                    block = 5; continue;
                case 38:
                    arg3 = arg1 + 1;
                    ((int[]) o0)[arg1] = arg2;
                    block = 9; continue;
            }
        }
    }

    /** _parseMediumName(II)Ljava/lang/String; */
    public static Object _parseMediumName(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    o1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icLatin1;
                    i2 = arg1 + 1;
                    i3 = ((byte[]) o0)[arg1];
                    i3 = i3 & 255;
                    i4 = ((int[]) o1)[i3];
                    i5 = 0;
                    o5 = null;
                    i6 = 34;
                    if (i4 != 0) { block = 14; continue; }
                case 1:
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i3;
                    i3 = arg1 + 2;
                    i2 = ((byte[]) o0)[i2];
                    i2 = i2 & 255;
                    i4 = ((int[]) o1)[i2];
                    if (i4 != 0) { block = 11; continue; }
                case 2:
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i2;
                    i2 = arg1 + 3;
                    i3 = ((byte[]) o0)[i3];
                    i3 = i3 & 255;
                    i4 = ((int[]) o1)[i3];
                    if (i4 != 0) { block = 8; continue; }
                case 3:
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i3;
                    i3 = 4;
                    arg1 = arg1 + i3;
                    i0 = ((byte[]) o0)[i2];
                    i0 = i0 & 255;
                    i1 = ((int[]) o1)[i0];
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._parseMediumName2(arg1, i0, arg2);
                    return oA1;
                case 5:
                    if (i0 != i6) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(arg1, arg2, i3);
                    return oA1;
                case 7:
                    return o5;
                case 8:
                    if (i3 != i6) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1;
                    i0 = 3;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(arg1, arg2, i0);
                    return oA1;
                case 10:
                    return o5;
                case 11:
                    if (i2 != i6) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1;
                    i0 = 2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(arg1, arg2, i0);
                    return oA1;
                case 13:
                    return o5;
                case 14:
                    if (i3 != i6) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1;
                    i0 = 1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(arg1, arg2, i0);
                    return oA1;
                case 16:
                    return o5;
            }
        }
    }

    /** _parseMediumName2(III)Ljava/lang/String; */
    public static Object _parseMediumName2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    o1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icLatin1;
                    i2 = arg1 + 1;
                    i3 = ((byte[]) o0)[arg1];
                    i3 = i3 & 255;
                    i4 = ((int[]) o1)[i3];
                    i5 = 0;
                    o5 = null;
                    i6 = 34;
                    if (i4 == 0) { block = 4; continue; }
                case 1:
                    if (i3 != i6) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1;
                    i0 = 1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(arg1, arg3, arg2, i0);
                    return oA1;
                case 3:
                    return o5;
                case 4:
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i3;
                    i3 = arg1 + 2;
                    i2 = ((byte[]) o0)[i2];
                    i2 = i2 & 255;
                    i4 = ((int[]) o1)[i2];
                    if (i4 == 0) { block = 8; continue; }
                case 5:
                    if (i2 != i6) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1;
                    i0 = 2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(arg1, arg3, arg2, i0);
                    return oA1;
                case 7:
                    return o5;
                case 8:
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i2;
                    i2 = arg1 + 3;
                    i3 = ((byte[]) o0)[i3];
                    i3 = i3 & 255;
                    i1 = ((int[]) o1)[i3];
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    if (i3 != i6) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1;
                    i0 = 3;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(arg1, arg3, arg2, i0);
                    return oA1;
                case 11:
                    return o5;
                case 12:
                    arg2 = arg2 << 8;
                    arg2 = arg2 | i3;
                    i1 = 4;
                    arg1 = arg1 + i1;
                    i0 = ((byte[]) o0)[i2];
                    i0 = i0 & 255;
                    if (i0 != i6) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._findName(arg1, arg3, arg2, i1);
                    return oA1;
                case 14:
                    return o5;
            }
        }
    }

    /** _skipWS(I)I */
    public static int _skipWS(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 == i0) { block = 7; continue; }
                case 1:
                    i1 = 10;
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    arg1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = arg1;
                    block = 7; continue;
                case 3:
                    i1 = 13;
                    if (arg1 != i1) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt;
                    arg1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = arg1;
                    block = 7; continue;
                case 5:
                    i1 = 9;
                    if (arg1 == i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(arg1);
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i1) { block = 9; continue; }
                case 8:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg1 = ((byte[]) o1)[arg1];
                    arg1 = arg1 & 255;
                    if (arg1 <= i0) { block = 0; continue; }
                case 10:
                    return arg1;
            }
        }
    }

    /** _startAfterComment(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startAfterComment(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i1 = 4;
                    if (arg1 == i1) { block = 11; continue; }
                case 3:
                    i1 = 5;
                    if (arg1 == i1) { block = 10; continue; }
                case 4:
                    switch (arg1) {
                        case 12: block = 9; continue;
                        case 13: block = 8; continue;
                        case 14: block = 7; continue;
                        case 15: block = 6; continue;
                    }
                case 5:
                    api.com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValueAfterComma(i0);
                    return oA1;
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValueExpectColon(i0);
                    return oA1;
                case 8:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValueExpectComma(i0);
                    return oA1;
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValue(i0);
                    return oA1;
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFieldNameAfterComma(i0);
                    return oA1;
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFieldName(i0);
                    return oA1;
            }
        }
    }

    /** _startDocument(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startDocument(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 255;
                    i0 = 239;
                    i1 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishBOM(i1);
                    return oA1;
                case 3:
                    i0 = 32;
                    if (arg1 > i0) { block = 18; continue; }
                case 4:
                    if (arg1 == i0) { block = 11; continue; }
                case 5:
                    i0 = 10;
                    if (arg1 != i0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    arg1 = arg1 + i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = arg1;
                    block = 11; continue;
                case 7:
                    i0 = 13;
                    if (arg1 != i0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt;
                    arg1 = arg1 + i1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = arg1;
                    block = 11; continue;
                case 9:
                    i0 = 9;
                    if (arg1 == i0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(arg1);
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 17; continue; }
                case 12:
                    arg1 = 3;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._closed;
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._endOfInput;
                    if (arg1 == 0) { block = 16; continue; }
                case 15:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._eofAsNextToken();
                    return oA1;
                case 16:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return oA1;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg1 = ((byte[]) o0)[arg1];
                    arg1 = arg1 & 255;
                    block = 3; continue;
                case 18:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValue(arg1);
                    return oA1;
            }
        }
    }

    /** _startFieldName(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startFieldName(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 > i0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(arg1);
                    if (arg1 > 0) { block = 3; continue; }
                case 2:
                    arg1 = 4;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 3:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._updateTokenLocation();
                    i0 = 34;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 125;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeObjectScope();
                    return oA1;
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._handleOddName(arg1);
                    return oA1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = arg1 + 13;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 > i0) { block = 10; continue; }
                case 8:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._fastParseName();
                    if (oA1 == null) { block = 10; continue; }
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._fieldComplete(oA1);
                    return oA1;
                case 10:
                    arg1 = 0;
                    oA1 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._parseEscapedName(arg1, arg1, arg1);
                    return oA1;
            }
        }
    }

    /** _startFieldNameAfterComma(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startFieldNameAfterComma(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 5;
                    i1 = 32;
                    if (arg1 > i1) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(arg1);
                    if (arg1 > 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 3:
                    i2 = 44;
                    i3 = 125;
                    if (arg1 == i2) { block = 11; continue; }
                case 4:
                    if (arg1 != i3) { block = 6; continue; }
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeObjectScope();
                    return oA1;
                case 6:
                    i2 = 35;
                    if (arg1 != i2) { block = 8; continue; }
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i0);
                    return oA1;
                case 8:
                    i2 = 47;
                    if (arg1 != i2) { block = 10; continue; }
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i0);
                    return oA1;
                case 10:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "was expecting comma to separate ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o2).typeDesc();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = " entries";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 4;
                    if (arg1 < i0) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i0 = ((byte[]) o0)[arg1];
                    arg1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    if (i0 > i1) { block = 16; continue; }
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(i0);
                    if (i0 > 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._updateTokenLocation();
                    arg1 = 34;
                    if (i0 == arg1) { block = 21; continue; }
                case 17:
                    if (i0 != i3) { block = 20; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_TRAILING_COMMA;
                    arg1 = arg1 & i1;
                    if (arg1 == 0) { block = 20; continue; }
                case 19:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeObjectScope();
                    return oA1;
                case 20:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._handleOddName(i0);
                    return oA1;
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = arg1 + 13;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 > i0) { block = 24; continue; }
                case 22:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._fastParseName();
                    if (oA1 == null) { block = 24; continue; }
                case 23:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._fieldComplete(oA1);
                    return oA1;
                case 24:
                    arg1 = 0;
                    oA1 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._parseEscapedName(arg1, arg1, arg1);
                    return oA1;
            }
        }
    }

    /** _startSlashComment(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startSlashComment(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_JAVA_COMMENTS;
                    i0 = i0 & i1;
                    i1 = 47;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "maybe a (non-standard) comment? (not recognized as one since Feature \'ALLOW_COMMENTS\' not enabled for parser)";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i1, o0);
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i2) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg1;
                    arg1 = 51;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 4:
                    o2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i3 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o2)[i0];
                    i2 = 42;
                    if (i0 != i2) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishCComment(arg1, i0);
                    return oA1;
                case 6:
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishCppComment(arg1);
                    return oA1;
                case 8:
                    arg1 = i0 & 255;
                    o0 = "was expecting either \'*\' or \'/\' for a comment";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** _startValue(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startValue(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    i1 = 12;
                    if (arg1 > i0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(arg1);
                    if (arg1 > 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i1;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 3:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._updateTokenLocation();
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).expectComma();
                    i0 = 34;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startString();
                    return oA1;
                case 5:
                    i0 = 35;
                    if (arg1 == i0) { block = 29; continue; }
                case 6:
                    i0 = 91;
                    if (arg1 == i0) { block = 28; continue; }
                case 7:
                    i0 = 93;
                    if (arg1 == i0) { block = 27; continue; }
                case 8:
                    i0 = 102;
                    if (arg1 == i0) { block = 26; continue; }
                case 9:
                    i0 = 110;
                    if (arg1 == i0) { block = 25; continue; }
                case 10:
                    i0 = 116;
                    if (arg1 == i0) { block = 24; continue; }
                case 11:
                    i0 = 123;
                    if (arg1 == i0) { block = 23; continue; }
                case 12:
                    i0 = 125;
                    if (arg1 == i0) { block = 22; continue; }
                case 13:
                    switch (arg1) {
                        case 45: block = 21; continue;
                        case 46: block = 18; continue;
                        case 47: block = 17; continue;
                        case 48: block = 16; continue;
                        case 49: block = 15; continue;
                        case 50: block = 15; continue;
                        case 51: block = 15; continue;
                        case 52: block = 15; continue;
                        case 53: block = 15; continue;
                        case 54: block = 15; continue;
                        case 55: block = 15; continue;
                        case 56: block = 15; continue;
                        case 57: block = 15; continue;
                    }
                case 14:
                    block = 20; continue;
                case 15:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startPositiveNumber(arg1);
                    return oA1;
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNumberLeadingZero();
                    return oA1;
                case 17:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i1);
                    return oA1;
                case 18:
                    o0 = api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o0).mappedFeature();
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).isEnabled(o0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloatThatStartsWithPeriod();
                    return oA1;
                case 20:
                    i0 = 0;
                    o0 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startUnexpectedValue(i0, arg1);
                    return oA1;
                case 21:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNegativeNumber();
                    return oA1;
                case 22:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeObjectScope();
                    return oA1;
                case 23:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._startObjectScope();
                    return oA1;
                case 24:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startTrueToken();
                    return oA1;
                case 25:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNullToken();
                    return oA1;
                case 26:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFalseToken();
                    return oA1;
                case 27:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeArrayScope();
                    return oA1;
                case 28:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._startArrayScope();
                    return oA1;
                case 29:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i1);
                    return oA1;
            }
        }
    }

    /** _startValueAfterComma(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startValueAfterComma(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    i1 = 15;
                    if (arg1 > i0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(arg1);
                    if (arg1 > 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i1;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 3:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._updateTokenLocation();
                    i0 = 34;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startString();
                    return oA1;
                case 5:
                    i0 = 35;
                    if (arg1 == i0) { block = 30; continue; }
                case 6:
                    i0 = 45;
                    if (arg1 == i0) { block = 29; continue; }
                case 7:
                    i0 = 91;
                    if (arg1 == i0) { block = 28; continue; }
                case 8:
                    i0 = 93;
                    if (arg1 == i0) { block = 25; continue; }
                case 9:
                    i0 = 102;
                    if (arg1 == i0) { block = 24; continue; }
                case 10:
                    i0 = 110;
                    if (arg1 == i0) { block = 23; continue; }
                case 11:
                    i0 = 116;
                    if (arg1 == i0) { block = 22; continue; }
                case 12:
                    i0 = 123;
                    if (arg1 == i0) { block = 21; continue; }
                case 13:
                    i0 = 125;
                    if (arg1 == i0) { block = 19; continue; }
                case 14:
                    switch (arg1) {
                        case 47: block = 18; continue;
                        case 48: block = 17; continue;
                        case 49: block = 16; continue;
                        case 50: block = 16; continue;
                        case 51: block = 16; continue;
                        case 52: block = 16; continue;
                        case 53: block = 16; continue;
                        case 54: block = 16; continue;
                        case 55: block = 16; continue;
                        case 56: block = 16; continue;
                        case 57: block = 16; continue;
                    }
                case 15:
                    block = 27; continue;
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startPositiveNumber(arg1);
                    return oA1;
                case 17:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNumberLeadingZero();
                    return oA1;
                case 18:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i1);
                    return oA1;
                case 19:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_TRAILING_COMMA;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 27; continue; }
                case 20:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeObjectScope();
                    return oA1;
                case 21:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._startObjectScope();
                    return oA1;
                case 22:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startTrueToken();
                    return oA1;
                case 23:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNullToken();
                    return oA1;
                case 24:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFalseToken();
                    return oA1;
                case 25:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_TRAILING_COMMA;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeArrayScope();
                    return oA1;
                case 27:
                    i0 = 1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startUnexpectedValue(i0, arg1);
                    return oA1;
                case 28:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._startArrayScope();
                    return oA1;
                case 29:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNegativeNumber();
                    return oA1;
                case 30:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i1);
                    return oA1;
            }
        }
    }

    /** _startValueExpectColon(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startValueExpectColon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 14;
                    i1 = 32;
                    if (arg1 > i1) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(arg1);
                    if (arg1 > 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 3:
                    i2 = 58;
                    i3 = 35;
                    if (arg1 == i2) { block = 9; continue; }
                case 4:
                    i2 = 47;
                    if (arg1 != i2) { block = 6; continue; }
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i0);
                    return oA1;
                case 6:
                    if (arg1 != i3) { block = 8; continue; }
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i0);
                    return oA1;
                case 8:
                    o0 = "was expecting a colon to separate field name and value";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 12;
                    if (arg1 < i0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i0 = ((byte[]) o0)[arg1];
                    arg1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    if (i0 > i1) { block = 14; continue; }
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(i0);
                    if (i0 > 0) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._updateTokenLocation();
                    arg1 = 34;
                    if (i0 != arg1) { block = 16; continue; }
                case 15:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startString();
                    return oA1;
                case 16:
                    if (i0 == i3) { block = 34; continue; }
                case 17:
                    arg1 = 45;
                    if (i0 == arg1) { block = 33; continue; }
                case 18:
                    arg1 = 91;
                    if (i0 == arg1) { block = 32; continue; }
                case 19:
                    arg1 = 102;
                    if (i0 == arg1) { block = 31; continue; }
                case 20:
                    arg1 = 110;
                    if (i0 == arg1) { block = 30; continue; }
                case 21:
                    arg1 = 116;
                    if (i0 == arg1) { block = 29; continue; }
                case 22:
                    arg1 = 123;
                    if (i0 == arg1) { block = 28; continue; }
                case 23:
                    switch (i0) {
                        case 47: block = 27; continue;
                        case 48: block = 26; continue;
                        case 49: block = 25; continue;
                        case 50: block = 25; continue;
                        case 51: block = 25; continue;
                        case 52: block = 25; continue;
                        case 53: block = 25; continue;
                        case 54: block = 25; continue;
                        case 55: block = 25; continue;
                        case 56: block = 25; continue;
                        case 57: block = 25; continue;
                    }
                case 24:
                    arg1 = 0;
                    oA1 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startUnexpectedValue(arg1, i0);
                    return oA1;
                case 25:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startPositiveNumber(i0);
                    return oA1;
                case 26:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNumberLeadingZero();
                    return oA1;
                case 27:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i2);
                    return oA1;
                case 28:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._startObjectScope();
                    return oA1;
                case 29:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startTrueToken();
                    return oA1;
                case 30:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNullToken();
                    return oA1;
                case 31:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFalseToken();
                    return oA1;
                case 32:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._startArrayScope();
                    return oA1;
                case 33:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNegativeNumber();
                    return oA1;
                case 34:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i2);
                    return oA1;
            }
        }
    }

    /** _startValueExpectComma(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startValueExpectComma(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 13;
                    i1 = 32;
                    if (arg1 > i1) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(arg1);
                    if (arg1 > 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 3:
                    i2 = 44;
                    i3 = 35;
                    i4 = 125;
                    i5 = 93;
                    if (arg1 == i2) { block = 13; continue; }
                case 4:
                    if (arg1 != i5) { block = 6; continue; }
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeArrayScope();
                    return oA1;
                case 6:
                    if (arg1 != i4) { block = 8; continue; }
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeObjectScope();
                    return oA1;
                case 8:
                    i2 = 47;
                    if (arg1 != i2) { block = 10; continue; }
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i0);
                    return oA1;
                case 10:
                    if (arg1 != i3) { block = 12; continue; }
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i0);
                    return oA1;
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "was expecting comma to separate ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o2).typeDesc();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = " entries";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                case 13:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).expectComma();
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 15;
                    if (arg1 < i0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i0 = ((byte[]) o0)[arg1];
                    i6 = 1;
                    arg1 = arg1 + i6;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    if (i0 > i1) { block = 18; continue; }
                case 16:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._skipWS(i0);
                    if (i0 > 0) { block = 18; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return oA1;
                case 18:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._updateTokenLocation();
                    arg1 = 34;
                    if (i0 != arg1) { block = 20; continue; }
                case 19:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startString();
                    return oA1;
                case 20:
                    if (i0 == i3) { block = 45; continue; }
                case 21:
                    arg1 = 45;
                    if (i0 == arg1) { block = 44; continue; }
                case 22:
                    arg1 = 91;
                    if (i0 == arg1) { block = 43; continue; }
                case 23:
                    if (i0 == i5) { block = 40; continue; }
                case 24:
                    arg1 = 102;
                    if (i0 == arg1) { block = 39; continue; }
                case 25:
                    arg1 = 110;
                    if (i0 == arg1) { block = 38; continue; }
                case 26:
                    arg1 = 116;
                    if (i0 == arg1) { block = 37; continue; }
                case 27:
                    arg1 = 123;
                    if (i0 == arg1) { block = 36; continue; }
                case 28:
                    if (i0 == i4) { block = 34; continue; }
                case 29:
                    switch (i0) {
                        case 47: block = 33; continue;
                        case 48: block = 32; continue;
                        case 49: block = 31; continue;
                        case 50: block = 31; continue;
                        case 51: block = 31; continue;
                        case 52: block = 31; continue;
                        case 53: block = 31; continue;
                        case 54: block = 31; continue;
                        case 55: block = 31; continue;
                        case 56: block = 31; continue;
                        case 57: block = 31; continue;
                    }
                case 30:
                    block = 42; continue;
                case 31:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startPositiveNumber(i0);
                    return oA1;
                case 32:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNumberLeadingZero();
                    return oA1;
                case 33:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i2);
                    return oA1;
                case 34:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_TRAILING_COMMA;
                    arg1 = arg1 & i1;
                    if (arg1 == 0) { block = 42; continue; }
                case 35:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeObjectScope();
                    return oA1;
                case 36:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._startObjectScope();
                    return oA1;
                case 37:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startTrueToken();
                    return oA1;
                case 38:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNullToken();
                    return oA1;
                case 39:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFalseToken();
                    return oA1;
                case 40:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_TRAILING_COMMA;
                    arg1 = arg1 & i1;
                    if (arg1 == 0) { block = 42; continue; }
                case 41:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._closeArrayScope();
                    return oA1;
                case 42:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startUnexpectedValue(i6, i0);
                    return oA1;
                case 43:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._startArrayScope();
                    return oA1;
                case 44:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startNegativeNumber();
                    return oA1;
                case 45:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i2);
                    return oA1;
            }
        }
    }

    /** _decodeEscaped()C */
    public static int _decodeEscaped(Object self) throws Throwable {
        int i0 = 0;
        api.com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
        i0 = 32;
        return i0;
    }

    /** _finishErrorToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishErrorToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 >= i1) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o1)[i0];
                    i0 = (char) i0;
                    i1 = api.java.lang.Character.isJavaIdentifierPart(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).append(i0);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).size();
                    i1 = 256;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    block = 0; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._reportErrorToken(o0);
                    return o0;
                case 5:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
            }
        }
    }

    /** _finishErrorTokenWithEOF()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishErrorTokenWithEOF(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
        o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
        o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._reportErrorToken(o0);
        return o0;
    }

    /** _finishFieldWithEscape()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishFieldWithEscape(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quoted32;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quotedDigits;
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitEscaped(i0, i1);
                    i1 = 8;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i1;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return o0;
                case 2:
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i2 < i4) { block = 4; continue; }
                case 3:
                    i2 = 32;
                    o2 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o3, i2);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = o2;
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    i3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes;
                    i4 = 127;
                    i5 = 4;
                    i6 = 1;
                    if (i0 <= i4) { block = 15; continue; }
                case 5:
                    i4 = 0;
                    o4 = null;
                    if (i3 < i5) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    i7 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    i8 = i7 + 1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength = i8;
                    ((int[]) o3)[i7] = i2;
                    i2 = i4;
                    i3 = i2;
                case 7:
                    i7 = 2048;
                    if (i0 >= i7) { block = 10; continue; }
                case 8:
                    i2 = i2 << i1;
                    i4 = i0 >> 6;
                    i4 = i4 | 192;
                case 9:
                    i2 = i2 | i4;
                    i3 = i3 + i6;
                    block = 14; continue;
                case 10:
                    i2 = i2 << i1;
                    i7 = i0 >> 12;
                    i7 = i7 | 224;
                    i2 = i2 | i7;
                    i3 = i3 + i6;
                    if (i3 < i5) { block = 12; continue; }
                case 11:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    i7 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    i8 = i7 + 1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength = i8;
                    ((int[]) o3)[i7] = i2;
                    i3 = i4;
                    block = 13; continue;
                case 12:
                    i4 = i2;
                case 13:
                    i2 = i4 << 8;
                    i4 = i0 >> 6;
                    i4 = i4 & 63;
                    i4 = i4 | 128;
                    block = 9; continue;
                case 14:
                    i0 = i0 & 63;
                    i0 = i0 | 128;
                case 15:
                    if (i3 >= i5) { block = 17; continue; }
                case 16:
                    i6 = i6 + i3;
                    i1 = i2 << 8;
                    i0 = i0 | i1;
                    block = 18; continue;
                case 17:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength = i4;
                    ((int[]) o1)[i3] = i2;
                case 18:
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit;
                    i2 = 9;
                    if (i1 != i2) { block = 20; continue; }
                case 19:
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposName(i1, i0, i6);
                    return o0;
                case 20:
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._parseEscapedName(i1, i0, i6);
                    return o0;
            }
        }
    }

    /** _finishFloatExponent(ZI)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishFloatExponent(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    arg1 = 32;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    i0 = 45;
                    if (arg2 == i0) { block = 3; continue; }
                case 2:
                    i0 = 43;
                    if (arg2 != i0) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg2 = (char) arg2;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append(arg2);
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg2 < i0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    arg1 = 0;
                    oA1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return oA1;
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i0 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    arg2 = ((byte[]) oA1)[arg2];
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).getBufferWithoutReset();
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getCurrentSegmentSize();
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength;
                case 7:
                    i2 = 48;
                    if (arg2 < i2) { block = 14; continue; }
                case 8:
                    i2 = 57;
                    if (arg2 > i2) { block = 14; continue; }
                case 9:
                    i1 = i1 + 1;
                    i2 = java.lang.reflect.Array.getLength(oA1);
                    if (i0 < i2) { block = 11; continue; }
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).expandCurrentSegment();
                case 11:
                    i2 = i0 + 1;
                    arg2 = (char) arg2;
                    ((char[]) oA1)[i0] = (char) arg2;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg2 < i0) { block = 13; continue; }
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).setCurrentLength(i2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return oA1;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i3 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    arg2 = ((byte[]) o0)[arg2];
                    i0 = i2;
                    block = 7; continue;
                case 14:
                    arg1 = arg2 & 255;
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    oA2 = "Exponent indicator not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(arg1, oA2);
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = arg1 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).setCurrentLength(i0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(oA1);
                    return oA1;
            }
        }
    }

    /** _finishFloatFraction()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishFloatFraction(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._fractLength;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).getBufferWithoutReset();
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).getCurrentSegmentSize();
                case 1:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i3 = ((byte[]) o3)[i4];
                    i4 = 48;
                    if (i3 < i4) { block = 8; continue; }
                case 2:
                    i4 = 57;
                    if (i3 > i4) { block = 8; continue; }
                case 3:
                    i0 = i0 + 1;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    if (i2 < i4) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).expandCurrentSegment();
                case 5:
                    i4 = i2 + 1;
                    i3 = (char) i3;
                    ((char[]) o1)[i2] = (char) i3;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).setCurrentLength(i4);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._fractLength = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return o0;
                case 7:
                    i2 = i4;
                    block = 1; continue;
                case 8:
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o1 = "Decimal point not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i3, o1);
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._fractLength = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i2);
                    i0 = 101;
                    i1 = 0;
                    o1 = null;
                    i4 = 1;
                    if (i3 == i0) { block = 14; continue; }
                case 11:
                    i0 = 69;
                    if (i3 != i0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 - i4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i1;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i2 = (char) i3;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append(i2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i1;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 16; continue; }
                case 15:
                    i0 = 31;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return o0;
                case 16:
                    i1 = 32;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i1;
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishFloatExponent(i4, i0);
                    return o0;
            }
        }
    }

    /** _finishKeywordToken(Ljava/lang/String;ILcom/fasterxml/jackson/core/JsonToken;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishKeywordToken(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i2) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg2;
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
                    return arg1;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((byte[]) o2)[i1];
                    if (arg2 != i0) { block = 8; continue; }
                case 4:
                    i0 = 48;
                    if (i1 < i0) { block = 7; continue; }
                case 5:
                    i0 = 93;
                    if (i1 == i0) { block = 7; continue; }
                case 6:
                    i0 = 125;
                    if (i1 != i0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(arg3);
                    return arg1;
                case 8:
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (i1 == i2) { block = 10; continue; }
                case 9:
                    iA3 = 50;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = iA3;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg3).resetWithCopy$2(arg1, i0, arg2);
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishErrorToken();
                    return arg1;
                case 10:
                    arg2 = arg2 + 1;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    block = 1; continue;
            }
        }
    }

    /** _finishKeywordTokenWithEOF(Ljava/lang/String;ILcom/fasterxml/jackson/core/JsonToken;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishKeywordTokenWithEOF(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg3;
                    return arg3;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg3).resetWithCopy$2(arg1, i0, arg2);
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishErrorTokenWithEOF();
                    return arg1;
            }
        }
    }

    /** _finishNonStdToken(II)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishNonStdToken(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._nonStdToken(arg1);
                    i1 = ((api.java.lang.String) o0).length();
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._nonStdTokenType = arg1;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32 = arg2;
                    arg1 = 19;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 3:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = ((byte[]) o3)[i2];
                    if (arg2 != i1) { block = 8; continue; }
                case 4:
                    i1 = 48;
                    if (i2 < i1) { block = 7; continue; }
                case 5:
                    i1 = 93;
                    if (i2 == i1) { block = 7; continue; }
                case 6:
                    i1 = 125;
                    if (i2 != i1) { block = 9; continue; }
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueNonStdNumberComplete(arg1);
                    return oA1;
                case 8:
                    i3 = ((api.java.lang.String) o0).charAt(arg2);
                    if (i2 == i3) { block = 10; continue; }
                case 9:
                    arg1 = 50;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).resetWithCopy$2(o0, i1, arg2);
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishErrorToken();
                    return oA1;
                case 10:
                    arg2 = arg2 + 1;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    block = 1; continue;
            }
        }
    }

    /** _finishNonStdTokenWithEOF(II)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishNonStdTokenWithEOF(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._nonStdToken(arg1);
                    i1 = ((api.java.lang.String) o0).length();
                    if (arg2 != i1) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueNonStdNumberComplete(arg1);
                    return oA1;
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).resetWithCopy$2(o0, i1, arg2);
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishErrorTokenWithEOF();
                    return oA1;
            }
        }
    }

    /** _finishNumberIntegralPart([CI)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishNumberIntegralPart(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i2) { block = 5; continue; }
                case 4:
                    iA1 = 26;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = iA1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg2);
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
                    return arg1;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = ((byte[]) o2)[i1];
                    i2 = i2 & 255;
                    i3 = 48;
                    if (i2 >= i3) { block = 8; continue; }
                case 6:
                    i3 = 46;
                    if (i2 != i3) { block = 12; continue; }
                case 7:
                    i0 = i0 + arg2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(arg1, arg2, i2);
                    return arg1;
                case 8:
                    i3 = 57;
                    if (i2 <= i3) { block = 14; continue; }
                case 9:
                    i3 = 101;
                    if (i2 == i3) { block = 13; continue; }
                case 10:
                    i3 = 69;
                    if (i2 != i3) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i0 = i0 + arg2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg2);
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(arg1);
                    return arg1;
                case 13:
                    i0 = i0 + arg2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(arg1, arg2, i2);
                    return arg1;
                case 14:
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i1) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).expandCurrentSegment();
                case 16:
                    i1 = arg2 + 1;
                    i2 = (char) i2;
                    ((char[]) arg1)[arg2] = (char) i2;
                    arg2 = i1;
                    block = 3; continue;
            }
        }
    }

    /** _finishNumberLeadingNegZeroes()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishNumberLeadingNegZeroes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 25;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i1 = 2;
                    i2 = 45;
                    i3 = 0;
                    o3 = null;
                    i4 = 48;
                    i5 = 1;
                    if (i0 >= i4) { block = 5; continue; }
                case 3:
                    i6 = 46;
                    if (i0 != i6) { block = 12; continue; }
                case 4:
                    o6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o6 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o6).emptyAndGetCurrentSegment();
                    ((char[]) o6)[i3] = (char) i2;
                    ((char[]) o6)[i5] = (char) i4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i5;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o6, i1, i0);
                    return o0;
                case 5:
                    i6 = 57;
                    if (i0 <= i6) { block = 14; continue; }
                case 6:
                    i6 = 101;
                    if (i0 == i6) { block = 13; continue; }
                case 7:
                    i6 = 69;
                    if (i0 != i6) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i1 = 93;
                    if (i0 == i1) { block = 12; continue; }
                case 10:
                    i1 = 125;
                    if (i0 == i1) { block = 12; continue; }
                case 11:
                    o1 = "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow \'0\'";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i0, o1);
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 - i5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = "0";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueCompleteInt(i3, o0);
                    return o0;
                case 13:
                    o6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o6 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o6).emptyAndGetCurrentSegment();
                    ((char[]) o6)[i3] = (char) i2;
                    ((char[]) o6)[i5] = (char) i4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i5;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o6, i1, i0);
                    return o0;
                case 14:
                    i6 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i7 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_LEADING_ZEROS;
                    i6 = i6 & i7;
                    if (i6 != 0) { block = 16; continue; }
                case 15:
                    o6 = "Leading zeroes not allowed";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportInvalidNumber(o6);
                case 16:
                    if (i0 != i4) { block = 18; continue; }
                case 17:
                    block = 0; continue;
                case 18:
                    o4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o4 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o4).emptyAndGetCurrentSegment();
                    ((char[]) o4)[i3] = (char) i2;
                    i0 = (char) i0;
                    ((char[]) o4)[i5] = (char) i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i5;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberIntegralPart(o4, i1);
                    return o0;
            }
        }
    }

    /** _finishNumberLeadingZeroes()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishNumberLeadingZeroes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 24;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i1 = 0;
                    o1 = null;
                    i2 = 48;
                    i3 = 1;
                    if (i0 >= i2) { block = 5; continue; }
                case 3:
                    i4 = 46;
                    if (i0 != i4) { block = 12; continue; }
                case 4:
                    o4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o4 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o4).emptyAndGetCurrentSegment();
                    ((char[]) o4)[i1] = (char) i2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i3;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o4, i3, i0);
                    return o0;
                case 5:
                    i4 = 57;
                    if (i0 <= i4) { block = 14; continue; }
                case 6:
                    i4 = 101;
                    if (i0 == i4) { block = 13; continue; }
                case 7:
                    i4 = 69;
                    if (i0 != i4) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i2 = 93;
                    if (i0 == i2) { block = 12; continue; }
                case 10:
                    i2 = 125;
                    if (i0 == i2) { block = 12; continue; }
                case 11:
                    o2 = "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow \'0\'";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i0, o2);
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 - i3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = "0";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueCompleteInt(i1, o0);
                    return o0;
                case 13:
                    o4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o4 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o4).emptyAndGetCurrentSegment();
                    ((char[]) o4)[i1] = (char) i2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i3;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o4, i3, i0);
                    return o0;
                case 14:
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i5 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_LEADING_ZEROS;
                    i4 = i4 & i5;
                    if (i4 != 0) { block = 16; continue; }
                case 15:
                    o4 = "Leading zeroes not allowed";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportInvalidNumber(o4);
                case 16:
                    if (i0 != i2) { block = 18; continue; }
                case 17:
                    block = 0; continue;
                case 18:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).emptyAndGetCurrentSegment();
                    i0 = (char) i0;
                    ((char[]) o2)[i1] = (char) i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i3;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberIntegralPart(o2, i3);
                    return o0;
            }
        }
    }

    /** _finishNumberMinus(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishNumberMinus(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = "expected digit (0-9) to follow minus sign, for valid numeric value";
                    i2 = 48;
                    if (arg1 > i2) { block = 4; continue; }
                case 1:
                    if (arg1 != i2) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberLeadingNegZeroes();
                    return oA1;
                case 3:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(arg1, o1);
                    block = 8; continue;
                case 4:
                    i2 = 57;
                    if (arg1 <= i2) { block = 8; continue; }
                case 5:
                    i2 = 73;
                    if (arg1 != i2) { block = 7; continue; }
                case 6:
                    arg1 = 3;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNonStdToken(arg1, i0);
                    return oA1;
                case 7:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(arg1, o1);
                case 8:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).emptyAndGetCurrentSegment();
                    i2 = 0;
                    o2 = null;
                    i3 = 45;
                    ((char[]) o1)[i2] = (char) i3;
                    arg1 = (char) arg1;
                    i2 = 1;
                    ((char[]) o1)[i2] = (char) arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberIntegralPart(o1, i0);
                    return oA1;
            }
        }
    }

    /** _finishToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishToken(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState;
                    i1 = 1;
                    if (i0 == i1) { block = 57; continue; }
                case 1:
                    i2 = 4;
                    if (i0 == i2) { block = 56; continue; }
                case 2:
                    i2 = 5;
                    if (i0 == i2) { block = 55; continue; }
                case 3:
                    switch (i0) {
                        case 7: block = 54; continue;
                        case 8: block = 53; continue;
                        case 9: block = 52; continue;
                        case 10: block = 51; continue;
                    }
                case 4:
                    switch (i0) {
                        case 12: block = 50; continue;
                        case 13: block = 49; continue;
                        case 14: block = 48; continue;
                        case 15: block = 47; continue;
                        case 16: block = 46; continue;
                        case 17: block = 45; continue;
                        case 18: block = 44; continue;
                        case 19: block = 43; continue;
                    }
                case 5:
                    switch (i0) {
                        case 23: block = 42; continue;
                        case 24: block = 41; continue;
                        case 25: block = 40; continue;
                        case 26: block = 39; continue;
                    }
                case 6:
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case 30: block = 38; continue;
                        case 31: block = 37; continue;
                        case 32: block = 36; continue;
                    }
                case 7:
                    i3 = 45;
                    switch (i0) {
                        case 40: block = 35; continue;
                        case 41: block = 30; continue;
                        case 42: block = 27; continue;
                        case 43: block = 22; continue;
                        case 44: block = 17; continue;
                        case 45: block = 16; continue;
                    }
                case 8:
                    switch (i0) {
                        case 50: block = 15; continue;
                        case 51: block = 14; continue;
                        case 52: block = 13; continue;
                        case 53: block = 12; continue;
                        case 54: block = 11; continue;
                        case 55: block = 10; continue;
                    }
                case 9:
                    api.com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishHashComment(i0);
                    return o0;
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishCppComment(i0);
                    return o0;
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishCComment(i0, i2);
                    return o0;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishCComment(i0, i1);
                    return o0;
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startSlashComment(i0);
                    return o0;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishErrorToken();
                    return o0;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposString();
                    return o0;
                case 17:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes;
                    o2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i2 = ((byte[]) o2)[i4];
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitUTF8_4(i0, i1, i2);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return o0;
                case 19:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit;
                    if (i0 != i3) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposString();
                    return o0;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishRegularString();
                    return o0;
                case 22:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes;
                    o2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i2 = ((byte[]) o2)[i4];
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitUTF8_3(i0, i1, i2);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return o0;
                case 24:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit;
                    if (i0 != i3) { block = 26; continue; }
                case 25:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposString();
                    return o0;
                case 26:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishRegularString();
                    return o0;
                case 27:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i2 = ((byte[]) o2)[i4];
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeUTF8_2(i1, i2);
                    i1 = (char) i1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).append(i1);
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit;
                    if (i0 != i3) { block = 29; continue; }
                case 28:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposString();
                    return o0;
                case 29:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishRegularString();
                    return o0;
                case 30:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quoted32;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quotedDigits;
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._decodeSplitEscaped(i0, i1);
                    if (i0 >= 0) { block = 32; continue; }
                case 31:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return o0;
                case 32:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = (char) i0;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).append(i0);
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorStateAfterSplit;
                    if (i0 != i3) { block = 34; continue; }
                case 33:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposString();
                    return o0;
                case 34:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishRegularString();
                    return o0;
                case 35:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishRegularString();
                    return o0;
                case 36:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishFloatExponent(i2, i0);
                    return o0;
                case 37:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o0)[i2];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishFloatExponent(i1, i0);
                    return o0;
                case 38:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishFloatFraction();
                    return o0;
                case 39:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getBufferWithoutReset();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).getCurrentSegmentSize();
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberIntegralPart(o0, i1);
                    return o0;
                case 40:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberLeadingNegZeroes();
                    return o0;
                case 41:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberLeadingZeroes();
                    return o0;
                case 42:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberMinus(i0);
                    return o0;
                case 43:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._nonStdTokenType;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNonStdToken(i0, i1);
                    return o0;
                case 44:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    o2 = "false";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordToken(o2, i0, o1);
                    return o0;
                case 45:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    o2 = "true";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordToken(o2, i0, o1);
                    return o0;
                case 46:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    o2 = "null";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordToken(o2, i0, o1);
                    return o0;
                case 47:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValueAfterComma(i0);
                    return o0;
                case 48:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValueExpectColon(i0);
                    return o0;
                case 49:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValueExpectComma(i0);
                    return o0;
                case 50:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValue(i0);
                    return o0;
                case 51:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishUnquotedName(i0, i1, i2);
                    return o0;
                case 52:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposName(i0, i1, i2);
                    return o0;
                case 53:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishFieldWithEscape();
                    return o0;
                case 54:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadLength;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pendingBytes;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._parseEscapedName(i0, i1, i2);
                    return o0;
                case 55:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFieldNameAfterComma(i0);
                    return o0;
                case 56:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFieldName(i0);
                    return o0;
                case 57:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishBOM(i0);
                    return o0;
            }
        }
    }

    /** _finishTokenWithEOF()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _finishTokenWithEOF(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState;
                    i2 = 3;
                    if (i1 == i2) { block = 23; continue; }
                case 1:
                    i2 = 12;
                    if (i1 == i2) { block = 22; continue; }
                case 2:
                    i2 = 50;
                    if (i1 == i2) { block = 21; continue; }
                case 3:
                    switch (i1) {
                        case 16: block = 20; continue;
                        case 17: block = 19; continue;
                        case 18: block = 18; continue;
                        case 19: block = 17; continue;
                    }
                case 4:
                    i2 = 0;
                    o2 = null;
                    switch (i1) {
                        case 24: block = 16; continue;
                        case 25: block = 16; continue;
                        case 26: block = 13; continue;
                    }
                case 5:
                    switch (i1) {
                        case 30: block = 11; continue;
                        case 31: block = 8; continue;
                        case 32: block = 12; continue;
                    }
                case 6:
                    switch (i1) {
                        case 52: block = 9; continue;
                        case 53: block = 9; continue;
                        case 54: block = 10; continue;
                        case 55: block = 10; continue;
                    }
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ": was expecting rest of token (internal state: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o1, o2);
                    return o0;
                case 8:
                    o0 = ": was expecting fraction after exponent marker";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
                case 9:
                    o0 = ": was expecting closing \'*/\' for comment";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._eofAsNextToken();
                    return o0;
                case 11:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i2;
                case 12:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getCurrentSegmentSize();
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    i0 = i0 + -1;
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 16:
                    o0 = "0";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueCompleteInt(i2, o0);
                    return o0;
                case 17:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._nonStdTokenType;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNonStdTokenWithEOF(i0, i1);
                    return o0;
                case 18:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    o2 = "false";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordTokenWithEOF(o2, i0, o1);
                    return o0;
                case 19:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    o2 = "true";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordTokenWithEOF(o2, i0, o1);
                    return o0;
                case 20:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._pending32;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    o2 = "null";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordTokenWithEOF(o2, i0, o1);
                    return o0;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishErrorTokenWithEOF();
                    return o0;
                case 22:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._eofAsNextToken();
                    return o0;
                case 23:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._eofAsNextToken();
                    return o0;
            }
        }
    }

    /** _reportErrorToken(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _reportErrorToken(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
        arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).contentsAsString();
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonTokenList();
        o1 = "Unrecognized token \'%s\': was expecting %s";
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o1, arg1, o0);
        arg1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
        return arg1;
    }

    /** _startAposString()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startAposString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).emptyAndGetCurrentSegment();
                    o2 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icUTF8;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i4 = i4 + i0;
                    i3 = api.java.lang.Math.min(i3, i4);
                    o4 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i5 = 0;
                    o5 = null;
                case 1:
                    if (i0 >= i3) { block = 7; continue; }
                case 2:
                    i6 = ((byte[]) o4)[i0];
                    i6 = i6 & 255;
                    i7 = 39;
                    if (i6 != i7) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i5);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 4:
                    i7 = ((int[]) o2)[i6];
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = i0 + 1;
                    i7 = i5 + 1;
                    i6 = (char) i6;
                    ((char[]) o1)[i5] = (char) i6;
                    i5 = i7;
                    block = 1; continue;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).setCurrentLength(i5);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishAposString();
                    return o0;
            }
        }
    }

    /** _startFalseToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startFalseToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 4;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 >= i2) { block = 9; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    i3 = ((byte[]) o1)[i0];
                    i4 = 97;
                    if (i3 != i4) { block = 9; continue; }
                case 2:
                    i3 = i0 + 2;
                    i2 = ((byte[]) o1)[i2];
                    i4 = 108;
                    if (i2 != i4) { block = 9; continue; }
                case 3:
                    i2 = i0 + 3;
                    i3 = ((byte[]) o1)[i3];
                    i4 = 115;
                    if (i3 != i4) { block = 9; continue; }
                case 4:
                    i0 = i0 + 4;
                    i2 = ((byte[]) o1)[i2];
                    i3 = 101;
                    if (i2 != i3) { block = 9; continue; }
                case 5:
                    i1 = ((byte[]) o1)[i0];
                    i1 = i1 & 255;
                    i2 = 48;
                    if (i1 < i2) { block = 8; continue; }
                case 6:
                    i2 = 93;
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    i2 = 125;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 9:
                    i0 = 18;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    o0 = "false";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    i2 = 1;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordToken(o0, i2, o1);
                    return o0;
            }
        }
    }

    /** _startFloat([CII)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startFloat(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 57;
                    i1 = 48;
                    i2 = 0;
                    o2 = null;
                    i3 = 46;
                    if (arg3 != i3) { block = 14; continue; }
                case 1:
                    arg3 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < arg3) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).expandCurrentSegment();
                case 3:
                    arg3 = arg2 + 1;
                    ((char[]) arg1)[arg2] = (char) i3;
                    arg2 = arg3;
                    arg3 = i2;
                case 4:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i3 < i4) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg2);
                    iA1 = 30;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = iA1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._fractLength = arg3;
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
                    return arg1;
                case 6:
                    o4 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i5 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i3 = ((byte[]) o4)[i3];
                    if (i3 < i1) { block = 12; continue; }
                case 7:
                    if (i3 <= i0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i4) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).expandCurrentSegment();
                case 11:
                    i4 = arg2 + 1;
                    i3 = (char) i3;
                    ((char[]) arg1)[arg2] = (char) i3;
                    arg3 = arg3 + 1;
                    arg2 = i4;
                    block = 4; continue;
                case 12:
                    i3 = i3 & 255;
                    if (arg3 != 0) { block = 15; continue; }
                case 13:
                    o4 = "Decimal point not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i3, o4);
                    block = 15; continue;
                case 14:
                    i3 = arg3;
                    arg3 = i2;
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._fractLength = arg3;
                    arg3 = 101;
                    if (i3 == arg3) { block = 17; continue; }
                case 16:
                    arg3 = 69;
                    if (i3 != arg3) { block = 39; continue; }
                case 17:
                    arg3 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < arg3) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).expandCurrentSegment();
                case 19:
                    arg3 = arg2 + 1;
                    i3 = (char) i3;
                    ((char[]) arg1)[arg2] = (char) i3;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i3 < i4) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg3);
                    iA1 = 31;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = iA1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i2;
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
                    return arg1;
                case 21:
                    o4 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i5 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i3 = ((byte[]) o4)[i3];
                    i4 = 45;
                    i5 = 32;
                    if (i3 == i4) { block = 25; continue; }
                case 22:
                    i4 = 43;
                    if (i3 != i4) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    arg2 = arg3;
                    block = 30; continue;
                case 25:
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    if (arg3 < i4) { block = 27; continue; }
                case 26:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).expandCurrentSegment();
                case 27:
                    arg2 = arg2 + 2;
                    i3 = (char) i3;
                    ((char[]) arg1)[arg3] = (char) i3;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg3 < i3) { block = 29; continue; }
                case 28:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg2);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i2;
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
                    return arg1;
                case 29:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = arg3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i3 = ((byte[]) o3)[arg3];
                case 30:
                    if (i3 < i1) { block = 37; continue; }
                case 31:
                    if (i3 > i0) { block = 37; continue; }
                case 32:
                    i2 = i2 + 1;
                    arg3 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < arg3) { block = 34; continue; }
                case 33:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).expandCurrentSegment();
                case 34:
                    arg3 = arg2 + 1;
                    i3 = (char) i3;
                    ((char[]) arg1)[arg2] = (char) i3;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg2 < i3) { block = 36; continue; }
                case 35:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg3);
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i2;
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
                    return arg1;
                case 36:
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i4 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i3 = ((byte[]) o3)[arg2];
                    block = 24; continue;
                case 37:
                    iA1 = i3 & 255;
                    if (i2 != 0) { block = 39; continue; }
                case 38:
                    oA3 = "Exponent indicator not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(iA1, oA3);
                case 39:
                    iA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    iA1 = iA1 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = iA1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = i2;
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(arg1);
                    return arg1;
            }
        }
    }

    /** _startFloatThatStartsWithPeriod()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startFloatThatStartsWithPeriod(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative = i0;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
        o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
        o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).emptyAndGetCurrentSegment();
        i2 = 46;
        o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o1, i0, i2);
        return o0;
    }

    /** _startNegativeNumber()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startNegativeNumber(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative = i0;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    i0 = 23;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i3 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i1 = ((byte[]) o2)[i1];
                    i1 = i1 & 255;
                    i2 = 57;
                    o3 = "expected digit (0-9) to follow minus sign, for valid numeric value";
                    i4 = 2;
                    i5 = 48;
                    if (i1 > i5) { block = 6; continue; }
                case 3:
                    if (i1 != i5) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberLeadingNegZeroes();
                    return o0;
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i1, o3);
                    block = 10; continue;
                case 6:
                    if (i1 <= i2) { block = 10; continue; }
                case 7:
                    i6 = 73;
                    if (i1 != i6) { block = 9; continue; }
                case 8:
                    i0 = 3;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNonStdToken(i0, i4);
                    return o0;
                case 9:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i1, o3);
                case 10:
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o3).emptyAndGetCurrentSegment();
                    i6 = 0;
                    o6 = null;
                    i7 = 45;
                    ((char[]) o3)[i6] = (char) i7;
                    i1 = (char) i1;
                    ((char[]) o3)[i0] = (char) i1;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i7 = 26;
                    if (i1 < i6) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i7;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).setCurrentLength(i4);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 12:
                    o6 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((byte[]) o6)[i1];
                case 13:
                    if (i1 >= i5) { block = 16; continue; }
                case 14:
                    i2 = 46;
                    if (i1 != i2) { block = 20; continue; }
                case 15:
                    i2 = i4 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i2;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i2 + i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o3, i4, i1);
                    return o0;
                case 16:
                    if (i1 <= i2) { block = 22; continue; }
                case 17:
                    i2 = 101;
                    if (i1 == i2) { block = 21; continue; }
                case 18:
                    i2 = 69;
                    if (i1 != i2) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i0 = i4 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i4);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 21:
                    i2 = i4 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i2;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i2 + i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o3, i4, i1);
                    return o0;
                case 22:
                    i6 = java.lang.reflect.Array.getLength(o3);
                    if (i4 < i6) { block = 24; continue; }
                case 23:
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o3).expandCurrentSegment();
                case 24:
                    i6 = i4 + 1;
                    i1 = (char) i1;
                    ((char[]) o3)[i4] = (char) i1;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 + i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i4) { block = 26; continue; }
                case 25:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i7;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i6);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 26:
                    o4 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i1 = ((byte[]) o4)[i1];
                    i1 = i1 & 255;
                    i4 = i6;
                    block = 13; continue;
            }
        }
    }

    /** _startNullToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startNullToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 3;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 >= i2) { block = 8; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    i3 = ((byte[]) o1)[i0];
                    i4 = 117;
                    if (i3 != i4) { block = 8; continue; }
                case 2:
                    i3 = i0 + 2;
                    i2 = ((byte[]) o1)[i2];
                    i4 = 108;
                    if (i2 != i4) { block = 8; continue; }
                case 3:
                    i0 = i0 + 3;
                    i2 = ((byte[]) o1)[i3];
                    if (i2 != i4) { block = 8; continue; }
                case 4:
                    i1 = ((byte[]) o1)[i0];
                    i1 = i1 & 255;
                    i2 = 48;
                    if (i1 < i2) { block = 7; continue; }
                case 5:
                    i2 = 93;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    i2 = 125;
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 8:
                    i0 = 16;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    o0 = "null";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i2 = 1;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordToken(o0, i2, o1);
                    return o0;
            }
        }
    }

    /** _startNumberLeadingZero()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startNumberLeadingZero(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 24;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i1 = 0;
                    o1 = null;
                    i3 = 48;
                    i4 = 1;
                    if (i0 >= i3) { block = 5; continue; }
                case 3:
                    i5 = 46;
                    if (i0 != i5) { block = 12; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i4;
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).emptyAndGetCurrentSegment();
                    ((char[]) o2)[i1] = (char) i3;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o2, i4, i0);
                    return o0;
                case 5:
                    i5 = 57;
                    if (i0 <= i5) { block = 14; continue; }
                case 6:
                    i5 = 101;
                    if (i0 == i5) { block = 13; continue; }
                case 7:
                    i5 = 69;
                    if (i0 != i5) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i2 = 93;
                    if (i0 == i2) { block = 12; continue; }
                case 10:
                    i2 = 125;
                    if (i0 == i2) { block = 12; continue; }
                case 11:
                    o2 = "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow \'0\'";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i0, o2);
                case 12:
                    o0 = "0";
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueCompleteInt(i1, o0);
                    return o0;
                case 13:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i4;
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).emptyAndGetCurrentSegment();
                    ((char[]) o2)[i1] = (char) i3;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o2, i4, i0);
                    return o0;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNumberLeadingZeroes();
                    return o0;
            }
        }
    }

    /** _startPositiveNumber(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startPositiveNumber(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative = i0;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).emptyAndGetCurrentSegment();
                    arg1 = (char) arg1;
                    ((char[]) o1)[i0] = (char) arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 26;
                    i3 = 1;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).setCurrentLength(i3);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    arg1 = ((byte[]) o0)[arg1];
                    arg1 = arg1 & 255;
                    i0 = i3;
                case 3:
                    i4 = 48;
                    if (arg1 >= i4) { block = 6; continue; }
                case 4:
                    i2 = 46;
                    if (arg1 != i2) { block = 10; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i2 + i3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o1, i0, arg1);
                    return oA1;
                case 6:
                    i4 = 57;
                    if (arg1 <= i4) { block = 12; continue; }
                case 7:
                    i2 = 101;
                    if (arg1 == i2) { block = 11; continue; }
                case 8:
                    i2 = 69;
                    if (arg1 != i2) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).setCurrentLength(i0);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(oA1);
                    return oA1;
                case 11:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i2 + i3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFloat(o1, i0, arg1);
                    return oA1;
                case 12:
                    i4 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i4) { block = 14; continue; }
                case 13:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).expandCurrentSegment();
                case 14:
                    i4 = i0 + 1;
                    arg1 = (char) arg1;
                    ((char[]) o1)[i0] = (char) arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = arg1 + i3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i2;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).setCurrentLength(i4);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    arg1 = ((byte[]) o0)[arg1];
                    arg1 = arg1 & 255;
                    i0 = i4;
                    block = 3; continue;
            }
        }
    }

    /** _startString()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).emptyAndGetCurrentSegment();
                    o2 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._icUTF8;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i4 = i4 + i0;
                    i3 = api.java.lang.Math.min(i3, i4);
                    o4 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i5 = 0;
                    o5 = null;
                case 1:
                    if (i0 >= i3) { block = 6; continue; }
                case 2:
                    i6 = ((byte[]) o4)[i0];
                    i6 = i6 & 255;
                    i7 = ((int[]) o2)[i6];
                    if (i7 == 0) { block = 5; continue; }
                case 3:
                    i1 = 34;
                    if (i6 != i1) { block = 6; continue; }
                case 4:
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i5);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 5:
                    i0 = i0 + 1;
                    i7 = i5 + 1;
                    i6 = (char) i6;
                    ((char[]) o1)[i5] = (char) i6;
                    i5 = i7;
                    block = 1; continue;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).setCurrentLength(i5);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishRegularString();
                    return o0;
            }
        }
    }

    /** _startTrueToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startTrueToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 3;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 >= i2) { block = 8; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    i3 = ((byte[]) o1)[i0];
                    i4 = 114;
                    if (i3 != i4) { block = 8; continue; }
                case 2:
                    i3 = i0 + 2;
                    i2 = ((byte[]) o1)[i2];
                    i4 = 117;
                    if (i2 != i4) { block = 8; continue; }
                case 3:
                    i0 = i0 + 3;
                    i2 = ((byte[]) o1)[i3];
                    i3 = 101;
                    if (i2 != i3) { block = 8; continue; }
                case 4:
                    i1 = ((byte[]) o1)[i0];
                    i1 = i1 & 255;
                    i2 = 48;
                    if (i1 < i2) { block = 7; continue; }
                case 5:
                    i2 = 93;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    i2 = 125;
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(o0);
                    return o0;
                case 8:
                    i0 = 17;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._minorState = i0;
                    o0 = "true";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    i2 = 1;
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishKeywordToken(o0, i2, o1);
                    return o0;
            }
        }
    }

    /** _startUnexpectedValue(ZI)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startUnexpectedValue(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = 39;
                    if (arg2 == arg1) { block = 16; continue; }
                case 1:
                    arg1 = 73;
                    i0 = 1;
                    if (arg2 == arg1) { block = 15; continue; }
                case 2:
                    arg1 = 78;
                    if (arg2 == arg1) { block = 14; continue; }
                case 3:
                    arg1 = 93;
                    if (arg2 == arg1) { block = 9; continue; }
                case 4:
                    arg1 = 125;
                    if (arg2 == arg1) { block = 18; continue; }
                case 5:
                    arg1 = 43;
                    if (arg2 == arg1) { block = 8; continue; }
                case 6:
                    arg1 = 44;
                    if (arg2 == arg1) { block = 11; continue; }
                case 7:
                    block = 18; continue;
                case 8:
                    arg1 = 2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNonStdToken(arg1, i0);
                    return oA1;
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) oA1).inArray();
                    if (arg1 != 0) { block = 11; continue; }
                case 10:
                    block = 18; continue;
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) oA1).inRoot();
                    if (arg1 != 0) { block = 18; continue; }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_MISSING;
                    arg1 = arg1 & i1;
                    if (arg1 == 0) { block = 18; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = arg1 - i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._valueComplete(oA1);
                    return oA1;
                case 14:
                    arg1 = 0;
                    oA1 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNonStdToken(arg1, i0);
                    return oA1;
                case 15:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishNonStdToken(i0, i0);
                    return oA1;
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i0 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 18; continue; }
                case 17:
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startAposString();
                    return oA1;
                case 18:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "expected a valid value ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonValueList();
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg2, oA1);
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** endOfInput()V */
    public static void endOfInput(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._endOfInput = i0;
        return;
    }

    /** feedInput([BII)V */
    public static void feedInput(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i1 = i1 - i0;
                    o0 = api.java.lang.Integer.valueOf(i1);
                    o1 = "Still have %d undecoded bytes, should not call \'feedInput\'";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o1, o0);
                case 2:
                    if (arg3 >= arg2) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.Integer.valueOf(arg3);
                    o1 = api.java.lang.Integer.valueOf(arg2);
                    o2 = "Input end (%d) may not be before start (%d)";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o2, o0, o1);
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._endOfInput;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = "Already closed, can not feed more input";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                case 6:
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
                    i2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._origBufferLen;
                    l2 = (long) i2;
                    l0 = l0 + l2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed = l0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
                    i0 = i0 - i1;
                    i0 = arg2 - i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i0;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currBufferStart = arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer = arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd = arg3;
                    arg3 = arg3 - arg2;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._origBufferLen = arg3;
                    return;
            }
        }
    }

    /** getNonBlockingInputFeeder()Lcom/fasterxml/jackson/core/async/ByteArrayFeeder; */
    public static Object getNonBlockingInputFeeder(Object self) throws Throwable {
        return self;
    }

    /** getNonBlockingInputFeeder()Lcom/fasterxml/jackson/core/async/NonBlockingInputFeeder; */
    public static Object getNonBlockingInputFeeder$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self).getNonBlockingInputFeeder();
        return o0;
    }

    /** needMoreInput()Z */
    public static int needMoreInput(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._endOfInput;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextToken(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 0;
                    o2 = null;
                    if (i0 < i1) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._closed;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._endOfInput;
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishTokenWithEOF();
                    return o0;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._eofAsNextToken();
                    return o0;
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    return o0;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o3 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    if (o1 != o3) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._finishToken();
                    return o0;
                case 10:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i1;
                    l3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
                    l5 = (long) i0;
                    l3 = l3 + l5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputTotal = l3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = o2;
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    i3 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o1)[i0];
                    i0 = i0 & 255;
                    i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState;
                    switch (i1) {
                        case 0: block = 18; continue;
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 14; continue;
                        case 5: block = 13; continue;
                        case 6: block = 12; continue;
                    }
                case 11:
                    api.com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
                    return o2;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValueExpectComma(i0);
                    return o0;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValue(i0);
                    return o0;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValueExpectColon(i0);
                    return o0;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFieldNameAfterComma(i0);
                    return o0;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startFieldName(i0);
                    return o0;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startValue(i0);
                    return o0;
                case 18:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._startDocument(i0);
                    return o0;
            }
        }
    }

    /** releaseBuffered(Ljava/io/OutputStream;)I */
    public static int releaseBuffered(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 - i1;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) self)._inputBuffer;
                    ((api.java.io.OutputStream) arg1).write(o2, i1, i0);
                case 2:
                    return i0;
            }
        }
    }
}
