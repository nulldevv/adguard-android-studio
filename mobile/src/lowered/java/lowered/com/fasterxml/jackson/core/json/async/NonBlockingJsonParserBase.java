package lowered.com.fasterxml.jackson.core.json.async;

/** NonBlockingJsonParserBase.java (com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) */
public abstract class NonBlockingJsonParserBase {
    public static final int MAJOR_ARRAY_ELEMENT_FIRST = 5;
    public static final int MAJOR_ARRAY_ELEMENT_NEXT = 6;
    public static final int MAJOR_CLOSED = 7;
    public static final int MAJOR_INITIAL = 0;
    public static final int MAJOR_OBJECT_FIELD_FIRST = 2;
    public static final int MAJOR_OBJECT_FIELD_NEXT = 3;
    public static final int MAJOR_OBJECT_VALUE = 4;
    public static final int MAJOR_ROOT = 1;
    public static final int MINOR_COMMENT_C = 53;
    public static final int MINOR_COMMENT_CLOSING_ASTERISK = 52;
    public static final int MINOR_COMMENT_CPP = 54;
    public static final int MINOR_COMMENT_LEADING_SLASH = 51;
    public static final int MINOR_COMMENT_YAML = 55;
    public static final int MINOR_FIELD_APOS_NAME = 9;
    public static final int MINOR_FIELD_LEADING_COMMA = 5;
    public static final int MINOR_FIELD_LEADING_WS = 4;
    public static final int MINOR_FIELD_NAME = 7;
    public static final int MINOR_FIELD_NAME_ESCAPE = 8;
    public static final int MINOR_FIELD_UNQUOTED_NAME = 10;
    public static final int MINOR_NUMBER_EXPONENT_DIGITS = 32;
    public static final int MINOR_NUMBER_EXPONENT_MARKER = 31;
    public static final int MINOR_NUMBER_FRACTION_DIGITS = 30;
    public static final int MINOR_NUMBER_INTEGER_DIGITS = 26;
    public static final int MINOR_NUMBER_MINUS = 23;
    public static final int MINOR_NUMBER_MINUSZERO = 25;
    public static final int MINOR_NUMBER_ZERO = 24;
    public static final int MINOR_ROOT_BOM = 1;
    public static final int MINOR_ROOT_GOT_SEPARATOR = 3;
    public static final int MINOR_ROOT_NEED_SEPARATOR = 2;
    public static final int MINOR_VALUE_APOS_STRING = 45;
    public static final int MINOR_VALUE_EXPECTING_COLON = 14;
    public static final int MINOR_VALUE_EXPECTING_COMMA = 13;
    public static final int MINOR_VALUE_LEADING_WS = 12;
    public static final int MINOR_VALUE_STRING = 40;
    public static final int MINOR_VALUE_STRING_ESCAPE = 41;
    public static final int MINOR_VALUE_STRING_UTF8_2 = 42;
    public static final int MINOR_VALUE_STRING_UTF8_3 = 43;
    public static final int MINOR_VALUE_STRING_UTF8_4 = 44;
    public static final int MINOR_VALUE_TOKEN_ERROR = 50;
    public static final int MINOR_VALUE_TOKEN_FALSE = 18;
    public static final int MINOR_VALUE_TOKEN_NON_STD = 19;
    public static final int MINOR_VALUE_TOKEN_NULL = 16;
    public static final int MINOR_VALUE_TOKEN_TRUE = 17;
    public static final int MINOR_VALUE_WS_AFTER_COMMA = 15;
    /** [Ljava/lang/String; */
    public static String[] NON_STD_TOKENS;
    public static final int NON_STD_TOKEN_INFINITY = 1;
    public static final int NON_STD_TOKEN_MINUS_INFINITY = 3;
    public static final int NON_STD_TOKEN_NAN = 0;
    public static final int NON_STD_TOKEN_PLUS_INFINITY = 2;
    /** [D */
    public static double[] NON_STD_TOKEN_VALUES;
    public int _currBufferStart;
    public int _currInputRowAlt;
    public boolean _endOfInput;
    public int _majorState;
    public int _majorStateAfterValue;
    public int _minorState;
    public int _minorStateAfterSplit;
    public int _nonStdTokenType;
    public int _pending32;
    public int _pendingBytes;
    public int _quad1;
    /** [I */
    public int[] _quadBuffer;
    public int _quadLength;
    public int _quoted32;
    public int _quotedDigits;
    /** Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer; */
    public Object _symbols;

    /** releaseBuffered(Ljava/io/OutputStream;)I */
    public abstract int releaseBuffered(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        o0 = "+Infinity";
        o1 = "-Infinity";
        o2 = "NaN";
        o3 = "Infinity";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o0, (api.java.lang.String) o1};
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase.NON_STD_TOKENS = o0;
        i0 = 4;
        o0 = new double[i0];
        ((double[]) o0)[0] = Double.longBitsToDouble(9221120237041090560L);
        ((double[]) o0)[1] = Double.longBitsToDouble(9218868437227405312L);
        ((double[]) o0)[2] = Double.longBitsToDouble(9218868437227405312L);
        ((double[]) o0)[3] = Double.longBitsToDouble(-4503599627370496L);
        api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase.NON_STD_TOKEN_VALUES = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;ILcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA3 = 0;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self).$init(arg1, arg2);
        iA1 = 8;
        arg1 = new int[iA1];
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._endOfInput = iA1;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currBufferStart = iA1;
        arg2 = 1;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt = arg2;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols = arg3;
        iA3 = 0;
        arg3 = null;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg3;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = iA1;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorStateAfterValue = arg2;
        return;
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

    /** _addName([III)Ljava/lang/String; */
    public static Object _addName(Object self, Object arg1, int arg2, int arg3) throws Throwable {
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
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) o0)._reportInvalidInitial(i13);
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
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) o0)._reportInvalidOther(i13);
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
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) o0)._reportInvalidOther(i13);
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
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) o0)._reportInvalidOther(i6);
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
                    o3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) o0)._symbols;
                    o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o3).addName(o4, o1, i2);
                    return o1;
            }
        }
    }

    /** _closeArrayScope()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _closeArrayScope(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 93;
                    i1 = 125;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._reportMismatchedEndMarker(i0, i1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getParent();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inObject();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    block = 7; continue;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 6;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = i0;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorStateAfterValue = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
            }
        }
    }

    /** _closeInput()V */
    public static void _closeInput(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currBufferStart = i0;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd = i0;
        return;
    }

    /** _closeObjectScope()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _closeObjectScope(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inObject();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 125;
                    i1 = 93;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._reportMismatchedEndMarker(i0, i1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getParent();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
                    i1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inObject();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    block = 7; continue;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 6;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = i0;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorStateAfterValue = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
            }
        }
    }

    /** _eofAsNextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _eofAsNextToken(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 7;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = i0;
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inRoot();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleEOF();
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).close();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    return o0;
            }
        }
    }

    /** _fieldComplete(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _fieldComplete(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 4;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = i0;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).setCurrentName(arg1);
        arg1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
        return arg1;
    }

    /** _findName(II)Ljava/lang/String; */
    public static Object _findName(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase._padLastQuad(arg1, arg2);
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols;
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).findName(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg1;
                    arg1 = 1;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._addName(o0, arg1, arg2);
                    return oA1;
            }
        }
    }

    /** _findName(III)Ljava/lang/String; */
    public static Object _findName$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase._padLastQuad(arg2, arg3);
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols;
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).findName(arg1, arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg1;
                    arg1 = 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = 2;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._addName(o0, arg1, arg3);
                    return oA1;
            }
        }
    }

    /** _findName(IIII)Ljava/lang/String; */
    public static Object _findName$3(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase._padLastQuad(arg3, arg4);
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols;
                    o0 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).findName(arg1, arg2, arg3);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._quadBuffer;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg1;
                    arg1 = 1;
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = 2;
                    arg2 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase._padLastQuad(arg3, arg4);
                    ((int[]) o0)[arg1] = arg2;
                    arg1 = 3;
                    oA1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._addName(o0, arg1, arg4);
                    return oA1;
            }
        }
    }

    /** _getText2(Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/String; */
    public static Object _getText2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) arg1).id();
                    i2 = -1;
                    if (i1 == i2) { block = 10; continue; }
                case 3:
                    i0 = 5;
                    if (i1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 6;
                    if (i1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 7;
                    if (i1 == i0) { block = 8; continue; }
                case 6:
                    i0 = 8;
                    if (i1 == i0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonToken) arg1).asString();
                    return arg1;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).contentsAsString();
                    return arg1;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) arg1).getCurrentName();
                    return arg1;
                case 10:
                    return o0;
            }
        }
    }

    /** _nonStdToken(I)Ljava/lang/String; */
    public static Object _nonStdToken(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase.NON_STD_TOKENS;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }

    /** _releaseBuffers()V */
    public static void _releaseBuffers(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self).$parent$_releaseBuffers();
        o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols;
        ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).release();
        return;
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
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidInitial(arg1);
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
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._reportInvalidOther(arg1);
        return;
    }

    /** _startArrayScope()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startArrayScope(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
        i1 = -1;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildArrayContext(i1, i1);
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
        i0 = 5;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = i0;
        i0 = 6;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorStateAfterValue = i0;
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
        return o0;
    }

    /** _startObjectScope()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _startObjectScope(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
        i1 = -1;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).createChildObjectContext(i1, i1);
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = o0;
        i0 = 2;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = i0;
        i0 = 3;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorStateAfterValue = i0;
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
        return o0;
    }

    /** _updateTokenLocation()V */
    public static void _updateTokenLocation(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
        i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt;
        i0 = api.java.lang.Math.max(i0, i1);
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow = i0;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
        i1 = i0 - i1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol = i1;
        l1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
        i3 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currBufferStart;
        i0 = i0 - i3;
        l3 = (long) i0;
        l1 = l1 + l3;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputTotal = l1;
        return;
    }

    /** _valueComplete(Lcom/fasterxml/jackson/core/JsonToken;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _valueComplete(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorStateAfterValue;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = i0;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = arg1;
        return arg1;
    }

    /** _valueCompleteInt(ILjava/lang/String;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _valueCompleteInt(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).resetWithString(arg2);
        iA2 = ((api.java.lang.String) arg2).length();
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = iA2;
        iA2 = 1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = iA2;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = arg1;
        arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorStateAfterValue;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = arg1;
        oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
        return oA1;
    }

    /** _valueNonStdNumberComplete(I)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _valueNonStdNumberComplete(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase.NON_STD_TOKENS;
                    o0 = ((Object[]) o0)[arg1];
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).resetWithString(o0);
                    o1 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) self).isEnabled(o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = "Non-standard token \'%s\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o1, o0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = i0;
                    i0 = 8;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    o0 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase.NON_STD_TOKEN_VALUES;
                    l0 = Double.doubleToRawLongBits(((double[]) o0)[arg1]);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble = Double.longBitsToDouble(l0);
                    arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorStateAfterValue;
                    ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._majorState = arg1;
                    oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = oA1;
                    return oA1;
            }
        }
    }

    /** canParseAsync()Z */
    public static int canParseAsync(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public static Object getBinaryValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    o1 = "Current token (%s) not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o1, o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getByteArrayBuilder();
                    o1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self).getText();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._decodeBase64(o1, o0, arg1);
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    return arg1;
            }
        }
    }

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public static Object getCodec(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getCurrentLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getCurrentLocation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i5 = 0, i7 = 0, i8 = 0;
        long l3 = 0L, l5 = 0L;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRowStart;
        i0 = i0 - i1;
        i8 = i0 + 1;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow;
        i1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currInputRowAlt;
        i7 = api.java.lang.Math.max(i0, i1);
        o0 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
        o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
        l3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputProcessed;
        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
        i5 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._currBufferStart;
        i1 = i1 - i5;
        l5 = (long) i1;
        l3 = l3 + l5;
        l5 = -1L;
        o1 = o0;
        ((api.com.fasterxml.jackson.core.JsonLocation) o1).$init(o2, l3, l5, i7, i8);
        return o0;
    }

    /** getEmbeddedObject()Ljava/lang/Object; */
    public static Object getEmbeddedObject(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getInputSource()Ljava/lang/Object; */
    public static Object getInputSource(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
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
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    iA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsToWriter(arg1);
                    return iA1;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentName();
                    ((api.java.io.Writer) arg1).write(o0);
                    iA1 = ((api.java.lang.String) o0).length();
                    return iA1;
                case 4:
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isNumeric();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    iA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsToWriter(arg1);
                    return iA1;
                case 7:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    if (o0 != o1) { block = 9; continue; }
                case 8:
                    o1 = "Current token not available: can not call this method";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o1);
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).asCharArray();
                    ((api.java.io.Writer) arg1).write$2(o0);
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    return iA1;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getText()Ljava/lang/String; */
    public static Object getText$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._getText2(o0);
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
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 5;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 6;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 7;
                    if (i0 == i1) { block = 6; continue; }
                case 4:
                    i1 = 8;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).asCharArray();
                    return o0;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getTextBuffer();
                    return o0;
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied;
                    if (i0 != 0) { block = 13; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentName();
                    i1 = ((api.java.lang.String) o0).length();
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer;
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    o2 = ((api.com.fasterxml.jackson.core.io.IOContext) o2).allocNameCopyBuffer(i1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer = o2;
                    block = 12; continue;
                case 10:
                    i2 = java.lang.reflect.Array.getLength(o2);
                    if (i2 >= i1) { block = 12; continue; }
                case 11:
                    o2 = new char[i1];
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer = o2;
                case 12:
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer;
                    i3 = 0;
                    o3 = null;
                    ((api.java.lang.String) o0).getChars(i3, i1, o2, i3);
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied = i0;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer;
                    return o0;
                case 14:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getTextLength()I */
    public static int getTextLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 5;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 6;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 7;
                    if (i0 == i1) { block = 6; continue; }
                case 4:
                    i1 = 8;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).asCharArray();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    return i0;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).size();
                    return i0;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentName();
                    i0 = ((api.java.lang.String) o0).length();
                    return i0;
                case 8:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** getTextOffset()I */
    public static int getTextOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 6;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 7;
                    if (i0 == i1) { block = 5; continue; }
                case 3:
                    i1 = 8;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).getTextOffset();
                    return i0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** getTokenLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getTokenLocation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o8 = null;
        int i6 = 0, i7 = 0;
        long l2 = 0L, l4 = 0L;
        o8 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
        l2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputTotal;
        i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
        i7 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
        l4 = -1L;
        o0 = o8;
        ((api.com.fasterxml.jackson.core.JsonLocation) o0).$init(o1, l2, l4, i6, i7);
        return o8;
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
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                    return o0;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getCurrentName();
                    return o0;
                case 4:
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
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) arg1).contentsAsString();
                    return arg1;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getCurrentName();
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).$parent$getValueAsString(arg1);
                    return arg1;
            }
        }
    }

    /** hasTextCharacters()Z */
    public static int hasTextCharacters(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).hasTextAsCharacters();
                    return i0;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopied;
                    return i0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** readBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/OutputStream;)I */
    public static int readBinaryValue(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self).getBinaryValue(arg1);
        ((api.java.io.OutputStream) arg2).write(arg1);
        iA1 = java.lang.reflect.Array.getLength(arg1);
        return iA1;
    }

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public static void setCodec(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Can not use ObjectMapper with non-blocking parser";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** symbolTableForTests()Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer; */
    public static Object symbolTableForTests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase) self)._symbols;
        return o0;
    }
}
