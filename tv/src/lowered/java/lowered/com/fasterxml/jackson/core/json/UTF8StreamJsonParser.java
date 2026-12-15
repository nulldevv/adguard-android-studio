package lowered.com.fasterxml.jackson.core.json;

/** UTF8StreamJsonParser.java (com.fasterxml.jackson.core.json.UTF8StreamJsonParser) */
public final class UTF8StreamJsonParser {
    public static final byte BYTE_LF = 10;
    public static int FEAT_MASK_ALLOW_JAVA_COMMENTS;
    public static int FEAT_MASK_ALLOW_MISSING;
    public static int FEAT_MASK_ALLOW_SINGLE_QUOTES;
    public static int FEAT_MASK_ALLOW_UNQUOTED_NAMES;
    public static int FEAT_MASK_ALLOW_YAML_COMMENTS;
    public static int FEAT_MASK_LEADING_ZEROS;
    public static int FEAT_MASK_NON_NUM_NUMBERS;
    public static int FEAT_MASK_TRAILING_COMMA;
    /** [I */
    public static int[] _icLatin1;
    /** [I */
    public static int[] _icUTF8;
    public boolean _bufferRecyclable;
    /** [B */
    public byte[] _inputBuffer;
    /** Ljava/io/InputStream; */
    public Object _inputStream;
    public int _nameStartCol;
    public int _nameStartOffset;
    public int _nameStartRow;
    /** Lcom/fasterxml/jackson/core/ObjectCodec; */
    public Object _objectCodec;
    public int _quad1;
    /** [I */
    public int[] _quadBuffer;
    /** Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer; */
    public Object _symbols;
    public boolean _tokenIncomplete;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_TRAILING_COMMA;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_TRAILING_COMMA = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NUMERIC_LEADING_ZEROS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_LEADING_ZEROS = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_NON_NUM_NUMBERS = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_MISSING_VALUES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_MISSING = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_FIELD_NAMES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_UNQUOTED_NAMES = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_COMMENTS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_JAVA_COMMENTS = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_YAML_COMMENTS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_YAML_COMMENTS = i0;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeUtf8();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icUTF8 = o0;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeLatin1();
        api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icLatin1 = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILjava/io/InputStream;Lcom/fasterxml/jackson/core/ObjectCodec;Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer;[BIIIZ)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        int iA1 = 0;
        long lA1 = 0L;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self).$init(arg1, arg2);
        iA1 = 16;
        arg1 = new int[iA1];
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = arg1;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputStream = arg3;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._objectCodec = arg4;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols = arg5;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer = arg6;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg7;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd = arg8;
        iA1 = arg7 - arg9;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = iA1;
        iA1 = -arg7;
        iA1 = iA1 + arg9;
        lA1 = (long) iA1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed = lA1;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._bufferRecyclable = arg10;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILjava/io/InputStream;Lcom/fasterxml/jackson/core/ObjectCodec;Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer;[BIIZ)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i2 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        i9 = 0;
        o9 = null;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        i7 = arg7;
        i8 = arg8;
        i10 = arg9;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).$init(o1, i2, o3, o4, o5, o6, i7, i8, i9, i10);
        return;
    }

    /** _checkMatchEnd(Ljava/lang/String;II)V */
    public static void _checkMatchEnd(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeCharForError(arg3);
                    arg3 = (char) arg3;
                    arg3 = api.java.lang.Character.isJavaIdentifierPart(arg3);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                    arg1 = ((api.java.lang.String) arg1).substring(arg3, arg2);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidToken(arg1);
                case 2:
                    return;
            }
        }
    }

    /** _closeArrayScope()V */
    public static void _closeArrayScope(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 93;
                    i1 = 125;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._reportMismatchedEndMarker(i0, i1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).clearAndGetParent();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                    return;
            }
        }
    }

    /** _closeObjectScope()V */
    public static void _closeObjectScope(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inObject();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 125;
                    i1 = 93;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._reportMismatchedEndMarker(i0, i1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).clearAndGetParent();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                    return;
            }
        }
    }

    /** _closeScope(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _closeScope(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 125;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeObjectScope();
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeArrayScope();
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
            }
        }
    }

    /** _decodeUtf8_2(I)I */
    public static int _decodeUtf8_2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    i3 = 128;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    i1 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1, i2);
                case 4:
                    arg1 = arg1 & 31;
                    arg1 = arg1 << 6;
                    i0 = i0 & 63;
                    arg1 = arg1 | i0;
                    return arg1;
            }
        }
    }

    /** _decodeUtf8_3(I)I */
    public static int _decodeUtf8_3(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 2:
                    arg1 = arg1 & 15;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    i3 = 128;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    i1 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1, i2);
                case 4:
                    arg1 = arg1 << 6;
                    i0 = i0 & 63;
                    arg1 = arg1 | i0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    i1 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1, i2);
                case 8:
                    arg1 = arg1 << 6;
                    i0 = i0 & 63;
                    arg1 = arg1 | i0;
                    return arg1;
            }
        }
    }

    /** _decodeUtf8_3fast(I)I */
    public static int _decodeUtf8_3fast(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 & 15;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    i3 = 128;
                    if (i1 == i3) { block = 2; continue; }
                case 1:
                    i1 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1, i2);
                case 2:
                    arg1 = arg1 << 6;
                    i0 = i0 & 63;
                    arg1 = arg1 | i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    i1 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1, i2);
                case 4:
                    arg1 = arg1 << 6;
                    i0 = i0 & 63;
                    arg1 = arg1 | i0;
                    return arg1;
            }
        }
    }

    /** _decodeUtf8_4(I)I */
    public static int _decodeUtf8_4(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    i3 = 128;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    i1 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1, i2);
                case 4:
                    arg1 = arg1 & 7;
                    arg1 = arg1 << 6;
                    i0 = i0 & 63;
                    arg1 = arg1 | i0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    i1 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1, i2);
                case 8:
                    arg1 = arg1 << 6;
                    i0 = i0 & 63;
                    arg1 = arg1 | i0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    i1 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1, i2);
                case 12:
                    arg1 = arg1 << 6;
                    i0 = i0 & 63;
                    arg1 = arg1 | i0;
                    i0 = 0x10000;
                    arg1 = arg1 - i0;
                    return arg1;
            }
        }
    }

    /** _finishString2([CI)V */
    public static void _finishString2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icUTF8;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                case 3:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i4 = 0;
                    o4 = null;
                    if (arg2 < i3) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    arg2 = i4;
                case 5:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    i5 = i5 - arg2;
                    i5 = i5 + i2;
                    i3 = api.java.lang.Math.min(i3, i5);
                case 6:
                    if (i2 >= i3) { block = 31; continue; }
                case 7:
                    i5 = i2 + 1;
                    i2 = ((byte[]) o1)[i2];
                    i2 = i2 & 255;
                    i6 = ((int[]) o0)[i2];
                    if (i6 == 0) { block = 30; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i3 = 34;
                    if (i2 != i3) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg2);
                    return;
                case 10:
                    i3 = 1;
                    if (i6 == i3) { block = 25; continue; }
                case 11:
                    i3 = 2;
                    if (i6 == i3) { block = 24; continue; }
                case 12:
                    i7 = 3;
                    if (i6 == i7) { block = 21; continue; }
                case 13:
                    i3 = 4;
                    if (i6 == i3) { block = 17; continue; }
                case 14:
                    i3 = 32;
                    if (i2 >= i3) { block = 16; continue; }
                case 15:
                    o3 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i2, o3);
                    block = 26; continue;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidChar(i2);
                    block = 26; continue;
                case 17:
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeUtf8_4(i2);
                    i3 = arg2 + 1;
                    i5 = i2 >> 10;
                    i6 = 55296;
                    i5 = i5 | i6;
                    i5 = (char) i5;
                    ((char[]) arg1)[arg2] = (char) i5;
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    if (i3 < arg2) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    arg2 = i4;
                    block = 20; continue;
                case 19:
                    arg2 = i3;
                case 20:
                    i2 = i2 & 1023;
                    i3 = 56320;
                    i2 = i2 | i3;
                    block = 26; continue;
                case 21:
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i6 = i6 - i5;
                    if (i6 < i3) { block = 23; continue; }
                case 22:
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeUtf8_3fast(i2);
                    block = 26; continue;
                case 23:
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeUtf8_3(i2);
                    block = 26; continue;
                case 24:
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeUtf8_2(i2);
                    block = 26; continue;
                case 25:
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeEscaped();
                case 26:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i3) { block = 28; continue; }
                case 27:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    block = 29; continue;
                case 28:
                    i4 = arg2;
                case 29:
                    arg2 = i4 + 1;
                    i2 = (char) i2;
                    ((char[]) arg1)[i4] = (char) i2;
                    block = 1; continue;
                case 30:
                    i6 = arg2 + 1;
                    i2 = (char) i2;
                    ((char[]) arg1)[arg2] = (char) i2;
                    i2 = i5;
                    arg2 = i6;
                    block = 6; continue;
                case 31:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    block = 1; continue;
            }
        }
    }

    /** _isNextTokenNameMaybe(ILcom/fasterxml/jackson/core/SerializableString;)Z */
    public static int _isNextTokenNameMaybe(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseName(arg1);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).setCurrentName(oA1);
                    arg2 = ((api.com.fasterxml.jackson.core.SerializableString) arg2).getValue();
                    arg1 = ((api.java.lang.String) oA1).$equals(arg2);
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg2;
                    iA2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon();
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    i0 = 34;
                    if (iA2 != i0) { block = 2; continue; }
                case 1:
                    iA2 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = iA2;
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = arg2;
                    return arg1;
                case 2:
                    i0 = 45;
                    if (iA2 == i0) { block = 18; continue; }
                case 3:
                    i0 = 46;
                    if (iA2 == i0) { block = 17; continue; }
                case 4:
                    i0 = 91;
                    if (iA2 == i0) { block = 16; continue; }
                case 5:
                    i0 = 102;
                    if (iA2 == i0) { block = 15; continue; }
                case 6:
                    i0 = 110;
                    if (iA2 == i0) { block = 14; continue; }
                case 7:
                    i0 = 116;
                    if (iA2 == i0) { block = 13; continue; }
                case 8:
                    i0 = 123;
                    if (iA2 == i0) { block = 12; continue; }
                case 9:
                    switch (iA2) {
                        case 48: block = 11; continue;
                        case 49: block = 11; continue;
                        case 50: block = 11; continue;
                        case 51: block = 11; continue;
                        case 52: block = 11; continue;
                        case 53: block = 11; continue;
                        case 54: block = 11; continue;
                        case 55: block = 11; continue;
                        case 56: block = 11; continue;
                        case 57: block = 11; continue;
                    }
                case 10:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleUnexpectedValue(iA2);
                    block = 19; continue;
                case 11:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parsePosNumber(iA2);
                    block = 19; continue;
                case 12:
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    block = 19; continue;
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchTrue();
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    block = 19; continue;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchNull();
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    block = 19; continue;
                case 15:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchFalse();
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    block = 19; continue;
                case 16:
                    arg2 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    block = 19; continue;
                case 17:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseFloatThatStartsWithPeriod();
                    block = 19; continue;
                case 18:
                    arg2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseNegNumber();
                case 19:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = arg2;
                    return arg1;
            }
        }
    }

    /** _isNextTokenNameYes(I)V */
    public static void _isNextTokenNameYes(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    i0 = 34;
                    if (arg1 == i0) { block = 18; continue; }
                case 1:
                    i0 = 91;
                    if (arg1 == i0) { block = 17; continue; }
                case 2:
                    i0 = 102;
                    if (arg1 == i0) { block = 16; continue; }
                case 3:
                    i0 = 110;
                    if (arg1 == i0) { block = 15; continue; }
                case 4:
                    i0 = 116;
                    if (arg1 == i0) { block = 14; continue; }
                case 5:
                    i0 = 123;
                    if (arg1 == i0) { block = 13; continue; }
                case 6:
                    i0 = 45;
                    if (arg1 == i0) { block = 12; continue; }
                case 7:
                    i0 = 46;
                    if (arg1 == i0) { block = 11; continue; }
                case 8:
                    switch (arg1) {
                        case 48: block = 10; continue;
                        case 49: block = 10; continue;
                        case 50: block = 10; continue;
                        case 51: block = 10; continue;
                        case 52: block = 10; continue;
                        case 53: block = 10; continue;
                        case 54: block = 10; continue;
                        case 55: block = 10; continue;
                        case 56: block = 10; continue;
                        case 57: block = 10; continue;
                    }
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleUnexpectedValue(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parsePosNumber(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseFloatThatStartsWithPeriod();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseNegNumber();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 13:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchTrue();
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 15:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchNull();
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchFalse();
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 17:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 18:
                    arg1 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
            }
        }
    }

    /** _matchToken2(Ljava/lang/String;I)V */
    public static void _matchToken2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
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
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((byte[]) o1)[i2];
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.java.lang.String) arg1).substring(i1, arg2);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidToken(o1);
                case 5:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg2 = arg2 + 1;
                    if (arg2 < i0) { block = 1; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i0) { block = 9; continue; }
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i1 = 48;
                    if (i0 < i1) { block = 13; continue; }
                case 10:
                    i1 = 93;
                    if (i0 == i1) { block = 13; continue; }
                case 11:
                    i1 = 125;
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._checkMatchEnd(arg1, arg2, i0);
                case 13:
                    return;
            }
        }
    }

    /** _nextAfterName()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _nextAfterName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o1;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o1).createChildArrayContext(i2, i3);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o1;
                    block = 4; continue;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o1).createChildObjectContext(i2, i3);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o1;
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
            }
        }
    }

    /** _nextTokenNotInObject(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _nextTokenNotInObject(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 34;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 2:
                    i0 = 45;
                    if (arg1 == i0) { block = 18; continue; }
                case 3:
                    i0 = 46;
                    if (arg1 == i0) { block = 17; continue; }
                case 4:
                    i0 = 91;
                    if (arg1 == i0) { block = 16; continue; }
                case 5:
                    i0 = 102;
                    if (arg1 == i0) { block = 15; continue; }
                case 6:
                    i0 = 110;
                    if (arg1 == i0) { block = 14; continue; }
                case 7:
                    i0 = 116;
                    if (arg1 == i0) { block = 13; continue; }
                case 8:
                    i0 = 123;
                    if (arg1 == i0) { block = 12; continue; }
                case 9:
                    switch (arg1) {
                        case 48: block = 11; continue;
                        case 49: block = 11; continue;
                        case 50: block = 11; continue;
                        case 51: block = 11; continue;
                        case 52: block = 11; continue;
                        case 53: block = 11; continue;
                        case 54: block = 11; continue;
                        case 55: block = 11; continue;
                        case 56: block = 11; continue;
                        case 57: block = 11; continue;
                    }
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleUnexpectedValue(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parsePosNumber(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).createChildObjectContext(i0, i1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = oA1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchTrue();
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchNull();
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 15:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchFalse();
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).createChildArrayContext(i0, i1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = oA1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 17:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseFloatThatStartsWithPeriod();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 18:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseNegNumber();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
            }
        }
    }

    /** _padLastQuad(II)I */
    public static int _padLastQuad(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg2 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = arg2 << 3;
                    i0 = -1;
                    arg2 = i0 << arg2;
                    arg1 = arg1 | arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** _parseFloat([CIIZI)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseFloat(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o4 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 46;
                    i1 = 57;
                    i2 = 48;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (arg3 != i0) { block = 16; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    arg2 = i4;
                case 3:
                    i0 = arg2 + 1;
                    i5 = (char) arg3;
                    ((char[]) arg1)[arg2] = (char) i5;
                    arg2 = i0;
                    i0 = i4;
                case 4:
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i5 < i6) { block = 7; continue; }
                case 5:
                    i5 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    i5 = i3;
                    block = 14; continue;
                case 7:
                    oA3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = i5 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i6;
                    arg3 = ((byte[]) oA3)[i5];
                    arg3 = arg3 & 255;
                    if (arg3 < i2) { block = 13; continue; }
                case 8:
                    if (arg3 <= i1) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    i0 = i0 + 1;
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i5) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    arg2 = i4;
                case 12:
                    i5 = arg2 + 1;
                    i6 = (char) arg3;
                    ((char[]) arg1)[arg2] = (char) i6;
                    arg2 = i5;
                    block = 4; continue;
                case 13:
                    i5 = i4;
                case 14:
                    if (i0 != 0) { block = 17; continue; }
                case 15:
                    o6 = "Decimal point not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(arg3, o6);
                    block = 17; continue;
                case 16:
                    i0 = i4;
                    i5 = i0;
                case 17:
                    i6 = 101;
                    if (arg3 == i6) { block = 19; continue; }
                case 18:
                    i6 = 69;
                    if (arg3 != i6) { block = 43; continue; }
                case 19:
                    i6 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i6) { block = 21; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    arg2 = i4;
                case 21:
                    i6 = arg2 + 1;
                    arg3 = (char) arg3;
                    ((char[]) arg1)[arg2] = (char) arg3;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg2 < arg3) { block = 23; continue; }
                case 22:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 23:
                    oA2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    arg3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i7 = arg3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i7;
                    arg2 = ((byte[]) oA2)[arg3];
                    arg2 = arg2 & 255;
                    arg3 = 45;
                    if (arg2 == arg3) { block = 27; continue; }
                case 24:
                    arg3 = 43;
                    if (arg2 != arg3) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    arg3 = arg2;
                    arg2 = i4;
                    block = 32; continue;
                case 27:
                    arg3 = java.lang.reflect.Array.getLength(arg1);
                    if (i6 < arg3) { block = 29; continue; }
                case 28:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    i6 = i4;
                case 29:
                    arg3 = i6 + 1;
                    arg2 = (char) arg2;
                    ((char[]) arg1)[i6] = (char) arg2;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg2 < i6) { block = 31; continue; }
                case 30:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 31:
                    oA2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i7 = i6 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i7;
                    arg2 = ((byte[]) oA2)[i6];
                    arg2 = arg2 & 255;
                    i6 = arg3;
                    block = 26; continue;
                case 32:
                    if (arg3 < i2) { block = 40; continue; }
                case 33:
                    if (arg3 > i1) { block = 40; continue; }
                case 34:
                    arg2 = arg2 + 1;
                    i7 = java.lang.reflect.Array.getLength(arg1);
                    if (i6 < i7) { block = 36; continue; }
                case 35:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    i6 = i4;
                case 36:
                    i7 = i6 + 1;
                    i8 = (char) arg3;
                    ((char[]) arg1)[i6] = (char) i8;
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i8 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i6 < i8) { block = 39; continue; }
                case 37:
                    i6 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i6 != 0) { block = 39; continue; }
                case 38:
                    i4 = arg2;
                    i5 = i3;
                    arg2 = i7;
                    block = 41; continue;
                case 39:
                    oA3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i8 = i6 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i8;
                    arg3 = ((byte[]) oA3)[i6];
                    arg3 = arg3 & 255;
                    i6 = i7;
                    block = 32; continue;
                case 40:
                    i4 = arg2;
                    arg2 = i6;
                case 41:
                    if (i4 != 0) { block = 43; continue; }
                case 42:
                    arg1 = "Exponent indicator not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(arg3, arg1);
                case 43:
                    if (i5 != 0) { block = 46; continue; }
                case 44:
                    iA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    iA1 = iA1 - i3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = iA1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).inRoot();
                    if (iA1 == 0) { block = 46; continue; }
                case 45:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._verifyRootSpace(arg3);
                case 46:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(arg2);
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetFloat(arg4, arg5, i0, i4);
                    return arg1;
            }
        }
    }

    /** _parseNumber2([CIZI)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseNumber2(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = arg1;
                    i2 = arg2;
                    i5 = arg4;
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (iA1 < arg2) { block = 4; continue; }
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(i2);
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetInt(arg3, i5);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg4 = arg2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg4;
                    iA1 = ((byte[]) arg1)[arg2];
                    i3 = iA1 & 255;
                    iA1 = 57;
                    if (i3 > iA1) { block = 10; continue; }
                case 5:
                    iA1 = 48;
                    if (i3 >= iA1) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    iA1 = java.lang.reflect.Array.getLength(o1);
                    if (i2 < iA1) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).finishCurrentSegment();
                    i2 = 0;
                    o2 = null;
                    o1 = arg1;
                case 9:
                    iA1 = i2 + 1;
                    arg2 = (char) i3;
                    ((char[]) o1)[i2] = (char) arg2;
                    i5 = i5 + 1;
                    i2 = iA1;
                    block = 1; continue;
                case 10:
                    iA1 = 46;
                    if (i3 == iA1) { block = 17; continue; }
                case 11:
                    iA1 = 101;
                    if (i3 == iA1) { block = 17; continue; }
                case 12:
                    iA1 = 69;
                    if (i3 != iA1) { block = 14; continue; }
                case 13:
                    block = 17; continue;
                case 14:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).setCurrentLength(i2);
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).inRoot();
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    iA1 = ((byte[]) arg1)[arg2];
                    iA1 = iA1 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._verifyRootSpace(iA1);
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetInt(arg3, i5);
                    return arg1;
                case 17:
                    o0 = self;
                    i4 = arg3;
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._parseFloat(o1, i2, i3, i4, i5);
                    return arg1;
            }
        }
    }

    /** _skipCComment()V */
    public static void _skipCComment(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeComment();
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i2) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i1 == 0) { block = 13; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i1 = ((byte[]) o1)[i2];
                    i1 = i1 & 255;
                    i2 = ((int[]) o0)[i1];
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    i4 = 2;
                    if (i2 == i4) { block = 20; continue; }
                case 5:
                    i4 = 3;
                    if (i2 == i4) { block = 19; continue; }
                case 6:
                    i4 = 4;
                    if (i2 == i4) { block = 18; continue; }
                case 7:
                    i4 = 10;
                    if (i2 == i4) { block = 17; continue; }
                case 8:
                    i4 = 13;
                    if (i2 == i4) { block = 16; continue; }
                case 9:
                    i4 = 42;
                    if (i2 == i4) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidChar(i1);
                    block = 1; continue;
                case 11:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i3 < i1) { block = 14; continue; }
                case 12:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    o0 = " in a comment";
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
                    return;
                case 14:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((byte[]) o1)[i2];
                    i3 = 47;
                    if (i1 != i3) { block = 1; continue; }
                case 15:
                    i2 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    return;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    block = 1; continue;
                case 17:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i3;
                    block = 1; continue;
                case 18:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_4(i1);
                    block = 1; continue;
                case 19:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_3();
                    block = 1; continue;
                case 20:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_2();
                    block = 1; continue;
            }
        }
    }

    /** _skipColon()I */
    public static int _skipColon(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 4;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i3 = 0;
                    o3 = null;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i3);
                    return i0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = ((byte[]) o1)[i0];
                    i4 = 58;
                    i5 = 9;
                    i6 = 35;
                    i7 = 47;
                    i8 = 32;
                    i9 = 1;
                    if (i2 != i4) { block = 18; continue; }
                case 3:
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i2 = ((byte[]) o1)[i2];
                    if (i2 <= i8) { block = 9; continue; }
                case 4:
                    if (i2 == i7) { block = 8; continue; }
                case 5:
                    if (i2 != i6) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    return i2;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i9);
                    return i0;
                case 9:
                    if (i2 == i8) { block = 11; continue; }
                case 10:
                    if (i2 != i5) { block = 17; continue; }
                case 11:
                    i2 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i1 = ((byte[]) o1)[i2];
                    if (i1 <= i8) { block = 17; continue; }
                case 12:
                    if (i1 == i7) { block = 16; continue; }
                case 13:
                    if (i1 != i6) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i0 = i0 + 3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    return i1;
                case 16:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i9);
                    return i0;
                case 17:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i9);
                    return i0;
                case 18:
                    if (i2 == i8) { block = 20; continue; }
                case 19:
                    if (i2 != i5) { block = 21; continue; }
                case 20:
                    i0 = i0 + i9;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    i2 = ((byte[]) o1)[i0];
                case 21:
                    if (i2 != i4) { block = 37; continue; }
                case 22:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i2 = ((byte[]) o1)[i2];
                    if (i2 <= i8) { block = 28; continue; }
                case 23:
                    if (i2 == i7) { block = 27; continue; }
                case 24:
                    if (i2 != i6) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i0 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    return i2;
                case 27:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i9);
                    return i0;
                case 28:
                    if (i2 == i8) { block = 30; continue; }
                case 29:
                    if (i2 != i5) { block = 36; continue; }
                case 30:
                    i2 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i1 = ((byte[]) o1)[i2];
                    if (i1 <= i8) { block = 36; continue; }
                case 31:
                    if (i1 == i7) { block = 35; continue; }
                case 32:
                    if (i1 != i6) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    i0 = i0 + 3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    return i1;
                case 35:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i9);
                    return i0;
                case 36:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i9);
                    return i0;
                case 37:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i3);
                    return i0;
            }
        }
    }

    /** _skipColon2(Z)I */
    public static int _skipColon2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = " within/between ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).typeDesc();
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = " entries";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(oA1, o0);
                    arg1 = -1;
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i1 = 32;
                    i3 = 1;
                    if (i0 <= i1) { block = 15; continue; }
                case 5:
                    i1 = 47;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipComment();
                    block = 0; continue;
                case 7:
                    i1 = 35;
                    if (i0 != i1) { block = 10; continue; }
                case 8:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipYAMLComment();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 0; continue;
                case 10:
                    if (arg1 == 0) { block = 12; continue; }
                case 11:
                    return i0;
                case 12:
                    arg1 = 58;
                    if (i0 == arg1) { block = 14; continue; }
                case 13:
                    oA1 = "was expecting a colon to separate field name and value";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, oA1);
                case 14:
                    arg1 = i3;
                    block = 0; continue;
                case 15:
                    if (i0 == i1) { block = 0; continue; }
                case 16:
                    i1 = 10;
                    if (i0 != i1) { block = 18; continue; }
                case 17:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + i3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 0; continue;
                case 18:
                    i1 = 13;
                    if (i0 != i1) { block = 20; continue; }
                case 19:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    block = 0; continue;
                case 20:
                    i1 = 9;
                    if (i0 == i1) { block = 0; continue; }
                case 21:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                    block = 0; continue;
            }
        }
    }

    /** _skipColonFast(I)I */
    public static int _skipColonFast(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = arg1 + 1;
                    i2 = ((byte[]) o0)[arg1];
                    i3 = 9;
                    i4 = 35;
                    i5 = 47;
                    i6 = 32;
                    i7 = 1;
                    i8 = 58;
                    if (i2 != i8) { block = 13; continue; }
                case 1:
                    i2 = arg1 + 2;
                    i1 = ((byte[]) o0)[i1];
                    if (i1 <= i6) { block = 5; continue; }
                case 2:
                    if (i1 == i5) { block = 12; continue; }
                case 3:
                    if (i1 == i4) { block = 12; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    return i1;
                case 5:
                    if (i1 == i6) { block = 7; continue; }
                case 6:
                    if (i1 != i3) { block = 12; continue; }
                case 7:
                    arg1 = arg1 + 3;
                    i0 = ((byte[]) o0)[i2];
                    if (i0 <= i6) { block = 11; continue; }
                case 8:
                    if (i0 == i5) { block = 11; continue; }
                case 9:
                    if (i0 == i4) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    return i0;
                case 11:
                    i2 = arg1;
                case 12:
                    i2 = i2 - i7;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i7);
                    return arg1;
                case 13:
                    if (i2 == i6) { block = 15; continue; }
                case 14:
                    if (i2 != i3) { block = 16; continue; }
                case 15:
                    arg1 = arg1 + 2;
                    i2 = ((byte[]) o0)[i1];
                    i1 = arg1;
                case 16:
                    if (i2 != i8) { block = 29; continue; }
                case 17:
                    arg1 = i1 + 1;
                    i2 = ((byte[]) o0)[i1];
                    if (i2 <= i6) { block = 21; continue; }
                case 18:
                    if (i2 == i5) { block = 28; continue; }
                case 19:
                    if (i2 == i4) { block = 28; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    return i2;
                case 21:
                    if (i2 == i6) { block = 23; continue; }
                case 22:
                    if (i2 != i3) { block = 28; continue; }
                case 23:
                    i1 = i1 + 2;
                    arg1 = ((byte[]) o0)[arg1];
                    if (arg1 <= i6) { block = 27; continue; }
                case 24:
                    if (arg1 == i5) { block = 27; continue; }
                case 25:
                    if (arg1 == i4) { block = 27; continue; }
                case 26:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    return arg1;
                case 27:
                    arg1 = i1;
                case 28:
                    arg1 = arg1 - i7;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(i7);
                    return arg1;
                case 29:
                    i1 = i1 - i7;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = 0;
                    oA1 = null;
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon2(arg1);
                    return arg1;
            }
        }
    }

    /** _skipComment()V */
    public static void _skipComment(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_JAVA_COMMENTS;
                    i0 = i0 & i1;
                    i1 = 47;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "maybe a (non-standard) comment? (not recognized as one since Feature \'ALLOW_COMMENTS\' not enabled for parser)";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i1, o0);
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i2) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = " in a comment";
                    i2 = 0;
                    o2 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o2);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o0)[i2];
                    i0 = i0 & 255;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipLine();
                    block = 10; continue;
                case 7:
                    i1 = 42;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCComment();
                    block = 10; continue;
                case 9:
                    o1 = "was expecting either \'*\' or \'/\' for a comment";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o1);
                case 10:
                    return;
            }
        }
    }

    /** _skipLine()V */
    public static void _skipLine(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeComment();
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i2) { block = 5; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    return;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i1 = ((byte[]) o1)[i2];
                    i1 = i1 & 255;
                    i2 = ((int[]) o0)[i1];
                    if (i2 == 0) { block = 1; continue; }
                case 6:
                    i4 = 2;
                    if (i2 == i4) { block = 18; continue; }
                case 7:
                    i4 = 3;
                    if (i2 == i4) { block = 17; continue; }
                case 8:
                    i4 = 4;
                    if (i2 == i4) { block = 16; continue; }
                case 9:
                    i4 = 10;
                    if (i2 == i4) { block = 15; continue; }
                case 10:
                    i3 = 13;
                    if (i2 == i3) { block = 14; continue; }
                case 11:
                    i3 = 42;
                    if (i2 == i3) { block = 1; continue; }
                case 12:
                    if (i2 >= 0) { block = 1; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidChar(i1);
                    block = 1; continue;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    return;
                case 15:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i3;
                    return;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_4(i1);
                    block = 1; continue;
                case 17:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_3();
                    block = 1; continue;
                case 18:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_2();
                    block = 1; continue;
            }
        }
    }

    /** _skipUtf8_2()V */
    public static void _skipUtf8_2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    i3 = 128;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    i0 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i0, i2);
                case 4:
                    return;
            }
        }
    }

    /** _skipUtf8_3()V */
    public static void _skipUtf8_3(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    i3 = 128;
                    if (i1 == i3) { block = 4; continue; }
                case 3:
                    i0 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i0, i2);
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i1 = i0 & 192;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    i0 = i0 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i0, i2);
                case 8:
                    return;
            }
        }
    }

    /** _skipUtf8_4(I)V */
    public static void _skipUtf8_4(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((byte[]) oA1)[i0];
                    i0 = arg1 & 192;
                    i2 = 128;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    arg1 = arg1 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(arg1, i1);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((byte[]) oA1)[i0];
                    i0 = arg1 & 192;
                    if (i0 == i2) { block = 8; continue; }
                case 7:
                    arg1 = arg1 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(arg1, i1);
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((byte[]) oA1)[i0];
                    i0 = arg1 & 192;
                    if (i0 == i2) { block = 12; continue; }
                case 11:
                    arg1 = arg1 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(arg1, i1);
                case 12:
                    return;
            }
        }
    }

    /** _skipWS()I */
    public static int _skipWS(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 >= i1) { block = 14; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i1 = ((byte[]) o1)[i0];
                    i1 = i1 & 255;
                    i3 = 32;
                    if (i1 <= i3) { block = 7; continue; }
                case 2:
                    i2 = 47;
                    if (i1 == i2) { block = 6; continue; }
                case 3:
                    i2 = 35;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    return i1;
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWS2();
                    return i0;
                case 7:
                    if (i1 == i3) { block = 0; continue; }
                case 8:
                    i0 = 10;
                    if (i1 != i0) { block = 10; continue; }
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 0; continue;
                case 10:
                    i0 = 13;
                    if (i1 != i0) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    block = 0; continue;
                case 12:
                    i0 = 9;
                    if (i1 == i0) { block = 0; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i1);
                    block = 0; continue;
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWS2();
                    return i0;
            }
        }
    }

    /** _skipWS2()I */
    public static int _skipWS2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unexpected end-of-input within/between ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o1).typeDesc();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " entries";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(o0);
                    throw (Throwable) o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i1 = 32;
                    if (i0 <= i1) { block = 11; continue; }
                case 5:
                    i1 = 47;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipComment();
                    block = 0; continue;
                case 7:
                    i1 = 35;
                    if (i0 != i1) { block = 10; continue; }
                case 8:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipYAMLComment();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 0; continue;
                case 10:
                    return i0;
                case 11:
                    if (i0 == i1) { block = 0; continue; }
                case 12:
                    i1 = 10;
                    if (i0 != i1) { block = 14; continue; }
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 0; continue;
                case 14:
                    i1 = 13;
                    if (i0 != i1) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    block = 0; continue;
                case 16:
                    i1 = 9;
                    if (i0 == i1) { block = 0; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                    block = 0; continue;
            }
        }
    }

    /** _skipWSOrEnd()I */
    public static int _skipWSOrEnd(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._eofAsNextChar();
                    return i0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i3 = 35;
                    i4 = 47;
                    i5 = 32;
                    if (i0 <= i5) { block = 9; continue; }
                case 4:
                    if (i0 == i4) { block = 8; continue; }
                case 5:
                    if (i0 != i3) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    return i0;
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWSOrEnd2();
                    return i0;
                case 9:
                    i1 = 9;
                    i6 = 13;
                    i7 = 10;
                    if (i0 == i5) { block = 16; continue; }
                case 10:
                    if (i0 != i7) { block = 12; continue; }
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 16; continue;
                case 12:
                    if (i0 != i6) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    block = 16; continue;
                case 14:
                    if (i0 == i1) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                case 16:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 >= i2) { block = 30; continue; }
                case 17:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i8 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i8;
                    i2 = ((byte[]) o2)[i0];
                    i2 = i2 & 255;
                    if (i2 <= i5) { block = 23; continue; }
                case 18:
                    if (i2 == i4) { block = 22; continue; }
                case 19:
                    if (i2 != i3) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    return i2;
                case 22:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWSOrEnd2();
                    return i0;
                case 23:
                    if (i2 == i5) { block = 16; continue; }
                case 24:
                    if (i2 != i7) { block = 26; continue; }
                case 25:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i8;
                    block = 16; continue;
                case 26:
                    if (i2 != i6) { block = 28; continue; }
                case 27:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    block = 16; continue;
                case 28:
                    if (i2 == i1) { block = 16; continue; }
                case 29:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i2);
                    block = 16; continue;
                case 30:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWSOrEnd2();
                    return i0;
            }
        }
    }

    /** _skipWSOrEnd2()I */
    public static int _skipWSOrEnd2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._eofAsNextChar();
                    return i0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i1 = 32;
                    if (i0 <= i1) { block = 11; continue; }
                case 5:
                    i1 = 47;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipComment();
                    block = 0; continue;
                case 7:
                    i1 = 35;
                    if (i0 != i1) { block = 10; continue; }
                case 8:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipYAMLComment();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 0; continue;
                case 10:
                    return i0;
                case 11:
                    if (i0 == i1) { block = 0; continue; }
                case 12:
                    i1 = 10;
                    if (i0 != i1) { block = 14; continue; }
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 0; continue;
                case 14:
                    i1 = 13;
                    if (i0 != i1) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    block = 0; continue;
                case 16:
                    i1 = 9;
                    if (i0 == i1) { block = 0; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                    block = 0; continue;
            }
        }
    }

    /** _skipYAMLComment()Z */
    public static int _skipYAMLComment(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_YAML_COMMENTS;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipLine();
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** _updateLocation()V */
    public static void _updateLocation(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow = i0;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        l1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
        l3 = (long) i0;
        l1 = l1 + l3;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputTotal = l1;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
        i0 = i0 - i1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol = i0;
        return;
    }

    /** _updateNameLocation()V */
    public static void _updateNameLocation(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nameStartRow = i0;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nameStartOffset = i0;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
        i0 = i0 - i1;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nameStartCol = i0;
        return;
    }

    /** _verifyNoLeadingZeroes()I */
    public static int _verifyNoLeadingZeroes(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 48;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    if (i0 < i2) { block = 18; continue; }
                case 4:
                    i1 = 57;
                    if (i0 <= i1) { block = 6; continue; }
                case 5:
                    block = 18; continue;
                case 6:
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i4 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_LEADING_ZEROS;
                    i3 = i3 & i4;
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    o3 = "Leading zeroes not allowed";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportInvalidNumber(o3);
                case 8:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    if (i0 != i2) { block = 17; continue; }
                case 9:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i3 < i4) { block = 11; continue; }
                case 10:
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i3 == 0) { block = 17; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((byte[]) o0)[i3];
                    i0 = i0 & 255;
                    if (i0 < i2) { block = 16; continue; }
                case 12:
                    if (i0 <= i1) { block = 14; continue; }
                case 13:
                    block = 16; continue;
                case 14:
                    i3 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    if (i0 == i2) { block = 9; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    return i2;
                case 17:
                    return i0;
                case 18:
                    return i2;
            }
        }
    }

    /** _verifyRootSpace(I)V */
    public static void _verifyRootSpace(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    i1 = 9;
                    if (arg1 == i1) { block = 7; continue; }
                case 1:
                    i1 = 10;
                    if (arg1 == i1) { block = 6; continue; }
                case 2:
                    i0 = 13;
                    if (arg1 == i0) { block = 5; continue; }
                case 3:
                    i0 = 32;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportMissingRootWS(arg1);
                    return;
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipCR();
                    return;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    arg1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i0;
                case 7:
                    return;
            }
        }
    }

    /** addName([III)Ljava/lang/String; */
    public static Object addName(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    i4 = i2 << 2;
                    i5 = 4;
                    i4 = i4 - i5;
                    i4 = i4 + i3;
                    i7 = 3;
                    if (i3 >= i5) { block = 2; continue; }
                case 1:
                    i8 = i2 + -1;
                    i9 = ((int[]) o1)[i8];
                    i10 = 4 - i3;
                    i10 = i10 << i7;
                    i10 = i9 << i10;
                    ((int[]) o1)[i8] = i10;
                    block = 3; continue;
                case 2:
                    i9 = 0;
                    o9 = null;
                case 3:
                    o8 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._textBuffer;
                    o8 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o8).emptyAndGetCurrentSegment();
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                case 4:
                    if (i10 >= i4) { block = 34; continue; }
                case 5:
                    i12 = i10 >> 2;
                    i12 = ((int[]) o1)[i12];
                    i13 = i10 & 3;
                    i13 = 3 - i13;
                    i13 = i13 << i7;
                    i12 = i12 >> i13;
                    i13 = i12 & 255;
                    i14 = i10 + 1;
                    i15 = 127;
                    if (i13 <= i15) { block = 31; continue; }
                case 6:
                    i15 = i12 & 224;
                    i5 = 192;
                    if (i15 != i5) { block = 9; continue; }
                case 7:
                    i5 = i12 & 31;
                case 8:
                    i12 = 1;
                    block = 14; continue;
                case 9:
                    i5 = i12 & 240;
                    i15 = 224;
                    if (i5 != i15) { block = 11; continue; }
                case 10:
                    i5 = i12 & 15;
                    i12 = 2;
                    block = 14; continue;
                case 11:
                    i5 = i12 & 248;
                    i15 = 240;
                    if (i5 != i15) { block = 13; continue; }
                case 12:
                    i5 = i12 & 7;
                    i12 = i7;
                    block = 14; continue;
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._reportInvalidInitial(i13);
                    i5 = 1;
                    block = 8; continue;
                case 14:
                    i13 = i14 + i12;
                    if (i13 <= i4) { block = 16; continue; }
                case 15:
                    o13 = " in field name";
                    o15 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) o0)._reportInvalidEOF(o13, o15);
                case 16:
                    i13 = i14 >> 2;
                    i13 = ((int[]) o1)[i13];
                    i14 = i14 & 3;
                    i14 = 3 - i14;
                    i14 = i14 << i7;
                    i13 = i13 >> i14;
                    i14 = i10 + 2;
                    i15 = i13 & 192;
                    i6 = 128;
                    if (i15 == i6) { block = 18; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._reportInvalidOther(i13);
                case 18:
                    i5 = i5 << 6;
                    i13 = i13 & 63;
                    i5 = i5 | i13;
                    i13 = 1;
                    if (i12 <= i13) { block = 25; continue; }
                case 19:
                    i13 = i14 >> 2;
                    i13 = ((int[]) o1)[i13];
                    i14 = i14 & 3;
                    i14 = 3 - i14;
                    i14 = i14 << i7;
                    i13 = i13 >> i14;
                    i14 = i10 + 3;
                    i15 = i13 & 192;
                    if (i15 == i6) { block = 21; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._reportInvalidOther(i13);
                case 21:
                    i5 = i5 << 6;
                    i13 = i13 & 63;
                    i5 = i5 | i13;
                    i13 = 2;
                    if (i12 <= i13) { block = 26; continue; }
                case 22:
                    i13 = i14 >> 2;
                    i13 = ((int[]) o1)[i13];
                    i14 = i14 & 3;
                    i14 = 3 - i14;
                    i14 = i14 << i7;
                    i13 = i13 >> i14;
                    i14 = i10 + 4;
                    i10 = i13 & 192;
                    if (i10 == i6) { block = 24; continue; }
                case 23:
                    i6 = i13 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._reportInvalidOther(i6);
                case 24:
                    i5 = i5 << 6;
                    i6 = i13 & 63;
                    i5 = i5 | i6;
                case 25:
                    i13 = i5;
                    i5 = 2;
                    block = 27; continue;
                case 26:
                    i16 = i13;
                    i13 = i5;
                    i5 = i16;
                case 27:
                    if (i12 <= i5) { block = 31; continue; }
                case 28:
                    i5 = 0x10000;
                    i13 = i13 - i5;
                    i5 = java.lang.reflect.Array.getLength(o8);
                    if (i11 < i5) { block = 30; continue; }
                case 29:
                    o5 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._textBuffer;
                    o8 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o5).expandCurrentSegment();
                case 30:
                    i5 = i11 + 1;
                    i6 = i13 >> 10;
                    i10 = 55296;
                    i6 = i6 + i10;
                    i6 = (char) i6;
                    ((char[]) o8)[i11] = (char) i6;
                    i6 = i13 & 1023;
                    i10 = 56320;
                    i13 = i6 | i10;
                    i11 = i5;
                case 31:
                    i10 = i14;
                    i5 = java.lang.reflect.Array.getLength(o8);
                    if (i11 < i5) { block = 33; continue; }
                case 32:
                    o5 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._textBuffer;
                    o5 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o5).expandCurrentSegment();
                    o8 = o5;
                case 33:
                    i5 = i11 + 1;
                    i6 = (char) i13;
                    ((char[]) o8)[i11] = (char) i6;
                    i11 = i5;
                    i5 = 4;
                    block = 4; continue;
                case 34:
                    o4 = api.java.lang.String.$allocate();
                    i5 = 0;
                    o5 = null;
                    ((api.java.lang.String) o4).$init(o8, i5, i11);
                    i5 = 4;
                    if (i3 >= i5) { block = 36; continue; }
                case 35:
                    i3 = i2 + -1;
                    ((int[]) o1)[i3] = i9;
                case 36:
                    o3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._symbols;
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o3).addName(o4, o1, i2);
                    return o1;
            }
        }
    }

    /** findName(II)Ljava/lang/String; */
    public static Object findName(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._padLastQuad(arg1, arg2);
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols;
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).findName(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg1;
                    arg1 = 1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).addName(o0, arg1, arg2);
                    return oA1;
            }
        }
    }

    /** findName(III)Ljava/lang/String; */
    public static Object findName$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._padLastQuad(arg2, arg3);
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols;
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).findName(arg1, arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg1;
                    arg1 = 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = 2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).addName(o0, arg1, arg3);
                    return oA1;
            }
        }
    }

    /** findName(IIII)Ljava/lang/String; */
    public static Object findName$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._padLastQuad(arg3, arg4);
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols;
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).findName(arg1, arg2, arg3);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg1;
                    arg1 = 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = 2;
                    arg2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._padLastQuad(arg3, arg4);
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = 3;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).addName(o0, arg1, arg4);
                    return oA1;
            }
        }
    }

    /** findName([IIII)Ljava/lang/String; */
    public static Object findName$4(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(arg1, i0);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = arg1;
                case 2:
                    i0 = arg2 + 1;
                    arg3 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._padLastQuad(arg3, arg4);
                    ((int[]) arg1)[arg2] = arg3;
                    oA2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols;
                    oA2 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) oA2).findName(arg1, i0);
                    if (oA2 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).addName(arg1, i0, arg4);
                    return arg1;
                case 4:
                    return oA2;
            }
        }
    }

    /** nextByte()I */
    public static int nextByte(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    return i0;
            }
        }
    }

    /** parseName(III)Ljava/lang/String; */
    public static Object parseName(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
        i2 = 0;
        o2 = null;
        o0 = self;
        i3 = arg1;
        i4 = arg2;
        i5 = arg3;
        oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseEscapedName(o1, i2, i3, i4, i5);
        return oA1;
    }

    /** parseName(IIII)Ljava/lang/String; */
    public static Object parseName$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
        i0 = 0;
        o0 = null;
        ((int[]) o1)[i0] = arg1;
        i2 = 1;
        o0 = self;
        i3 = arg2;
        i4 = arg3;
        i5 = arg4;
        oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseEscapedName(o1, i2, i3, i4, i5);
        return oA1;
    }

    /** parseName(IIIII)Ljava/lang/String; */
    public static Object parseName$3(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
        i0 = 0;
        o0 = null;
        ((int[]) o1)[i0] = arg1;
        arg1 = 1;
        ((int[]) o1)[arg1] = arg2;
        i2 = 2;
        o0 = self;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseEscapedName(o1, i2, i3, i4, i5);
        return oA1;
    }

    /** _closeInput()V */
    public static void _closeInput(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputStream;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    i0 = ((api.com.fasterxml.jackson.core.io.IOContext) o0).isResourceManaged();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.AUTO_CLOSE_SOURCE;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).isEnabled(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputStream;
                    ((api.java.io.InputStream) o0).close();
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputStream = o0;
                case 5:
                    return;
            }
        }
    }

    /** _decodeBase64(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public static Object _decodeBase64(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getByteArrayBuilder();
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i2) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i1 = ((byte[]) o1)[i2];
                    i1 = i1 & 255;
                    i2 = 32;
                    if (i1 <= i2) { block = 1; continue; }
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char$2(i1);
                    i3 = 34;
                    if (i2 >= 0) { block = 9; continue; }
                case 5:
                    if (i1 != i3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
                    return arg1;
                case 7:
                    i2 = 0;
                    o2 = null;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape$2(arg1, i1, i2);
                    if (i2 >= 0) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i4) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i1 = ((byte[]) o1)[i4];
                    i1 = i1 & 255;
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char$2(i1);
                    i5 = 1;
                    if (i4 >= 0) { block = 13; continue; }
                case 12:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape$2(arg1, i1, i5);
                case 13:
                    i1 = i2 << 6;
                    i1 = i1 | i4;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i4) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 15:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i6;
                    i2 = ((byte[]) o2)[i4];
                    i2 = i2 & 255;
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char$2(i2);
                    i6 = 3;
                    i7 = 2;
                    i8 = -2;
                    if (i4 >= 0) { block = 30; continue; }
                case 16:
                    if (i4 == i8) { block = 22; continue; }
                case 17:
                    if (i2 != i3) { block = 21; continue; }
                case 18:
                    i1 = i1 >> 4;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).append(i1);
                    i1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).usesPadding();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 - i5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleBase64MissingPadding(arg1);
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
                    return arg1;
                case 21:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape$2(arg1, i2, i7);
                case 22:
                    if (i4 != i8) { block = 30; continue; }
                case 23:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 25; continue; }
                case 24:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 25:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i2 = ((byte[]) o2)[i3];
                    i2 = i2 & 255;
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).usesPaddingChar$2(i2);
                    if (i3 != 0) { block = 29; continue; }
                case 26:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape$2(arg1, i2, i6);
                    if (i3 != i8) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "expected padding character \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getPaddingChar();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).reportInvalidBase64Char(arg1, i2, i6, o0);
                    throw (Throwable) arg1;
                case 29:
                    i1 = i1 >> 4;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).append(i1);
                    block = 1; continue;
                case 30:
                    i1 = i1 << 6;
                    i1 = i1 | i4;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i4) { block = 32; continue; }
                case 31:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 32:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i9 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    i2 = ((byte[]) o2)[i4];
                    i2 = i2 & 255;
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char$2(i2);
                    if (i4 >= 0) { block = 41; continue; }
                case 33:
                    if (i4 == i8) { block = 39; continue; }
                case 34:
                    if (i2 != i3) { block = 38; continue; }
                case 35:
                    i1 = i1 >> i7;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).appendTwoBytes(i1);
                    i1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).usesPadding();
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 - i5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleBase64MissingPadding(arg1);
                case 37:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
                    return arg1;
                case 38:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape$2(arg1, i2, i6);
                case 39:
                    if (i4 != i8) { block = 41; continue; }
                case 40:
                    i1 = i1 >> 2;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).appendTwoBytes(i1);
                    block = 1; continue;
                case 41:
                    i1 = i1 << 6;
                    i1 = i1 | i4;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).appendThreeBytes(i1);
                    block = 1; continue;
            }
        }
    }

    /** _decodeCharForError(I)I */
    public static int _decodeCharForError(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 255;
                    i1 = 127;
                    if (i0 <= i1) { block = 18; continue; }
                case 1:
                    i1 = arg1 & 224;
                    i2 = 2;
                    i3 = 1;
                    i4 = 192;
                    if (i1 != i4) { block = 4; continue; }
                case 2:
                    i0 = arg1 & 31;
                case 3:
                    arg1 = i3;
                    block = 9; continue;
                case 4:
                    i1 = arg1 & 240;
                    i4 = 224;
                    if (i1 != i4) { block = 6; continue; }
                case 5:
                    i0 = arg1 & 15;
                    arg1 = i2;
                    block = 9; continue;
                case 6:
                    i1 = arg1 & 248;
                    i4 = 240;
                    if (i1 != i4) { block = 8; continue; }
                case 7:
                    i0 = arg1 & 7;
                    arg1 = 3;
                    block = 9; continue;
                case 8:
                    arg1 = arg1 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidInitial(arg1);
                    block = 3; continue;
                case 9:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).nextByte();
                    i4 = i1 & 192;
                    i5 = 128;
                    if (i4 == i5) { block = 11; continue; }
                case 10:
                    i4 = i1 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i4);
                case 11:
                    i0 = i0 << 6;
                    i1 = i1 & 63;
                    i0 = i0 | i1;
                    if (arg1 <= i3) { block = 18; continue; }
                case 12:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).nextByte();
                    i3 = i1 & 192;
                    if (i3 == i5) { block = 14; continue; }
                case 13:
                    i3 = i1 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i3);
                case 14:
                    i0 = i0 << 6;
                    i1 = i1 & 63;
                    i0 = i0 | i1;
                    if (arg1 <= i2) { block = 18; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).nextByte();
                    i1 = arg1 & 192;
                    if (i1 == i5) { block = 17; continue; }
                case 16:
                    i1 = arg1 & 255;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(i1);
                case 17:
                    i0 = i0 << 6;
                    arg1 = arg1 & 63;
                    i0 = i0 | arg1;
                case 18:
                    return i0;
            }
        }
    }

    /** _decodeEscaped()C */
    public static int _decodeEscaped(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    o2 = " in character escape sequence";
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o2, o0);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o0)[i1];
                    i1 = 34;
                    if (i0 == i1) { block = 27; continue; }
                case 4:
                    i1 = 47;
                    if (i0 == i1) { block = 27; continue; }
                case 5:
                    i1 = 92;
                    if (i0 == i1) { block = 27; continue; }
                case 6:
                    i1 = 98;
                    if (i0 == i1) { block = 26; continue; }
                case 7:
                    i1 = 102;
                    if (i0 == i1) { block = 25; continue; }
                case 8:
                    i1 = 110;
                    if (i0 == i1) { block = 24; continue; }
                case 9:
                    i1 = 114;
                    if (i0 == i1) { block = 23; continue; }
                case 10:
                    i1 = 116;
                    if (i0 == i1) { block = 22; continue; }
                case 11:
                    i1 = 117;
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeCharForError(i0);
                    i0 = (char) i0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleUnrecognizedCharacterEscape(i0);
                    return i0;
                case 13:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 14:
                    i3 = 4;
                    if (i0 >= i3) { block = 21; continue; }
                case 15:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i3 < i4) { block = 18; continue; }
                case 16:
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o2, o3);
                case 18:
                    o3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i3 = ((byte[]) o3)[i4];
                    i4 = api.com.fasterxml.jackson.core.io.CharTypes.charToHex(i3);
                    if (i4 >= 0) { block = 20; continue; }
                case 19:
                    i3 = i3 & 255;
                    o5 = "expected a hex-digit for character escape sequence";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i3, o5);
                case 20:
                    i1 = i1 << 4;
                    i1 = i1 | i4;
                    i0 = i0 + 1;
                    block = 14; continue;
                case 21:
                    i0 = (char) i1;
                    return i0;
                case 22:
                    i0 = 9;
                    return i0;
                case 23:
                    i0 = 13;
                    return i0;
                case 24:
                    i0 = 10;
                    return i0;
                case 25:
                    i0 = 12;
                    return i0;
                case 26:
                    i0 = 8;
                    return i0;
                case 27:
                    i0 = (char) i0;
                    return i0;
            }
        }
    }

    /** _finishAndReturnString()Ljava/lang/String; */
    public static Object _finishAndReturnString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).emptyAndGetCurrentSegment();
                    o2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icUTF8;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i4 = i4 + i0;
                    i3 = api.java.lang.Math.min(i3, i4);
                    o4 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i5 = 0;
                    o5 = null;
                case 3:
                    if (i0 >= i3) { block = 8; continue; }
                case 4:
                    i6 = ((byte[]) o4)[i0];
                    i6 = i6 & 255;
                    i7 = ((int[]) o2)[i6];
                    if (i7 == 0) { block = 7; continue; }
                case 5:
                    i2 = 34;
                    if (i6 != i2) { block = 8; continue; }
                case 6:
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentAndReturn(i5);
                    return o0;
                case 7:
                    i0 = i0 + 1;
                    i7 = i5 + 1;
                    i6 = (char) i6;
                    ((char[]) o1)[i5] = (char) i6;
                    i5 = i7;
                    block = 3; continue;
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishString2(o1, i5);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                    return o0;
            }
        }
    }

    /** _finishString()V */
    public static void _finishString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).emptyAndGetCurrentSegment();
                    o2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icUTF8;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i4 = i4 + i0;
                    i3 = api.java.lang.Math.min(i3, i4);
                    o4 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i5 = 0;
                    o5 = null;
                case 3:
                    if (i0 >= i3) { block = 8; continue; }
                case 4:
                    i6 = ((byte[]) o4)[i0];
                    i6 = i6 & 255;
                    i7 = ((int[]) o2)[i6];
                    if (i7 == 0) { block = 7; continue; }
                case 5:
                    i2 = 34;
                    if (i6 != i2) { block = 8; continue; }
                case 6:
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i5);
                    return;
                case 7:
                    i0 = i0 + 1;
                    i7 = i5 + 1;
                    i6 = (char) i6;
                    ((char[]) o1)[i5] = (char) i6;
                    i5 = i7;
                    block = 3; continue;
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishString2(o1, i5);
                    return;
            }
        }
    }

    /** _getText2(Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/String; */
    public static Object _getText2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) arg1).id();
                    i1 = 5;
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 7; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonToken) arg1).asString();
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).contentsAsString();
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) arg1).getCurrentName();
                    return arg1;
            }
        }
    }

    /** _handleApos()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _handleApos(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).emptyAndGetCurrentSegment();
                    o1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icUTF8;
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i5 < i6) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 3:
                    i5 = java.lang.reflect.Array.getLength(o0);
                    if (i4 < i5) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).finishCurrentSegment();
                    i4 = i3;
                case 5:
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i7 = java.lang.reflect.Array.getLength(o0);
                    i7 = i7 - i4;
                    i6 = i6 + i7;
                    if (i6 >= i5) { block = 7; continue; }
                case 6:
                    i5 = i6;
                case 7:
                    i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    if (i6 >= i5) { block = 1; continue; }
                case 8:
                    i7 = i6 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i7;
                    i6 = ((byte[]) o2)[i6];
                    i6 = i6 & 255;
                    i8 = 39;
                    if (i6 == i8) { block = 12; continue; }
                case 9:
                    i9 = ((int[]) o1)[i6];
                    if (i9 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i7 = i4 + 1;
                    i6 = (char) i6;
                    ((char[]) o0)[i4] = (char) i6;
                    i4 = i7;
                    block = 7; continue;
                case 12:
                    if (i6 != i8) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i4);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    return o0;
                case 14:
                    i5 = ((int[]) o1)[i6];
                    i8 = 1;
                    if (i5 == i8) { block = 29; continue; }
                case 15:
                    i8 = 2;
                    if (i5 == i8) { block = 28; continue; }
                case 16:
                    i9 = 3;
                    if (i5 == i9) { block = 25; continue; }
                case 17:
                    i7 = 4;
                    if (i5 == i7) { block = 21; continue; }
                case 18:
                    i5 = 32;
                    if (i6 >= i5) { block = 20; continue; }
                case 19:
                    o5 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i6, o5);
                case 20:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidChar(i6);
                    block = 30; continue;
                case 21:
                    i5 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeUtf8_4(i6);
                    i6 = i4 + 1;
                    i7 = i5 >> 10;
                    i8 = 55296;
                    i7 = i7 | i8;
                    i7 = (char) i7;
                    ((char[]) o0)[i4] = (char) i7;
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (i6 < i4) { block = 23; continue; }
                case 22:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).finishCurrentSegment();
                    i4 = i3;
                    block = 24; continue;
                case 23:
                    i4 = i6;
                case 24:
                    i5 = i5 & 1023;
                    i6 = 56320;
                    i6 = i6 | i5;
                    block = 30; continue;
                case 25:
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i5 = i5 - i7;
                    if (i5 < i8) { block = 27; continue; }
                case 26:
                    i6 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeUtf8_3fast(i6);
                    block = 30; continue;
                case 27:
                    i6 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeUtf8_3(i6);
                    block = 30; continue;
                case 28:
                    i6 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeUtf8_2(i6);
                    block = 30; continue;
                case 29:
                    i6 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeEscaped();
                case 30:
                    i5 = java.lang.reflect.Array.getLength(o0);
                    if (i4 < i5) { block = 32; continue; }
                case 31:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).finishCurrentSegment();
                    i4 = i3;
                case 32:
                    i5 = i4 + 1;
                    i6 = (char) i6;
                    ((char[]) o0)[i4] = (char) i6;
                    i4 = i5;
                    block = 1; continue;
            }
        }
    }

    /** _handleInvalidNumberStart(IZ)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _handleInvalidNumberStart(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 73;
                    if (arg1 != i0) { block = 18; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOFInValue(oA1);
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((byte[]) oA1)[i0];
                    i0 = 78;
                    if (arg1 != i0) { block = 8; continue; }
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    o0 = "-INF";
                    block = 12; continue;
                case 7:
                    o0 = "+INF";
                    block = 12; continue;
                case 8:
                    i0 = 110;
                    if (arg1 != i0) { block = 18; continue; }
                case 9:
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    o0 = "-Infinity";
                    block = 12; continue;
                case 11:
                    o0 = "+Infinity";
                case 12:
                    i1 = 3;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchToken(o0, i1);
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_NON_NUM_NUMBERS;
                    i1 = i1 & i2;
                    if (i1 == 0) { block = 17; continue; }
                case 13:
                    if (arg2 == 0) { block = 15; continue; }
                case 14:
                    lA1 = -4503599627370496L;
                    block = 16; continue;
                case 15:
                    lA1 = 9218868437227405312L;
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetAsNaN(o0, Double.longBitsToDouble(lA1));
                    return oA1;
                case 17:
                    o1 = "Non-standard token \'%s\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o1, o0);
                    block = 0; continue;
                case 18:
                    oA2 = "expected digit (0-9) to follow minus sign, for valid numeric value";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(arg1, oA2);
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** _handleOddName(I)Ljava/lang/String; */
    public static Object _handleOddName(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 39;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseAposName();
                    return oA1;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_UNQUOTED_NAMES;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeCharForError(arg1);
                    i0 = (char) i0;
                    o1 = "was expecting double-quote to start field name";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o1);
                case 5:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeUtf8JsNames();
                    i1 = ((int[]) o0)[arg1];
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o1);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 8:
                    i5 = 4;
                    if (i2 >= i5) { block = 10; continue; }
                case 9:
                    i2 = i2 + 1;
                    i4 = i4 << 8;
                    arg1 = arg1 | i4;
                    i4 = arg1;
                    block = 13; continue;
                case 10:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i3 < i2) { block = 12; continue; }
                case 11:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o1, i2);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = o1;
                case 12:
                    i2 = i3 + 1;
                    ((int[]) o1)[i3] = i4;
                    i3 = 1;
                    i4 = arg1;
                    i7 = i3;
                    i3 = i2;
                    i2 = i7;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i5) { block = 16; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (arg1 != 0) { block = 16; continue; }
                case 15:
                    oA1 = " in field name";
                    o5 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(oA1, o5);
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = ((byte[]) oA1)[i5];
                    arg1 = arg1 & 255;
                    i6 = ((int[]) o0)[arg1];
                    if (i6 == 0) { block = 24; continue; }
                case 17:
                    if (i2 <= 0) { block = 21; continue; }
                case 18:
                    arg1 = java.lang.reflect.Array.getLength(o1);
                    if (i3 < arg1) { block = 20; continue; }
                case 19:
                    arg1 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o1, arg1);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = o1;
                case 20:
                    arg1 = i3 + 1;
                    ((int[]) o1)[i3] = i4;
                    i3 = arg1;
                case 21:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) oA1).findName(o1, i3);
                    if (oA1 != null) { block = 23; continue; }
                case 22:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).addName(o1, i3, i2);
                case 23:
                    return oA1;
                case 24:
                    i5 = i5 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    block = 8; continue;
            }
        }
    }

    /** _handleUnexpectedValue(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _handleUnexpectedValue(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 39;
                    if (arg1 == i0) { block = 24; continue; }
                case 1:
                    i0 = 73;
                    i1 = 1;
                    if (arg1 == i0) { block = 21; continue; }
                case 2:
                    i0 = 78;
                    if (arg1 == i0) { block = 18; continue; }
                case 3:
                    i0 = 93;
                    if (arg1 == i0) { block = 12; continue; }
                case 4:
                    i0 = 125;
                    if (arg1 == i0) { block = 17; continue; }
                case 5:
                    i0 = 43;
                    if (arg1 == i0) { block = 8; continue; }
                case 6:
                    i0 = 44;
                    if (arg1 == i0) { block = 14; continue; }
                case 7:
                    block = 26; continue;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 11; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (arg1 != 0) { block = 11; continue; }
                case 10:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOFInValue(oA1);
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((byte[]) oA1)[i0];
                    arg1 = arg1 & 255;
                    i0 = 0;
                    o0 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleInvalidNumberStart(arg1, i0);
                    return oA1;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 26; continue;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inRoot();
                    if (i0 != 0) { block = 17; continue; }
                case 15:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_MISSING;
                    i0 = i0 & i2;
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = arg1 - i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    return oA1;
                case 17:
                    o0 = "expected a value";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                    block = 24; continue;
                case 18:
                    o0 = "NaN";
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchToken(o0, i1);
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_NON_NUM_NUMBERS;
                    i1 = i1 & i2;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    l1 = 9221120237041090560L;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetAsNaN(o0, Double.longBitsToDouble(l1));
                    return oA1;
                case 20:
                    o0 = "Non-standard token \'NaN\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                    block = 26; continue;
                case 21:
                    o0 = "Infinity";
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchToken(o0, i1);
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_NON_NUM_NUMBERS;
                    i1 = i1 & i2;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    l1 = 9218868437227405312L;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetAsNaN(o0, Double.longBitsToDouble(l1));
                    return oA1;
                case 23:
                    o0 = "Non-standard token \'Infinity\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                    block = 26; continue;
                case 24:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleApos();
                    return oA1;
                case 26:
                    i0 = api.java.lang.Character.isJavaIdentifierStart$2(arg1);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = (char) arg1;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonTokenList();
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidToken(o0, o1);
                case 28:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "expected a valid value ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonValueList();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** _loadMore()Z */
    public static int _loadMore(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputStream;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = ((api.java.io.InputStream) o0).read(o2, i1, i3);
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    l3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
                    l5 = (long) i2;
                    l3 = l3 + l5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed = l3;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
                    i3 = i3 - i2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i3;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nameStartOffset;
                    i3 = i3 - i2;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nameStartOffset = i3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd = i0;
                    i0 = 1;
                    return i0;
                case 5:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeInput();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "InputStream.read() returned 0 characters when trying to read ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " bytes";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    return i1;
            }
        }
    }

    /** _loadMoreGuaranteed()V */
    public static void _loadMoreGuaranteed(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF();
                case 2:
                    return;
            }
        }
    }

    /** _matchFalse()V */
    public static void _matchFalse(Object self) throws Throwable {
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
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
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
                    return;
                case 9:
                    o0 = "false";
                    i1 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchToken2(o0, i1);
                    return;
            }
        }
    }

    /** _matchNull()V */
    public static void _matchNull(Object self) throws Throwable {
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
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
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
                    return;
                case 8:
                    o0 = "null";
                    i1 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchToken2(o0, i1);
                    return;
            }
        }
    }

    /** _matchToken(Ljava/lang/String;I)V */
    public static void _matchToken(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 + i0;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchToken2(arg1, arg2);
                    return;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((byte[]) o1)[i2];
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.java.lang.String) arg1).substring(i1, arg2);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidToken(o1);
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg2 = arg2 + 1;
                    if (arg2 < i0) { block = 2; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i1 = 48;
                    if (i0 < i1) { block = 9; continue; }
                case 6:
                    i1 = 93;
                    if (i0 == i1) { block = 9; continue; }
                case 7:
                    i1 = 125;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._checkMatchEnd(arg1, arg2, i0);
                case 9:
                    return;
            }
        }
    }

    /** _matchTrue()V */
    public static void _matchTrue(Object self) throws Throwable {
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
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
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
                    return;
                case 8:
                    o0 = "true";
                    i1 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchToken2(o0, i1);
                    return;
            }
        }
    }

    /** _parseAposName()Ljava/lang/String; */
    public static Object _parseAposName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ": was expecting closing \'\'\' for field name";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i1 = 39;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    o0 = "";
                    return o0;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
                    o3 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icLatin1;
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                    i6 = i5;
                    i7 = i6;
                case 6:
                    if (i0 != i1) { block = 14; continue; }
                case 7:
                    if (i5 <= 0) { block = 11; continue; }
                case 8:
                    i0 = java.lang.reflect.Array.getLength(o2);
                    if (i6 < i0) { block = 10; continue; }
                case 9:
                    i0 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o2, i0);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = o2;
                case 10:
                    i0 = i6 + 1;
                    i1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._padLastQuad(i7, i5);
                    ((int[]) o2)[i6] = i1;
                    i6 = i0;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols;
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).findName(o2, i6);
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).addName(o2, i6, i5);
                case 13:
                    return o0;
                case 14:
                    i8 = ((int[]) o3)[i0];
                    i9 = 4;
                    i10 = 1;
                    if (i8 == 0) { block = 32; continue; }
                case 15:
                    i8 = 34;
                    if (i0 == i8) { block = 32; continue; }
                case 16:
                    i8 = 92;
                    if (i0 == i8) { block = 18; continue; }
                case 17:
                    o8 = "name";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i0, o8);
                    block = 19; continue;
                case 18:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeEscaped();
                case 19:
                    i8 = 127;
                    if (i0 <= i8) { block = 32; continue; }
                case 20:
                    if (i5 < i9) { block = 24; continue; }
                case 21:
                    i5 = java.lang.reflect.Array.getLength(o2);
                    if (i6 < i5) { block = 23; continue; }
                case 22:
                    i5 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o2, i5);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = o2;
                case 23:
                    i5 = i6 + 1;
                    ((int[]) o2)[i6] = i7;
                    i7 = i4;
                    i6 = i5;
                    i5 = i7;
                case 24:
                    i8 = 2048;
                    if (i0 >= i8) { block = 26; continue; }
                case 25:
                    i7 = i7 << 8;
                    i8 = i0 >> 6;
                    i8 = i8 | 192;
                    i7 = i7 | i8;
                    i5 = i5 + 1;
                    block = 31; continue;
                case 26:
                    i7 = i7 << 8;
                    i8 = i0 >> 12;
                    i8 = i8 | 224;
                    i7 = i7 | i8;
                    i5 = i5 + 1;
                    if (i5 < i9) { block = 30; continue; }
                case 27:
                    i5 = java.lang.reflect.Array.getLength(o2);
                    if (i6 < i5) { block = 29; continue; }
                case 28:
                    i5 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o2, i5);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = o2;
                case 29:
                    i5 = i6 + 1;
                    ((int[]) o2)[i6] = i7;
                    i7 = i4;
                    i6 = i5;
                    i5 = i7;
                case 30:
                    i7 = i7 << 8;
                    i8 = i0 >> 6;
                    i8 = i8 & 63;
                    i8 = i8 | 128;
                    i7 = i7 | i8;
                    i5 = i5 + i10;
                case 31:
                    i0 = i0 & 63;
                    i0 = i0 | 128;
                case 32:
                    if (i5 >= i9) { block = 34; continue; }
                case 33:
                    i5 = i5 + 1;
                    i7 = i7 << 8;
                    i0 = i0 | i7;
                    i7 = i0;
                    block = 37; continue;
                case 34:
                    i5 = java.lang.reflect.Array.getLength(o2);
                    if (i6 < i5) { block = 36; continue; }
                case 35:
                    i5 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o2, i5);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = o2;
                case 36:
                    i5 = i6 + 1;
                    ((int[]) o2)[i6] = i7;
                    i7 = i0;
                    i6 = i5;
                    i5 = i10;
                case 37:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i8 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i8) { block = 40; continue; }
                case 38:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 40; continue; }
                case 39:
                    o0 = " in field name";
                    o8 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o8);
                case 40:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i8 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i9 = i8 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    i0 = ((byte[]) o0)[i8];
                    i0 = i0 & 255;
                    block = 6; continue;
            }
        }
    }

    /** _parseFloatThatStartsWithPeriod()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseFloatThatStartsWithPeriod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.json.JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o0).mappedFeature();
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).isEnabled(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 46;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleUnexpectedValue(i0);
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).emptyAndGetCurrentSegment();
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 46;
                    o1 = self;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o1)._parseFloat(o2, i3, i4, i5, i6);
                    return o0;
            }
        }
    }

    /** _parseName(I)Ljava/lang/String; */
    public static Object _parseName(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 34;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleOddName(arg1);
                    return oA1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = arg1 + 13;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 <= i2) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).slowParseName();
                    return oA1;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    o2 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icLatin1;
                    i3 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i4 = ((byte[]) o1)[arg1];
                    i4 = i4 & 255;
                    i5 = ((int[]) o2)[i4];
                    if (i5 != 0) { block = 22; continue; }
                case 5:
                    i5 = arg1 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i3 = ((byte[]) o1)[i3];
                    i3 = i3 & 255;
                    i6 = ((int[]) o2)[i3];
                    if (i6 != 0) { block = 19; continue; }
                case 6:
                    i4 = i4 << 8;
                    i3 = i3 | i4;
                    i4 = arg1 + 3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i5 = ((byte[]) o1)[i5];
                    i5 = i5 & 255;
                    i6 = ((int[]) o2)[i5];
                    if (i6 != 0) { block = 16; continue; }
                case 7:
                    i3 = i3 << 8;
                    i3 = i3 | i5;
                    i5 = arg1 + 4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i4 = ((byte[]) o1)[i4];
                    i4 = i4 & 255;
                    i6 = ((int[]) o2)[i4];
                    if (i6 != 0) { block = 13; continue; }
                case 8:
                    i3 = i3 << 8;
                    i3 = i3 | i4;
                    arg1 = arg1 + 5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    arg1 = ((byte[]) o1)[i5];
                    arg1 = arg1 & 255;
                    i1 = ((int[]) o2)[arg1];
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1 = i3;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseMediumName(arg1);
                    return oA1;
                case 10:
                    i1 = 4;
                    if (arg1 != i0) { block = 12; continue; }
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i3, i1);
                    return oA1;
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(i3, arg1, i1);
                    return oA1;
                case 13:
                    arg1 = 3;
                    if (i4 != i0) { block = 15; continue; }
                case 14:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i3, arg1);
                    return oA1;
                case 15:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(i3, i4, arg1);
                    return oA1;
                case 16:
                    arg1 = 2;
                    if (i5 != i0) { block = 18; continue; }
                case 17:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i3, arg1);
                    return oA1;
                case 18:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(i3, i5, arg1);
                    return oA1;
                case 19:
                    arg1 = 1;
                    if (i3 != i0) { block = 21; continue; }
                case 20:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i4, arg1);
                    return oA1;
                case 21:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(i4, i3, arg1);
                    return oA1;
                case 22:
                    if (i4 != i0) { block = 24; continue; }
                case 23:
                    oA1 = "";
                    return oA1;
                case 24:
                    arg1 = 0;
                    oA1 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(arg1, i4, arg1);
                    return oA1;
            }
        }
    }

    /** _parseNegNumber()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseNegNumber(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).emptyAndGetCurrentSegment();
                    i0 = 45;
                    i1 = 0;
                    o1 = null;
                    ((char[]) o2)[i1] = (char) i0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((byte[]) o0)[i1];
                    i0 = i0 & 255;
                    i1 = 57;
                    i3 = 48;
                    i4 = 1;
                    if (i0 > i3) { block = 6; continue; }
                case 3:
                    if (i0 == i3) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleInvalidNumberStart(i0, i4);
                    return o0;
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._verifyNoLeadingZeroes();
                    block = 8; continue;
                case 6:
                    if (i0 <= i1) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleInvalidNumberStart(i0, i4);
                    return o0;
                case 8:
                    i0 = (char) i0;
                    ((char[]) o2)[i4] = (char) i0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = java.lang.reflect.Array.getLength(o2);
                    i5 = i5 + i6;
                    i6 = 2;
                    i5 = i5 - i6;
                    i0 = api.java.lang.Math.min(i0, i5);
                    i7 = i4;
                case 9:
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    if (i5 < i0) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseNumber2(o2, i6, i4, i7);
                    return o0;
                case 11:
                    o8 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i9 = i5 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    i8 = ((byte[]) o8)[i5];
                    i8 = i8 & 255;
                    if (i8 < i3) { block = 15; continue; }
                case 12:
                    if (i8 <= i1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i7 = i7 + 1;
                    i5 = i6 + 1;
                    i8 = (char) i8;
                    ((char[]) o2)[i6] = (char) i8;
                    i6 = i5;
                    block = 9; continue;
                case 15:
                    i0 = 46;
                    if (i8 == i0) { block = 22; continue; }
                case 16:
                    i0 = 101;
                    if (i8 == i0) { block = 22; continue; }
                case 17:
                    i0 = 69;
                    if (i8 != i0) { block = 19; continue; }
                case 18:
                    block = 22; continue;
                case 19:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i6);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inRoot();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._verifyRootSpace(i8);
                case 21:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetInt(i4, i7);
                    return o0;
                case 22:
                    i5 = 1;
                    o1 = self;
                    i3 = i6;
                    i4 = i8;
                    i6 = i7;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o1)._parseFloat(o2, i3, i4, i5, i6);
                    return o0;
            }
        }
    }

    /** _parsePosNumber(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parsePosNumber(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).emptyAndGetCurrentSegment();
                    i0 = 48;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._verifyNoLeadingZeroes();
                case 2:
                    arg1 = (char) arg1;
                    i1 = 0;
                    o1 = null;
                    ((char[]) o2)[i1] = (char) arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = java.lang.reflect.Array.getLength(o2);
                    i3 = i3 + i4;
                    i4 = 1;
                    i3 = i3 - i4;
                    arg1 = api.java.lang.Math.min(arg1, i3);
                    i3 = i4;
                    i6 = i3;
                case 3:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    if (i4 < arg1) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseNumber2(o2, i3, i1, i6);
                    return oA1;
                case 5:
                    o5 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i7 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i7;
                    i5 = ((byte[]) o5)[i4];
                    i5 = i5 & 255;
                    if (i5 < i0) { block = 9; continue; }
                case 6:
                    i7 = 57;
                    if (i5 <= i7) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i6 = i6 + 1;
                    i4 = i3 + 1;
                    i5 = (char) i5;
                    ((char[]) o2)[i3] = (char) i5;
                    i3 = i4;
                    block = 3; continue;
                case 9:
                    arg1 = 46;
                    if (i5 == arg1) { block = 16; continue; }
                case 10:
                    arg1 = 101;
                    if (i5 == arg1) { block = 16; continue; }
                case 11:
                    arg1 = 69;
                    if (i5 != arg1) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).setCurrentLength(i3);
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) oA1).inRoot();
                    if (arg1 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._verifyRootSpace(i5);
                case 15:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetInt(i1, i6);
                    return oA1;
                case 16:
                    arg1 = 0;
                    oA1 = null;
                    o1 = self;
                    i4 = i5;
                    i5 = arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o1)._parseFloat(o2, i3, i4, i5, i6);
                    return oA1;
            }
        }
    }

    /** _readBinary(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/OutputStream;[B)I */
    public static int _readBinary(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o9 = null, o10 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = 3;
                    i4 = i4 - i5;
                    i6 = 0;
                    o6 = null;
                    i7 = i6;
                    i8 = i7;
                case 1:
                    i9 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputEnd;
                    if (i9 < i10) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 3:
                    o9 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._inputBuffer;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i11 = i10 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i11;
                    i9 = ((byte[]) o9)[i10];
                    i9 = i9 & 255;
                    i10 = 32;
                    if (i9 <= i10) { block = 8; continue; }
                case 4:
                    i10 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).decodeBase64Char$2(i9);
                    i11 = 34;
                    if (i10 >= 0) { block = 9; continue; }
                case 5:
                    if (i9 != i11) { block = 7; continue; }
                case 6:
                    block = 39; continue;
                case 7:
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape$2(o1, i9, i6);
                    if (i10 >= 0) { block = 9; continue; }
                case 8:
                    i11 = i5;
                    block = 46; continue;
                case 9:
                    if (i7 <= i4) { block = 11; continue; }
                case 10:
                    i8 = i8 + i7;
                    ((api.java.io.OutputStream) o2).write(o3, i6, i7);
                    i7 = i6;
                case 11:
                    i9 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputEnd;
                    if (i9 < i12) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 13:
                    o9 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._inputBuffer;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i13 = i12 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i13;
                    i9 = ((byte[]) o9)[i12];
                    i9 = i9 & 255;
                    i12 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).decodeBase64Char$2(i9);
                    i13 = 1;
                    if (i12 >= 0) { block = 15; continue; }
                case 14:
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape$2(o1, i9, i13);
                case 15:
                    i9 = i10 << 6;
                    i9 = i9 | i12;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputEnd;
                    if (i10 < i12) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 17:
                    o10 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._inputBuffer;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i14 = i12 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i14;
                    i10 = ((byte[]) o10)[i12];
                    i10 = i10 & 255;
                    i12 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).decodeBase64Char$2(i10);
                    i14 = -2;
                    i15 = 2;
                    if (i12 >= 0) { block = 32; continue; }
                case 18:
                    if (i12 == i14) { block = 24; continue; }
                case 19:
                    if (i10 != i11) { block = 23; continue; }
                case 20:
                    i4 = i9 >> 4;
                    i5 = i7 + 1;
                    i4 = (byte) i4;
                    ((byte[]) o3)[i7] = (byte) i4;
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).usesPadding();
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i4 = i4 - i13;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleBase64MissingPadding(arg1);
                case 22:
                    i7 = i5;
                    block = 39; continue;
                case 23:
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape$2(o1, i10, i15);
                case 24:
                    if (i12 != i14) { block = 32; continue; }
                case 25:
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i11 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputEnd;
                    if (i10 < i11) { block = 27; continue; }
                case 26:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 27:
                    o10 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._inputBuffer;
                    i11 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i12 = i11 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i12;
                    i10 = ((byte[]) o10)[i11];
                    i10 = i10 & 255;
                    i11 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).usesPaddingChar$2(i10);
                    if (i11 != 0) { block = 31; continue; }
                case 28:
                    i11 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape$2(o1, i10, i5);
                    if (i11 != i14) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "expected padding character \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getPaddingChar();
                    ((api.java.lang.StringBuilder) o2).append$2(i3);
                    o3 = "\'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0).reportInvalidBase64Char(o1, i10, i5, o2);
                    throw (Throwable) o1;
                case 31:
                    i9 = i9 >> 4;
                    i10 = i7 + 1;
                    i9 = (byte) i9;
                    ((byte[]) o3)[i7] = (byte) i9;
                    i7 = i10;
                    block = 1; continue;
                case 32:
                    i9 = i9 << 6;
                    i9 = i9 | i12;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputEnd;
                    if (i10 < i12) { block = 34; continue; }
                case 33:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                case 34:
                    o10 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._inputBuffer;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i5 = i12 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i5;
                    i5 = ((byte[]) o10)[i12];
                    i5 = i5 & 255;
                    i10 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).decodeBase64Char$2(i5);
                    if (i10 >= 0) { block = 47; continue; }
                case 35:
                    if (i10 == i14) { block = 43; continue; }
                case 36:
                    if (i5 != i11) { block = 42; continue; }
                case 37:
                    i4 = i9 >> 2;
                    i5 = i7 + 1;
                    i9 = i9 >> 10;
                    i9 = (byte) i9;
                    ((byte[]) o3)[i7] = (byte) i9;
                    i7 = i7 + i15;
                    i4 = (byte) i4;
                    ((byte[]) o3)[i5] = (byte) i4;
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).usesPadding();
                    if (i4 == 0) { block = 39; continue; }
                case 38:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i4 = i4 - i13;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleBase64MissingPadding(arg1);
                case 39:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._tokenIncomplete = i6;
                    if (i7 <= 0) { block = 41; continue; }
                case 40:
                    i8 = i8 + i7;
                    ((api.java.io.OutputStream) o2).write(o3, i6, i7);
                case 41:
                    return i8;
                case 42:
                    i11 = 3;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape$2(o1, i5, i11);
                    block = 44; continue;
                case 43:
                    i11 = 3;
                case 44:
                    if (i10 != i14) { block = 48; continue; }
                case 45:
                    i5 = i9 >> 2;
                    i10 = i7 + 1;
                    i9 = i9 >> 10;
                    i9 = (byte) i9;
                    ((byte[]) o3)[i7] = (byte) i9;
                    i7 = i7 + 2;
                    i5 = (byte) i5;
                    ((byte[]) o3)[i10] = (byte) i5;
                case 46:
                    i5 = i11;
                    block = 1; continue;
                case 47:
                    i11 = 3;
                case 48:
                    i5 = i9 << 6;
                    i5 = i5 | i10;
                    i9 = i7 + 1;
                    i10 = i5 >> 16;
                    i10 = (byte) i10;
                    ((byte[]) o3)[i7] = (byte) i10;
                    i10 = i7 + 2;
                    i12 = i5 >> 8;
                    i12 = (byte) i12;
                    ((byte[]) o3)[i9] = (byte) i12;
                    i7 = i7 + 3;
                    i5 = (byte) i5;
                    ((byte[]) o3)[i10] = (byte) i5;
                    block = 46; continue;
            }
        }
    }

    /** _releaseBuffers()V */
    public static void _releaseBuffers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).$parent$_releaseBuffers();
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols;
                    ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).release();
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._bufferRecyclable;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.NO_BYTES;
                    if (o0 == o1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer = o1;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).releaseReadIOBuffer(o0);
                case 4:
                    return;
            }
        }
    }

    /** _reportInvalidChar(I)V */
    public static void _reportInvalidChar(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(arg1);
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidInitial(arg1);
                    return;
            }
        }
    }

    /** _reportInvalidInitial(I)V */
    public static void _reportInvalidInitial(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Invalid UTF-8 start byte 0x";
        ((api.java.lang.StringBuilder) o0).append(o1);
        oA1 = api.java.lang.Integer.toHexString(arg1);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA1);
        return;
    }

    /** _reportInvalidOther(I)V */
    public static void _reportInvalidOther(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Invalid UTF-8 middle byte 0x";
        ((api.java.lang.StringBuilder) o0).append(o1);
        oA1 = api.java.lang.Integer.toHexString(arg1);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA1);
        return;
    }

    /** _reportInvalidOther(II)V */
    public static void _reportInvalidOther$2(Object self, int arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidOther(arg1);
        return;
    }

    /** _reportInvalidToken(Ljava/lang/String;)V */
    public static void _reportInvalidToken(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonTokenList();
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidToken(arg1, o0);
        return;
    }

    /** _reportInvalidToken(Ljava/lang/String;I)V */
    public static void _reportInvalidToken$2(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
        oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonTokenList();
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidToken(arg1, oA2);
        return;
    }

    /** _reportInvalidToken(Ljava/lang/String;Ljava/lang/String;)V */
    public static void _reportInvalidToken$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init$2(arg1);
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (iA1 < i1) { block = 3; continue; }
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (iA1 == 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    iA1 = ((byte[]) arg1)[i1];
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeCharForError(iA1);
                    iA1 = (char) iA1;
                    i1 = api.java.lang.Character.isJavaIdentifierPart(iA1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    ((api.java.lang.StringBuilder) o0).append$2(iA1);
                    iA1 = ((api.java.lang.StringBuilder) o0).length();
                    i1 = 256;
                    if (iA1 < i1) { block = 1; continue; }
                case 6:
                    arg1 = "...";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                case 7:
                    arg1 = "Unrecognized token \'%s\': was expecting %s";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(arg1, o0, arg2);
                    return;
            }
        }
    }

    /** _skipCR()V */
    public static void _skipCR(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((byte[]) o0)[i1];
                    i2 = 10;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i0;
                    return;
            }
        }
    }

    /** _skipString()V */
    public static void _skipString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i0;
                    o0 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icUTF8;
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMoreGuaranteed();
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                case 3:
                    if (i2 >= i3) { block = 19; continue; }
                case 4:
                    i4 = i2 + 1;
                    i2 = ((byte[]) o1)[i2];
                    i2 = i2 & 255;
                    i5 = ((int[]) o0)[i2];
                    if (i5 == 0) { block = 18; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i3 = 34;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i3 = 1;
                    if (i5 == i3) { block = 17; continue; }
                case 8:
                    i3 = 2;
                    if (i5 == i3) { block = 16; continue; }
                case 9:
                    i3 = 3;
                    if (i5 == i3) { block = 15; continue; }
                case 10:
                    i3 = 4;
                    if (i5 == i3) { block = 14; continue; }
                case 11:
                    i3 = 32;
                    if (i2 >= i3) { block = 13; continue; }
                case 12:
                    o3 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i2, o3);
                    block = 1; continue;
                case 13:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._reportInvalidChar(i2);
                    block = 1; continue;
                case 14:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_4(i2);
                    block = 1; continue;
                case 15:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_3();
                    block = 1; continue;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipUtf8_2();
                    block = 1; continue;
                case 17:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeEscaped();
                    block = 1; continue;
                case 18:
                    i2 = i4;
                    block = 3; continue;
                case 19:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    block = 1; continue;
            }
        }
    }

    /** finishToken()V */
    public static void finishToken(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i0;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishString();
                case 2:
                    return;
            }
        }
    }

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public static Object getBinaryValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Current token (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    try {
                        o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeBase64(arg1);
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = o0;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = iA1;
                    block = 10; continue;
                case 7:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to decode VALUE_STRING as base64 (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "): ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(arg1);
                    throw (Throwable) arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getByteArrayBuilder();
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).getText();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._decodeBase64(o1, o0, arg1);
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    return arg1;
            }
        }
    }

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public static Object getCodec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._objectCodec;
        return o0;
    }

    /** getCurrentLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getCurrentLocation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0;
        long l3 = 0L, l5 = 0L;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
        i0 = i0 - i1;
        i8 = i0 + 1;
        o0 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
        o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
        l3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        l5 = (long) i1;
        l3 = l3 + l5;
        l5 = -1L;
        i7 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
        o1 = o0;
        ((api.com.fasterxml.jackson.core.JsonLocation) o1).$init(o2, l3, l5, i7, i8);
        return o0;
    }

    /** getInputSource()Ljava/lang/Object; */
    public static Object getInputSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputStream;
        return o0;
    }

    /** getReadCapabilities()Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object getReadCapabilities(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.base.ParserBase.JSON_READ_CAPABILITIES;
        return o0;
    }

    /** getText(Ljava/io/Writer;)I */
    public static int getText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i2;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishString();
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    iA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsToWriter(arg1);
                    return iA1;
                case 4:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentName();
                    ((api.java.io.Writer) arg1).write(o0);
                    iA1 = ((api.java.lang.String) o0).length();
                    return iA1;
                case 6:
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isNumeric();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    iA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsToWriter(arg1);
                    return iA1;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).asCharArray();
                    ((api.java.io.Writer) arg1).write$2(o0);
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    return iA1;
                case 10:
                    return i2;
            }
        }
    }

    /** getText()Ljava/lang/String; */
    public static Object getText$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishAndReturnString();
                    return o0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._getText2(o0);
                    return o0;
            }
        }
    }

    /** getTextCharacters()[C */
    public static Object getTextCharacters(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 == null) { block = 16; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 5;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 9; continue; }
                case 2:
                    i1 = 6;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 7;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 8;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).asCharArray();
                    return o0;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i2;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishString();
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getTextBuffer();
                    return o0;
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied;
                    if (i0 != 0) { block = 15; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentName();
                    i1 = ((api.java.lang.String) o0).length();
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer;
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    o3 = ((api.com.fasterxml.jackson.core.io.IOContext) o3).allocNameCopyBuffer(i1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer = o3;
                    block = 14; continue;
                case 12:
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i3 >= i1) { block = 14; continue; }
                case 13:
                    o3 = new char[i1];
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer = o3;
                case 14:
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer;
                    ((api.java.lang.String) o0).getChars(i2, i1, o3, i2);
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied = i0;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer;
                    return o0;
                case 16:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getTextLength()I */
    public static int getTextLength(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i2 = 5;
                    if (i0 == i2) { block = 9; continue; }
                case 2:
                    i2 = 6;
                    if (i0 == i2) { block = 6; continue; }
                case 3:
                    i1 = 7;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 8;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).asCharArray();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    return i0;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishString();
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).size();
                    return i0;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentName();
                    i0 = ((api.java.lang.String) o0).length();
                    return i0;
                case 10:
                    return i1;
            }
        }
    }

    /** getTextOffset()I */
    public static int getTextOffset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i2 = 6;
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    i2 = 7;
                    if (i0 == i2) { block = 7; continue; }
                case 3:
                    i2 = 8;
                    if (i0 == i2) { block = 7; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishString();
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getTextOffset();
                    return i0;
                case 8:
                    return i1;
            }
        }
    }

    /** getTokenLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getTokenLocation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o13 = null, o14 = null;
        int i2 = 0, i3 = 0, i11 = 0, i12 = 0, i19 = 0, i20 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l7 = 0L, l9 = 0L, l15 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) o0)._currToken;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    l1 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._currInputProcessed;
                    i3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._nameStartOffset;
                    i3 = i3 + -1;
                    l3 = (long) i3;
                    l7 = l1 + l3;
                    o1 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
                    o6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
                    i11 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._nameStartRow;
                    i12 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0)._nameStartCol;
                    l9 = -1L;
                    o5 = o1;
                    ((api.com.fasterxml.jackson.core.JsonLocation) o5).$init(o6, l7, l9, i11, i12);
                    return o1;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
                    o14 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
                    l2 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._tokenInputTotal;
                    l4 = 1L;
                    l15 = l2 - l4;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._tokenInputCol;
                    l17 = -1L;
                    o13 = o1;
                    i19 = i2;
                    i20 = i3;
                    ((api.com.fasterxml.jackson.core.JsonLocation) o13).$init(o14, l15, l17, i19, i20);
                    return o1;
            }
        }
    }

    /** getValueAsInt()I */
    public static int getValueAsInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).$parent$getValueAsInt(i0);
                    return i0;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 1;
                    if (i1 != 0) { block = 9; continue; }
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseIntValue();
                    return i0;
                case 7:
                    i0 = i0 & 1;
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).convertNumberToInt();
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    return i0;
            }
        }
    }

    /** getValueAsInt(I)I */
    public static int getValueAsInt$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).$parent$getValueAsInt(arg1);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = arg1 & 1;
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    if (arg1 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseIntValue();
                    return arg1;
                case 7:
                    arg1 = arg1 & 1;
                    if (arg1 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).convertNumberToInt();
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    return arg1;
            }
        }
    }

    /** getValueAsString()Ljava/lang/String; */
    public static Object getValueAsString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishAndReturnString();
                    return o0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                    return o0;
                case 4:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getCurrentName();
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).$parent$getValueAsString(o0);
                    return o0;
            }
        }
    }

    /** getValueAsString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getValueAsString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = iA1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishAndReturnString();
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).contentsAsString();
                    return arg1;
                case 4:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getCurrentName();
                    return arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).$parent$getValueAsString(arg1);
                    return arg1;
            }
        }
    }

    /** nextBooleanValue()Ljava/lang/Boolean; */
    public static Object nextBooleanValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 10; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o2;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.Boolean.TRUE;
                    return o0;
                case 3:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.Boolean.FALSE;
                    return o0;
                case 5:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildArrayContext(i1, i3);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                    block = 9; continue;
                case 7:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildObjectContext(i1, i3);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                case 9:
                    return o2;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    if (o0 != o1) { block = 12; continue; }
                case 11:
                    o0 = api.java.lang.Boolean.TRUE;
                    return o0;
                case 12:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    if (o0 != o1) { block = 14; continue; }
                case 13:
                    o0 = api.java.lang.Boolean.FALSE;
                    return o0;
                case 14:
                    return o2;
            }
        }
    }

    /** nextFieldName()Ljava/lang/String; */
    public static Object nextFieldName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nextAfterName();
                    return o2;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipString();
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWSOrEnd();
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).close();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o2;
                    return o2;
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = o2;
                    i3 = 93;
                    if (i0 != i3) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeArrayScope();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o2;
                case 8:
                    i4 = 125;
                    if (i0 != i4) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeObjectScope();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o2;
                case 10:
                    o5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i5 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o5).expectComma();
                    if (i5 == 0) { block = 17; continue; }
                case 11:
                    i5 = 44;
                    if (i0 == i5) { block = 13; continue; }
                case 12:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "was expecting comma to separate ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o6 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o6).typeDesc();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = " entries";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o5);
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWS();
                    i5 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i6 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_TRAILING_COMMA;
                    i5 = i5 & i6;
                    if (i5 == 0) { block = 17; continue; }
                case 14:
                    if (i0 == i3) { block = 16; continue; }
                case 15:
                    if (i0 != i4) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeScope(i0);
                    return o2;
                case 17:
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i3 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o3).inObject();
                    if (i3 != 0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nextTokenNotInObject(i0);
                    return o2;
                case 19:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateNameLocation();
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseName(i0);
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o2).setCurrentName(o0);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o1;
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon();
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    i2 = 34;
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    i1 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i1;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o1;
                    return o0;
                case 21:
                    i2 = 45;
                    if (i1 == i2) { block = 37; continue; }
                case 22:
                    i2 = 46;
                    if (i1 == i2) { block = 36; continue; }
                case 23:
                    i2 = 91;
                    if (i1 == i2) { block = 35; continue; }
                case 24:
                    i2 = 102;
                    if (i1 == i2) { block = 34; continue; }
                case 25:
                    i2 = 110;
                    if (i1 == i2) { block = 33; continue; }
                case 26:
                    i2 = 116;
                    if (i1 == i2) { block = 32; continue; }
                case 27:
                    i2 = 123;
                    if (i1 == i2) { block = 31; continue; }
                case 28:
                    switch (i1) {
                        case 48: block = 30; continue;
                        case 49: block = 30; continue;
                        case 50: block = 30; continue;
                        case 51: block = 30; continue;
                        case 52: block = 30; continue;
                        case 53: block = 30; continue;
                        case 54: block = 30; continue;
                        case 55: block = 30; continue;
                        case 56: block = 30; continue;
                        case 57: block = 30; continue;
                    }
                case 29:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleUnexpectedValue(i1);
                    block = 38; continue;
                case 30:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parsePosNumber(i1);
                    block = 38; continue;
                case 31:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    block = 38; continue;
                case 32:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchTrue();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    block = 38; continue;
                case 33:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchNull();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    block = 38; continue;
                case 34:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchFalse();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    block = 38; continue;
                case 35:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    block = 38; continue;
                case 36:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseFloatThatStartsWithPeriod();
                    block = 38; continue;
                case 37:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseNegNumber();
                case 38:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o1;
                    return o0;
            }
        }
    }

    /** nextFieldName(Lcom/fasterxml/jackson/core/SerializableString;)Z */
    public static int nextFieldName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nextAfterName();
                    return i0;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipString();
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWSOrEnd();
                    i2 = 0;
                    o2 = null;
                    if (i1 >= 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).close();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o2;
                    return i0;
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = o2;
                    i2 = 93;
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeArrayScope();
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
                    return i0;
                case 8:
                    i3 = 125;
                    if (i1 != i3) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeObjectScope();
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
                    return i0;
                case 10:
                    o4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i4 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o4).expectComma();
                    if (i4 == 0) { block = 17; continue; }
                case 11:
                    i4 = 44;
                    if (i1 == i4) { block = 13; continue; }
                case 12:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "was expecting comma to separate ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o5 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o5).typeDesc();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = " entries";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i1, o4);
                case 13:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWS();
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i5 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_TRAILING_COMMA;
                    i4 = i4 & i5;
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    if (i1 == i2) { block = 16; continue; }
                case 15:
                    if (i1 != i3) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeScope(i1);
                    return i0;
                case 17:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o2).inObject();
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nextTokenNotInObject(i1);
                    return i0;
                case 19:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateNameLocation();
                    i2 = 34;
                    if (i1 != i2) { block = 27; continue; }
                case 20:
                    o3 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedUTF8();
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = i5 + i4;
                    i6 = i6 + 4;
                    i7 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i6 >= i7) { block = 27; continue; }
                case 21:
                    i4 = i4 + i5;
                    o6 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i6 = ((byte[]) o6)[i4];
                    if (i6 != i2) { block = 27; continue; }
                case 22:
                    if (i5 != i4) { block = 24; continue; }
                case 23:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).setCurrentName(arg1);
                    iA1 = 1;
                    i5 = i5 + iA1;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColonFast(i5);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._isNextTokenNameYes(i0);
                    return iA1;
                case 24:
                    i2 = ((byte[]) o3)[i0];
                    o6 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i6 = ((byte[]) o6)[i5];
                    if (i2 == i6) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i0 = i0 + 1;
                    i5 = i5 + 1;
                    block = 22; continue;
                case 27:
                    iA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._isNextTokenNameMaybe(i1, arg1);
                    return iA1;
            }
        }
    }

    /** nextIntValue(I)I */
    public static int nextIntValue(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 8; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o1;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getIntValue();
                    return arg1;
                case 3:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildArrayContext(i1, i2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                    block = 7; continue;
                case 5:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildObjectContext(i1, i2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                case 7:
                    return arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getIntValue();
                case 10:
                    return arg1;
            }
        }
    }

    /** nextLongValue(J)J */
    public static long nextLongValue(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 8; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o1;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getLongValue();
                    return arg1;
                case 3:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildArrayContext(i1, i2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                    block = 7; continue;
                case 5:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildObjectContext(i1, i2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                case 7:
                    return arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getLongValue();
                case 10:
                    return arg1;
            }
        }
    }

    /** nextTextValue()Ljava/lang/String; */
    public static Object nextTextValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 10; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied = i0;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o2;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o1;
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o1 != o3) { block = 5; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._finishAndReturnString();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                    return o0;
                case 5:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o1 != o0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildArrayContext(i1, i3);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                    block = 9; continue;
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 != o0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildObjectContext(i1, i3);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                case 9:
                    return o2;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).getText();
                case 12:
                    return o2;
            }
        }
    }

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextToken(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nextAfterName();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipString();
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWSOrEnd();
                    i2 = 0;
                    o2 = null;
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).close();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o2;
                    return o2;
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = o2;
                    i2 = 93;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeArrayScope();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 8:
                    i3 = 125;
                    if (i0 != i3) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeObjectScope();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 10:
                    o4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i4 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o4).expectComma();
                    if (i4 == 0) { block = 17; continue; }
                case 11:
                    i4 = 44;
                    if (i0 == i4) { block = 13; continue; }
                case 12:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "was expecting comma to separate ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o5 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o5).typeDesc();
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = " entries";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o4);
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipWS();
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i5 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser.FEAT_MASK_TRAILING_COMMA;
                    i4 = i4 & i5;
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    if (i0 == i2) { block = 16; continue; }
                case 15:
                    if (i0 != i3) { block = 17; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._closeScope(i0);
                    return o0;
                case 17:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o2).inObject();
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._nextTokenNotInObject(i0);
                    return o0;
                case 19:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateNameLocation();
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseName(i0);
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o2).setCurrentName(o0);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o1;
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._skipColon();
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._updateLocation();
                    i1 = 34;
                    if (i0 != i1) { block = 21; continue; }
                case 20:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return o0;
                case 21:
                    i1 = 45;
                    if (i0 == i1) { block = 37; continue; }
                case 22:
                    i1 = 46;
                    if (i0 == i1) { block = 36; continue; }
                case 23:
                    i1 = 91;
                    if (i0 == i1) { block = 35; continue; }
                case 24:
                    i1 = 102;
                    if (i0 == i1) { block = 34; continue; }
                case 25:
                    i1 = 110;
                    if (i0 == i1) { block = 33; continue; }
                case 26:
                    i1 = 116;
                    if (i0 == i1) { block = 32; continue; }
                case 27:
                    i1 = 123;
                    if (i0 == i1) { block = 31; continue; }
                case 28:
                    switch (i0) {
                        case 48: block = 30; continue;
                        case 49: block = 30; continue;
                        case 50: block = 30; continue;
                        case 51: block = 30; continue;
                        case 52: block = 30; continue;
                        case 53: block = 30; continue;
                        case 54: block = 30; continue;
                        case 55: block = 30; continue;
                        case 56: block = 30; continue;
                        case 57: block = 30; continue;
                    }
                case 29:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._handleUnexpectedValue(i0);
                    block = 38; continue;
                case 30:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parsePosNumber(i0);
                    block = 38; continue;
                case 31:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    block = 38; continue;
                case 32:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchTrue();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    block = 38; continue;
                case 33:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchNull();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    block = 38; continue;
                case 34:
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._matchFalse();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    block = 38; continue;
                case 35:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    block = 38; continue;
                case 36:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseFloatThatStartsWithPeriod();
                    block = 38; continue;
                case 37:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._parseNegNumber();
                case 38:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return o0;
            }
        }
    }

    /** parseEscapedName([IIIII)Ljava/lang/String; */
    public static Object parseEscapedName(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icLatin1;
                case 1:
                    i1 = ((int[]) o0)[arg4];
                    i2 = 4;
                    i3 = 1;
                    if (i1 == 0) { block = 27; continue; }
                case 2:
                    i1 = 34;
                    if (arg4 != i1) { block = 10; continue; }
                case 3:
                    if (arg5 <= 0) { block = 7; continue; }
                case 4:
                    arg4 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < arg4) { block = 6; continue; }
                case 5:
                    arg4 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(arg1, arg4);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = arg1;
                case 6:
                    arg4 = arg2 + 1;
                    arg3 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._padLastQuad(arg3, arg5);
                    ((int[]) arg1)[arg2] = arg3;
                    arg2 = arg4;
                case 7:
                    oA3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._symbols;
                    oA3 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) oA3).findName(arg1, arg2);
                    if (oA3 != null) { block = 9; continue; }
                case 8:
                    oA3 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).addName(arg1, arg2, arg5);
                case 9:
                    return oA3;
                case 10:
                    i1 = 92;
                    if (arg4 == i1) { block = 12; continue; }
                case 11:
                    o1 = "name";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(arg4, o1);
                    block = 13; continue;
                case 12:
                    arg4 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._decodeEscaped();
                case 13:
                    i1 = 127;
                    if (arg4 <= i1) { block = 27; continue; }
                case 14:
                    i1 = 0;
                    o1 = null;
                    if (arg5 < i2) { block = 18; continue; }
                case 15:
                    arg5 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < arg5) { block = 17; continue; }
                case 16:
                    arg5 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(arg1, arg5);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = arg1;
                case 17:
                    arg5 = arg2 + 1;
                    ((int[]) arg1)[arg2] = arg3;
                    arg2 = arg5;
                    arg3 = i1;
                    arg5 = arg3;
                case 18:
                    i4 = 2048;
                    if (arg4 >= i4) { block = 20; continue; }
                case 19:
                    arg3 = arg3 << 8;
                    i1 = arg4 >> 6;
                    i1 = i1 | 192;
                    arg3 = arg3 | i1;
                    arg5 = arg5 + 1;
                    block = 26; continue;
                case 20:
                    arg3 = arg3 << 8;
                    i4 = arg4 >> 12;
                    i4 = i4 | 224;
                    arg3 = arg3 | i4;
                    arg5 = arg5 + 1;
                    if (arg5 < i2) { block = 24; continue; }
                case 21:
                    arg5 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < arg5) { block = 23; continue; }
                case 22:
                    arg5 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(arg1, arg5);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = arg1;
                case 23:
                    arg5 = arg2 + 1;
                    ((int[]) arg1)[arg2] = arg3;
                    arg2 = arg5;
                    arg5 = i1;
                    block = 25; continue;
                case 24:
                    i1 = arg3;
                case 25:
                    arg3 = i1 << 8;
                    i1 = arg4 >> 6;
                    i1 = i1 & 63;
                    i1 = i1 | 128;
                    arg3 = arg3 | i1;
                    arg5 = arg5 + i3;
                case 26:
                    arg4 = arg4 & 63;
                    arg4 = arg4 | 128;
                case 27:
                    if (arg5 >= i2) { block = 29; continue; }
                case 28:
                    arg5 = arg5 + 1;
                    arg3 = arg3 << 8;
                    arg3 = arg3 | arg4;
                    block = 32; continue;
                case 29:
                    arg5 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 < arg5) { block = 31; continue; }
                case 30:
                    arg5 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(arg1, arg5);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer = arg1;
                case 31:
                    arg5 = arg2 + 1;
                    ((int[]) arg1)[arg2] = arg3;
                    arg3 = arg4;
                    arg2 = arg5;
                    arg5 = i3;
                case 32:
                    arg4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg4 < i1) { block = 35; continue; }
                case 33:
                    arg4 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (arg4 != 0) { block = 35; continue; }
                case 34:
                    oA4 = " in field name";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(oA4, o1);
                case 35:
                    oA4 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    arg4 = ((byte[]) oA4)[i1];
                    arg4 = arg4 & 255;
                    block = 1; continue;
            }
        }
    }

    /** parseLongName(III)Ljava/lang/String; */
    public static Object parseLongName(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quad1;
                    ((int[]) o0)[i1] = i2;
                    i1 = 1;
                    ((int[]) o0)[i1] = arg2;
                    i2 = 2;
                    ((int[]) o0)[i2] = arg3;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._inputBuffer;
                    o3 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icLatin1;
                    i4 = 3;
                    i7 = arg1;
                    i5 = i4;
                case 1:
                    i8 = ((api.com.fasterxml.jackson.core.base.ParserBase) o6)._inputPtr;
                    i9 = i8 + 4;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o6)._inputEnd;
                    if (i9 > i10) { block = 21; continue; }
                case 2:
                    i9 = i8 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o6)._inputPtr = i9;
                    i10 = ((byte[]) o0)[i8];
                    i10 = i10 & 255;
                    i11 = ((int[]) o3)[i10];
                    i12 = 34;
                    if (i11 == 0) { block = 6; continue; }
                case 3:
                    if (i10 != i12) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(o0, i5, i7, i1);
                    return o0;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i8 = 1;
                    o0 = self;
                    i2 = i5;
                    i3 = i7;
                    i4 = i10;
                    i5 = i8;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseEscapedName(o1, i2, i3, i4, i5);
                    return o0;
                case 6:
                    i7 = i7 << 8;
                    i7 = i7 | i10;
                    i10 = i8 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o6)._inputPtr = i10;
                    i9 = ((byte[]) o0)[i9];
                    i9 = i9 & 255;
                    i11 = ((int[]) o3)[i9];
                    if (i11 == 0) { block = 10; continue; }
                case 7:
                    if (i9 != i12) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(o0, i5, i7, i2);
                    return o0;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i8 = 2;
                    o0 = self;
                    i2 = i5;
                    i3 = i7;
                    i4 = i9;
                    i5 = i8;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseEscapedName(o1, i2, i3, i4, i5);
                    return o0;
                case 10:
                    i7 = i7 << 8;
                    i7 = i7 | i9;
                    i9 = i8 + 3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o6)._inputPtr = i9;
                    i10 = ((byte[]) o0)[i10];
                    i10 = i10 & 255;
                    i11 = ((int[]) o3)[i10];
                    if (i11 == 0) { block = 14; continue; }
                case 11:
                    if (i10 != i12) { block = 13; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(o0, i5, i7, i4);
                    return o0;
                case 13:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i8 = 3;
                    o0 = self;
                    i2 = i5;
                    i3 = i7;
                    i4 = i10;
                    i5 = i8;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseEscapedName(o1, i2, i3, i4, i5);
                    return o0;
                case 14:
                    i7 = i7 << 8;
                    i7 = i7 | i10;
                    i8 = i8 + 4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o6)._inputPtr = i8;
                    i8 = ((byte[]) o0)[i9];
                    i8 = i8 & 255;
                    i9 = ((int[]) o3)[i8];
                    if (i9 == 0) { block = 18; continue; }
                case 15:
                    if (i8 != i12) { block = 17; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i1 = 4;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(o0, i5, i7, i1);
                    return o0;
                case 17:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i9 = 4;
                    o0 = self;
                    i2 = i5;
                    i3 = i7;
                    i4 = i8;
                    i5 = i9;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseEscapedName(o1, i2, i3, i4, i5);
                    return o0;
                case 18:
                    o9 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i10 = java.lang.reflect.Array.getLength(o9);
                    if (i5 < i10) { block = 20; continue; }
                case 19:
                    o9 = api.com.fasterxml.jackson.core.base.ParserBase.growArrayBy(o9, i5);
                    ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer = o9;
                case 20:
                    o9 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i10 = i5 + 1;
                    ((int[]) o9)[i5] = i7;
                    i7 = i8;
                    i5 = i10;
                    block = 1; continue;
                case 21:
                    o1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o6)._quadBuffer;
                    i3 = 0;
                    o3 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = self;
                    i2 = i5;
                    i4 = i7;
                    i5 = i8;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseEscapedName(o1, i2, i3, i4, i5);
                    return o0;
            }
        }
    }

    /** parseMediumName(I)Ljava/lang/String; */
    public static Object parseMediumName(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    o1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icLatin1;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i4 = ((byte[]) o0)[i2];
                    i4 = i4 & 255;
                    i5 = ((int[]) o1)[i4];
                    i6 = 34;
                    if (i5 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (i4 != i6) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i1, arg1, i0);
                    return oA1;
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(i1, arg1, i4, i0);
                    return oA1;
                case 4:
                    arg1 = arg1 << 8;
                    arg1 = arg1 | i4;
                    i4 = i2 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i3 = ((byte[]) o0)[i3];
                    i3 = i3 & 255;
                    i5 = ((int[]) o1)[i3];
                    if (i5 == 0) { block = 8; continue; }
                case 5:
                    i0 = 2;
                    if (i3 != i6) { block = 7; continue; }
                case 6:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i1, arg1, i0);
                    return oA1;
                case 7:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(i1, arg1, i3, i0);
                    return oA1;
                case 8:
                    arg1 = arg1 << 8;
                    arg1 = arg1 | i3;
                    i3 = i2 + 3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i4 = ((byte[]) o0)[i4];
                    i4 = i4 & 255;
                    i5 = ((int[]) o1)[i4];
                    if (i5 == 0) { block = 12; continue; }
                case 9:
                    i0 = 3;
                    if (i4 != i6) { block = 11; continue; }
                case 10:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i1, arg1, i0);
                    return oA1;
                case 11:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(i1, arg1, i4, i0);
                    return oA1;
                case 12:
                    arg1 = arg1 << 8;
                    arg1 = arg1 | i4;
                    i4 = 4;
                    i2 = i2 + i4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i3];
                    i0 = i0 & 255;
                    i1 = ((int[]) o1)[i0];
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    if (i0 != i6) { block = 15; continue; }
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i0, arg1, i4);
                    return oA1;
                case 15:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseName(i1, arg1, i0, i4);
                    return oA1;
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseMediumName2(i0, arg1);
                    return oA1;
            }
        }
    }

    /** parseMediumName2(II)Ljava/lang/String; */
    public static Object parseMediumName2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    o1 = api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser._icLatin1;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i6 = ((byte[]) o0)[i4];
                    i6 = i6 & 255;
                    i7 = ((int[]) o1)[i6];
                    i8 = 34;
                    if (i7 == 0) { block = 4; continue; }
                case 1:
                    if (i6 != i8) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    i1 = 1;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i0, arg2, arg1, i1);
                    return o0;
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    i5 = 1;
                    o0 = self;
                    i2 = arg2;
                    i3 = arg1;
                    i4 = i6;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseName(i1, i2, i3, i4, i5);
                    return o0;
                case 4:
                    i3 = arg1 << 8;
                    i3 = i3 | i6;
                    i6 = i4 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i6;
                    i5 = ((byte[]) o0)[i5];
                    i5 = i5 & 255;
                    i7 = ((int[]) o1)[i5];
                    if (i7 == 0) { block = 8; continue; }
                case 5:
                    if (i5 != i8) { block = 7; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    i1 = 2;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i0, arg2, i3, i1);
                    return o0;
                case 7:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    i6 = 2;
                    o0 = self;
                    i2 = arg2;
                    i4 = i5;
                    i5 = i6;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseName(i1, i2, i3, i4, i5);
                    return o0;
                case 8:
                    i3 = i3 << 8;
                    i3 = i3 | i5;
                    i5 = i4 + 3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i6 = ((byte[]) o0)[i6];
                    i6 = i6 & 255;
                    i7 = ((int[]) o1)[i6];
                    if (i7 == 0) { block = 12; continue; }
                case 9:
                    if (i6 != i8) { block = 11; continue; }
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    i1 = 3;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i0, arg2, i3, i1);
                    return o0;
                case 11:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    i5 = 3;
                    o0 = self;
                    i2 = arg2;
                    i4 = i6;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseName(i1, i2, i3, i4, i5);
                    return o0;
                case 12:
                    i3 = i3 << 8;
                    i3 = i3 | i6;
                    i6 = 4;
                    i4 = i4 + i6;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i0 = ((byte[]) o0)[i5];
                    i4 = i0 & 255;
                    i0 = ((int[]) o1)[i4];
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    if (i4 != i8) { block = 15; continue; }
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).findName(i0, arg2, i3, i6);
                    return o0;
                case 15:
                    i1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quad1;
                    i5 = 4;
                    o0 = self;
                    i2 = arg2;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o0).parseName(i1, i2, i3, i4, i5);
                    return o0;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).parseLongName(i4, arg2, i3);
                    return o0;
            }
        }
    }

    /** readBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/OutputStream;)I */
    public static int readBinaryValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    o0 = ((api.com.fasterxml.jackson.core.io.IOContext) o0).allocBase64Buffer();
                case 4:
                    try {
                        iA1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._readBinary(arg1, arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) arg2).releaseBase64Buffer(o0);
                    return iA1;
                case 6:
                    arg1 = caughtError;
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) arg2).releaseBase64Buffer(o0);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self).getBinaryValue(arg1);
                    ((api.java.io.OutputStream) arg2).write(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    return iA1;
            }
        }
    }

    /** releaseBuffered(Ljava/io/OutputStream;)I */
    public static int releaseBuffered(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 - i1;
                    i2 = 1;
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i2 = i1 + i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    ((api.java.io.OutputStream) arg1).write(o2, i1, i0);
                    return i0;
            }
        }
    }

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public static void setCodec(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._objectCodec = arg1;
        return;
    }

    /** slowParseName()Ljava/lang/String; */
    public static Object slowParseName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ": was expecting closing \'\"\' for name";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((byte[]) o0)[i1];
                    i5 = i0 & 255;
                    i0 = 34;
                    if (i5 != i0) { block = 5; continue; }
                case 4:
                    o0 = "";
                    return o0;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) self)._quadBuffer;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    o1 = self;
                    o0 = ((api.com.fasterxml.jackson.core.json.UTF8StreamJsonParser) o1).parseEscapedName(o2, i3, i4, i5, i6);
                    return o0;
            }
        }
    }
}
