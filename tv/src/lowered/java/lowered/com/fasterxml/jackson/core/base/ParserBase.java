package lowered.com.fasterxml.jackson.core.base;

/** ParserBase.java (com.fasterxml.jackson.core.base.ParserBase) */
public abstract class ParserBase {
    /** Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object JSON_READ_CAPABILITIES;
    /** [B */
    public byte[] _binaryValue;
    /** Lcom/fasterxml/jackson/core/util/ByteArrayBuilder; */
    public Object _byteArrayBuilder;
    public boolean _closed;
    public long _currInputProcessed;
    public int _currInputRow;
    public int _currInputRowStart;
    public int _expLength;
    public int _fractLength;
    public int _inputEnd;
    public int _inputPtr;
    public int _intLength;
    /** Lcom/fasterxml/jackson/core/io/IOContext; */
    public Object _ioContext;
    public boolean _nameCopied;
    /** [C */
    public char[] _nameCopyBuffer;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public Object _nextToken;
    public int _numTypesValid;
    /** Ljava/math/BigDecimal; */
    public Object _numberBigDecimal;
    /** Ljava/math/BigInteger; */
    public Object _numberBigInt;
    public double _numberDouble;
    public int _numberInt;
    public long _numberLong;
    public boolean _numberNegative;
    /** Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public Object _parsingContext;
    /** Lcom/fasterxml/jackson/core/util/TextBuffer; */
    public Object _textBuffer;
    public int _tokenInputCol;
    public int _tokenInputRow;
    public long _tokenInputTotal;

    /** _closeInput()V */
    public abstract void _closeInput();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser.DEFAULT_READ_CAPABILITIES;
        api.com.fasterxml.jackson.core.base.ParserBase.JSON_READ_CAPABILITIES = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/io/IOContext;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).$init(arg2);
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._currInputRow = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext = arg1;
                    arg1 = ((api.com.fasterxml.jackson.core.io.IOContext) arg1).constructTextBuffer();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer = arg1;
                    arg1 = api.com.fasterxml.jackson.core.JsonParser$Feature.STRICT_DUPLICATE_DETECTION;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).enabledIn(arg2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.json.DupDetector.rootDetector(self);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    arg1 = api.com.fasterxml.jackson.core.json.JsonReadContext.createRootContext(arg1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = arg1;
                    return;
            }
        }
    }

    /** _parseSlowFloat(I)V */
    public static void _parseSlowFloat(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    try {
                        oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                        oA1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).contentsAsDecimal();
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal = oA1;
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).contentsAsDouble());
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble = Double.longBitsToDouble(l0);
                        arg1 = 8;
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = arg1;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Malformed numeric value (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o1).contentsAsString();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._longNumberDesc(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._wrapError(o0, oA1);
                case 6:
                    return;
            }
        }
    }

    /** _parseSlowInt(I)V */
    public static void _parseSlowInt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    o0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsString();
                case 1:
                    try {
                        i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength;
                        o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                        o2 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o2).getTextBuffer();
                        o3 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                        i3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o3).getTextOffset();
                        i4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative;
                        if (i4 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = i3 + 1;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i1 = api.com.fasterxml.jackson.core.io.NumberInput.inLongRange(o2, i3, i1, i4);
                        i2 = 2;
                        if (i1 == 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        l3 = api.java.lang.Long.parseLong(o0);
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong = l3;
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i2;
                        block = 16; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        oA1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        i1 = 1;
                        if (arg1 == i1) { block = 8; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (arg1 != i2) { block = 9; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._reportTooLongIntegral(arg1, o0);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        i1 = 8;
                        if (arg1 == i1) { block = 13; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i2 = 32;
                        if (arg1 != i2) { block = 12; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        block = 13; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        oA1 = api.java.math.BigInteger.$allocate();
                        ((api.java.math.BigInteger) oA1).$init(o0);
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt = oA1;
                        arg1 = 4;
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = arg1;
                        block = 16; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        l2 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.core.io.NumberInput.parseDouble(o0));
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble = Double.longBitsToDouble(l2);
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i1;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Malformed numeric value (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._longNumberDesc(o0);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._wrapError(o0, oA1);
                case 16:
                    return;
            }
        }
    }

    /** growArrayBy([II)[I */
    public static Object growArrayBy(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = new int[arg2];
                    return arg1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + arg2;
                    arg1 = api.java.util.Arrays.copyOf$4(arg1, i0);
                    return arg1;
            }
        }
    }

    /** _checkStdFeatureChanges(II)V */
    public static void _checkStdFeatureChanges(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.STRICT_DUPLICATE_DETECTION;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
                    arg2 = arg2 & i0;
                    if (arg2 == 0) { block = 5; continue; }
                case 1:
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 5; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).getDupDetector();
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    oA2 = api.com.fasterxml.jackson.core.json.DupDetector.rootDetector(self);
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).withDupDetector(oA2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = oA1;
                    block = 5; continue;
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg2 = 0;
                    oA2 = null;
                    oA1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) oA1).withDupDetector(oA2);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = oA1;
                case 5:
                    return;
            }
        }
    }

    /** _decodeBase64Escape(Lcom/fasterxml/jackson/core/Base64Variant;CI)I */
    public static int _decodeBase64Escape(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 92;
                    if (arg2 != i0) { block = 10; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeEscaped();
                    i0 = 32;
                    if (arg2 > i0) { block = 4; continue; }
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char(arg2);
                    if (i0 >= 0) { block = 9; continue; }
                case 5:
                    i1 = -2;
                    if (i0 != i1) { block = 8; continue; }
                case 6:
                    i1 = 2;
                    if (arg3 < i1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).reportInvalidBase64Char(arg1, arg2, arg3);
                    throw (Throwable) arg1;
                case 9:
                    return i0;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).reportInvalidBase64Char(arg1, arg2, arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _decodeBase64Escape(Lcom/fasterxml/jackson/core/Base64Variant;II)I */
    public static int _decodeBase64Escape$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 92;
                    if (arg2 != i0) { block = 9; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._decodeEscaped();
                    i0 = 32;
                    if (arg2 > i0) { block = 4; continue; }
                case 2:
                    if (arg3 != 0) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).decodeBase64Char$2(arg2);
                    if (i0 >= 0) { block = 8; continue; }
                case 5:
                    i1 = -2;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).reportInvalidBase64Char(arg1, arg2, arg3);
                    throw (Throwable) arg1;
                case 8:
                    return i0;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).reportInvalidBase64Char(arg1, arg2, arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _decodeEscaped()C */
    public static int _decodeEscaped(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }

    /** _eofAsNextChar()I */
    public static int _eofAsNextChar(Object self) throws Throwable {
        int i0 = 0;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._handleEOF();
        i0 = -1;
        return i0;
    }

    /** _finishString()V */
    public static void _finishString(Object self) throws Throwable {
        return;
    }

    /** _getByteArrayBuilder()Lcom/fasterxml/jackson/core/util/ByteArrayBuilder; */
    public static Object _getByteArrayBuilder(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._byteArrayBuilder;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.$allocate();
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).$init();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._byteArrayBuilder = o0;
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).reset();
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._byteArrayBuilder;
                    return o0;
            }
        }
    }

    /** _getSourceReference()Ljava/lang/Object; */
    public static Object _getSourceReference(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.INCLUDE_SOURCE_IN_LOCATION;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).enabledIn(i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    o0 = ((api.com.fasterxml.jackson.core.io.IOContext) o0).getSourceReference();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** _handleBase64MissingPadding(Lcom/fasterxml/jackson/core/Base64Variant;)V */
    public static void _handleBase64MissingPadding(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).missingPaddingMessage();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(arg1);
        return;
    }

    /** _handleEOF()V */
    public static void _handleEOF(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inRoot();
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = "Array";
                    block = 4; continue;
                case 3:
                    o0 = "Object";
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o1).getStartLocation(o2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = ": expected close marker for %s (start marker at %s)";
                    o0 = api.java.lang.String.format(o1, o0);
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
                case 5:
                    return;
            }
        }
    }

    /** _handleUnrecognizedCharacterEscape(C)C */
    public static int _handleUnrecognizedCharacterEscape(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = 39;
                    if (arg1 != i0) { block = 5; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_SINGLE_QUOTES;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).isEnabled(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unrecognized character escape ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase._getCharDesc(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                    return arg1;
            }
        }
    }

    /** _parseIntValue()I */
    public static int _parseIntValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._closed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "Internal error: _parseNumericValue called when parser instance closed";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i2 = 1;
                    if (o0 != o1) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength;
                    i1 = 9;
                    if (i0 > i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative;
                    i0 = ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).contentsAsInt(i1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i2;
                    return i0;
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i2);
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 & i2;
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).convertNumberToInt();
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    return i0;
            }
        }
    }

    /** _parseNumericValue(I)V */
    public static void _parseNumericValue(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._closed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "Internal error: _parseNumericValue called when parser instance closed";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 14; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength;
                    i1 = 9;
                    i2 = 1;
                    if (i0 > i1) { block = 5; continue; }
                case 4:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative;
                    arg1 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).contentsAsInt(i0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i2;
                    return;
                case 5:
                    i1 = 18;
                    if (i0 > i1) { block = 13; continue; }
                case 6:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative;
                    l3 = ((api.com.fasterxml.jackson.core.util.TextBuffer) oA1).contentsAsLong(i1);
                    arg1 = 10;
                    if (i0 != arg1) { block = 12; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative;
                    if (arg1 == 0) { block = 10; continue; }
                case 8:
                    l0 = -2147483648L;
                    arg1 = Long.compare(l3, l0);
                    if (arg1 < 0) { block = 12; continue; }
                case 9:
                    arg1 = (int) l3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i2;
                    return;
                case 10:
                    l0 = 2147483647L;
                    arg1 = Long.compare(l3, l0);
                    if (arg1 > 0) { block = 12; continue; }
                case 11:
                    arg1 = (int) l3;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i2;
                    return;
                case 12:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong = l3;
                    arg1 = 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = arg1;
                    return;
                case 13:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseSlowInt(arg1);
                    return;
                case 14:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    if (o0 != o1) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseSlowFloat(arg1);
                    return;
                case 16:
                    oA1 = "Current token (%s) not numeric, can not use numeric value accessors";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA1, o0);
                    return;
            }
        }
    }

    /** _releaseBuffers()V */
    public static void _releaseBuffers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
                    ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).releaseBuffers();
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._nameCopyBuffer = o1;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._ioContext;
                    ((api.com.fasterxml.jackson.core.io.IOContext) o1).releaseNameCopyBuffer(o0);
                case 2:
                    return;
            }
        }
    }

    /** _reportMismatchedEndMarker(IC)V */
    public static void _reportMismatchedEndMarker(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getParsingContext();
        arg1 = (char) arg1;
        oA1 = api.java.lang.Character.valueOf(arg1);
        oA2 = api.java.lang.Character.valueOf(arg2);
        o1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).typeDesc();
        o2 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getStartLocation(o2);
        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1, (api.java.lang.Object) oA2, (api.java.lang.Object) o1, (api.java.lang.Object) o0};
        oA2 = "Unexpected close marker \'%s\': expected \'%c\' (for %s starting at %s)";
        oA1 = api.java.lang.String.format(oA2, oA1);
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA1);
        return;
    }

    /** _reportTooLongIntegral(ILjava/lang/String;)V */
    public static void _reportTooLongIntegral(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt(arg2);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong(arg2);
                case 3:
                    return;
            }
        }
    }

    /** _throwUnquotedSpace(ILjava/lang/String;)V */
    public static void _throwUnquotedSpace(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_UNQUOTED_CONTROL_CHARS;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 32;
                    if (arg1 <= i0) { block = 3; continue; }
                case 2:
                    arg1 = (char) arg1;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Illegal unquoted character (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase._getCharDesc(arg1);
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = "): has to be escaped using backslash to be included in ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA1);
                case 3:
                    return;
            }
        }
    }

    /** _validJsonTokenList()Ljava/lang/String; */
    public static Object _validJsonTokenList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._validJsonValueList();
        return o0;
    }

    /** _validJsonValueList()Ljava/lang/String; */
    public static Object _validJsonValueList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.ALLOW_NON_NUMERIC_NUMBERS;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "(JSON String, Number (or \'NaN\'/\'INF\'/\'+INF\'), Array, Object or token \'null\', \'true\' or \'false\')";
                    return o0;
                case 2:
                    o0 = "(JSON String, Number, Array, Object or token \'null\', \'true\' or \'false\')";
                    return o0;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._closed;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr;
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputEnd;
                    i0 = api.java.lang.Math.max(i0, i1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._inputPtr = i0;
                    i0 = 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._closed = i0;
                case 2:
                    try {
                        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._closeInput();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._releaseBuffers();
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._releaseBuffers();
                    throw (Throwable) o0;
                case 5:
                    return;
            }
        }
    }

    /** convertNumberToBigDecimal()V */
    public static void convertNumberToBigDecimal(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                    o0 = api.com.fasterxml.jackson.core.io.NumberInput.parseBigDecimal(o0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal = o0;
                    block = 9; continue;
                case 2:
                    i1 = i0 & 4;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.math.BigDecimal.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    ((api.java.math.BigDecimal) o0).$init(o1);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal = o0;
                    block = 9; continue;
                case 4:
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong;
                    o0 = api.java.math.BigDecimal.valueOf(l0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal = o0;
                    block = 9; continue;
                case 6:
                    i0 = i0 & 1;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    l0 = (long) i0;
                    o0 = api.java.math.BigDecimal.valueOf(l0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal = o0;
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 | 16;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    return;
            }
        }
    }

    /** convertNumberToBigInteger()V */
    public static void convertNumberToBigInteger(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    o0 = ((api.java.math.BigDecimal) o0).toBigInteger();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt = o0;
                    block = 9; continue;
                case 2:
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong;
                    o0 = api.java.math.BigInteger.valueOf(l0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt = o0;
                    block = 9; continue;
                case 4:
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    l0 = (long) i0;
                    o0 = api.java.math.BigInteger.valueOf(l0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt = o0;
                    block = 9; continue;
                case 6:
                    i0 = i0 & 8;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    o0 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l0));
                    o0 = ((api.java.math.BigDecimal) o0).toBigInteger();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt = o0;
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 | 4;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    return;
            }
        }
    }

    /** convertNumberToDouble()V */
    public static void convertNumberToDouble(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    l0 = Double.doubleToRawLongBits(((api.java.math.BigDecimal) o0).doubleValue());
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble = Double.longBitsToDouble(l0);
                    block = 9; continue;
                case 2:
                    i1 = i0 & 4;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    l0 = Double.doubleToRawLongBits(((api.java.math.BigInteger) o0).doubleValue());
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble = Double.longBitsToDouble(l0);
                    block = 9; continue;
                case 4:
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong;
                    l0 = Double.doubleToRawLongBits((double) l0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble = Double.longBitsToDouble(l0);
                    block = 9; continue;
                case 6:
                    i0 = i0 & 1;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    l0 = Double.doubleToRawLongBits((double) i0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble = Double.longBitsToDouble(l0);
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 9:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 | 8;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    return;
            }
        }
    }

    /** convertNumberToInt()V */
    public static void convertNumberToInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong;
                    i2 = (int) l0;
                    l3 = (long) i2;
                    i0 = Long.compare(l3, l0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).currentToken();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt(o0, o1);
                case 3:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = i2;
                    block = 20; continue;
                case 4:
                    i1 = i0 & 4;
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o0 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MIN_INT;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    i0 = ((api.java.math.BigInteger) o0).compareTo(o1);
                    if (i0 > 0) { block = 7; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MAX_INT;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    i0 = ((api.java.math.BigInteger) o0).compareTo(o1);
                    if (i0 >= 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt();
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    i0 = ((api.java.math.BigInteger) o0).intValue();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = i0;
                    block = 20; continue;
                case 9:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 14; continue; }
                case 10:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    l2 = -4476578029606273024L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i2 < 0) { block = 12; continue; }
                case 11:
                    l2 = 4746794007244308480L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 <= 0) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt();
                case 13:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    i0 = (int) Double.longBitsToDouble(l0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = i0;
                    block = 20; continue;
                case 14:
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 19; continue; }
                case 15:
                    o0 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MIN_INT;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    i0 = ((api.java.math.BigDecimal) o0).compareTo(o1);
                    if (i0 > 0) { block = 17; continue; }
                case 16:
                    o0 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MAX_INT;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    i0 = ((api.java.math.BigDecimal) o0).compareTo(o1);
                    if (i0 >= 0) { block = 18; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt();
                case 18:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    i0 = ((api.java.math.BigDecimal) o0).intValue();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt = i0;
                    block = 20; continue;
                case 19:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 20:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 | 1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    return;
            }
        }
    }

    /** convertNumberToLong()V */
    public static void convertNumberToLong(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    l0 = (long) i0;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong = l0;
                    block = 18; continue;
                case 2:
                    i1 = i0 & 4;
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MIN_LONG;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    i0 = ((api.java.math.BigInteger) o0).compareTo(o1);
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MAX_LONG;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    i0 = ((api.java.math.BigInteger) o0).compareTo(o1);
                    if (i0 >= 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong();
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    l0 = ((api.java.math.BigInteger) o0).longValue();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong = l0;
                    block = 18; continue;
                case 7:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    l2 = -4332462841530417152L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i2 < 0) { block = 10; continue; }
                case 9:
                    l2 = 4890909195324358656L;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 <= 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong();
                case 11:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    l0 = (long) Double.longBitsToDouble(l0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong = l0;
                    block = 18; continue;
                case 12:
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    o0 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MIN_LONG;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    i0 = ((api.java.math.BigDecimal) o0).compareTo(o1);
                    if (i0 > 0) { block = 15; continue; }
                case 14:
                    o0 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MAX_LONG;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    i0 = ((api.java.math.BigDecimal) o0).compareTo(o1);
                    if (i0 >= 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong();
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    l0 = ((api.java.math.BigDecimal) o0).longValue();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong = l0;
                    block = 18; continue;
                case 17:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 18:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 | 2;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = i0;
                    return;
            }
        }
    }

    /** disable(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    i1 = ~i1;
                    i0 = i0 & i1;
                    ((api.com.fasterxml.jackson.core.JsonParser) self)._features = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.STRICT_DUPLICATE_DETECTION;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) arg1).withDupDetector(o0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = arg1;
                case 2:
                    return self;
            }
        }
    }

    /** enable(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    i0 = i0 | i1;
                    ((api.com.fasterxml.jackson.core.JsonParser) self)._features = i0;
                    o0 = api.com.fasterxml.jackson.core.JsonParser$Feature.STRICT_DUPLICATE_DETECTION;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) arg1).getDupDetector();
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = api.com.fasterxml.jackson.core.json.DupDetector.rootDetector(self);
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) arg1).withDupDetector(o0);
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext = arg1;
                case 3:
                    return self;
            }
        }
    }

    /** getBigIntegerValue()Ljava/math/BigInteger; */
    public static Object getBigIntegerValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 4;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = 4;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i1);
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).convertNumberToBigInteger();
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    return o0;
            }
        }
    }

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public static Object getBinaryValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Current token (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ") not VALUE_STRING, can not access as binary";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o0);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getByteArrayBuilder();
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._decodeBase64(o1, o0, arg1);
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue = arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._binaryValue;
                    return arg1;
            }
        }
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

    /** getCurrentName()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentName();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentName();
                    return o0;
            }
        }
    }

    /** getCurrentValue()Ljava/lang/Object; */
    public static Object getCurrentValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
        o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getCurrentValue();
        return o0;
    }

    /** getDecimalValue()Ljava/math/BigDecimal; */
    public static Object getDecimalValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 16;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = 16;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i1);
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).convertNumberToBigDecimal();
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    return o0;
            }
        }
    }

    /** getDoubleValue()D */
    public static double getDoubleValue(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 8;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = 8;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i1);
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).convertNumberToDouble();
                case 5:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** getFloatValue()F */
    public static float getFloatValue(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self).getDoubleValue());
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(i0);
    }

    /** getIntValue()I */
    public static int getIntValue(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 1;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseIntValue();
                    return i0;
                case 3:
                    i0 = i0 & 1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).convertNumberToInt();
                case 5:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    return i0;
            }
        }
    }

    /** getLongValue()J */
    public static long getLongValue(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 2;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i1);
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self).convertNumberToLong();
                case 5:
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong;
                    return l0;
            }
        }
    }

    /** getNumberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object getNumberType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 8; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    return o0;
                case 5:
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                    return o0;
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
                    return o0;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    return o0;
                case 10:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.DOUBLE;
                    return o0;
            }
        }
    }

    /** getNumberValue()Ljava/lang/Number; */
    public static Object getNumberValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 10; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    return o0;
                case 5:
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong;
                    o0 = api.java.lang.Long.valueOf(l0);
                    return o0;
                case 7:
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    return o0;
                case 9:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    return o0;
                case 12:
                    i0 = i0 & 8;
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 14:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return o0;
            }
        }
    }

    /** getNumberValueExact()Ljava/lang/Number; */
    public static Object getNumberValueExact(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 10; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i0);
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberInt;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    return o0;
                case 5:
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberLong;
                    o0 = api.java.lang.Long.valueOf(l0);
                    return o0;
                case 7:
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigInt;
                    return o0;
                case 9:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    i0 = 16;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parseNumericValue(i0);
                case 12:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberBigDecimal;
                    return o0;
                case 14:
                    i0 = i0 & 8;
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 16:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return o0;
            }
        }
    }

    /** getParsingContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParsingContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getParsingContext();
        return o0;
    }

    /** getParsingContext()Lcom/fasterxml/jackson/core/json/JsonReadContext; */
    public static Object getParsingContext$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
        return o0;
    }

    /** getTokenCharacterOffset()J */
    public static long getTokenCharacterOffset(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputTotal;
        return l0;
    }

    /** getTokenColumnNr()I */
    public static int getTokenColumnNr(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputCol;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = i0 + 1;
                case 3:
                    return i0;
            }
        }
    }

    /** getTokenLineNr()I */
    public static int getTokenLineNr(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._tokenInputRow;
        return i0;
    }

    /** getTokenLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getTokenLocation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o8 = null;
        int i6 = 0, i7 = 0;
        long l2 = 0L, l4 = 0L;
        o8 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._getSourceReference();
        l4 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getTokenCharacterOffset();
        i6 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getTokenLineNr();
        i7 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).getTokenColumnNr();
        l2 = -1L;
        o0 = o8;
        ((api.com.fasterxml.jackson.core.JsonLocation) o0).$init(o1, l2, l4, i6, i7);
        return o8;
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
                    i0 = 1;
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

    /** isClosed()Z */
    public static int isClosed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._closed;
        return i0;
    }

    /** isNaN()Z */
    public static int isNaN(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid;
                    i0 = i0 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble);
                    i3 = api.java.lang.Double.isNaN(Double.longBitsToDouble(l0));
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i0 = api.java.lang.Double.isInfinite(Double.longBitsToDouble(l0));
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i2 = 1;
                case 5:
                    return i2;
            }
        }
    }

    /** loadMore()Z */
    public static int loadMore(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** loadMoreGuaranteed()V */
    public static void loadMoreGuaranteed(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).loadMore();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF();
                case 2:
                    return;
            }
        }
    }

    /** overrideCurrentName(Ljava/lang/String;)V */
    public static void overrideCurrentName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).getParent();
                case 3:
                    try {
                        ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).setCurrentName(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return;
                case 5:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** overrideStdFeatures(II)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object overrideStdFeatures(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i1 = ~arg2;
                    i1 = i1 & i0;
                    arg1 = arg1 & arg2;
                    arg1 = arg1 | i1;
                    arg2 = i0 ^ arg1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonParser) self)._features = arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._checkStdFeatureChanges(arg1, arg2);
                case 2:
                    return self;
            }
        }
    }

    /** reportInvalidBase64Char(Lcom/fasterxml/jackson/core/Base64Variant;II)Ljava/lang/IllegalArgumentException; */
    public static Object reportInvalidBase64Char(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).reportInvalidBase64Char(arg1, arg2, arg3, o0);
        return arg1;
    }

    /** reportInvalidBase64Char(Lcom/fasterxml/jackson/core/Base64Variant;IILjava/lang/String;)Ljava/lang/IllegalArgumentException; */
    public static Object reportInvalidBase64Char$2(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg2 > i0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Integer.toHexString(arg2);
                    arg3 = arg3 + 1;
                    oA2 = api.java.lang.Integer.valueOf(arg3);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) oA2};
                    oA2 = "Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units";
                    arg1 = api.java.lang.String.format(oA2, arg1);
                    block = 9; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).usesPaddingChar$2(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Unexpected padding character (\'";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    iA1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1).getPaddingChar();
                    ((api.java.lang.StringBuilder) oA2).append$2(iA1);
                    arg1 = "\') as character #";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg3 = arg3 + 1;
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    arg1 = " of 4-char base64 unit: padding only legal as 3rd or 4th character";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 9; continue;
                case 4:
                    iA1 = api.java.lang.Character.isDefined$2(arg2);
                    oA3 = ") in base64 content";
                    if (iA1 == 0) { block = 8; continue; }
                case 5:
                    iA1 = api.java.lang.Character.isISOControl$2(arg2);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Illegal character \'";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    i0 = (char) arg2;
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    o0 = "\' (code 0x";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    oA2 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 9; continue;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Illegal character (code 0x";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    oA2 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(oA2);
                    ((api.java.lang.StringBuilder) arg1).append(oA3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 9:
                    if (arg4 == null) { block = 11; continue; }
                case 10:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ": ";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                case 11:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    return oA2;
            }
        }
    }

    /** reset(ZIII)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object reset(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg3 >= i0) { block = 3; continue; }
                case 1:
                    if (arg4 >= i0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetInt(arg1, arg2);
                    return oA1;
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.core.base.ParserBase) self).resetFloat(arg1, arg2, arg3, arg4);
                    return oA1;
            }
        }
    }

    /** resetAsNaN(Ljava/lang/String;D)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object resetAsNaN(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._textBuffer;
        ((api.com.fasterxml.jackson.core.util.TextBuffer) o0).resetWithString(arg1);
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberDouble = Double.longBitsToDouble(bits2);
        iA1 = 8;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = iA1;
        arg1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
        return arg1;
    }

    /** resetFloat(ZIII)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object resetFloat(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative = arg1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = arg2;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._fractLength = arg3;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = arg4;
        arg1 = 0;
        oA1 = null;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = arg1;
        oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
        return oA1;
    }

    /** resetInt(ZI)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object resetInt(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numberNegative = arg1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._intLength = arg2;
        arg1 = 0;
        oA1 = null;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._fractLength = arg1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._expLength = arg1;
        ((api.com.fasterxml.jackson.core.base.ParserBase) self)._numTypesValid = arg1;
        oA1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
        return oA1;
    }

    /** setCurrentValue(Ljava/lang/Object;)V */
    public static void setCurrentValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserBase) self)._parsingContext;
        ((api.com.fasterxml.jackson.core.json.JsonReadContext) o0).setCurrentValue(arg1);
        return;
    }

    /** setFeatureMask(I)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object setFeatureMask(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
                    i0 = i0 ^ arg1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonParser) self)._features = arg1;
                    ((api.com.fasterxml.jackson.core.base.ParserBase) self)._checkStdFeatureChanges(arg1, i0);
                case 2:
                    return self;
            }
        }
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.json.PackageVersion.VERSION;
        return o0;
    }
}
