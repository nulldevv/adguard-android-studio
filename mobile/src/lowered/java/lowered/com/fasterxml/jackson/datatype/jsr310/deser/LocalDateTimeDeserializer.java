package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** LocalDateTimeDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) */
public final class LocalDateTimeDeserializer {
    /** Ljava/time/format/DateTimeFormatter; */
    public static Object DEFAULT_FORMATTER;
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateTimeDeserializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.time.format.DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer.DEFAULT_FORMATTER = o0;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer.DEFAULT_FORMATTER;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateTimeDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init$3(arg1, arg2);
        return;
    }

    /** <init>(Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.LocalDateTime.class;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(o0, arg1);
        return;
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/time/LocalDateTime; */
    public static Object _fromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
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
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDateTime.class);
                    return arg1;
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer.DEFAULT_FORMATTER;
                        if (arg1 != o0) { block = 10; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        iA1 = ((api.java.lang.String) arg3).length();
                        i0 = 10;
                        if (iA1 <= i0) { block = 10; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        iA1 = ((api.java.lang.String) arg3).charAt(i0);
                        i0 = 84;
                        if (iA1 != i0) { block = 10; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        arg1 = "Z";
                        iA1 = ((api.java.lang.String) arg3).endsWith(arg1);
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).isLenient();
                        i0 = 0;
                        o0 = null;
                        if (iA1 == 0) { block = 9; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        iA1 = ((api.java.lang.String) arg3).length();
                        iA1 = iA1 + -1;
                        arg1 = ((api.java.lang.String) arg3).substring(i0, iA1);
                        o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                        arg1 = api.java.time.LocalDateTime.parse(arg1, o0);
                        return arg1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueType(arg2);
                        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                        o1 = "Should not contain offset when \'strict\' mode set for property or type (enable \'lenient\' handling to allow)";
                        o0 = new api.java.lang.Object[i0];
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdStringValue(arg1, arg3, o1, o0);
                        arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDateTime.class);
                        return arg1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                        arg1 = api.java.time.LocalDateTime.parse(arg3, arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    return arg1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleDateTimeException(arg2, arg1, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDateTime.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/LocalDateTime; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasTokenId(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i0 == 0) { block = 26; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 7:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 == o2) { block = 9; continue; }
                case 8:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o0 != o2) { block = 13; continue; }
                case 9:
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o2);
                    if (i2 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self).deserialize(arg1, arg2);
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o2 == o1) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleMissingEndArrayForSingle(arg1, arg2);
                case 12:
                    return o0;
                case 13:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o2) { block = 25; continue; }
                case 14:
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    i0 = -1;
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextIntValue(i0);
                    i5 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextIntValue(i0);
                    i6 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextIntValue(i0);
                    i7 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextIntValue(i0);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != o1) { block = 16; continue; }
                case 15:
                    arg1 = api.java.time.LocalDateTime.of(i3, i4, i5, i6, i7);
                    block = 23; continue;
                case 16:
                    i8 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != o1) { block = 18; continue; }
                case 17:
                    arg1 = api.java.time.LocalDateTime.of(i3, i4, i5, i6, i7, i8);
                    block = 23; continue;
                case 18:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    i2 = 1000;
                    if (i0 >= i2) { block = 21; continue; }
                case 19:
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o2);
                    if (i2 != 0) { block = 21; continue; }
                case 20:
                    i2 = 0xf4240;
                    i0 = i0 * i2;
                case 21:
                    i9 = i0;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != o1) { block = 24; continue; }
                case 22:
                    arg1 = api.java.time.LocalDateTime.of(i3, i4, i5, i6, i7, i8, i9);
                case 23:
                    return arg1;
                case 24:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o2 = "Expected array to end";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).wrongTokenException$2(arg1, o0, o1, o2);
                    throw (Throwable) arg1;
                case 25:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o2 = "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch(o1, o2, o0);
                case 26:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDateTime.class);
                    return arg1;
                case 28:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._throwNoNumericTimestampNeedTimeZone(arg1, arg2);
                case 30:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Expected array or string.";
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleUnexpectedToken(arg2, arg1, o1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDateTime.class);
                    return arg1;
            }
        }
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withDateFormat(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self).withDateFormat(arg1);
        return arg1;
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateTimeDeserializer; */
    public static Object withDateFormat$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) o0).$init(arg1);
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateTimeDeserializer; */
    public static Object withLeniency$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withShape(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer) self).withShape(arg1);
        return arg1;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateTimeDeserializer; */
    public static Object withShape$2(Object self, Object arg1) throws Throwable {
        return self;
    }
}
