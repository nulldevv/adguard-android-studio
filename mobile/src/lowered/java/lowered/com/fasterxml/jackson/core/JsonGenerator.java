package lowered.com.fasterxml.jackson.core;

/** JsonGenerator.java (com.fasterxml.jackson.core.JsonGenerator) */
public abstract class JsonGenerator {
    /** Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object DEFAULT_BINARY_WRITE_CAPABILITIES;
    /** Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object DEFAULT_TEXTUAL_WRITE_CAPABILITIES;
    /** Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object DEFAULT_WRITE_CAPABILITIES;
    /** Lcom/fasterxml/jackson/core/PrettyPrinter; */
    public Object _cfgPrettyPrinter;

    /** close()V */
    public abstract void close();

    /** disable(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object disable(Object arg1);

    /** enable(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object enable(Object arg1);

    /** flush()V */
    public abstract void flush();

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public abstract Object getCodec();

    /** getFeatureMask()I */
    public abstract int getFeatureMask();

    /** getOutputContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public abstract Object getOutputContext();

    /** isClosed()Z */
    public abstract boolean isClosed();

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Z */
    public abstract boolean isEnabled$(Object arg1);

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object setCodec(Object arg1);

    /** setFeatureMask(I)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object setFeatureMask(int arg1);

    /** useDefaultPrettyPrinter()Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object useDefaultPrettyPrinter();

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public abstract Object version();

    /** writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/InputStream;I)I */
    public abstract int writeBinary$(Object arg1, Object arg2, int arg3);

    /** writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;[BII)V */
    public abstract void writeBinary$$(Object arg1, byte[] arg2, int arg3, int arg4);

    /** writeBoolean(Z)V */
    public abstract void writeBoolean(boolean arg1);

    /** writeEndArray()V */
    public abstract void writeEndArray();

    /** writeEndObject()V */
    public abstract void writeEndObject();

    /** writeFieldName(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public abstract void writeFieldName(Object arg1);

    /** writeFieldName(Ljava/lang/String;)V */
    public abstract void writeFieldName$(String arg1);

    /** writeNull()V */
    public abstract void writeNull();

    /** writeNumber(D)V */
    public abstract void writeNumber$(double arg1);

    /** writeNumber(F)V */
    public abstract void writeNumber$$(float arg1);

    /** writeNumber(I)V */
    public abstract void writeNumber$$$(int arg1);

    /** writeNumber(J)V */
    public abstract void writeNumber$$$$(long arg1);

    /** writeNumber(Ljava/lang/String;)V */
    public abstract void writeNumber$$$$$(String arg1);

    /** writeNumber(Ljava/math/BigDecimal;)V */
    public abstract void writeNumber$$$$$$(Object arg1);

    /** writeNumber(Ljava/math/BigInteger;)V */
    public abstract void writeNumber$$$$$$$(Object arg1);

    /** writeObject(Ljava/lang/Object;)V */
    public abstract void writeObject(Object arg1);

    /** writeRaw(C)V */
    public abstract void writeRaw$(char arg1);

    /** writeRaw(Ljava/lang/String;)V */
    public abstract void writeRaw$$(String arg1);

    /** writeRaw(Ljava/lang/String;II)V */
    public abstract void writeRaw$$$(String arg1, int arg2, int arg3);

    /** writeRaw([CII)V */
    public abstract void writeRaw$$$$(char[] arg1, int arg2, int arg3);

    /** writeRawUTF8String([BII)V */
    public abstract void writeRawUTF8String(byte[] arg1, int arg2, int arg3);

    /** writeRawValue(Ljava/lang/String;)V */
    public abstract void writeRawValue$(String arg1);

    /** writeRawValue(Ljava/lang/String;II)V */
    public abstract void writeRawValue$$(String arg1, int arg2, int arg3);

    /** writeRawValue([CII)V */
    public abstract void writeRawValue$$$(char[] arg1, int arg2, int arg3);

    /** writeStartArray()V */
    public abstract void writeStartArray$();

    /** writeStartObject()V */
    public abstract void writeStartObject$();

    /** writeString(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public abstract void writeString$(Object arg1);

    /** writeString(Ljava/lang/String;)V */
    public abstract void writeString$$(String arg1);

    /** writeString([CII)V */
    public abstract void writeString$$$(char[] arg1, int arg2, int arg3);

    /** writeTree(Lcom/fasterxml/jackson/core/TreeNode;)V */
    public abstract void writeTree(Object arg1);

    /** writeUTF8String([BII)V */
    public abstract void writeUTF8String(byte[] arg1, int arg2, int arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.StreamWriteCapability.values();
        o0 = api.com.fasterxml.jackson.core.util.JacksonFeatureSet.fromDefaults(o0);
        api.com.fasterxml.jackson.core.JsonGenerator.DEFAULT_WRITE_CAPABILITIES = o0;
        o1 = api.com.fasterxml.jackson.core.StreamWriteCapability.CAN_WRITE_FORMATTED_NUMBERS;
        o1 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) o0).with(o1);
        api.com.fasterxml.jackson.core.JsonGenerator.DEFAULT_TEXTUAL_WRITE_CAPABILITIES = o1;
        o1 = api.com.fasterxml.jackson.core.StreamWriteCapability.CAN_WRITE_BINARY_NATIVELY;
        o0 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) o0).with(o1);
        api.com.fasterxml.jackson.core.JsonGenerator.DEFAULT_BINARY_WRITE_CAPABILITIES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _copyCurrentContents(Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void _copyCurrentContents(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = i0;
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o2 == null) { block = 29; continue; }
                case 2:
                    i3 = ((api.com.fasterxml.jackson.core.JsonToken) o2).id();
                    switch (i3) {
                        case 1: block = 28; continue;
                        case 2: block = 26; continue;
                        case 3: block = 24; continue;
                        case 4: block = 22; continue;
                        case 5: block = 21; continue;
                        case 6: block = 18; continue;
                        case 7: block = 13; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                    }
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Internal error: unknown current token, ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeObject(o2);
                    block = 1; continue;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNull();
                    block = 1; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBoolean(i2);
                    block = 1; continue;
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBoolean(i0);
                    block = 1; continue;
                case 8:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    o3 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    if (o2 != o3) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(o2);
                    block = 1; continue;
                case 10:
                    o3 = api.com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT;
                    if (o2 != o3) { block = 12; continue; }
                case 11:
                    i2 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getFloatValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Float.intBitsToFloat(i2));
                    block = 1; continue;
                case 12:
                    l2 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Double.longBitsToDouble(l2));
                    block = 1; continue;
                case 13:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    o3 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    if (o2 != o3) { block = 15; continue; }
                case 14:
                    i2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(i2);
                    block = 1; continue;
                case 15:
                    o3 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
                    if (o2 != o3) { block = 17; continue; }
                case 16:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber$2(o2);
                    block = 1; continue;
                case 17:
                    l2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(l2);
                    block = 1; continue;
                case 18:
                    i2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTextCharacters();
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextCharacters();
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextOffset();
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextLength();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeString(o2, i3, i4);
                    block = 1; continue;
                case 20:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeString(o2);
                    block = 1; continue;
                case 21:
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentName();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(o2);
                    block = 1; continue;
                case 22:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndArray();
                    i1 = i1 + -1;
                    if (i1 != 0) { block = 1; continue; }
                case 23:
                    return;
                case 24:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray();
                case 25:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 26:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndObject();
                    i1 = i1 + -1;
                    if (i1 != 0) { block = 1; continue; }
                case 27:
                    return;
                case 28:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject();
                    block = 25; continue;
                case 29:
                    return;
            }
        }
    }

    /** _reportError(Ljava/lang/String;)V */
    public static void _reportError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonGenerationException.$allocate();
        ((api.com.fasterxml.jackson.core.JsonGenerationException) o0).$init(arg1, self);
        throw (Throwable) o0;
    }

    /** _reportUnsupportedOperation()V */
    public static void _reportUnsupportedOperation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Operation not supported by generator of type ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.Object) self).$getClass();
        o2 = ((api.java.lang.Class) o2).getName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** _throwInternal()V */
    public static void _throwInternal(Object self) throws Throwable {
        api.com.fasterxml.jackson.core.util.VersionUtil.throwInternal();
        return;
    }

    /** _verifyOffsets(III)V */
    public static void _verifyOffsets(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 3; continue; }
                case 1:
                    i0 = arg2 + arg3;
                    if (i0 > arg1) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA2, (api.java.lang.Object) oA3, (api.java.lang.Object) oA1};
                    oA2 = "invalid argument(s) (offset=%d, length=%d) for input array of %d element";
                    oA1 = api.java.lang.String.format(oA2, oA1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** _writeSimpleObject(Ljava/lang/Object;)V */
    public static void _writeSimpleObject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNull();
                    return;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeString(arg1);
                    return;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 25; continue; }
                case 5:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i1 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.Number) o0).intValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(iA1);
                    return;
                case 7:
                    i1 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(l0);
                    return;
                case 9:
                    i1 = (o0 instanceof api.java.lang.Double ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) o0).doubleValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Double.longBitsToDouble(l0));
                    return;
                case 11:
                    i1 = (o0 instanceof api.java.lang.Float ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Float.intBitsToFloat(iA1));
                    return;
                case 13:
                    i1 = (o0 instanceof api.java.lang.Short ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    iA1 = ((api.java.lang.Number) o0).shortValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber$2(iA1);
                    return;
                case 15:
                    i1 = (o0 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    iA1 = ((api.java.lang.Number) o0).byteValue();
                    iA1 = (short) iA1;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber$2(iA1);
                    return;
                case 17:
                    i1 = (o0 instanceof api.java.math.BigInteger ? 1 : 0);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigInteger.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber$2(o0);
                    return;
                case 19:
                    i1 = (o0 instanceof api.java.math.BigDecimal ? 1 : 0);
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    o0 = bridge.Runtime.cast(o0, api.java.math.BigDecimal.class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(o0);
                    return;
                case 21:
                    i1 = (o0 instanceof api.java.util.concurrent.atomic.AtomicInteger ? 1 : 0);
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.atomic.AtomicInteger.class);
                    iA1 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(iA1);
                    return;
                case 23:
                    i1 = (o0 instanceof api.java.util.concurrent.atomic.AtomicLong ? 1 : 0);
                    if (i1 == 0) { block = 31; continue; }
                case 24:
                    o0 = bridge.Runtime.cast(o0, api.java.util.concurrent.atomic.AtomicLong.class);
                    l0 = ((api.java.util.concurrent.atomic.AtomicLong) o0).get();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(l0);
                    return;
                case 25:
                    i0 = (arg1 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBinary(arg1);
                    return;
                case 27:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBoolean(iA1);
                    return;
                case 29:
                    i0 = (arg1 instanceof api.java.util.concurrent.atomic.AtomicBoolean ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.concurrent.atomic.AtomicBoolean.class);
                    iA1 = ((api.java.util.concurrent.atomic.AtomicBoolean) arg1).get();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBoolean(iA1);
                    return;
                case 31:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** canOmitFields()Z */
    public static int canOmitFields(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** canUseSchema(Lcom/fasterxml/jackson/core/FormatSchema;)Z */
    public static int canUseSchema(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** canWriteBinaryNatively()Z */
    public static int canWriteBinaryNatively(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canWriteFormattedNumbers()Z */
    public static int canWriteFormattedNumbers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canWriteObjectId()Z */
    public static int canWriteObjectId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canWriteTypeId()Z */
    public static int canWriteTypeId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;Z)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object configure(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).enable(arg1);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).disable(arg1);
                case 3:
                    return self;
            }
        }
    }

    /** copyCurrentEvent(Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void copyCurrentEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = -1;
                    block = 3; continue;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                case 3:
                    switch (i1) {
                        case -1: block = 27; continue;
                        case 0: block = 4; continue;
                        case 1: block = 26; continue;
                        case 2: block = 25; continue;
                        case 3: block = 24; continue;
                        case 4: block = 23; continue;
                        case 5: block = 22; continue;
                        case 6: block = 19; continue;
                        case 7: block = 14; continue;
                        case 8: block = 9; continue;
                        case 9: block = 8; continue;
                        case 10: block = 7; continue;
                        case 11: block = 6; continue;
                        case 12: block = 5; continue;
                    }
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Internal error: unknown current token, ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeObject(arg1);
                    block = 28; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNull();
                    block = 28; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBoolean(iA1);
                    block = 28; continue;
                case 8:
                    iA1 = 1;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBoolean(iA1);
                    block = 28; continue;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    if (o0 != o1) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(arg1);
                    block = 28; continue;
                case 11:
                    o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT;
                    if (o0 != o1) { block = 13; continue; }
                case 12:
                    iA1 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getFloatValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Float.intBitsToFloat(iA1));
                    block = 28; continue;
                case 13:
                    l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Double.longBitsToDouble(l0));
                    block = 28; continue;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    if (o0 != o1) { block = 16; continue; }
                case 15:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(iA1);
                    block = 28; continue;
                case 16:
                    o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
                    if (o0 != o1) { block = 18; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber$2(arg1);
                    block = 28; continue;
                case 18:
                    l0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(l0);
                    block = 28; continue;
                case 19:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTextCharacters();
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextCharacters();
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextOffset();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getTextLength();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeString(o0, i1, iA1);
                    block = 28; continue;
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeString(arg1);
                    block = 28; continue;
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentName();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
                    block = 28; continue;
                case 23:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndArray();
                    block = 28; continue;
                case 24:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray();
                    block = 28; continue;
                case 25:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndObject();
                    block = 28; continue;
                case 26:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject();
                    block = 28; continue;
                case 27:
                    arg1 = "No current event to copy";
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportError(arg1);
                case 28:
                    return;
            }
        }
    }

    /** copyCurrentStructure(Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void copyCurrentStructure(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    i1 = -1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                case 3:
                    i2 = 5;
                    if (i0 != i2) { block = 8; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentName();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(o0);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                case 7:
                    i0 = i1;
                case 8:
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 9:
                    i1 = 3;
                    if (i0 == i1) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).copyCurrentEvent(arg1);
                    return;
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._copyCurrentContents(arg1);
                    return;
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._copyCurrentContents(arg1);
                    return;
            }
        }
    }

    /** getCharacterEscapes()Lcom/fasterxml/jackson/core/io/CharacterEscapes; */
    public static Object getCharacterEscapes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getCurrentValue()Ljava/lang/Object; */
    public static Object getCurrentValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self).getOutputContext();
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

    /** getFormatFeatures()I */
    public static int getFormatFeatures(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getHighestEscapedChar()I */
    public static int getHighestEscapedChar(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getOutputBuffered()I */
    public static int getOutputBuffered(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        return i0;
    }

    /** getOutputTarget()Ljava/lang/Object; */
    public static Object getOutputTarget(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getPrettyPrinter()Lcom/fasterxml/jackson/core/PrettyPrinter; */
    public static Object getPrettyPrinter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter;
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

    /** getWriteCapabilities()Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object getWriteCapabilities(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonGenerator.DEFAULT_WRITE_CAPABILITIES;
        return o0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamWriteFeature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self).isEnabled(arg1);
        return iA1;
    }

    /** overrideFormatFeatures(II)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object overrideFormatFeatures(Object self, int arg1, int arg2) throws Throwable {
        return self;
    }

    /** overrideStdFeatures(II)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object overrideStdFeatures(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self).getFeatureMask();
        i1 = ~arg2;
        i0 = i0 & i1;
        arg1 = arg1 & arg2;
        arg1 = arg1 | i0;
        oA1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self).setFeatureMask(arg1);
        return oA1;
    }

    /** setCharacterEscapes(Lcom/fasterxml/jackson/core/io/CharacterEscapes;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object setCharacterEscapes(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** setCurrentValue(Ljava/lang/Object;)V */
    public static void setCurrentValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) self).getOutputContext();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).setCurrentValue(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setHighestNonEscapedChar(I)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object setHighestNonEscapedChar(Object self, int arg1) throws Throwable {
        return self;
    }

    /** setPrettyPrinter(Lcom/fasterxml/jackson/core/PrettyPrinter;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object setPrettyPrinter(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self)._cfgPrettyPrinter = arg1;
        return self;
    }

    /** setRootValueSeparator(Lcom/fasterxml/jackson/core/SerializableString;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object setRootValueSeparator(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** setSchema(Lcom/fasterxml/jackson/core/FormatSchema;)V */
    public static void setSchema(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        arg1 = ((api.com.fasterxml.jackson.core.FormatSchema) arg1).getSchemaType();
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1};
        o1 = "Generator of type %s does not support schema of type \'%s\'";
        arg1 = api.java.lang.String.format(o1, arg1);
        ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** writeArray([DII)V */
    public static void writeArray(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._verifyOffsets(i0, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray(arg1, arg3);
                    arg3 = arg3 + arg2;
                case 2:
                    if (arg2 >= arg3) { block = 4; continue; }
                case 3:
                    l0 = Double.doubleToRawLongBits(((double[]) arg1)[arg2]);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Double.longBitsToDouble(l0));
                    arg2 = arg2 + 1;
                    block = 2; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndArray();
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "null array";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeArray([III)V */
    public static void writeArray$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._verifyOffsets(i0, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray(arg1, arg3);
                    arg3 = arg3 + arg2;
                case 2:
                    if (arg2 >= arg3) { block = 4; continue; }
                case 3:
                    i0 = ((int[]) arg1)[arg2];
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(i0);
                    arg2 = arg2 + 1;
                    block = 2; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndArray();
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "null array";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeArray([JII)V */
    public static void writeArray$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._verifyOffsets(i0, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray(arg1, arg3);
                    arg3 = arg3 + arg2;
                case 2:
                    if (arg2 >= arg3) { block = 4; continue; }
                case 3:
                    l0 = ((long[]) arg1)[arg2];
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(l0);
                    arg2 = arg2 + 1;
                    block = 2; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndArray();
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "null array";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeArray([Ljava/lang/String;II)V */
    public static void writeArray$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self)._verifyOffsets(i0, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray(arg1, arg3);
                    arg3 = arg3 + arg2;
                case 2:
                    if (arg2 >= arg3) { block = 4; continue; }
                case 3:
                    o0 = ((Object[]) arg1)[arg2];
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeString(o0);
                    arg2 = arg2 + 1;
                    block = 2; continue;
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndArray();
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "null array";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeArrayFieldStart(Ljava/lang/String;)V */
    public static void writeArrayFieldStart(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray();
        return;
    }

    /** writeBinary(Ljava/io/InputStream;I)I */
    public static int writeBinary(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
        iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBinary(o0, arg1, arg2);
        return iA1;
    }

    /** writeBinary([B)V */
    public static void writeBinary$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
        i1 = java.lang.reflect.Array.getLength(arg1);
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBinary(o0, arg1, i2, i1);
        return;
    }

    /** writeBinary([BII)V */
    public static void writeBinary$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBinary(o0, arg1, arg2, arg3);
        return;
    }

    /** writeBinaryField(Ljava/lang/String;[B)V */
    public static void writeBinaryField(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBinary(arg2);
        return;
    }

    /** writeBooleanField(Ljava/lang/String;Z)V */
    public static void writeBooleanField(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBoolean(arg2);
        return;
    }

    /** writeEmbeddedObject(Ljava/lang/Object;)V */
    public static void writeEmbeddedObject(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNull();
                    return;
                case 2:
                    i0 = (arg1 instanceof byte[] ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeBinary(arg1);
                    return;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No native support for writing embedded objects of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerationException) o0).$init(arg1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** writeFieldId(J)V */
    public static void writeFieldId(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Long.$toString(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(oA1);
        return;
    }

    /** writeNullField(Ljava/lang/String;)V */
    public static void writeNullField(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNull();
        return;
    }

    /** writeNumber(S)V */
    public static void writeNumber(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(arg1);
        return;
    }

    /** writeNumber([CII)V */
    public static void writeNumber$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.String.$allocate();
        ((api.java.lang.String) o0).$init(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber$3(o0);
        return;
    }

    /** writeNumberField(Ljava/lang/String;D)V */
    public static void writeNumberField(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Double.longBitsToDouble(bits2));
        return;
    }

    /** writeNumberField(Ljava/lang/String;F)V */
    public static void writeNumberField$2(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(Float.intBitsToFloat(bits2));
        return;
    }

    /** writeNumberField(Ljava/lang/String;I)V */
    public static void writeNumberField$3(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(arg2);
        return;
    }

    /** writeNumberField(Ljava/lang/String;J)V */
    public static void writeNumberField$4(Object self, Object arg1, long arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(arg2);
        return;
    }

    /** writeNumberField(Ljava/lang/String;Ljava/math/BigDecimal;)V */
    public static void writeNumberField$5(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber(arg2);
        return;
    }

    /** writeNumberField(Ljava/lang/String;Ljava/math/BigInteger;)V */
    public static void writeNumberField$6(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber$2(arg2);
        return;
    }

    /** writeNumberField(Ljava/lang/String;S)V */
    public static void writeNumberField$7(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeNumber$2(arg2);
        return;
    }

    /** writeObjectField(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void writeObjectField(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeObject(arg2);
        return;
    }

    /** writeObjectFieldStart(Ljava/lang/String;)V */
    public static void writeObjectFieldStart(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject();
        return;
    }

    /** writeObjectId(Ljava/lang/Object;)V */
    public static void writeObjectId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.com.fasterxml.jackson.core.JsonGenerationException.$allocate();
        o0 = "No native support for writing Object Ids";
        ((api.com.fasterxml.jackson.core.JsonGenerationException) arg1).$init(o0, self);
        throw (Throwable) arg1;
    }

    /** writeObjectRef(Ljava/lang/Object;)V */
    public static void writeObjectRef(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.com.fasterxml.jackson.core.JsonGenerationException.$allocate();
        o0 = "No native support for writing Object Ids";
        ((api.com.fasterxml.jackson.core.JsonGenerationException) arg1).$init(o0, self);
        throw (Throwable) arg1;
    }

    /** writeOmittedField(Ljava/lang/String;)V */
    public static void writeOmittedField(Object self, Object arg1) throws Throwable {
        return;
    }

    /** writeRaw(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeRaw(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeRaw(arg1);
        return;
    }

    /** writeRawValue(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeRawValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeRawValue(arg1);
        return;
    }

    /** writeStartArray(I)V */
    public static void writeStartArray(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray();
        return;
    }

    /** writeStartArray(Ljava/lang/Object;)V */
    public static void writeStartArray$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray();
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).setCurrentValue(arg1);
        return;
    }

    /** writeStartArray(Ljava/lang/Object;I)V */
    public static void writeStartArray$3(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray(arg2);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).setCurrentValue(arg1);
        return;
    }

    /** writeStartObject(Ljava/lang/Object;)V */
    public static void writeStartObject(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject();
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).setCurrentValue(arg1);
        return;
    }

    /** writeStartObject(Ljava/lang/Object;I)V */
    public static void writeStartObject$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject();
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).setCurrentValue(arg1);
        return;
    }

    /** writeString(Ljava/io/Reader;I)V */
    public static void writeString(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self)._reportUnsupportedOperation();
        return;
    }

    /** writeStringField(Ljava/lang/String;Ljava/lang/String;)V */
    public static void writeStringField(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeString(arg2);
        return;
    }

    /** writeTypeId(Ljava/lang/Object;)V */
    public static void writeTypeId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.com.fasterxml.jackson.core.JsonGenerationException.$allocate();
        o0 = "No native support for writing Type Ids";
        ((api.com.fasterxml.jackson.core.JsonGenerationException) arg1).$init(o0, self);
        throw (Throwable) arg1;
    }

    /** writeTypePrefix(Lcom/fasterxml/jackson/core/type/WritableTypeId;)Lcom/fasterxml/jackson/core/type/WritableTypeId; */
    public static Object writeTypePrefix(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).id;
                    o1 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).valueShape;
                    i2 = ((api.com.fasterxml.jackson.core.JsonGenerator) self).canWriteTypeId();
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).wrapperWritten = i2;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeTypeId(o0);
                    block = 15; continue;
                case 2:
                    i2 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.String.valueOf(o0);
                case 5:
                    i2 = 1;
                    ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).wrapperWritten = i2;
                    o3 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).include;
                    o4 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 == o4) { block = 8; continue; }
                case 6:
                    i4 = ((api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion) o3).requiresObjectContext();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o3 = api.com.fasterxml.jackson.core.type.WritableTypeId$Inclusion.WRAPPER_ARRAY;
                    ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).include = o3;
                case 8:
                    o4 = api.com.fasterxml.jackson.core.JsonGenerator$1.$SwitchMap$com$fasterxml$jackson$core$type$WritableTypeId$Inclusion;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o4)[i3];
                    if (i3 == i2) { block = 15; continue; }
                case 9:
                    i2 = 2;
                    if (i3 == i2) { block = 15; continue; }
                case 10:
                    i2 = 3;
                    if (i3 == i2) { block = 14; continue; }
                case 11:
                    i2 = 4;
                    if (i3 == i2) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeString(o0);
                    block = 15; continue;
                case 13:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeFieldName(o0);
                    block = 15; continue;
                case 14:
                    o1 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).forValue;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject(o1);
                    o1 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).asProperty;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStringField(o1, o0);
                    return arg1;
                case 15:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 != o0) { block = 17; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).forValue;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartObject(o0);
                    block = 19; continue;
                case 17:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o1 != o0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStartArray();
                case 19:
                    return arg1;
            }
        }
    }

    /** writeTypeSuffix(Lcom/fasterxml/jackson/core/type/WritableTypeId;)Lcom/fasterxml/jackson/core/type/WritableTypeId; */
    public static Object writeTypeSuffix(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).valueShape;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndObject();
                    block = 4; continue;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndArray();
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).wrapperWritten;
                    if (i0 == 0) { block = 15; continue; }
                case 5:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$1.$SwitchMap$com$fasterxml$jackson$core$type$WritableTypeId$Inclusion;
                    o1 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).include;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 6:
                    i1 = 2;
                    if (i0 == i1) { block = 15; continue; }
                case 7:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 8:
                    i1 = 5;
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndObject();
                    block = 15; continue;
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeEndArray();
                    block = 15; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).id;
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 14; continue;
                case 13:
                    o0 = api.java.lang.String.valueOf(o0);
                case 14:
                    o1 = ((api.com.fasterxml.jackson.core.type.WritableTypeId) arg1).asProperty;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) self).writeStringField(o1, o0);
                case 15:
                    return arg1;
            }
        }
    }
}
