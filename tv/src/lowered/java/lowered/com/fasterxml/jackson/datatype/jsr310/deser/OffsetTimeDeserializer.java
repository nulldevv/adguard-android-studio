package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** OffsetTimeDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) */
public final class OffsetTimeDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/OffsetTimeDeserializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.format.DateTimeFormatter.ISO_OFFSET_TIME;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/OffsetTimeDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init$3(arg1, arg2);
        return;
    }

    /** <init>(Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.OffsetTime.class;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(o0, arg1);
        return;
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/time/OffsetTime; */
    public static Object _fromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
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
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.OffsetTime.class);
                    return arg1;
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                        arg1 = api.java.time.OffsetTime.parse(arg3, arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleDateTimeException(arg2, arg1, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.OffsetTime.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/OffsetTime; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i1 != 0) { block = 10; continue; }
                case 5:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.OffsetTime.class);
                    return arg1;
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._throwNoNumericTimestampNeedTimeZone(arg1, arg2);
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    o2 = "Expected array or string.";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).wrongTokenException$2(arg1, o0, o1, o2);
                    throw (Throwable) arg1;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i3 = 0;
                    o3 = null;
                    if (o1 == o2) { block = 20; continue; }
                case 11:
                    o4 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 != o4) { block = 13; continue; }
                case 12:
                    return o3;
                case 13:
                    if (o1 == o0) { block = 15; continue; }
                case 14:
                    o5 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o1 != o5) { block = 19; continue; }
                case 15:
                    o5 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o5);
                    if (i5 == 0) { block = 19; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self).deserialize(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o1 == o4) { block = 18; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleMissingEndArrayForSingle(arg1, arg2);
                case 18:
                    return o0;
                case 19:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o5 = "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT";
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch(o4, o5, o1);
                case 20:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    i4 = -1;
                    i5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextIntValue(i4);
                    if (i5 != i4) { block = 26; continue; }
                case 21:
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentToken();
                    o5 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o4 != o5) { block = 23; continue; }
                case 22:
                    return o3;
                case 23:
                    if (o4 == o2) { block = 25; continue; }
                case 24:
                    o3 = "minutes";
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._reportWrongToken(arg2, o2, o3);
                case 25:
                    i5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                case 26:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    i4 = 0;
                    o4 = null;
                    if (o3 != o2) { block = 33; continue; }
                case 27:
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    o6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o6 != o2) { block = 32; continue; }
                case 28:
                    i2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    i4 = 1000;
                    if (i2 >= i4) { block = 31; continue; }
                case 29:
                    o4 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS;
                    i4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o4);
                    if (i4 != 0) { block = 31; continue; }
                case 30:
                    i4 = 0xf4240;
                    i2 = i2 * i4;
                case 31:
                    i4 = i2;
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 32:
                    i2 = i4;
                    i4 = i3;
                    block = 34; continue;
                case 33:
                    i2 = i4;
                case 34:
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentToken();
                    if (o3 != o0) { block = 38; continue; }
                case 35:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    o0 = api.java.time.ZoneOffset.of(o0);
                    o0 = api.java.time.OffsetTime.of(i1, i5, i4, i2, o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (arg1 == o1) { block = 37; continue; }
                case 36:
                    arg1 = "timezone";
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._reportWrongToken(arg2, o1, arg1);
                case 37:
                    return o0;
                case 38:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o2 = "Expected string for TimeZone after numeric values";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).wrongTokenException$2(arg1, o1, o0, o2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withDateFormat(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self).withDateFormat(arg1);
        return arg1;
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/OffsetTimeDeserializer; */
    public static Object withDateFormat$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) o0).$init(arg1);
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/OffsetTimeDeserializer; */
    public static Object withLeniency$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withShape(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.OffsetTimeDeserializer) self).withShape(arg1);
        return arg1;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/OffsetTimeDeserializer; */
    public static Object withShape$2(Object self, Object arg1) throws Throwable {
        return self;
    }
}
