package lowered.com.fasterxml.jackson.datatype.jsr310.ser;

/** InstantSerializerBase.java (com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) */
public abstract class InstantSerializerBase {
    /** Ljava/time/format/DateTimeFormatter; */
    public Object defaultFormat;
    /** Ljava/util/function/ToLongFunction; */
    public Object getEpochMillis;
    /** Ljava/util/function/ToLongFunction; */
    public Object getEpochSeconds;
    /** Ljava/util/function/ToIntFunction; */
    public Object getNanoseconds;

    /** withFormat(Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/ser/JSR310FormattedSerializerBase; */
    public abstract Object withFormat(Object arg1, Object arg2, Object arg3);

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/InstantSerializerBase;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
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
        arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) arg1).defaultFormat;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).defaultFormat = arg2;
        arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) arg1).getEpochMillis;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getEpochMillis = arg2;
        arg2 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) arg1).getEpochSeconds;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getEpochSeconds = arg2;
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) arg1).getNanoseconds;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getNanoseconds = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/ser/InstantSerializerBase;Ljava/lang/Boolean;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/util/function/ToLongFunction;Ljava/util/function/ToLongFunction;Ljava/util/function/ToIntFunction;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$init(arg1, o0);
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).defaultFormat = arg5;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getEpochMillis = arg2;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getEpochSeconds = arg3;
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getNanoseconds = arg4;
        return;
    }

    /** _acceptTimestampVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void _acceptTimestampVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useNanoseconds(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectNumberFormat(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    arg2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonNumberFormatVisitor) arg1).numberType(arg2);
                    block = 5; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectIntegerFormat(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor) arg1).numberType(arg2);
                case 5:
                    return;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$parent$acceptJsonFormatVisitor(arg1, arg2);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$parent$createContextual(arg1, arg2);
        return arg1;
    }

    /** formatValue(Ljava/time/temporal/Temporal;Lcom/fasterxml/jackson/databind/SerializerProvider;)Ljava/lang/String; */
    public static Object formatValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self)._formatter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).defaultFormat;
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = ((api.java.time.format.DateTimeFormatter) o0).getZone();
                    if (o1 != null) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).getConfig();
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).hasExplicitTimeZone();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).getTimeZone();
                    arg2 = ((api.java.util.TimeZone) arg2).toZoneId();
                    o0 = ((api.java.time.format.DateTimeFormatter) o0).withZone(arg2);
                case 7:
                    arg1 = ((api.java.time.format.DateTimeFormatter) o0).format(arg1);
                    return arg1;
                case 8:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).$parent$getSchema(arg1, arg2);
        return arg1;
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
        arg1 = bridge.Runtime.cast(arg1, api.java.time.temporal.Temporal.class);
        ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/time/temporal/Temporal;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useTimestamp(arg3);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA3 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.JSR310FormattedSerializerBase) self).useNanoseconds(arg3);
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getEpochSeconds;
                    l0 = ((api.java.util.function.ToLongFunction) arg3).applyAsLong(arg1);
                    arg3 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getNanoseconds;
                    iA1 = ((api.java.util.function.ToIntFunction) arg3).applyAsInt(arg1);
                    arg1 = api.com.fasterxml.jackson.datatype.jsr310.DecimalUtils.toBigDecimal(l0, iA1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(arg1);
                    return;
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).getEpochMillis;
                    l0 = ((api.java.util.function.ToLongFunction) arg3).applyAsLong(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(l0);
                    return;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.ser.InstantSerializerBase) self).formatValue(arg1, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
                    return;
            }
        }
    }
}
