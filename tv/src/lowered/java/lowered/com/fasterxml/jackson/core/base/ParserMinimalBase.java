package lowered.com.fasterxml.jackson.core.base;

/** ParserMinimalBase.java (com.fasterxml.jackson.core.base.ParserMinimalBase) */
public abstract class ParserMinimalBase {
    /** Ljava/math/BigDecimal; */
    public static Object BD_MAX_INT;
    /** Ljava/math/BigDecimal; */
    public static Object BD_MAX_LONG;
    /** Ljava/math/BigDecimal; */
    public static Object BD_MIN_INT;
    /** Ljava/math/BigDecimal; */
    public static Object BD_MIN_LONG;
    /** Ljava/math/BigInteger; */
    public static Object BI_MAX_INT;
    /** Ljava/math/BigInteger; */
    public static Object BI_MAX_LONG;
    /** Ljava/math/BigInteger; */
    public static Object BI_MIN_INT;
    /** Ljava/math/BigInteger; */
    public static Object BI_MIN_LONG;
    public static final char CHAR_NULL = 0;
    public static final int INT_0 = 48;
    public static final int INT_9 = 57;
    public static final int INT_APOS = 39;
    public static final int INT_ASTERISK = 42;
    public static final int INT_BACKSLASH = 92;
    public static final int INT_COLON = 58;
    public static final int INT_COMMA = 44;
    public static final int INT_CR = 13;
    public static final int INT_E = 69;
    public static final int INT_HASH = 35;
    public static final int INT_LBRACKET = 91;
    public static final int INT_LCURLY = 123;
    public static final int INT_LF = 10;
    public static final int INT_MINUS = 45;
    public static final int INT_PERIOD = 46;
    public static final int INT_PLUS = 43;
    public static final int INT_QUOTE = 34;
    public static final int INT_RBRACKET = 93;
    public static final int INT_RCURLY = 125;
    public static final int INT_SLASH = 47;
    public static final int INT_SPACE = 32;
    public static final int INT_TAB = 9;
    public static final int INT_e = 101;
    public static final int MAX_ERROR_TOKEN_LENGTH = 256;
    public static final double MAX_INT_D = 0x1.fffffffc00000p+30d;
    public static final long MAX_INT_L = 2147483647L;
    public static final double MAX_LONG_D = 0x1.0000000000000p+63d;
    public static final double MIN_INT_D = -0x1.0000000000000p+31d;
    public static final long MIN_INT_L = -2147483648L;
    public static final double MIN_LONG_D = -0x1.0000000000000p+63d;
    /** [B */
    public static byte[] NO_BYTES;
    /** [I */
    public static int[] NO_INTS;
    public static final int NR_BIGDECIMAL = 16;
    public static final int NR_BIGINT = 4;
    public static final int NR_DOUBLE = 8;
    public static final int NR_FLOAT = 32;
    public static final int NR_INT = 1;
    public static final int NR_LONG = 2;
    public static int NR_UNKNOWN;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public Object _currToken;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public Object _lastClearedToken;

    /** _handleEOF()V */
    public abstract void _handleEOF();

    /** close()V */
    public abstract void close();

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public abstract byte[] getBinaryValue(Object arg1);

    /** getCurrentName()Ljava/lang/String; */
    public abstract String getCurrentName();

    /** getParsingContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public abstract Object getParsingContext();

    /** getText()Ljava/lang/String; */
    public abstract String getText();

    /** getTextCharacters()[C */
    public abstract char[] getTextCharacters();

    /** getTextLength()I */
    public abstract int getTextLength();

    /** getTextOffset()I */
    public abstract int getTextOffset();

    /** hasTextCharacters()Z */
    public abstract boolean hasTextCharacters();

    /** isClosed()Z */
    public abstract boolean isClosed();

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object nextToken();

    /** overrideCurrentName(Ljava/lang/String;)V */
    public abstract void overrideCurrentName(String arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L;
        i0 = 0;
        o0 = null;
        o1 = new byte[i0];
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.NO_BYTES = o1;
        o0 = new int[i0];
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.NO_INTS = o0;
        l0 = -2147483648L;
        o0 = api.java.math.BigInteger.valueOf(l0);
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MIN_INT = o0;
        l1 = 2147483647L;
        o1 = api.java.math.BigInteger.valueOf(l1);
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MAX_INT = o1;
        l2 = -9223372036854775808L;
        o2 = api.java.math.BigInteger.valueOf(l2);
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MIN_LONG = o2;
        l3 = 9223372036854775807L;
        o3 = api.java.math.BigInteger.valueOf(l3);
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MAX_LONG = o3;
        o4 = api.java.math.BigDecimal.$allocate();
        ((api.java.math.BigDecimal) o4).$init(o2);
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MIN_LONG = o4;
        o2 = api.java.math.BigDecimal.$allocate();
        ((api.java.math.BigDecimal) o2).$init(o3);
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MAX_LONG = o2;
        o2 = api.java.math.BigDecimal.$allocate();
        ((api.java.math.BigDecimal) o2).$init(o0);
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MIN_INT = o2;
        o0 = api.java.math.BigDecimal.$allocate();
        ((api.java.math.BigDecimal) o0).$init(o1);
        api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MAX_INT = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonParser) self).$init();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonParser) self).$init(arg1);
        return;
    }

    /** _ascii([B)Ljava/lang/String; */
    public static Object _ascii(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.String.$allocate();
                        o1 = "US-ASCII";
                        ((api.java.lang.String) o0).$init$2(arg1, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** _asciiBytes(Ljava/lang/String;)[B */
    public static Object _asciiBytes(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o0 = new byte[i0];
                    i1 = ((api.java.lang.String) arg1).length();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    i3 = (byte) i3;
                    ((byte[]) o0)[i2] = (byte) i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** _getCharDesc(I)Ljava/lang/String; */
    public static Object _getCharDesc(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (char) arg1;
                    i1 = api.java.lang.Character.isISOControl(i0);
                    o2 = ")";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "(CTRL-CHAR, code ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
                case 2:
                    i1 = 255;
                    o3 = "\' (code ";
                    o4 = "\'";
                    if (arg1 <= i1) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o0 = " / 0x";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    oA0 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return oA0;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return oA0;
            }
        }
    }

    /** _constructError(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/core/JsonParseException; */
    public static Object _constructError(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParseException.$allocate();
        ((api.com.fasterxml.jackson.core.JsonParseException) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** _decodeBase64(Ljava/lang/String;Lcom/fasterxml/jackson/core/util/ByteArrayBuilder;Lcom/fasterxml/jackson/core/Base64Variant;)V */
    public static void _decodeBase64(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.com.fasterxml.jackson.core.Base64Variant) arg3).decode(arg1, arg2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = caughtError;
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(arg1);
                case 3:
                    return;
            }
        }
    }

    /** _hasTextualNull(Ljava/lang/String;)Z */
    public static int _hasTextualNull(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "null";
        iA1 = ((api.java.lang.String) o0).$equals(arg1);
        return iA1;
    }

    /** _longIntegerDesc(Ljava/lang/String;)Ljava/lang/String; */
    public static Object _longIntegerDesc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1000;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = "-";
                    iA1 = ((api.java.lang.String) arg1).startsWith(o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + -1;
                case 4:
                    arg1 = api.java.lang.Integer.valueOf(i0);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o0 = "[Integer with %d digits]";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    return arg1;
            }
        }
    }

    /** _longNumberDesc(Ljava/lang/String;)Ljava/lang/String; */
    public static Object _longNumberDesc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1000;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = "-";
                    iA1 = ((api.java.lang.String) arg1).startsWith(o1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + -1;
                case 4:
                    arg1 = api.java.lang.Integer.valueOf(i0);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o0 = "[number with %d characters]";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    return arg1;
            }
        }
    }

    /** _reportError(Ljava/lang/String;)V */
    public static void _reportError(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(arg1);
        throw (Throwable) arg1;
    }

    /** _reportError(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void _reportError$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
        arg1 = api.java.lang.String.format(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(arg1);
        throw (Throwable) arg1;
    }

    /** _reportError(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void _reportError$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg3};
        arg1 = api.java.lang.String.format(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(arg1);
        throw (Throwable) arg1;
    }

    /** _reportInputCoercion(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/Class;)V */
    public static void _reportInputCoercion(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.exc.InputCoercionException.$allocate();
        ((api.com.fasterxml.jackson.core.exc.InputCoercionException) o0).$init(self, arg1, arg2, arg3);
        throw (Throwable) o0;
    }

    /** _reportInvalidEOF()V */
    public static void _reportInvalidEOF(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = " in ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, o1);
        return;
    }

    /** _reportInvalidEOF(Ljava/lang/String;)V */
    public static void _reportInvalidEOF$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.core.io.JsonEOFException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Unexpected end-of-input";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.io.JsonEOFException) o0).$init(self, o1, arg1);
        throw (Throwable) o0;
    }

    /** _reportInvalidEOF(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonToken;)V */
    public static void _reportInvalidEOF$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.core.io.JsonEOFException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Unexpected end-of-input";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.com.fasterxml.jackson.core.io.JsonEOFException) o0).$init(self, arg2, arg1);
        throw (Throwable) o0;
    }

    /** _reportInvalidEOFInValue()V */
    public static void _reportInvalidEOFInValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = " in a value";
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0);
        return;
    }

    /** _reportInvalidEOFInValue(Lcom/fasterxml/jackson/core/JsonToken;)V */
    public static void _reportInvalidEOFInValue$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = " in a String value";
                    block = 7; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (arg1 == o0) { block = 6; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = " in a value";
                    block = 7; continue;
                case 6:
                    o0 = " in a Number value";
                case 7:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF(o0, arg1);
                    return;
            }
        }
    }

    /** _reportMissingRootWS(I)V */
    public static void _reportMissingRootWS(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = "Expected space separating root-level values";
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportUnexpectedChar(arg1, o0);
        return;
    }

    /** _reportUnexpectedChar(ILjava/lang/String;)V */
    public static void _reportUnexpectedChar(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInvalidEOF();
                case 2:
                    oA1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase._getCharDesc(arg1);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    o0 = "Unexpected character (%s)";
                    oA1 = api.java.lang.String.format(o0, oA1);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 4:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA1);
                    return;
            }
        }
    }

    /** _throwInternal()V */
    public static void _throwInternal(Object self) throws Throwable {
        api.com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
        return;
    }

    /** _throwInvalidSpace(I)V */
    public static void _throwInvalidSpace(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        arg1 = (char) arg1;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Illegal character (";
        ((api.java.lang.StringBuilder) o0).append(o1);
        oA1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase._getCharDesc(arg1);
        ((api.java.lang.StringBuilder) o0).append(oA1);
        oA1 = "): only regular white space (\\r, \\n, \\t) is allowed between tokens";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA1);
        return;
    }

    /** _wrapError(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void _wrapError(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._constructError(arg1, arg2);
        throw (Throwable) arg1;
    }

    /** clearCurrentToken()V */
    public static void clearCurrentToken(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._lastClearedToken = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                case 2:
                    return;
            }
        }
    }

    /** currentToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object currentToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
        return o0;
    }

    /** currentTokenId()I */
    public static int currentTokenId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                case 3:
                    return i0;
            }
        }
    }

    /** getCurrentToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object getCurrentToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
        return o0;
    }

    /** getCurrentTokenId()I */
    public static int getCurrentTokenId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                case 3:
                    return i0;
            }
        }
    }

    /** getLastClearedToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object getLastClearedToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._lastClearedToken;
        return o0;
    }

    /** getValueAsBoolean(Z)Z */
    public static int getValueAsBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 == null) { block = 17; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case 6: block = 11; continue;
                        case 7: block = 7; continue;
                        case 8: block = 2; continue;
                        case 9: block = 6; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 3; continue;
                    }
                case 2:
                    block = 17; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getEmbeddedObject();
                    i1 = (o0 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    arg1 = ((api.java.lang.Boolean) o0).booleanValue();
                    return arg1;
                case 5:
                    return i2;
                case 6:
                    return i1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self).getIntValue();
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = i2;
                case 10:
                    return i1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                    o0 = ((api.java.lang.String) o0).trim();
                    o3 = "true";
                    i3 = ((api.java.lang.String) o3).$equals(o0);
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    o1 = "false";
                    i1 = ((api.java.lang.String) o1).$equals(o0);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    return i2;
                case 15:
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._hasTextualNull(o0);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    return i2;
                case 17:
                    return arg1;
            }
        }
    }

    /** getValueAsDouble(D)D */
    public static double getValueAsDouble(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    l1 = 0L;
                    switch (i0) {
                        case 6: block = 8; continue;
                        case 7: block = 7; continue;
                        case 8: block = 7; continue;
                        case 9: block = 6; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 3; continue;
                    }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getEmbeddedObject();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    bits1 = Double.doubleToRawLongBits(((api.java.lang.Number) o0).doubleValue());
                    return Double.longBitsToDouble(bits1);
                case 5:
                    return Double.longBitsToDouble(l1);
                case 6:
                    bits1 = 4607182418800017408L;
                    return Double.longBitsToDouble(bits1);
                case 7:
                    bits1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) self).getDoubleValue());
                    return Double.longBitsToDouble(bits1);
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                    i3 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._hasTextualNull(o0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    return Double.longBitsToDouble(l1);
                case 10:
                    bits1 = Double.doubleToRawLongBits(api.com.fasterxml.jackson.core.io.NumberInput.parseAsDouble(o0, Double.longBitsToDouble(bits1)));
                case 11:
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** getValueAsInt()I */
    public static int getValueAsInt(Object self) throws Throwable {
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
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getValueAsInt(i0);
                    return i0;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getIntValue();
                    return i0;
            }
        }
    }

    /** getValueAsInt(I)I */
    public static int getValueAsInt$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 == o1) { block = 15; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    if (o0 == null) { block = 14; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 6;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 11; continue; }
                case 5:
                    switch (i0) {
                        case 9: block = 10; continue;
                        case 10: block = 9; continue;
                        case 11: block = 9; continue;
                        case 12: block = 7; continue;
                    }
                case 6:
                    block = 14; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getEmbeddedObject();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    arg1 = ((api.java.lang.Number) o0).intValue();
                    return arg1;
                case 9:
                    return i2;
                case 10:
                    arg1 = 1;
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._hasTextualNull(o0);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseAsInt(o0, arg1);
                case 14:
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self).getIntValue();
                    return arg1;
            }
        }
    }

    /** getValueAsLong()J */
    public static long getValueAsLong(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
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
                    l0 = 0L;
                    l0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getValueAsLong(l0);
                    return l0;
                case 4:
                    l0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getLongValue();
                    return l0;
            }
        }
    }

    /** getValueAsLong(J)J */
    public static long getValueAsLong$2(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 == o1) { block = 15; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    if (o0 == null) { block = 14; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i1 = 6;
                    l2 = 0L;
                    if (i0 == i1) { block = 11; continue; }
                case 5:
                    switch (i0) {
                        case 9: block = 10; continue;
                        case 10: block = 9; continue;
                        case 11: block = 9; continue;
                        case 12: block = 7; continue;
                    }
                case 6:
                    block = 14; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getEmbeddedObject();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    arg1 = ((api.java.lang.Number) o0).longValue();
                    return arg1;
                case 9:
                    return l2;
                case 10:
                    arg1 = 1L;
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                    i1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._hasTextualNull(o0);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    return l2;
                case 13:
                    arg1 = api.com.fasterxml.jackson.core.io.NumberInput.parseAsLong(o0, arg1);
                case 14:
                    return arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self).getLongValue();
                    return arg1;
            }
        }
    }

    /** getValueAsString()Ljava/lang/String; */
    public static Object getValueAsString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getValueAsString(o0);
        return o0;
    }

    /** getValueAsString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getValueAsString$2(Object self, Object arg1) throws Throwable {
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
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                    return arg1;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getCurrentName();
                    return arg1;
                case 4:
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o0 == o1) { block = 9; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isScalarValue();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
                case 9:
                    return arg1;
            }
        }
    }

    /** hasCurrentToken()Z */
    public static int hasCurrentToken(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasToken(Lcom/fasterxml/jackson/core/JsonToken;)Z */
    public static int hasToken(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** hasTokenId(I)Z */
    public static int hasTokenId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    if (i0 != arg1) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
            }
        }
    }

    /** isExpectedNumberIntToken()Z */
    public static int isExpectedNumberIntToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isExpectedStartArrayToken()Z */
    public static int isExpectedStartArrayToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isExpectedStartObjectToken()Z */
    public static int isExpectedStartObjectToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** nextValue()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).nextToken();
                case 2:
                    return o0;
            }
        }
    }

    /** reportInvalidNumber(Ljava/lang/String;)V */
    public static void reportInvalidNumber(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Invalid numeric value: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(arg1);
        return;
    }

    /** reportOverflowInt()V */
    public static void reportOverflowInt(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt(o0);
        return;
    }

    /** reportOverflowInt(Ljava/lang/String;)V */
    public static void reportOverflowInt$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).currentToken();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt(arg1, o0);
        return;
    }

    /** reportOverflowInt(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonToken;)V */
    public static void reportOverflowInt$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._longIntegerDesc(arg1);
        i0 = -2147483648;
        o0 = api.java.lang.Integer.valueOf(i0);
        i1 = 0x7fffffff;
        o1 = api.java.lang.Integer.valueOf(i1);
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0, (api.java.lang.Object) o1};
        o0 = "Numeric value (%s) out of range of int (%d - %s)";
        arg1 = api.java.lang.String.format(o0, arg1);
        o0 = api.java.lang.Integer.TYPE;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInputCoercion(arg1, arg2, o0);
        return;
    }

    /** reportOverflowLong()V */
    public static void reportOverflowLong(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).getText();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong(o0);
        return;
    }

    /** reportOverflowLong(Ljava/lang/String;)V */
    public static void reportOverflowLong$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).currentToken();
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong(arg1, o0);
        return;
    }

    /** reportOverflowLong(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonToken;)V */
    public static void reportOverflowLong$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L, l1 = 0L;
        arg1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._longIntegerDesc(arg1);
        l0 = -9223372036854775808L;
        o0 = api.java.lang.Long.valueOf(l0);
        l1 = 9223372036854775807L;
        o1 = api.java.lang.Long.valueOf(l1);
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0, (api.java.lang.Object) o1};
        o0 = "Numeric value (%s) out of range of long (%d - %s)";
        arg1 = api.java.lang.String.format(o0, arg1);
        o0 = api.java.lang.Long.TYPE;
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportInputCoercion(arg1, arg2, o0);
        return;
    }

    /** reportUnexpectedNumberChar(ILjava/lang/String;)V */
    public static void reportUnexpectedNumberChar(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase._getCharDesc(arg1);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    o0 = "Unexpected character (%s) in numeric value";
                    oA1 = api.java.lang.String.format(o0, oA1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(oA1);
                    return;
            }
        }
    }

    /** skipChildren()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object skipChildren(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    i0 = 1;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).nextToken();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._handleEOF();
                    return self;
                case 6:
                    i2 = ((api.com.fasterxml.jackson.core.JsonToken) o1).isStructStart();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i0 = i0 + 1;
                    block = 4; continue;
                case 8:
                    i2 = ((api.com.fasterxml.jackson.core.JsonToken) o1).isStructEnd();
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    i0 = i0 + -1;
                    if (i0 != 0) { block = 4; continue; }
                case 10:
                    return self;
                case 11:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                    if (o1 != o2) { block = 4; continue; }
                case 12:
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = "Not enough content available for `skipChildren()`: non-blocking parser? (%s)";
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._reportError(o2, o1);
                    block = 4; continue;
            }
        }
    }
}
