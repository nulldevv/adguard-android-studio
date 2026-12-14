package lowered.com.fasterxml.jackson.datatype.jsr310.ser;

/** com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer */
public final class DurationSerializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/ser/DurationSerializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/datatype/jsr310/util/DurationUnitConverter; */
    public Object _durationUnitConverter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.Duration.class;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/DurationSerializer;Lcom/fasterxml/jackson/datatype/jsr310/util/DurationUnitConverter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) arg1)._useTimestamp;
        o3 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) arg1)._useNanoseconds;
        o4 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) arg1)._formatter;
        o5 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) arg1)._shape;
        o0 = self;
        o1 = arg1;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) o0).$init(o1, o2, o3, o4, o5);
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) self)._durationUnitConverter = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/DurationSerializer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/DurationSerializer;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** _toNanos(Ljava/time/Duration;)Ljava/math/BigDecimal; */
    public static Object _toNanos(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.time.Duration) arg1).isNegative();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.time.Duration) arg1).abs();
                    l0 = ((api.java.time.Duration) arg1).getSeconds();
                    iA1 = ((api.java.time.Duration) arg1).getNano();
                    arg1 = api.com.fasterxml.jackson.datatype.jsr310.DecimalUtils.toBigDecimal(l0, iA1);
                    arg1 = ((api.java.math.BigDecimal) arg1).negate();
                    block = 3; continue;
                case 2:
                    l0 = ((api.java.time.Duration) arg1).getSeconds();
                    iA1 = ((api.java.time.Duration) arg1).getNano();
                    arg1 = api.com.fasterxml.jackson.datatype.jsr310.DecimalUtils.toBigDecimal(l0, iA1);
                case 3:
                    return arg1;
            }
        }
    }

    /** _acceptTimestampVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void _acceptTimestampVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectIntegerFormat(arg2);
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor) arg2).numberType(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useNanoseconds(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormat.UTC_MILLISEC;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) arg2).format(arg1);
                case 5:
                    return;
            }
        }
    }

    /** _useDateTimeFormatter(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/annotation/JsonFormat$Value;)Ljava/time/format/DateTimeFormatter; */
    public static Object _useDateTimeFormatter(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$parent$acceptJsonFormatVisitor(arg1, arg2);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$parent$createContextual(arg1, arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer.class);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o1);
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasPattern();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getPattern();
                    o1 = api.com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.from(arg2);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o3 = api.com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.descForAllowed();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    o3 = "Bad \'pattern\' definition (\"%s\") for `Duration`: expected one of [%s]";
                    arg2 = api.java.lang.String.format(o3, arg2);
                    ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).reportBadDefinition$2(o2, arg2);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) o0).withConverter(o1);
                case 5:
                    return o0;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$parent$getSchema(arg1, arg2);
        return arg1;
    }

    /** getTimestampsFeature()Lcom/fasterxml/jackson/databind/SerializationFeature; */
    public static Object getTimestampsFeature(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DURATIONS_AS_TIMESTAMPS;
        return o0;
    }

    /** serializationShape(Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object serializationShape(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useTimestamp(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useNanoseconds(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    return arg1;
                case 3:
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    return arg1;
                case 4:
                    arg1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    return arg1;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/time/Duration;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useTimestamp(arg3);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    iA3 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useNanoseconds(arg3);
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) self)._toNanos(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(arg1);
                    block = 7; continue;
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) self)._durationUnitConverter;
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    l0 = ((api.com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter) arg3).convert(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(l0);
                    block = 7; continue;
                case 5:
                    l0 = ((api.java.time.Duration) arg1).toMillis();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(l0);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.java.time.Duration) arg1).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
                case 7:
                    return;
            }
        }
    }

    /** withConverter(Lcom/fasterxml/jackson/datatype/jsr310/util/DurationUnitConverter;)Lcom/fasterxml/jackson/datatype/jsr310/ser/DurationSerializer; */
    public static Object withConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) o0).$init(self, arg1);
        return o0;
    }

    /** withFeatures(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFeatures(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer.$allocate();
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._useTimestamp;
        o1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) arg1).$init(self, o0, arg2, o1);
        return arg1;
    }

    /** withFormat(Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/ser/DurationSerializer; */
    public static Object withFormat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) arg3).$init(self, arg1, arg2);
        return arg3;
    }

    /** withFormat(Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public static Object withFormat$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.DurationSerializer) self).withFormat(arg1, arg2, arg3);
        return arg1;
    }
}
