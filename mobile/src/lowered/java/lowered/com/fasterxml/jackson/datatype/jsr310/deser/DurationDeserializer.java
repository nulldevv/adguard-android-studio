package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** DurationDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) */
public final class DurationDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/DurationDeserializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/datatype/jsr310/util/DurationUnitConverter; */
    public Object _durationUnitConverter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.java.time.Duration.class;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init(o0);
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self)._durationUnitConverter = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/DurationDeserializer;Lcom/fasterxml/jackson/datatype/jsr310/util/DurationUnitConverter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) arg1)._isLenient;
        o0 = api.java.lang.Boolean.valueOf(i0);
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init(arg1, o0);
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self)._durationUnitConverter = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/DurationDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$init(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) arg1)._durationUnitConverter;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self)._durationUnitConverter = arg1;
        return;
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/time/Duration; */
    public static Object _fromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.lang.String) arg3).trim();
                    i0 = ((api.java.lang.String) arg3).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._fromEmptyString(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.StreamReadCapability.UNTYPED_SCALARS;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$3(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isValidTimestampString(arg3);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    l0 = api.com.fasterxml.jackson.core.io.NumberInput.parseLong(arg3);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self)._fromTimestamp(arg2, l0);
                    return arg1;
                case 5:
                    try {
                        arg1 = api.java.time.Duration.parse(arg3);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    arg1 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleDateTimeException(arg2, arg1, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
                    return arg1;
            }
        }
    }

    /** _fromTimestamp(Lcom/fasterxml/jackson/databind/DeserializationContext;J)Ljava/time/Duration; */
    public static Object _fromTimestamp(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self)._durationUnitConverter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter) o0).convert(arg2);
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled$2(o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.time.Duration.ofSeconds(arg2);
                    return arg1;
                case 4:
                    arg1 = api.java.time.Duration.ofMillis(arg2);
                    return arg1;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg2 == null) { block = 9; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasLenient();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getLenient();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self).withLeniency(o0);
                    block = 5; continue;
                case 4:
                    o0 = self;
                case 5:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).hasPattern();
                    if (i1 == 0) { block = 10; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getPattern();
                    o1 = api.com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.from(arg2);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg1);
                    o3 = api.com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.descForAllowed();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    o3 = "Bad \'pattern\' definition (\"%s\") for `Duration`: expected one of [%s]";
                    arg2 = api.java.lang.String.format(o3, arg2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o2, arg2);
                case 8:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) o0).withConverter(o1);
                    block = 10; continue;
                case 9:
                    o0 = self;
                case 10:
                    return o0;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/Duration; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentTokenId();
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    i1 = 3;
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i1 = 12;
                    if (i0 == i1) { block = 10; continue; }
                case 3:
                    i1 = 6;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    i1 = 7;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    i1 = 8;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                    o0 = new api.com.fasterxml.jackson.core.JsonToken[] {(api.com.fasterxml.jackson.core.JsonToken) o0, (api.com.fasterxml.jackson.core.JsonToken) o1, (api.com.fasterxml.jackson.core.JsonToken) o2};
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleUnexpectedToken(arg2, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    arg2 = api.com.fasterxml.jackson.datatype.jsr310.deser.a.$allocate();
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.a) arg2).$init();
                    arg1 = api.com.fasterxml.jackson.datatype.jsr310.DecimalUtils.extractSecondsAndNanos(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
                    return arg1;
                case 8:
                    l0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self)._fromTimestamp(arg2, l0);
                    return arg1;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Duration.class);
                    return arg1;
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$parent$deserializeWithType(arg1, arg2, arg3);
        return arg1;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).$parent$logicalType();
        return o0;
    }

    /** withConverter(Lcom/fasterxml/jackson/datatype/jsr310/util/DurationUnitConverter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/DurationDeserializer; */
    public static Object withConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/DurationDeserializer; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) o0).$init$2(self, arg1);
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.DurationDeserializer) self).withLeniency(arg1);
        return arg1;
    }
}
