package lowered.com.fasterxml.jackson.core.json;

/** ReaderBasedJsonParser.java (com.fasterxml.jackson.core.json.ReaderBasedJsonParser) */
public final class ReaderBasedJsonParser {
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
    public boolean _bufferRecyclable;
    public int _hashSeed;
    /** [C */
    public char[] _inputBuffer;
    public int _nameStartCol;
    public long _nameStartOffset;
    public int _nameStartRow;
    /** Lcom/fasterxml/jackson/core/ObjectCodec; */
    public Object _objectCodec;
    /** Ljava/io/Reader; */
    public Object _reader;
    /** Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer; */
    public Object _symbols;
    public boolean _tokenIncomplete;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_TRAILING_COMMA;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_TRAILING_COMMA = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NUMERIC_LEADING_ZEROS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_LEADING_ZEROS = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_NON_NUM_NUMBERS = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_MISSING_VALUES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_MISSING = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_FIELD_NAMES;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_UNQUOTED_NAMES = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_COMMENTS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_JAVA_COMMENTS = i0;
        o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_YAML_COMMENTS;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_YAML_COMMENTS = i0;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeLatin1();
        api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser._icLatin1 = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILjava/io/Reader;Lcom/fasterxml/jackson/core/ObjectCodec;Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reader = arg3;
        arg1 = ((api.com.fasterxml.jackson.core.io.IOContext) arg1).allocTokenBuffer();
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = iA1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd = iA1;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._objectCodec = arg4;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols = arg5;
        iA1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) arg5).hashSeed();
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._hashSeed = iA1;
        iA1 = 1;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._bufferRecyclable = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILjava/io/Reader;Lcom/fasterxml/jackson/core/ObjectCodec;Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer;[CIIZ)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reader = arg3;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer = arg6;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg7;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd = arg8;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._objectCodec = arg4;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols = arg5;
        iA1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) arg5).hashSeed();
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._hashSeed = iA1;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._bufferRecyclable = arg9;
        return;
    }

    /** _checkMatchEnd(Ljava/lang/String;II)V */
    public static void _checkMatchEnd(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = (char) arg3;
                    arg3 = api.java.lang.Character.isJavaIdentifierPart(arg3);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                    arg1 = ((api.java.lang.String) arg1).substring(arg3, arg2);
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reportInvalidToken(arg1);
                case 2:
                    return;
            }
        }
    }

    /** _closeScope(I)V */
    public static void _closeScope(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 125;
                    i1 = 93;
                    if (arg1 != i1) { block = 4; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateLocation();
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o2).inArray();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._reportMismatchedEndMarker(arg1, i0);
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o2 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o2).clearAndGetParent();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o2;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o2;
                case 4:
                    if (arg1 != i0) { block = 8; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateLocation();
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inObject();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._reportMismatchedEndMarker(arg1, i1);
                case 7:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).clearAndGetParent();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = oA1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                case 8:
                    return;
            }
        }
    }

    /** _handleOddName2(II[I)Ljava/lang/String; */
    public static Object _handleOddName2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i2 - arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).resetWithShared(o1, arg1, i2);
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).getCurrentSegment();
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getCurrentSegmentSize();
                    i1 = java.lang.reflect.Array.getLength(arg3);
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 4; continue; }
                case 2:
                    i2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((char[]) o2)[i3];
                    if (i2 >= i1) { block = 7; continue; }
                case 5:
                    i3 = ((int[]) arg3)[i2];
                    if (i3 == 0) { block = 9; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i3 = api.java.lang.Character.isJavaIdentifierPart(i2);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).setCurrentLength(i0);
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).getTextBuffer();
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).getTextOffset();
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).size();
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o1).findSymbol(arg3, i0, arg1, arg2);
                    return oA1;
                case 9:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    arg2 = arg2 * 33;
                    arg2 = arg2 + i2;
                    i3 = i0 + 1;
                    ((char[]) oA1)[i0] = (char) i2;
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    if (i3 < i0) { block = 11; continue; }
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).finishCurrentSegment();
                    i0 = 0;
                    o0 = null;
                    block = 1; continue;
                case 11:
                    i0 = i3;
                    block = 1; continue;
            }
        }
    }

    /** _isNextTokenNameYes(I)V */
    public static void _isNextTokenNameYes(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateLocation();
                    i0 = 34;
                    i1 = 1;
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
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddValue(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parsePosNumber(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseFloatThatStartsWithPeriod();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNegNumber();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 13:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 14:
                    oA1 = "true";
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(oA1, i1);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 15:
                    oA1 = "null";
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(oA1, i1);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 16:
                    oA1 = "false";
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(oA1, i1);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 17:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
                case 18:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = oA1;
                    return;
            }
        }
    }

    /** _matchFalse()V */
    public static void _matchFalse(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 4;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 >= i2) { block = 9; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((char[]) o1)[i0];
                    i3 = 97;
                    if (i2 != i3) { block = 9; continue; }
                case 2:
                    i2 = i0 + 1;
                    i2 = ((char[]) o1)[i2];
                    i3 = 108;
                    if (i2 != i3) { block = 9; continue; }
                case 3:
                    i2 = i0 + 2;
                    i2 = ((char[]) o1)[i2];
                    i3 = 115;
                    if (i2 != i3) { block = 9; continue; }
                case 4:
                    i2 = i0 + 3;
                    i2 = ((char[]) o1)[i2];
                    i3 = 101;
                    if (i2 != i3) { block = 9; continue; }
                case 5:
                    i0 = i0 + 4;
                    i1 = ((char[]) o1)[i0];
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(o0, i1);
                    return;
            }
        }
    }

    /** _matchNull()V */
    public static void _matchNull(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 3;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 >= i2) { block = 8; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((char[]) o1)[i0];
                    i3 = 117;
                    if (i2 != i3) { block = 8; continue; }
                case 2:
                    i2 = i0 + 1;
                    i2 = ((char[]) o1)[i2];
                    i3 = 108;
                    if (i2 != i3) { block = 8; continue; }
                case 3:
                    i2 = i0 + 2;
                    i2 = ((char[]) o1)[i2];
                    if (i2 != i3) { block = 8; continue; }
                case 4:
                    i0 = i0 + 3;
                    i1 = ((char[]) o1)[i0];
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(o0, i1);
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
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((char[]) o1)[i2];
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.java.lang.String) arg1).substring(i1, arg2);
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reportInvalidToken(o1);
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((char[]) o0)[i1];
                    i1 = 48;
                    if (i0 < i1) { block = 13; continue; }
                case 10:
                    i1 = 93;
                    if (i0 == i1) { block = 13; continue; }
                case 11:
                    i1 = 125;
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._checkMatchEnd(arg1, arg2, i0);
                case 13:
                    return;
            }
        }
    }

    /** _matchTrue()V */
    public static void _matchTrue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 3;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 >= i2) { block = 8; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((char[]) o1)[i0];
                    i3 = 114;
                    if (i2 != i3) { block = 8; continue; }
                case 2:
                    i2 = i0 + 1;
                    i2 = ((char[]) o1)[i2];
                    i3 = 117;
                    if (i2 != i3) { block = 8; continue; }
                case 3:
                    i2 = i0 + 2;
                    i2 = ((char[]) o1)[i2];
                    i3 = 101;
                    if (i2 != i3) { block = 8; continue; }
                case 4:
                    i0 = i0 + 3;
                    i1 = ((char[]) o1)[i0];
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(o0, i1);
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
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 34;
                    i1 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 2:
                    i0 = 91;
                    if (arg1 == i0) { block = 21; continue; }
                case 3:
                    i0 = 102;
                    if (arg1 == i0) { block = 20; continue; }
                case 4:
                    i0 = 110;
                    if (arg1 == i0) { block = 19; continue; }
                case 5:
                    i0 = 116;
                    if (arg1 == i0) { block = 18; continue; }
                case 6:
                    i0 = 123;
                    if (arg1 == i0) { block = 17; continue; }
                case 7:
                    switch (arg1) {
                        case 44: block = 13; continue;
                        case 45: block = 12; continue;
                        case 46: block = 11; continue;
                    }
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
                    block = 16; continue;
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parsePosNumber(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseFloatThatStartsWithPeriod();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 12:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNegNumber();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inRoot();
                    if (i0 != 0) { block = 16; continue; }
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i2 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_MISSING;
                    i0 = i0 & i2;
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = arg1 - i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddValue(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 17:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).createChildObjectContext(i0, i1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = oA1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 18:
                    oA1 = "true";
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(oA1, i1);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 19:
                    oA1 = "null";
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(oA1, i1);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 20:
                    oA1 = "false";
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(oA1, i1);
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
                case 21:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).createChildArrayContext(i0, i1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = oA1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
            }
        }
    }

    /** _parseFloat(IIIZI)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseFloat(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i1 = 46;
                    i2 = 57;
                    i3 = 48;
                    i4 = 0;
                    o4 = null;
                    if (arg1 != i1) { block = 11; continue; }
                case 1:
                    arg1 = i4;
                case 2:
                    if (arg3 < i0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(arg4, arg2);
                    return oA1;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i5 = arg3 + 1;
                    arg3 = ((char[]) o1)[arg3];
                    if (arg3 < i3) { block = 8; continue; }
                case 5:
                    if (arg3 <= i2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = arg1 + 1;
                    arg3 = i5;
                    block = 2; continue;
                case 8:
                    if (arg1 != 0) { block = 10; continue; }
                case 9:
                    o1 = "Decimal point not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(arg3, o1);
                case 10:
                    i8 = arg3;
                    arg3 = arg1;
                    arg1 = i8;
                    block = 12; continue;
                case 11:
                    i5 = arg3;
                    arg3 = i4;
                case 12:
                    i1 = 101;
                    if (arg1 == i1) { block = 14; continue; }
                case 13:
                    i1 = 69;
                    if (arg1 != i1) { block = 30; continue; }
                case 14:
                    if (i5 < i0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(arg4, arg2);
                    return oA1;
                case 16:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = i5 + 1;
                    i6 = ((char[]) oA1)[i5];
                    i7 = 45;
                    if (i6 == i7) { block = 20; continue; }
                case 17:
                    i7 = 43;
                    if (i6 != i7) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i5 = i1;
                    arg1 = i6;
                    block = 23; continue;
                case 20:
                    if (i1 < i0) { block = 22; continue; }
                case 21:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(arg4, arg2);
                    return oA1;
                case 22:
                    i5 = i5 + 2;
                    arg1 = ((char[]) oA1)[i1];
                case 23:
                    if (arg1 > i2) { block = 28; continue; }
                case 24:
                    if (arg1 < i3) { block = 28; continue; }
                case 25:
                    i4 = i4 + 1;
                    if (i5 < i0) { block = 27; continue; }
                case 26:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(arg4, arg2);
                    return oA1;
                case 27:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = i5 + 1;
                    arg1 = ((char[]) oA1)[i5];
                    i5 = i1;
                    block = 23; continue;
                case 28:
                    if (i4 != 0) { block = 30; continue; }
                case 29:
                    o0 = "Exponent indicator not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(arg1, o0);
                case 30:
                    i5 = i5 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inRoot();
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._verifyRootSpace(arg1);
                case 32:
                    i5 = i5 - arg2;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).resetWithShared(o0, arg2, i5);
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetFloat(arg4, arg5, arg3, i4);
                    return oA1;
            }
        }
    }

    /** _parseName2(III)Ljava/lang/String; */
    public static Object _parseName2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i2 - arg1;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).resetWithShared(o1, arg1, i2);
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).getCurrentSegment();
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getCurrentSegmentSize();
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i2) { block = 4; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = " in field name";
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o1, o2);
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i1 = ((char[]) o1)[i2];
                    i2 = 92;
                    if (i1 > i2) { block = 12; continue; }
                case 5:
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._decodeEscaped();
                    block = 12; continue;
                case 7:
                    if (i1 > arg3) { block = 12; continue; }
                case 8:
                    if (i1 != arg3) { block = 10; continue; }
                case 9:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).setCurrentLength(i0);
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).getTextBuffer();
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).getTextOffset();
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).size();
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o1).findSymbol(oA3, i0, arg1, arg2);
                    return oA1;
                case 10:
                    i2 = 32;
                    if (i1 >= i2) { block = 12; continue; }
                case 11:
                    o2 = "name";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i1, o2);
                case 12:
                    arg2 = arg2 * 33;
                    arg2 = arg2 + i1;
                    i2 = i0 + 1;
                    ((char[]) oA1)[i0] = (char) i1;
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    if (i2 < i0) { block = 14; continue; }
                case 13:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).finishCurrentSegment();
                    i0 = 0;
                    o0 = null;
                    block = 1; continue;
                case 14:
                    i0 = i2;
                    block = 1; continue;
            }
        }
    }

    /** _parseNumber2(ZI)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseNumber2(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = arg2 + 1;
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).emptyAndGetCurrentSegment();
                    i0 = 45;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((char[]) oA2)[i1] = (char) i0;
                    i3 = i2;
                    block = 5; continue;
                case 4:
                    i3 = i1;
                case 5:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i4 >= i5) { block = 7; continue; }
                case 6:
                    o5 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i6 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i6;
                    i4 = ((char[]) o5)[i4];
                    block = 8; continue;
                case 7:
                    o4 = "No digit following minus sign";
                    o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).getNextChar(o4, o5);
                case 8:
                    i5 = 48;
                    if (i4 != i5) { block = 10; continue; }
                case 9:
                    i4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._verifyNoLeadingZeroes();
                case 10:
                    i6 = i1;
                case 11:
                    i7 = 57;
                    if (i4 < i5) { block = 19; continue; }
                case 12:
                    if (i4 > i7) { block = 19; continue; }
                case 13:
                    i6 = i6 + 1;
                    i8 = java.lang.reflect.Array.getLength(oA2);
                    if (i3 < i8) { block = 15; continue; }
                case 14:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).finishCurrentSegment();
                    i3 = i1;
                case 15:
                    i8 = i3 + 1;
                    ((char[]) oA2)[i3] = (char) i4;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i3 < i4) { block = 18; continue; }
                case 16:
                    i3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    i4 = i1;
                    i3 = i8;
                    i8 = i2;
                    block = 20; continue;
                case 18:
                    o3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i7 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i7;
                    i4 = ((char[]) o3)[i4];
                    i3 = i8;
                    block = 11; continue;
                case 19:
                    i8 = i1;
                case 20:
                    if (i6 != 0) { block = 22; continue; }
                case 21:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleInvalidNumberStart(i4, arg1);
                    return oA1;
                case 22:
                    i9 = 46;
                    if (i4 != i9) { block = 37; continue; }
                case 23:
                    i9 = java.lang.reflect.Array.getLength(oA2);
                    if (i3 < i9) { block = 25; continue; }
                case 24:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).finishCurrentSegment();
                    i3 = i1;
                case 25:
                    i9 = i3 + 1;
                    ((char[]) oA2)[i3] = (char) i4;
                    i3 = i9;
                    i9 = i1;
                case 26:
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i11 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i10 < i11) { block = 29; continue; }
                case 27:
                    i10 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i10 != 0) { block = 29; continue; }
                case 28:
                    i8 = i2;
                    block = 35; continue;
                case 29:
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i11 = i10 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i11;
                    i4 = ((char[]) o4)[i10];
                    if (i4 < i5) { block = 35; continue; }
                case 30:
                    if (i4 <= i7) { block = 32; continue; }
                case 31:
                    block = 35; continue;
                case 32:
                    i9 = i9 + 1;
                    i10 = java.lang.reflect.Array.getLength(oA2);
                    if (i3 < i10) { block = 34; continue; }
                case 33:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).finishCurrentSegment();
                    i3 = i1;
                case 34:
                    i10 = i3 + 1;
                    ((char[]) oA2)[i3] = (char) i4;
                    i3 = i10;
                    block = 26; continue;
                case 35:
                    if (i9 != 0) { block = 38; continue; }
                case 36:
                    o10 = "Decimal point not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i4, o10);
                    block = 38; continue;
                case 37:
                    i9 = i1;
                case 38:
                    i10 = 101;
                    if (i4 == i10) { block = 40; continue; }
                case 39:
                    i10 = 69;
                    if (i4 != i10) { block = 66; continue; }
                case 40:
                    i10 = java.lang.reflect.Array.getLength(oA2);
                    if (i3 < i10) { block = 42; continue; }
                case 41:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).finishCurrentSegment();
                    i3 = i1;
                case 42:
                    i10 = i3 + 1;
                    ((char[]) oA2)[i3] = (char) i4;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    o11 = "expected a digit for number exponent";
                    if (i3 >= i4) { block = 44; continue; }
                case 43:
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i12 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i12;
                    i3 = ((char[]) o4)[i3];
                    block = 45; continue;
                case 44:
                    i3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).getNextChar(o11);
                case 45:
                    if (i3 == i0) { block = 49; continue; }
                case 46:
                    i0 = 43;
                    if (i3 != i0) { block = 48; continue; }
                case 47:
                    block = 49; continue;
                case 48:
                    i0 = i1;
                    i4 = i3;
                    block = 55; continue;
                case 49:
                    i0 = java.lang.reflect.Array.getLength(oA2);
                    if (i10 < i0) { block = 51; continue; }
                case 50:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).finishCurrentSegment();
                    i10 = i1;
                case 51:
                    i0 = i10 + 1;
                    ((char[]) oA2)[i10] = (char) i3;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i3 >= i4) { block = 53; continue; }
                case 52:
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i10 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i10;
                    i3 = ((char[]) o4)[i3];
                    block = 54; continue;
                case 53:
                    i3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).getNextChar(o11);
                case 54:
                    i10 = i0;
                    block = 48; continue;
                case 55:
                    if (i4 > i7) { block = 63; continue; }
                case 56:
                    if (i4 < i5) { block = 63; continue; }
                case 57:
                    i0 = i0 + 1;
                    i3 = java.lang.reflect.Array.getLength(oA2);
                    if (i10 < i3) { block = 59; continue; }
                case 58:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    oA2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).finishCurrentSegment();
                    i10 = i1;
                case 59:
                    i3 = i10 + 1;
                    ((char[]) oA2)[i10] = (char) i4;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i11 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i10 < i11) { block = 62; continue; }
                case 60:
                    i10 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i10 != 0) { block = 62; continue; }
                case 61:
                    i1 = i0;
                    i8 = i2;
                    block = 64; continue;
                case 62:
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i11 = i10 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i11;
                    i4 = ((char[]) o4)[i10];
                    i10 = i3;
                    block = 55; continue;
                case 63:
                    i1 = i0;
                    i3 = i10;
                case 64:
                    if (i1 != 0) { block = 66; continue; }
                case 65:
                    oA2 = "Exponent indicator not followed by a digit";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportUnexpectedNumberChar(i4, oA2);
                case 66:
                    if (i8 != 0) { block = 69; continue; }
                case 67:
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg2 = arg2 - i2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg2;
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) oA2).inRoot();
                    if (arg2 == 0) { block = 69; continue; }
                case 68:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._verifyRootSpace(i4);
                case 69:
                    oA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA2).setCurrentLength(i3);
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).reset(arg1, i6, i9, i1);
                    return oA1;
            }
        }
    }

    /** _skipAfterComma2()I */
    public static int _skipAfterComma2(Object self) throws Throwable {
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((char[]) o0)[i1];
                    i1 = 32;
                    if (i0 <= i1) { block = 11; continue; }
                case 5:
                    i1 = 47;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipComment();
                    block = 0; continue;
                case 7:
                    i1 = 35;
                    if (i0 != i1) { block = 10; continue; }
                case 8:
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipYAMLComment();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 0; continue;
                case 10:
                    return i0;
                case 11:
                    if (i0 >= i1) { block = 0; continue; }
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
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

    /** _skipCComment()V */
    public static void _skipCComment(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((char[]) o0)[i1];
                    i1 = 42;
                    if (i0 > i1) { block = 0; continue; }
                case 3:
                    if (i0 != i1) { block = 9; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i0) { block = 7; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = " in a comment";
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
                    return;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((char[]) o0)[i1];
                    i2 = 47;
                    if (i0 != i2) { block = 0; continue; }
                case 8:
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    return;
                case 9:
                    i1 = 32;
                    if (i0 >= i1) { block = 0; continue; }
                case 10:
                    i1 = 10;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 0; continue;
                case 12:
                    i1 = 13;
                    if (i0 != i1) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
                    block = 0; continue;
                case 14:
                    i1 = 9;
                    if (i0 == i1) { block = 0; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                    block = 0; continue;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i3);
                    return i0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((char[]) o1)[i0];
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
                    i2 = ((char[]) o1)[i2];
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i9);
                    return i0;
                case 9:
                    if (i2 == i8) { block = 11; continue; }
                case 10:
                    if (i2 != i5) { block = 17; continue; }
                case 11:
                    i2 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i1 = ((char[]) o1)[i2];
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i9);
                    return i0;
                case 17:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i9);
                    return i0;
                case 18:
                    if (i2 == i8) { block = 20; continue; }
                case 19:
                    if (i2 != i5) { block = 21; continue; }
                case 20:
                    i0 = i0 + i9;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    i2 = ((char[]) o1)[i0];
                case 21:
                    if (i2 != i4) { block = 37; continue; }
                case 22:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i2 = ((char[]) o1)[i2];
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i9);
                    return i0;
                case 28:
                    if (i2 == i8) { block = 30; continue; }
                case 29:
                    if (i2 != i5) { block = 36; continue; }
                case 30:
                    i2 = i0 + 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i1 = ((char[]) o1)[i2];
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i9);
                    return i0;
                case 36:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i9);
                    return i0;
                case 37:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i3);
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((char[]) o0)[i1];
                    i1 = 32;
                    i3 = 1;
                    if (i0 <= i1) { block = 15; continue; }
                case 5:
                    i1 = 47;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipComment();
                    block = 0; continue;
                case 7:
                    i1 = 35;
                    if (i0 != i1) { block = 10; continue; }
                case 8:
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipYAMLComment();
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
                    if (i0 >= i1) { block = 0; continue; }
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = arg1 + 1;
                    i2 = ((char[]) o0)[arg1];
                    i3 = 9;
                    i4 = 35;
                    i5 = 47;
                    i6 = 32;
                    i7 = 1;
                    i8 = 58;
                    if (i2 != i8) { block = 13; continue; }
                case 1:
                    i2 = arg1 + 2;
                    i1 = ((char[]) o0)[i1];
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
                    i0 = ((char[]) o0)[i2];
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
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(i7);
                    return arg1;
                case 13:
                    if (i2 == i6) { block = 15; continue; }
                case 14:
                    if (i2 != i3) { block = 16; continue; }
                case 15:
                    arg1 = arg1 + 2;
                    i2 = ((char[]) o0)[i1];
                    i1 = arg1;
                case 16:
                    if (i2 != i8) { block = 18; continue; }
                case 17:
                    arg1 = i7;
                    block = 19; continue;
                case 18:
                    arg1 = 0;
                    oA1 = null;
                case 19:
                    if (arg1 == 0) { block = 32; continue; }
                case 20:
                    i2 = i1 + 1;
                    i8 = ((char[]) o0)[i1];
                    if (i8 <= i6) { block = 24; continue; }
                case 21:
                    if (i8 == i5) { block = 27; continue; }
                case 22:
                    if (i8 == i4) { block = 27; continue; }
                case 23:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    return i8;
                case 24:
                    if (i8 == i6) { block = 28; continue; }
                case 25:
                    if (i8 != i3) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i1 = i2;
                    block = 32; continue;
                case 28:
                    i1 = i1 + 2;
                    i0 = ((char[]) o0)[i2];
                    if (i0 <= i6) { block = 32; continue; }
                case 29:
                    if (i0 == i5) { block = 32; continue; }
                case 30:
                    if (i0 == i4) { block = 32; continue; }
                case 31:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    return i0;
                case 32:
                    i1 = i1 - i7;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon2(arg1);
                    return arg1;
            }
        }
    }

    /** _skipComma(I)I */
    public static int _skipComma(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 44;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "was expecting comma to separate ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o1).typeDesc();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " entries";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 >= i0) { block = 16; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    i0 = ((char[]) o0)[arg1];
                    i2 = 32;
                    if (i0 <= i2) { block = 9; continue; }
                case 4:
                    i1 = 47;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    i1 = 35;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    return i0;
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipAfterComma2();
                    return arg1;
                case 9:
                    if (i0 >= i2) { block = 2; continue; }
                case 10:
                    arg1 = 10;
                    if (i0 != arg1) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    arg1 = arg1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i1;
                    block = 2; continue;
                case 12:
                    arg1 = 13;
                    if (i0 != arg1) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
                    block = 2; continue;
                case 14:
                    arg1 = 9;
                    if (i0 == arg1) { block = 2; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i0);
                    block = 2; continue;
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipAfterComma2();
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
                    i1 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_JAVA_COMMENTS;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = " in a comment";
                    i2 = 0;
                    o2 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o2);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((char[]) o0)[i2];
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipLine();
                    block = 10; continue;
                case 7:
                    i1 = 42;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCComment();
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((char[]) o0)[i1];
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
                case 7:
                    return;
                case 8:
                    i1 = 9;
                    if (i0 == i1) { block = 0; continue; }
                case 9:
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._eofAsNextChar();
                    return i0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((char[]) o0)[i1];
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipWSOrEnd2();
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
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
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i8 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i8;
                    i2 = ((char[]) o2)[i0];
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipWSOrEnd2();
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
                    block = 16; continue;
                case 28:
                    if (i2 == i1) { block = 16; continue; }
                case 29:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInvalidSpace(i2);
                    block = 16; continue;
                case 30:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipWSOrEnd2();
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
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._eofAsNextChar();
                    return i0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i2;
                    i0 = ((char[]) o0)[i1];
                    i1 = 32;
                    if (i0 <= i1) { block = 10; continue; }
                case 4:
                    i1 = 47;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipComment();
                    block = 0; continue;
                case 6:
                    i1 = 35;
                    if (i0 != i1) { block = 9; continue; }
                case 7:
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipYAMLComment();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 0; continue;
                case 9:
                    return i0;
                case 10:
                    if (i0 == i1) { block = 0; continue; }
                case 11:
                    i1 = 10;
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i2;
                    block = 0; continue;
                case 13:
                    i1 = 13;
                    if (i0 != i1) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
                    block = 0; continue;
                case 15:
                    i1 = 9;
                    if (i0 == i1) { block = 0; continue; }
                case 16:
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
                    i1 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_YAML_COMMENTS;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipLine();
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** _updateLocation()V */
    public static void _updateLocation(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        l1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
        l3 = (long) i0;
        l1 = l1 + l3;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputTotal = l1;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow = i1;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
        i0 = i0 - i1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol = i0;
        return;
    }

    /** _updateNameLocation()V */
    public static void _updateNameLocation(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        l1 = (long) i0;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nameStartOffset = l1;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nameStartRow = i1;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
        i0 = i0 - i1;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nameStartCol = i0;
        return;
    }

    /** _verifyNLZ2()C */
    public static int _verifyNLZ2(Object self) throws Throwable {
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((char[]) o0)[i1];
                    if (i0 < i2) { block = 18; continue; }
                case 4:
                    i1 = 57;
                    if (i0 <= i1) { block = 6; continue; }
                case 5:
                    block = 18; continue;
                case 6:
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i4 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_LEADING_ZEROS;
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
                    i3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i3 == 0) { block = 17; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((char[]) o0)[i3];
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

    /** _verifyNoLeadingZeroes()C */
    public static int _verifyNoLeadingZeroes(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 >= i1) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i0 = ((char[]) o1)[i0];
                    i1 = 48;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    i2 = 57;
                    if (i0 <= i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._verifyNLZ2();
                    return i0;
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipCR();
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

    /** _closeInput()V */
    public static void _closeInput(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reader;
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reader;
                    ((api.java.io.Reader) o0).close();
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reader = o0;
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i1 = ((char[]) o1)[i2];
                    i2 = 32;
                    if (i1 <= i2) { block = 1; continue; }
                case 4:
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char(i1);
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
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape(arg1, i1, i2);
                    if (i2 >= 0) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i1 < i4) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i1 = ((char[]) o1)[i4];
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char(i1);
                    i5 = 1;
                    if (i4 >= 0) { block = 13; continue; }
                case 12:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape(arg1, i1, i5);
                case 13:
                    i1 = i2 << 6;
                    i1 = i1 | i4;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i4) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 15:
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i6;
                    i2 = ((char[]) o2)[i4];
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char(i2);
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
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape(arg1, i2, i7);
                case 22:
                    if (i4 != i8) { block = 30; continue; }
                case 23:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 25; continue; }
                case 24:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 25:
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i2 = ((char[]) o2)[i3];
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).usesPaddingChar(i2);
                    if (i3 != 0) { block = 29; continue; }
                case 26:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape(arg1, i2, i6);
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 32:
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i9 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i9;
                    i2 = ((char[]) o2)[i4];
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char(i2);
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
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeBase64Escape(arg1, i2, i6);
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o2, o0);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    i0 = ((char[]) o0)[i1];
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
                    i3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o2, o3);
                case 18:
                    o3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = i4 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i3 = ((char[]) o3)[i4];
                    i4 = api.com.fasterxml.jackson.core.io.CharTypes.charToHex(i3);
                    if (i4 >= 0) { block = 20; continue; }
                case 19:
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
                case 27:
                    return i0;
            }
        }
    }

    /** _finishString()V */
    public static void _finishString(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 >= i1) { block = 7; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser._icLatin1;
                    i3 = java.lang.reflect.Array.getLength(o2);
                case 2:
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i5 = ((char[]) o4)[i0];
                    if (i5 >= i3) { block = 6; continue; }
                case 3:
                    i6 = ((int[]) o2)[i5];
                    if (i6 == 0) { block = 6; continue; }
                case 4:
                    i1 = 34;
                    if (i5 != i1) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i0 - i2;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).resetWithShared(o4, i2, i3);
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    return;
                case 6:
                    i0 = i0 + 1;
                    if (i0 < i1) { block = 2; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = i0 - i3;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).resetWithCopy(o2, i3, i4);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString2();
                    return;
            }
        }
    }

    /** _finishString2()V */
    public static void _finishString2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getCurrentSegment();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).getCurrentSegmentSize();
                    o2 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser._icLatin1;
                    i3 = java.lang.reflect.Array.getLength(o2);
                case 1:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i4 < i5) { block = 4; continue; }
                case 2:
                    i4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    o4 = ": was expecting closing quote for a string value";
                    o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o4, o5);
                case 4:
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = i5 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i6;
                    i4 = ((char[]) o4)[i5];
                    if (i4 >= i3) { block = 12; continue; }
                case 5:
                    i5 = ((int[]) o2)[i4];
                    if (i5 == 0) { block = 12; continue; }
                case 6:
                    i5 = 34;
                    if (i4 != i5) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i1);
                    return;
                case 8:
                    i5 = 92;
                    if (i4 != i5) { block = 10; continue; }
                case 9:
                    i4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._decodeEscaped();
                    block = 12; continue;
                case 10:
                    i5 = 32;
                    if (i4 >= i5) { block = 12; continue; }
                case 11:
                    o5 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i4, o5);
                case 12:
                    i5 = java.lang.reflect.Array.getLength(o0);
                    if (i1 < i5) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).finishCurrentSegment();
                    i1 = 0;
                    o1 = null;
                case 14:
                    i5 = i1 + 1;
                    ((char[]) o0)[i1] = (char) i4;
                    i1 = i5;
                    block = 1; continue;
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
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).emptyAndGetCurrentSegment();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).getCurrentSegmentSize();
                case 1:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i2 < i3) { block = 4; continue; }
                case 2:
                    i2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o2 = ": was expecting closing quote for a string value";
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o2, o3);
                case 4:
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = i3 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    i2 = ((char[]) o2)[i3];
                    i3 = 92;
                    if (i2 > i3) { block = 12; continue; }
                case 5:
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._decodeEscaped();
                    block = 12; continue;
                case 7:
                    i3 = 39;
                    if (i2 > i3) { block = 12; continue; }
                case 8:
                    if (i2 != i3) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).setCurrentLength(i1);
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    return o0;
                case 10:
                    i3 = 32;
                    if (i2 >= i3) { block = 12; continue; }
                case 11:
                    o3 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i2, o3);
                case 12:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i1 < i3) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).finishCurrentSegment();
                    i1 = 0;
                    o1 = null;
                case 14:
                    i3 = i1 + 1;
                    ((char[]) o0)[i1] = (char) i2;
                    i1 = i3;
                    block = 1; continue;
            }
        }
    }

    /** _handleInvalidNumberStart(IZ)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _handleInvalidNumberStart(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 73;
                    if (arg1 != i0) { block = 22; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOFInValue(oA1);
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((char[]) oA1)[i0];
                    i0 = 78;
                    o1 = "\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
                    o2 = "Non-standard token \'";
                    l3 = 9218868437227405312L;
                    l5 = -4503599627370496L;
                    i7 = 3;
                    if (arg1 != i0) { block = 13; continue; }
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    o0 = "-INF";
                    block = 8; continue;
                case 7:
                    o0 = "+INF";
                case 8:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(o0, i7);
                    i7 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i8 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_NON_NUM_NUMBERS;
                    i7 = i7 & i8;
                    if (i7 == 0) { block = 12; continue; }
                case 9:
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    l3 = l5;
                case 11:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetAsNaN(o0, Double.longBitsToDouble(l3));
                    return oA1;
                case 12:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA2);
                    block = 22; continue;
                case 13:
                    i0 = 110;
                    if (arg1 != i0) { block = 22; continue; }
                case 14:
                    if (arg2 == 0) { block = 16; continue; }
                case 15:
                    o0 = "-Infinity";
                    block = 17; continue;
                case 16:
                    o0 = "+Infinity";
                case 17:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(o0, i7);
                    i7 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i8 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_NON_NUM_NUMBERS;
                    i7 = i7 & i8;
                    if (i7 == 0) { block = 21; continue; }
                case 18:
                    if (arg2 == 0) { block = 20; continue; }
                case 19:
                    l3 = l5;
                case 20:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetAsNaN(o0, Double.longBitsToDouble(l3));
                    return oA1;
                case 21:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA2);
                case 22:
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
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 39;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseAposName();
                    return oA1;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_UNQUOTED_NAMES;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = "was expecting double-quote to start field name";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
                case 5:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes.getInputCodeLatin1JsNames();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 8; continue; }
                case 6:
                    i2 = ((int[]) o0)[arg1];
                    if (i2 != 0) { block = 9; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i2 = (char) arg1;
                    i2 = api.java.lang.Character.isJavaIdentifierPart(i2);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o2 = "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o2);
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._hashSeed;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 >= i3) { block = 17; continue; }
                case 11:
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i5 = ((char[]) o4)[arg1];
                    if (i5 >= i1) { block = 14; continue; }
                case 12:
                    i6 = ((int[]) o0)[i5];
                    if (i6 == 0) { block = 16; continue; }
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols;
                    arg1 = arg1 - i0;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o1).findSymbol(o4, i0, arg1, i2);
                    return oA1;
                case 14:
                    i4 = (char) i5;
                    i4 = api.java.lang.Character.isJavaIdentifierPart(i4);
                    if (i4 != 0) { block = 16; continue; }
                case 15:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = i0 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols;
                    o3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    arg1 = arg1 - i0;
                    oA1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o1).findSymbol(o3, i0, arg1, i2);
                    return oA1;
                case 16:
                    i2 = i2 * 33;
                    i2 = i2 + i5;
                    arg1 = arg1 + 1;
                    if (arg1 < i3) { block = 11; continue; }
                case 17:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 + -1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddName2(i1, i2, o0);
                    return oA1;
            }
        }
    }

    /** _handleOddValue(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _handleOddValue(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 39;
                    if (arg1 == i0) { block = 22; continue; }
                case 1:
                    i0 = 73;
                    i1 = 1;
                    if (arg1 == i0) { block = 19; continue; }
                case 2:
                    i0 = 78;
                    if (arg1 == i0) { block = 16; continue; }
                case 3:
                    i0 = 93;
                    if (arg1 == i0) { block = 11; continue; }
                case 4:
                    i0 = 43;
                    if (arg1 == i0) { block = 7; continue; }
                case 5:
                    i0 = 44;
                    if (arg1 == i0) { block = 13; continue; }
                case 6:
                    block = 24; continue;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (arg1 < i0) { block = 10; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (arg1 != 0) { block = 10; continue; }
                case 9:
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOFInValue(oA1);
                case 10:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg1 = ((char[]) oA1)[i0];
                    i0 = 0;
                    o0 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleInvalidNumberStart(arg1, i0);
                    return oA1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 24; continue;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inRoot();
                    if (i0 != 0) { block = 24; continue; }
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i2 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_MISSING;
                    i0 = i0 & i2;
                    if (i0 == 0) { block = 24; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    arg1 = arg1 - i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    return oA1;
                case 16:
                    o0 = "NaN";
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(o0, i1);
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i2 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_NON_NUM_NUMBERS;
                    i1 = i1 & i2;
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    l1 = 9221120237041090560L;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetAsNaN(o0, Double.longBitsToDouble(l1));
                    return oA1;
                case 18:
                    o0 = "Non-standard token \'NaN\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                    block = 24; continue;
                case 19:
                    o0 = "Infinity";
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken(o0, i1);
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i2 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_NON_NUM_NUMBERS;
                    i1 = i1 & i2;
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    l1 = 9218868437227405312L;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetAsNaN(o0, Double.longBitsToDouble(l1));
                    return oA1;
                case 21:
                    o0 = "Non-standard token \'Infinity\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                    block = 24; continue;
                case 22:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_ALLOW_SINGLE_QUOTES;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleApos();
                    return oA1;
                case 24:
                    i0 = api.java.lang.Character.isJavaIdentifierStart$2(arg1);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = (char) arg1;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonTokenList();
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reportInvalidToken(o0, o1);
                case 26:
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

    /** _isNextTokenNameMaybe(ILjava/lang/String;)Z */
    public static int _isNextTokenNameMaybe(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 34;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseName();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddName(arg1);
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o1).setCurrentName(oA1);
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o1;
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon();
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateLocation();
                    if (i1 != i0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o0;
                    arg1 = ((api.java.lang.String) arg2).$equals(oA1);
                    return arg1;
                case 5:
                    i0 = 45;
                    if (i1 == i0) { block = 21; continue; }
                case 6:
                    i0 = 46;
                    if (i1 == i0) { block = 20; continue; }
                case 7:
                    i0 = 91;
                    if (i1 == i0) { block = 19; continue; }
                case 8:
                    i0 = 102;
                    if (i1 == i0) { block = 18; continue; }
                case 9:
                    i0 = 110;
                    if (i1 == i0) { block = 17; continue; }
                case 10:
                    i0 = 116;
                    if (i1 == i0) { block = 16; continue; }
                case 11:
                    i0 = 123;
                    if (i1 == i0) { block = 15; continue; }
                case 12:
                    switch (i1) {
                        case 48: block = 14; continue;
                        case 49: block = 14; continue;
                        case 50: block = 14; continue;
                        case 51: block = 14; continue;
                        case 52: block = 14; continue;
                        case 53: block = 14; continue;
                        case 54: block = 14; continue;
                        case 55: block = 14; continue;
                        case 56: block = 14; continue;
                        case 57: block = 14; continue;
                    }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddValue(i1);
                    block = 22; continue;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parsePosNumber(i1);
                    block = 22; continue;
                case 15:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    block = 22; continue;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchTrue();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    block = 22; continue;
                case 17:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchNull();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    block = 22; continue;
                case 18:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchFalse();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    block = 22; continue;
                case 19:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    block = 22; continue;
                case 20:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseFloatThatStartsWithPeriod();
                    block = 22; continue;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNegNumber();
                case 22:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o0;
                    arg1 = ((api.java.lang.String) arg2).$equals(oA1);
                    return arg1;
            }
        }
    }

    /** _loadMore()Z */
    public static int _loadMore(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reader;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i0 = ((api.java.io.Reader) o0).read(o2, i1, i3);
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    l3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
                    l5 = (long) i2;
                    l3 = l3 + l5;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed = l3;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
                    i3 = i3 - i2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart = i3;
                    l2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nameStartOffset;
                    l2 = l2 - l5;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nameStartOffset = l2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd = i0;
                    i0 = 1;
                    return i0;
                case 3:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._closeInput();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Reader returned 0 characters when trying to read ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF();
                case 2:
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchToken2(arg1, arg2);
                    return;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((char[]) o1)[i2];
                    i2 = ((api.java.lang.String) arg1).charAt(arg2);
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.java.lang.String) arg1).substring(i1, arg2);
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reportInvalidToken(o1);
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
                    arg2 = arg2 + 1;
                    if (arg2 < i0) { block = 2; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i0 = ((char[]) o0)[i1];
                    i1 = 48;
                    if (i0 < i1) { block = 9; continue; }
                case 6:
                    i1 = 93;
                    if (i0 == i1) { block = 9; continue; }
                case 7:
                    i1 = 125;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._checkMatchEnd(arg1, arg2, i0);
                case 9:
                    return;
            }
        }
    }

    /** _parseAposName()Ljava/lang/String; */
    public static Object _parseAposName(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._hashSeed;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i3 = 39;
                    if (i0 >= i2) { block = 8; continue; }
                case 1:
                    o4 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser._icLatin1;
                    i5 = java.lang.reflect.Array.getLength(o4);
                case 2:
                    o6 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i7 = ((char[]) o6)[i0];
                    if (i7 != i3) { block = 4; continue; }
                case 3:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    o3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols;
                    i0 = i0 - i2;
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o3).findSymbol(o6, i2, i0, i1);
                    return o0;
                case 4:
                    if (i7 >= i5) { block = 7; continue; }
                case 5:
                    i6 = ((int[]) o4)[i7];
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = i1 * 33;
                    i1 = i1 + i7;
                    i0 = i0 + 1;
                    if (i0 < i2) { block = 2; continue; }
                case 8:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseName2(i2, i1, i3);
                    return o0;
            }
        }
    }

    /** _parseFloatThatStartsWithPeriod()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseFloatThatStartsWithPeriod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddValue(i0);
                    return o0;
                case 2:
                    i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i4 + -1;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i2 = 46;
                    o1 = self;
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o1)._parseFloat(i2, i3, i4, i5, i6);
                    return o0;
            }
        }
    }

    /** _parseName()Ljava/lang/String; */
    public static Object _parseName(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._hashSeed;
                    o2 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser._icLatin1;
                case 1:
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i4 = 34;
                    if (i0 >= i3) { block = 7; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i5 = ((char[]) o3)[i0];
                    i6 = java.lang.reflect.Array.getLength(o2);
                    if (i5 >= i6) { block = 6; continue; }
                case 3:
                    i6 = ((int[]) o2)[i5];
                    if (i6 == 0) { block = 6; continue; }
                case 4:
                    if (i5 != i4) { block = 7; continue; }
                case 5:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i4 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i4;
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols;
                    i0 = i0 - i2;
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o4).findSymbol(o3, i2, i0, i1);
                    return o0;
                case 6:
                    i1 = i1 * 33;
                    i1 = i1 + i5;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseName2(i2, i1, i4);
                    return o0;
            }
        }
    }

    /** _parseNegNumber()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parseNegNumber(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i0 + -1;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 1;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(i2, i3);
                    return o0;
                case 2:
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i5 = i0 + 1;
                    i0 = ((char[]) o4)[i0];
                    i4 = 57;
                    if (i0 > i4) { block = 22; continue; }
                case 3:
                    i6 = 48;
                    if (i0 >= i6) { block = 5; continue; }
                case 4:
                    block = 22; continue;
                case 5:
                    if (i0 != i6) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(i2, i3);
                    return o0;
                case 7:
                    i0 = i2;
                case 8:
                    if (i5 < i1) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(i2, i3);
                    return o0;
                case 10:
                    o7 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i8 = i5 + 1;
                    i7 = ((char[]) o7)[i5];
                    if (i7 < i6) { block = 14; continue; }
                case 11:
                    if (i7 <= i4) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i0 = i0 + 1;
                    i5 = i8;
                    block = 8; continue;
                case 14:
                    i1 = 46;
                    if (i7 == i1) { block = 21; continue; }
                case 15:
                    i1 = 101;
                    if (i7 == i1) { block = 21; continue; }
                case 16:
                    i1 = 69;
                    if (i7 != i1) { block = 18; continue; }
                case 17:
                    block = 21; continue;
                case 18:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o1).inRoot();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._verifyRootSpace(i7);
                case 20:
                    i5 = i5 - i3;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o4 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).resetWithShared(o4, i3, i5);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetInt(i2, i0);
                    return o0;
                case 21:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i8;
                    i5 = 1;
                    o1 = self;
                    i2 = i7;
                    i4 = i8;
                    i6 = i0;
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o1)._parseFloat(i2, i3, i4, i5, i6);
                    return o0;
                case 22:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleInvalidNumberStart(i0, i2);
                    return o0;
            }
        }
    }

    /** _parsePosNumber(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _parsePosNumber(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i3 = i0 + -1;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i2 = 0;
                    o2 = null;
                    i4 = 48;
                    if (arg1 != i4) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(i2, i3);
                    return oA1;
                case 2:
                    arg1 = 1;
                    i6 = arg1;
                case 3:
                    if (i0 < i1) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNumber2(i2, i3);
                    return oA1;
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i5 = i0 + 1;
                    arg1 = ((char[]) oA1)[i0];
                    if (arg1 < i4) { block = 9; continue; }
                case 6:
                    i7 = 57;
                    if (arg1 <= i7) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i6 = i6 + 1;
                    i0 = i5;
                    block = 3; continue;
                case 9:
                    i1 = 46;
                    if (arg1 == i1) { block = 16; continue; }
                case 10:
                    i1 = 101;
                    if (arg1 == i1) { block = 16; continue; }
                case 11:
                    i1 = 69;
                    if (arg1 != i1) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o1).inRoot();
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._verifyRootSpace(arg1);
                case 15:
                    i0 = i0 - i3;
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).resetWithShared(o1, i3, i0);
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetInt(i2, i6);
                    return oA1;
                case 16:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i5;
                    i0 = 0;
                    o0 = null;
                    o1 = self;
                    i2 = arg1;
                    i4 = i5;
                    i5 = i0;
                    oA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o1)._parseFloat(i2, i3, i4, i5, i6);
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 3:
                    o9 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._inputBuffer;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i11 = i10 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i11;
                    i9 = ((char[]) o9)[i10];
                    i10 = 32;
                    if (i9 <= i10) { block = 8; continue; }
                case 4:
                    i10 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).decodeBase64Char(i9);
                    i11 = 34;
                    if (i10 >= 0) { block = 9; continue; }
                case 5:
                    if (i9 != i11) { block = 7; continue; }
                case 6:
                    block = 39; continue;
                case 7:
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape(o1, i9, i6);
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 13:
                    o9 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._inputBuffer;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i13 = i12 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i13;
                    i9 = ((char[]) o9)[i12];
                    i12 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).decodeBase64Char(i9);
                    i13 = 1;
                    if (i12 >= 0) { block = 15; continue; }
                case 14:
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape(o1, i9, i13);
                case 15:
                    i9 = i10 << 6;
                    i9 = i9 | i12;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputEnd;
                    if (i10 < i12) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 17:
                    o10 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._inputBuffer;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i14 = i12 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i14;
                    i10 = ((char[]) o10)[i12];
                    i12 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).decodeBase64Char(i10);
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
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape(o1, i10, i15);
                case 24:
                    if (i12 != i14) { block = 32; continue; }
                case 25:
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i11 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputEnd;
                    if (i10 < i11) { block = 27; continue; }
                case 26:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 27:
                    o10 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._inputBuffer;
                    i11 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i12 = i11 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i12;
                    i10 = ((char[]) o10)[i11];
                    i11 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).usesPaddingChar(i10);
                    if (i11 != 0) { block = 31; continue; }
                case 28:
                    i11 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape(o1, i10, i5);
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMoreGuaranteed();
                case 34:
                    o10 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._inputBuffer;
                    i12 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr;
                    i5 = i12 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._inputPtr = i5;
                    i5 = ((char[]) o10)[i12];
                    i10 = ((api.com.fasterxml.jackson.core.Base64Variant) o1).decodeBase64Char(i5);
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._tokenIncomplete = i6;
                    if (i7 <= 0) { block = 41; continue; }
                case 40:
                    i8 = i8 + i7;
                    ((api.java.io.OutputStream) o2).write(o3, i6, i7);
                case 41:
                    return i8;
                case 42:
                    i11 = 3;
                    i10 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._decodeBase64Escape(o1, i5, i11);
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
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).$parent$_releaseBuffers();
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._symbols;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o0).release();
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._bufferRecyclable;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer = o1;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).releaseTokenBuffer(o0);
                case 3:
                    return;
            }
        }
    }

    /** _reportInvalidToken(Ljava/lang/String;)V */
    public static void _reportInvalidToken(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonTokenList();
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reportInvalidToken(arg1, o0);
        return;
    }

    /** _reportInvalidToken(Ljava/lang/String;Ljava/lang/String;)V */
    public static void _reportInvalidToken$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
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
                    iA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (iA1 == 0) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    iA1 = ((char[]) arg1)[i1];
                    i1 = api.java.lang.Character.isJavaIdentifierPart(iA1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = i1 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i1;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = ((char[]) o0)[i1];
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
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i0;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                case 1:
                    if (i0 < i1) { block = 5; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ": was expecting closing quote for a string value";
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                case 5:
                    i3 = i0 + 1;
                    i0 = ((char[]) o2)[i0];
                    i4 = 92;
                    if (i0 > i4) { block = 13; continue; }
                case 6:
                    if (i0 != i4) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._decodeEscaped();
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    block = 1; continue;
                case 8:
                    i4 = 34;
                    if (i0 > i4) { block = 13; continue; }
                case 9:
                    if (i0 != i4) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    return;
                case 11:
                    i4 = 32;
                    if (i0 >= i4) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i3;
                    o4 = "string value";
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._throwUnquotedSpace(i0, o4);
                case 13:
                    i0 = i3;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i0;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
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
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 == o1) { block = 5; continue; }
                case 4:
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
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    try {
                        o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._decodeBase64(arg1);
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = o0;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = iA1;
                    block = 11; continue;
                case 8:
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
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getByteArrayBuilder();
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).getText();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._decodeBase64(o1, o0, arg1);
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    return arg1;
            }
        }
    }

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public static Object getCodec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._objectCodec;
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
        l5 = l5 + l3;
        i7 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
        l3 = -1L;
        o1 = o0;
        ((api.com.fasterxml.jackson.core.JsonLocation) o1).$init(o2, l3, l5, i7, i8);
        return o0;
    }

    /** getInputSource()Ljava/lang/Object; */
    public static Object getInputSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._reader;
        return o0;
    }

    /** getNextChar(Ljava/lang/String;)C */
    public static int getNextChar(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).getNextChar(arg1, o0);
        return iA1;
    }

    /** getNextChar(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonToken;)C */
    public static int getNextChar$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._loadMore();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(arg1, arg2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    iA2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i0 = iA2 + 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    iA1 = ((char[]) arg1)[iA2];
                    return iA1;
            }
        }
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i2;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i0;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._getText2(o0);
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i2;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i1;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i1;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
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
        Object o0 = null, o1 = null, o2 = null, o7 = null, o8 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i13 = 0, i14 = 0, i21 = 0, i22 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l9 = 0L, l11 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) o0)._currToken;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    l3 = 1L;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    l1 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._currInputProcessed;
                    l5 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._nameStartOffset;
                    l5 = l5 - l3;
                    l11 = l1 + l5;
                    o1 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
                    o8 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
                    i13 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._nameStartRow;
                    i14 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0)._nameStartCol;
                    l9 = -1L;
                    o7 = o1;
                    ((api.com.fasterxml.jackson.core.JsonLocation) o7).$init(o8, l9, l11, i13, i14);
                    return o1;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
                    o16 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
                    l5 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._tokenInputTotal;
                    l19 = l5 - l3;
                    i2 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) o0)._tokenInputCol;
                    l17 = -1L;
                    o15 = o1;
                    i21 = i2;
                    i22 = i3;
                    ((api.com.fasterxml.jackson.core.JsonLocation) o15).$init(o16, l17, l19, i21, i22);
                    return o1;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i0;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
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
                    iA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = iA1;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).nextToken();
                    if (o0 == null) { block = 15; continue; }
                case 11:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 9;
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    o0 = api.java.lang.Boolean.TRUE;
                    return o0;
                case 13:
                    i1 = 10;
                    if (i0 != i1) { block = 15; continue; }
                case 14:
                    o0 = api.java.lang.Boolean.FALSE;
                    return o0;
                case 15:
                    return o2;
            }
        }
    }

    /** nextFieldName()Ljava/lang/String; */
    public static Object nextFieldName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nextAfterName();
                    return o2;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipString();
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipWSOrEnd();
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).close();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o2;
                    return o2;
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = o2;
                    i3 = 93;
                    if (i0 == i3) { block = 39; continue; }
                case 7:
                    i4 = 125;
                    if (i0 != i4) { block = 9; continue; }
                case 8:
                    block = 39; continue;
                case 9:
                    o5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i5 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o5).expectComma();
                    if (i5 == 0) { block = 14; continue; }
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipComma(i0);
                    i5 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i6 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_TRAILING_COMMA;
                    i5 = i5 & i6;
                    if (i5 == 0) { block = 14; continue; }
                case 11:
                    if (i0 == i3) { block = 13; continue; }
                case 12:
                    if (i0 != i4) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._closeScope(i0);
                    return o2;
                case 14:
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i3 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o3).inObject();
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateLocation();
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nextTokenNotInObject(i0);
                    return o2;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateNameLocation();
                    i2 = 34;
                    if (i0 != i2) { block = 18; continue; }
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseName();
                    block = 19; continue;
                case 18:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddName(i0);
                case 19:
                    o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o3).setCurrentName(o0);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o1;
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon();
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateLocation();
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    i1 = 1;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i1;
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
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddValue(i1);
                    block = 38; continue;
                case 30:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parsePosNumber(i1);
                    block = 38; continue;
                case 31:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    block = 38; continue;
                case 32:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchTrue();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    block = 38; continue;
                case 33:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchNull();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    block = 38; continue;
                case 34:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchFalse();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    block = 38; continue;
                case 35:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    block = 38; continue;
                case 36:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseFloatThatStartsWithPeriod();
                    block = 38; continue;
                case 37:
                    o1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNegNumber();
                case 38:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o1;
                    return o0;
                case 39:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._closeScope(i0);
                    return o2;
            }
        }
    }

    /** nextFieldName(Lcom/fasterxml/jackson/core/SerializableString;)Z */
    public static int nextFieldName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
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
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nextAfterName();
                    return i0;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipString();
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipWSOrEnd();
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
                    if (i1 == i2) { block = 25; continue; }
                case 7:
                    i3 = 125;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    block = 25; continue;
                case 9:
                    o4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i4 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o4).expectComma();
                    if (i4 == 0) { block = 14; continue; }
                case 10:
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipComma(i1);
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i5 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_TRAILING_COMMA;
                    i4 = i4 & i5;
                    if (i4 == 0) { block = 14; continue; }
                case 11:
                    if (i1 == i2) { block = 13; continue; }
                case 12:
                    if (i1 != i3) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._closeScope(i1);
                    return i0;
                case 14:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o2).inObject();
                    if (i2 != 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateLocation();
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nextTokenNotInObject(i1);
                    return i0;
                case 16:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateNameLocation();
                    i2 = 34;
                    if (i1 != i2) { block = 24; continue; }
                case 17:
                    o3 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).asQuotedChars();
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i6 = i5 + i4;
                    i6 = i6 + 4;
                    i7 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    if (i6 >= i7) { block = 24; continue; }
                case 18:
                    i4 = i4 + i5;
                    o6 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i6 = ((char[]) o6)[i4];
                    if (i6 != i2) { block = 24; continue; }
                case 19:
                    if (i5 != i4) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).setCurrentName(arg1);
                    iA1 = 1;
                    i5 = i5 + iA1;
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColonFast(i5);
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._isNextTokenNameYes(i0);
                    return iA1;
                case 21:
                    i2 = ((char[]) o3)[i0];
                    o6 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    i6 = ((char[]) o6)[i5];
                    if (i2 == i6) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i0 = i0 + 1;
                    i5 = i5 + 1;
                    block = 19; continue;
                case 24:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    iA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._isNextTokenNameMaybe(i1, arg1);
                    return iA1;
                case 25:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._closeScope(i1);
                    return i0;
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).nextToken();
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).nextToken();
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
                    i1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i0;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._finishString();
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).getText();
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._nextAfterName();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipString();
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipWSOrEnd();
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
                    if (i0 == i2) { block = 47; continue; }
                case 7:
                    i3 = 125;
                    if (i0 != i3) { block = 9; continue; }
                case 8:
                    block = 47; continue;
                case 9:
                    o4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i4 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o4).expectComma();
                    if (i4 == 0) { block = 14; continue; }
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipComma(i0);
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i5 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.FEAT_MASK_TRAILING_COMMA;
                    i4 = i4 & i5;
                    if (i4 == 0) { block = 14; continue; }
                case 11:
                    if (i0 == i2) { block = 13; continue; }
                case 12:
                    if (i0 != i3) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._closeScope(i0);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return o0;
                case 14:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i2 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o2).inObject();
                    i4 = 34;
                    if (i2 == 0) { block = 19; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateNameLocation();
                    if (i0 != i4) { block = 17; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseName();
                    block = 18; continue;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddName(i0);
                case 18:
                    o5 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    ((api.com.fasterxml.jackson.core.json.JsonReadContext) o5).setCurrentName(o0);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o1;
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._skipColon();
                case 19:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._updateLocation();
                    if (i0 == i4) { block = 43; continue; }
                case 20:
                    i1 = 91;
                    if (i0 == i1) { block = 40; continue; }
                case 21:
                    i1 = 102;
                    if (i0 == i1) { block = 39; continue; }
                case 22:
                    i1 = 110;
                    if (i0 == i1) { block = 38; continue; }
                case 23:
                    i1 = 116;
                    if (i0 == i1) { block = 37; continue; }
                case 24:
                    i1 = 123;
                    if (i0 == i1) { block = 34; continue; }
                case 25:
                    if (i0 == i3) { block = 33; continue; }
                case 26:
                    i1 = 45;
                    if (i0 == i1) { block = 32; continue; }
                case 27:
                    i1 = 46;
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
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._handleOddValue(i0);
                    block = 44; continue;
                case 30:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parsePosNumber(i0);
                    block = 44; continue;
                case 31:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseFloatThatStartsWithPeriod();
                    block = 44; continue;
                case 32:
                    o0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._parseNegNumber();
                    block = 44; continue;
                case 33:
                    o1 = "expected a value";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(i0, o1);
                    block = 37; continue;
                case 34:
                    if (i2 != 0) { block = 36; continue; }
                case 35:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildObjectContext(i1, i3);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                case 36:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    block = 44; continue;
                case 37:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchTrue();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    block = 44; continue;
                case 38:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchNull();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    block = 44; continue;
                case 39:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._matchFalse();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    block = 44; continue;
                case 40:
                    if (i2 != 0) { block = 42; continue; }
                case 41:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildArrayContext(i1, i3);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                case 42:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    block = 44; continue;
                case 43:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                case 44:
                    if (i2 == 0) { block = 46; continue; }
                case 45:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nextToken = o0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return o0;
                case 46:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
                case 47:
                    ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._closeScope(i0);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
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
                    i0 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._tokenIncomplete;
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
                        iA1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._readBinary(arg1, arg2, o0);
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
                    arg1 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self).getBinaryValue(arg1);
                    ((api.java.io.OutputStream) arg2).write(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    return iA1;
            }
        }
    }

    /** releaseBuffered(Ljava/io/Writer;)I */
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
                    o2 = ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._inputBuffer;
                    ((api.java.io.Writer) arg1).write(o2, i1, i0);
                    return i0;
            }
        }
    }

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public static void setCodec(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) self)._objectCodec = arg1;
        return;
    }
}
