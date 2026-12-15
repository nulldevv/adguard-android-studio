package lowered.com.fasterxml.jackson.core;

/** JsonParser.java (com.fasterxml.jackson.core.JsonParser) */
public abstract class JsonParser {
    /** Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object DEFAULT_READ_CAPABILITIES;
    public static final int MAX_BYTE_I = 255;
    public static final int MAX_SHORT_I = 32767;
    public static final int MIN_BYTE_I = -128;
    public static final int MIN_SHORT_I = -32768;
    public int _features;
    /** Lcom/fasterxml/jackson/core/util/RequestPayload; */
    public transient Object _requestPayload;

    /** clearCurrentToken()V */
    public abstract void clearCurrentToken();

    /** close()V */
    public abstract void close();

    /** getBigIntegerValue()Ljava/math/BigInteger; */
    public abstract Object getBigIntegerValue();

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public abstract byte[] getBinaryValue$(Object arg1);

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public abstract Object getCodec();

    /** getCurrentLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public abstract Object getCurrentLocation();

    /** getCurrentName()Ljava/lang/String; */
    public abstract String getCurrentName();

    /** getCurrentToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object getCurrentToken();

    /** getCurrentTokenId()I */
    public abstract int getCurrentTokenId();

    /** getDecimalValue()Ljava/math/BigDecimal; */
    public abstract Object getDecimalValue();

    /** getDoubleValue()D */
    public abstract double getDoubleValue();

    /** getFloatValue()F */
    public abstract float getFloatValue();

    /** getIntValue()I */
    public abstract int getIntValue();

    /** getLastClearedToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object getLastClearedToken();

    /** getLongValue()J */
    public abstract long getLongValue();

    /** getNumberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public abstract Object getNumberType();

    /** getNumberValue()Ljava/lang/Number; */
    public abstract Object getNumberValue();

    /** getParsingContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public abstract Object getParsingContext();

    /** getText()Ljava/lang/String; */
    public abstract String getText$();

    /** getTextCharacters()[C */
    public abstract char[] getTextCharacters();

    /** getTextLength()I */
    public abstract int getTextLength();

    /** getTextOffset()I */
    public abstract int getTextOffset();

    /** getTokenLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public abstract Object getTokenLocation();

    /** getValueAsString(Ljava/lang/String;)Ljava/lang/String; */
    public abstract String getValueAsString$(String arg1);

    /** hasCurrentToken()Z */
    public abstract boolean hasCurrentToken();

    /** hasTextCharacters()Z */
    public abstract boolean hasTextCharacters();

    /** hasToken(Lcom/fasterxml/jackson/core/JsonToken;)Z */
    public abstract boolean hasToken(Object arg1);

    /** hasTokenId(I)Z */
    public abstract boolean hasTokenId(int arg1);

    /** isClosed()Z */
    public abstract boolean isClosed();

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object nextToken();

    /** nextValue()Lcom/fasterxml/jackson/core/JsonToken; */
    public abstract Object nextValue();

    /** overrideCurrentName(Ljava/lang/String;)V */
    public abstract void overrideCurrentName(String arg1);

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public abstract void setCodec(Object arg1);

    /** skipChildren()Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object skipChildren();

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public abstract Object version();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.StreamReadCapability.values();
        o0 = api.com.fasterxml.jackson.core.util.JacksonFeatureSet.fromDefaults(o0);
        api.com.fasterxml.jackson.core.JsonParser.DEFAULT_READ_CAPABILITIES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.JsonParser) self)._features = arg1;
        return;
    }

    /** _codec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public static Object _codec(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getCodec();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "No ObjectCodec defined for parser, needed for deserialization";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** _constructError(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonParseException; */
    public static Object _constructError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParseException.$allocate();
        ((api.com.fasterxml.jackson.core.JsonParseException) o0).$init(self, arg1);
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._requestPayload;
        arg1 = ((api.com.fasterxml.jackson.core.JsonParseException) o0).withRequestPayload(arg1);
        return arg1;
    }

    /** _reportUnsupportedOperation()V */
    public static void _reportUnsupportedOperation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Operation not supported by parser of type ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.Object) self).$getClass();
        o2 = ((api.java.lang.Class) o2).getName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** canParseAsync()Z */
    public static int canParseAsync(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canReadObjectId()Z */
    public static int canReadObjectId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canReadTypeId()Z */
    public static int canReadTypeId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canUseSchema(Lcom/fasterxml/jackson/core/FormatSchema;)Z */
    public static int canUseSchema(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonParser$Feature;Z)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object configure(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonParser) self).enable(arg1);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonParser) self).disable(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** currentName()Ljava/lang/String; */
    public static Object currentName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getCurrentName();
        return o0;
    }

    /** currentToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object currentToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getCurrentToken();
        return o0;
    }

    /** currentTokenId()I */
    public static int currentTokenId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getCurrentTokenId();
        return i0;
    }

    /** disable(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
        iA1 = ~iA1;
        iA1 = iA1 & i0;
        ((api.com.fasterxml.jackson.core.JsonParser) self)._features = iA1;
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
        iA1 = iA1 | i0;
        ((api.com.fasterxml.jackson.core.JsonParser) self)._features = iA1;
        return self;
    }

    /** finishToken()V */
    public static void finishToken(Object self) throws Throwable {
        return;
    }

    /** getBinaryValue()[B */
    public static Object getBinaryValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getBinaryValue(o0);
        return o0;
    }

    /** getBooleanValue()Z */
    public static int getBooleanValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    return i0;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    o1 = api.com.fasterxml.jackson.core.JsonParseException.$allocate();
                    o2 = "Current token (%s) not of boolean type";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o0 = api.java.lang.String.format(o2, o0);
                    ((api.com.fasterxml.jackson.core.JsonParseException) o1).$init(self, o0);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._requestPayload;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParseException) o1).withRequestPayload(o0);
                    throw (Throwable) o0;
            }
        }
    }

    /** getByteValue()B */
    public static int getByteValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getIntValue();
                    i1 = -128;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i1 = 255;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    i0 = (byte) i0;
                    return i0;
                case 3:
                    o0 = api.com.fasterxml.jackson.core.exc.InputCoercionException.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) self).getText();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Numeric value (%s) out of range of Java byte";
                    o1 = api.java.lang.String.format(o2, o1);
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    o3 = api.java.lang.Byte.TYPE;
                    ((api.com.fasterxml.jackson.core.exc.InputCoercionException) o0).$init(self, o1, o2, o3);
                    throw (Throwable) o0;
            }
        }
    }

    /** getCurrentValue()Ljava/lang/Object; */
    public static Object getCurrentValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getParsingContext();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).getCurrentValue();
                case 3:
                    return o0;
            }
        }
    }

    /** getEmbeddedObject()Ljava/lang/Object; */
    public static Object getEmbeddedObject(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getFeatureMask()I */
    public static int getFeatureMask(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
        return i0;
    }

    /** getFormatFeatures()I */
    public static int getFormatFeatures(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getInputSource()Ljava/lang/Object; */
    public static Object getInputSource(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getNonBlockingInputFeeder()Lcom/fasterxml/jackson/core/async/NonBlockingInputFeeder; */
    public static Object getNonBlockingInputFeeder(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getNumberValueExact()Ljava/lang/Number; */
    public static Object getNumberValueExact(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getNumberValue();
        return o0;
    }

    /** getObjectId()Ljava/lang/Object; */
    public static Object getObjectId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getReadCapabilities()Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object getReadCapabilities(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser.DEFAULT_READ_CAPABILITIES;
        return o0;
    }

    /** getSchema()Lcom/fasterxml/jackson/core/FormatSchema; */
    public static Object getSchema(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getShortValue()S */
    public static int getShortValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getIntValue();
                    i1 = -32768;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i1 = 32767;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    i0 = (short) i0;
                    return i0;
                case 3:
                    o0 = api.com.fasterxml.jackson.core.exc.InputCoercionException.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) self).getText();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Numeric value (%s) out of range of Java short";
                    o1 = api.java.lang.String.format(o2, o1);
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    o3 = api.java.lang.Short.TYPE;
                    ((api.com.fasterxml.jackson.core.exc.InputCoercionException) o0).$init(self, o1, o2, o3);
                    throw (Throwable) o0;
            }
        }
    }

    /** getText(Ljava/io/Writer;)I */
    public static int getText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getText();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    ((api.java.io.Writer) arg1).write(o0);
                    iA1 = ((api.java.lang.String) o0).length();
                    return iA1;
            }
        }
    }

    /** getTypeId()Ljava/lang/Object; */
    public static Object getTypeId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getValueAsBoolean()Z */
    public static int getValueAsBoolean(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getValueAsBoolean(i0);
        return i0;
    }

    /** getValueAsBoolean(Z)Z */
    public static int getValueAsBoolean$2(Object self, int arg1) throws Throwable {
        return arg1;
    }

    /** getValueAsDouble()D */
    public static double getValueAsDouble(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) self).getValueAsDouble(Double.longBitsToDouble(l0)));
        return Double.longBitsToDouble(l0);
    }

    /** getValueAsDouble(D)D */
    public static double getValueAsDouble$2(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        return Double.longBitsToDouble(bits1);
    }

    /** getValueAsInt()I */
    public static int getValueAsInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getValueAsInt(i0);
        return i0;
    }

    /** getValueAsInt(I)I */
    public static int getValueAsInt$2(Object self, int arg1) throws Throwable {
        return arg1;
    }

    /** getValueAsLong()J */
    public static long getValueAsLong(Object self) throws Throwable {
        long l0 = 0L;
        l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getValueAsLong(l0);
        return l0;
    }

    /** getValueAsLong(J)J */
    public static long getValueAsLong$2(Object self, long arg1) throws Throwable {
        return arg1;
    }

    /** getValueAsString()Ljava/lang/String; */
    public static Object getValueAsString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getValueAsString(o0);
        return o0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).enabledIn(i0);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamReadFeature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).enabledIn(i0);
        return iA1;
    }

    /** isExpectedNumberIntToken()Z */
    public static int isExpectedNumberIntToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).currentToken();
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
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).currentToken();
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
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).currentToken();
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

    /** isNaN()Z */
    public static int isNaN(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** nextBooleanValue()Ljava/lang/Boolean; */
    public static Object nextBooleanValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Boolean.TRUE;
                    return o0;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.Boolean.FALSE;
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** nextFieldName()Ljava/lang/String; */
    public static Object nextFieldName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getCurrentName();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** nextFieldName(Lcom/fasterxml/jackson/core/SerializableString;)Z */
    public static int nextFieldName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getCurrentName();
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** nextIntValue(I)I */
    public static int nextIntValue(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self).getIntValue();
                case 2:
                    return arg1;
            }
        }
    }

    /** nextLongValue(J)J */
    public static long nextLongValue(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self).getLongValue();
                case 2:
                    return arg1;
            }
        }
    }

    /** nextTextValue()Ljava/lang/String; */
    public static Object nextTextValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** overrideFormatFeatures(II)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object overrideFormatFeatures(Object self, int arg1, int arg2) throws Throwable {
        return self;
    }

    /** overrideStdFeatures(II)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object overrideStdFeatures(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._features;
        i1 = ~arg2;
        i0 = i0 & i1;
        arg1 = arg1 & arg2;
        arg1 = arg1 | i0;
        oA1 = ((api.com.fasterxml.jackson.core.JsonParser) self).setFeatureMask(arg1);
        return oA1;
    }

    /** readBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/OutputStream;)I */
    public static int readBinaryValue(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.core.JsonParser) self)._reportUnsupportedOperation();
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** readBinaryValue(Ljava/io/OutputStream;)I */
    public static int readBinaryValue$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser) self).readBinaryValue(o0, arg1);
        return iA1;
    }

    /** readValueAs(Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValueAs(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._codec();
        arg1 = ((api.com.fasterxml.jackson.core.ObjectCodec) o0).readValue(self, arg1);
        return arg1;
    }

    /** readValueAs(Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValueAs$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._codec();
        arg1 = ((api.com.fasterxml.jackson.core.ObjectCodec) o0).readValue$2(self, arg1);
        return arg1;
    }

    /** readValueAsTree()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object readValueAsTree(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._codec();
        o0 = ((api.com.fasterxml.jackson.core.ObjectCodec) o0).readTree(self);
        return o0;
    }

    /** readValuesAs(Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/util/Iterator; */
    public static Object readValuesAs(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._codec();
        arg1 = ((api.com.fasterxml.jackson.core.ObjectCodec) o0).readValues(self, arg1);
        return arg1;
    }

    /** readValuesAs(Ljava/lang/Class;)Ljava/util/Iterator; */
    public static Object readValuesAs$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._codec();
        arg1 = ((api.com.fasterxml.jackson.core.ObjectCodec) o0).readValues$2(self, arg1);
        return arg1;
    }

    /** releaseBuffered(Ljava/io/OutputStream;)I */
    public static int releaseBuffered(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = -1;
        return iA1;
    }

    /** releaseBuffered(Ljava/io/Writer;)I */
    public static int releaseBuffered$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = -1;
        return iA1;
    }

    /** requiresCustomCodec()Z */
    public static int requiresCustomCodec(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** setCurrentValue(Ljava/lang/Object;)V */
    public static void setCurrentValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self).getParsingContext();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).setCurrentValue(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setFeatureMask(I)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object setFeatureMask(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonParser) self)._features = arg1;
        return self;
    }

    /** setRequestPayloadOnError(Lcom/fasterxml/jackson/core/util/RequestPayload;)V */
    public static void setRequestPayloadOnError(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonParser) self)._requestPayload = arg1;
        return;
    }

    /** setRequestPayloadOnError(Ljava/lang/String;)V */
    public static void setRequestPayloadOnError$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.RequestPayload.$allocate();
                    ((api.com.fasterxml.jackson.core.util.RequestPayload) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonParser) self)._requestPayload = arg1;
                    return;
            }
        }
    }

    /** setRequestPayloadOnError([BLjava/lang/String;)V */
    public static void setRequestPayloadOnError$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.RequestPayload.$allocate();
                    ((api.com.fasterxml.jackson.core.util.RequestPayload) o0).$init(arg1, arg2);
                    arg1 = o0;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonParser) self)._requestPayload = arg1;
                    return;
            }
        }
    }

    /** setSchema(Lcom/fasterxml/jackson/core/FormatSchema;)V */
    public static void setSchema(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Parser of type ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.Object) self).$getClass();
        o2 = ((api.java.lang.Class) o2).getName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = " does not support schema of type \'";
        ((api.java.lang.StringBuilder) o1).append(o2);
        arg1 = ((api.com.fasterxml.jackson.core.FormatSchema) arg1).getSchemaType();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = "\'";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
        throw (Throwable) o0;
    }
}
