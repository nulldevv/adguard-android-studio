package lowered.com.fasterxml.jackson.databind.util;

/** TokenBuffer.java (com.fasterxml.jackson.databind.util.TokenBuffer$Parser) */
public final class TokenBuffer$Parser {
    /** Lcom/fasterxml/jackson/core/util/ByteArrayBuilder; */
    public transient Object _byteBuilder;
    public boolean _closed;
    /** Lcom/fasterxml/jackson/core/ObjectCodec; */
    public Object _codec;
    public boolean _hasNativeIds;
    public boolean _hasNativeObjectIds;
    public boolean _hasNativeTypeIds;
    /** Lcom/fasterxml/jackson/core/JsonLocation; */
    public Object _location;
    /** Lcom/fasterxml/jackson/databind/util/TokenBufferReadContext; */
    public Object _parsingContext;
    /** Lcom/fasterxml/jackson/databind/util/TokenBuffer$Segment; */
    public Object _segment;
    public int _segmentPtr;

    /** <init>(Lcom/fasterxml/jackson/databind/util/TokenBuffer$Segment;Lcom/fasterxml/jackson/core/ObjectCodec;ZZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        i4 = arg4;
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/util/TokenBuffer$Segment;Lcom/fasterxml/jackson/core/ObjectCodec;ZZLcom/fasterxml/jackson/core/JsonStreamContext;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).$init(i0);
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._location = o1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment = arg1;
                    iA1 = -1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr = iA1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._codec = arg2;
                    arg1 = api.com.fasterxml.jackson.databind.util.TokenBufferReadContext.createRootContext(arg5);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext = arg1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._hasNativeTypeIds = arg3;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._hasNativeObjectIds = arg4;
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._hasNativeIds = i0;
                    return;
            }
        }
    }

    /** _smallerThanInt(Ljava/lang/Number;)Z */
    public static int _smallerThanInt(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = (arg1 instanceof api.java.lang.Byte ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** _smallerThanLong(Ljava/lang/Number;)Z */
    public static int _smallerThanLong(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    iA1 = (arg1 instanceof api.java.lang.Byte ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** _checkIsNumber()V */
    public static void _checkIsNumber(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isNumeric();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Current token (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ") not numeric, cannot use numeric value accessors";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** _convertNumberToInt(Ljava/lang/Number;)I */
    public static int _convertNumberToInt(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    iA1 = (int) l0;
                    l2 = (long) iA1;
                    i0 = Long.compare(l2, l0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt();
                case 3:
                    return iA1;
                case 4:
                    i0 = (arg1 instanceof api.java.math.BigInteger ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigInteger.class);
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MIN_INT;
                    i1 = ((api.java.math.BigInteger) o1).compareTo(o0);
                    if (i1 > 0) { block = 7; continue; }
                case 6:
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MAX_INT;
                    i0 = ((api.java.math.BigInteger) o1).compareTo(o0);
                    if (i0 >= 0) { block = 16; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt();
                    block = 16; continue;
                case 8:
                    i0 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 != 0) { block = 17; continue; }
                case 9:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    block = 17; continue;
                case 11:
                    i0 = (arg1 instanceof api.java.math.BigDecimal ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigDecimal.class);
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MIN_INT;
                    i1 = ((api.java.math.BigDecimal) o1).compareTo(o0);
                    if (i1 > 0) { block = 14; continue; }
                case 13:
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MAX_INT;
                    i0 = ((api.java.math.BigDecimal) o1).compareTo(o0);
                    if (i0 >= 0) { block = 16; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt();
                    block = 16; continue;
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 16:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    return iA1;
                case 17:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    l2 = -4476578029606273024L;
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (iA1 < 0) { block = 19; continue; }
                case 18:
                    l2 = 4746794007244308480L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (iA1 <= 0) { block = 20; continue; }
                case 19:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowInt();
                case 20:
                    iA1 = (int) Double.longBitsToDouble(l0);
                    return iA1;
            }
        }
    }

    /** _convertNumberToLong(Ljava/lang/Number;)J */
    public static long _convertNumberToLong(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.math.BigInteger ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigInteger.class);
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MIN_LONG;
                    i1 = ((api.java.math.BigInteger) o1).compareTo(o0);
                    if (i1 > 0) { block = 3; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BI_MAX_LONG;
                    i0 = ((api.java.math.BigInteger) o1).compareTo(o0);
                    if (i0 >= 0) { block = 12; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong();
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 != 0) { block = 13; continue; }
                case 5:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    i0 = (arg1 instanceof api.java.math.BigDecimal ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigDecimal.class);
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MIN_LONG;
                    i1 = ((api.java.math.BigDecimal) o1).compareTo(o0);
                    if (i1 > 0) { block = 10; continue; }
                case 9:
                    o1 = api.com.fasterxml.jackson.core.base.ParserMinimalBase.BD_MAX_LONG;
                    i0 = ((api.java.math.BigDecimal) o1).compareTo(o0);
                    if (i0 >= 0) { block = 12; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong();
                    block = 12; continue;
                case 11:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
                case 12:
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    return l0;
                case 13:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    l2 = -4332462841530417152L;
                    iA1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (iA1 < 0) { block = 15; continue; }
                case 14:
                    l2 = 4890909195324358656L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (iA1 <= 0) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self).reportOverflowLong();
                case 16:
                    l0 = (long) Double.longBitsToDouble(l0);
                    return l0;
            }
        }
    }

    /** _currentObject()Ljava/lang/Object; */
    public static Object _currentObject(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment;
        i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).get(i1);
        return o0;
    }

    /** _handleEOF()V */
    public static void _handleEOF(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._throwInternal();
        return;
    }

    /** canReadObjectId()Z */
    public static int canReadObjectId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._hasNativeObjectIds;
        return i0;
    }

    /** canReadTypeId()Z */
    public static int canReadTypeId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._hasNativeTypeIds;
        return i0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._closed;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._closed = i0;
                case 2:
                    return;
            }
        }
    }

    /** currentName()Ljava/lang/String; */
    public static Object currentName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o0).getCurrentName();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o0).getParent();
                    o0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).getCurrentName();
                    return o0;
            }
        }
    }

    /** getBigIntegerValue()Ljava/math/BigInteger; */
    public static Object getBigIntegerValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberValue();
                    i1 = (o0 instanceof api.java.math.BigInteger ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigInteger.class);
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberType();
                    o2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    if (o1 != o2) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigDecimal.class);
                    o0 = ((api.java.math.BigDecimal) o0).toBigInteger();
                    return o0;
                case 4:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    o0 = api.java.math.BigInteger.valueOf(l0);
                    return o0;
            }
        }
    }

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public static Object getBinaryValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    i1 = (o0 instanceof byte[] ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    return o0;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 10; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getText();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._byteBuilder;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.$allocate();
                    i2 = 100;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o1).$init(i2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._byteBuilder = o1;
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o1).reset();
                case 9:
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._decodeBase64(o0, o1, arg1);
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o1).toByteArray();
                    return arg1;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Current token (";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    o0 = ") not VALUE_STRING (or VALUE_EMBEDDED_OBJECT with byte[]), cannot access as binary";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public static Object getCodec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._codec;
        return o0;
    }

    /** getCurrentLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getCurrentLocation(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._location;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonLocation.NA;
                case 2:
                    return o0;
            }
        }
    }

    /** getCurrentName()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).currentName();
        return o0;
    }

    /** getDecimalValue()Ljava/math/BigDecimal; */
    public static Object getDecimalValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberValue();
                    i1 = (o0 instanceof api.java.math.BigDecimal ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigDecimal.class);
                    return o0;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
                    o2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberType();
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 7; continue; }
                case 3:
                    i2 = 2;
                    if (i1 == i2) { block = 6; continue; }
                case 4:
                    i2 = 5;
                    if (i1 == i2) { block = 7; continue; }
                case 5:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) o0).doubleValue());
                    o0 = api.java.math.BigDecimal.valueOf(Double.longBitsToDouble(l0));
                    return o0;
                case 6:
                    o1 = api.java.math.BigDecimal.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigInteger.class);
                    ((api.java.math.BigDecimal) o1).$init(o0);
                    return o1;
                case 7:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    o0 = api.java.math.BigDecimal.valueOf(l0);
                    return o0;
            }
        }
    }

    /** getDoubleValue()D */
    public static double getDoubleValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberValue();
        l0 = Double.doubleToRawLongBits(((api.java.lang.Number) o0).doubleValue());
        return Double.longBitsToDouble(l0);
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
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getFloatValue()F */
    public static float getFloatValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberValue();
        i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
        return Float.intBitsToFloat(i0);
    }

    /** getIntValue()I */
    public static int getIntValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberValue();
                case 3:
                    i1 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._smallerThanInt(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._convertNumberToInt(o0);
                    return i0;
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    return i0;
            }
        }
    }

    /** getLongValue()J */
    public static long getLongValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberValue();
                case 3:
                    i1 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._smallerThanLong(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    l0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._convertNumberToLong(o0);
                    return l0;
                case 7:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    return l0;
            }
        }
    }

    /** getNumberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object getNumberType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getNumberValue();
                    i1 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    return o0;
                case 2:
                    i1 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                    return o0;
                case 4:
                    i1 = (o0 instanceof api.java.lang.Double ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.DOUBLE;
                    return o0;
                case 6:
                    i1 = (o0 instanceof api.java.math.BigDecimal ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    return o0;
                case 8:
                    i1 = (o0 instanceof api.java.math.BigInteger ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
                    return o0;
                case 10:
                    i1 = (o0 instanceof api.java.lang.Float ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT;
                    return o0;
                case 12:
                    i0 = (o0 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    return o0;
                case 14:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getNumberValue()Ljava/lang/Number; */
    public static Object getNumberValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._checkIsNumber();
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    i1 = (o0 instanceof api.java.lang.Number ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    return o0;
                case 2:
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 46;
                    i1 = ((api.java.lang.String) o0).indexOf(i1);
                    if (i1 < 0) { block = 5; continue; }
                case 4:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                    o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    return o0;
                case 5:
                    l0 = api.java.lang.Long.parseLong(o0);
                    o0 = api.java.lang.Long.valueOf(l0);
                    return o0;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 8:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Internal error: entry should be a Number, but is of type ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** getObjectId()Ljava/lang/Object; */
    public static Object getObjectId(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment;
        i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).findObjectId(i1);
        return o0;
    }

    /** getParsingContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParsingContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
        return o0;
    }

    /** getReadCapabilities()Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object getReadCapabilities(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser.DEFAULT_READ_CAPABILITIES;
        return o0;
    }

    /** getText()Ljava/lang/String; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 == o1) { block = 9; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 5:
                    o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 7;
                    if (i0 == i1) { block = 8; continue; }
                case 6:
                    i1 = 8;
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).asString();
                    return o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.nullOrToString(o0);
                    return o0;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    return o0;
                case 11:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.nullOrToString(o0);
                    return o0;
            }
        }
    }

    /** getTextCharacters()[C */
    public static Object getTextCharacters(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getText();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.lang.String) o0).toCharArray();
                case 3:
                    return o0;
            }
        }
    }

    /** getTextLength()I */
    public static int getTextLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getText();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).length();
                case 3:
                    return i0;
            }
        }
    }

    /** getTextOffset()I */
    public static int getTextOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getTokenLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getTokenLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getCurrentLocation();
        return o0;
    }

    /** getTypeId()Ljava/lang/Object; */
    public static Object getTypeId(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment;
        i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr;
        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).findTypeId(i1);
        return o0;
    }

    /** hasTextCharacters()Z */
    public static int hasTextCharacters(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isClosed()Z */
    public static int isClosed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._closed;
        return i0;
    }

    /** isNaN()Z */
    public static int isNaN(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    i1 = (o0 instanceof api.java.lang.Double ? 1 : 0);
                    i3 = 1;
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Double.class);
                    i1 = ((api.java.lang.Double) o0).isNaN();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.lang.Double) o0).isInfinite();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i2 = i3;
                case 5:
                    return i2;
                case 6:
                    i1 = (o0 instanceof api.java.lang.Float ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i1 = ((api.java.lang.Float) o0).isNaN();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    i0 = ((api.java.lang.Float) o0).isInfinite();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i2 = i3;
                case 10:
                    return i2;
            }
        }
    }

    /** nextFieldName()Ljava/lang/String; */
    public static Object nextFieldName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._closed;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr;
                    i2 = i2 + 1;
                    i3 = 16;
                    if (i2 >= i3) { block = 9; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).type(i2);
                    o3 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o3) { block = 9; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr = i2;
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o3;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).get(i2);
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 8; continue;
                case 7:
                    o0 = ((api.java.lang.Object) o0).$toString();
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o1).setCurrentName(o0);
                    return o0;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o2) { block = 11; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).currentName();
                case 11:
                    return o1;
            }
        }
    }

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextToken(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._closed;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 21; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 21; continue;
                case 3:
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr;
                    i2 = i2 + 1;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr = i2;
                    i3 = 16;
                    if (i2 < i3) { block = 6; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr = i2;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).next();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment = o0;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment;
                    i1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).type(i1);
                    ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken = o0;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 11; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._currentObject();
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 10; continue;
                case 9:
                    o0 = ((api.java.lang.Object) o0).$toString();
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o1).setCurrentName(o0);
                    block = 20; continue;
                case 11:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 13; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o0).createChildObjectContext();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext = o0;
                    block = 20; continue;
                case 13:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o0).createChildArrayContext();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext = o0;
                    block = 20; continue;
                case 15:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 == o1) { block = 19; continue; }
                case 16:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 != o1) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o0).updateForValue();
                    block = 20; continue;
                case 19:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o0).parentOrCopy();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext = o0;
                case 20:
                    o0 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    return o0;
                case 21:
                    return o1;
            }
        }
    }

    /** overrideCurrentName(Ljava/lang/String;)V */
    public static void overrideCurrentName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._parsingContext;
                    o1 = ((api.com.fasterxml.jackson.core.base.ParserMinimalBase) self)._currToken;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).getParent();
                case 3:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.util.TokenBufferReadContext ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.util.TokenBufferReadContext.class);
                        ((api.com.fasterxml.jackson.databind.util.TokenBufferReadContext) o0).setCurrentName(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
                case 7:
                    return;
            }
        }
    }

    /** peekNextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object peekNextToken(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._closed;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segment;
                    i2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._segmentPtr;
                    i2 = i2 + 1;
                    i3 = 16;
                    if (i2 < i3) { block = 7; continue; }
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = o1;
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).next();
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Segment) o0).type(i2);
                case 10:
                    return o1;
            }
        }
    }

    /** readBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/OutputStream;)I */
    public static int readBinaryValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self).getBinaryValue(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.io.OutputStream) arg2).write(arg1, i0, i1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    return iA1;
                case 2:
                    return i0;
            }
        }
    }

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public static void setCodec(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._codec = arg1;
        return;
    }

    /** setLocation(Lcom/fasterxml/jackson/core/JsonLocation;)V */
    public static void setLocation(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer$Parser) self)._location = arg1;
        return;
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }
}
