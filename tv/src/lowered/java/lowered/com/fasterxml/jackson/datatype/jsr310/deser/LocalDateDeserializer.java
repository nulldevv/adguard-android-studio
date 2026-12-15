package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** LocalDateDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) */
public final class LocalDateDeserializer {
    /** Ljava/time/format/DateTimeFormatter; */
    public static Object DEFAULT_FORMATTER;
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateDeserializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.time.format.DateTimeFormatter.ISO_LOCAL_DATE;
        api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.DEFAULT_FORMATTER = o0;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.DEFAULT_FORMATTER;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateDeserializer;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init$2(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init$3(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateDeserializer;Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init$4(arg1, arg2);
        return;
    }

    /** <init>(Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.LocalDate.class;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(o0, arg1);
        return;
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/time/LocalDate; */
    public static Object _fromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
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
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDate.class);
                    return arg1;
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.DEFAULT_FORMATTER;
                        if (arg1 != o0) { block = 9; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i0 = ((api.java.lang.String) arg3).length();
                        i1 = 10;
                        if (i0 <= i1) { block = 9; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.java.lang.String) arg3).charAt(i1);
                        i1 = 84;
                        if (i0 != i1) { block = 9; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = "Z";
                        iA1 = ((api.java.lang.String) arg3).endsWith(arg1);
                        if (iA1 == 0) { block = 8; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg1 = api.java.time.Instant.parse(arg3);
                        o0 = api.java.time.ZoneOffset.UTC;
                        arg1 = api.java.time.LocalDateTime.ofInstant(arg1, o0);
                        arg1 = ((api.java.time.LocalDateTime) arg1).toLocalDate();
                        return arg1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = api.java.time.format.DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                        arg1 = api.java.time.LocalDate.parse(arg3, arg1);
                        return arg1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg1 = api.java.time.LocalDate.parse(arg3, arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    return arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleDateTimeException(arg2, arg1, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDate.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/LocalDate; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i1 == 0) { block = 18; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 != o2) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 7:
                    o3 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o3);
                    if (i3 == 0) { block = 13; continue; }
                case 8:
                    if (o1 == o0) { block = 10; continue; }
                case 9:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o1 != o3) { block = 13; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self).deserialize(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o1 == o2) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleMissingEndArrayForSingle(arg1, arg2);
                case 12:
                    return o0;
                case 13:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o1 != o3) { block = 17; continue; }
                case 14:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    i1 = -1;
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextIntValue(i1);
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextIntValue(i1);
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o4 != o2) { block = 16; continue; }
                case 15:
                    arg1 = api.java.time.LocalDate.of(i0, i3, i1);
                    return arg1;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o1 = "Expected array to end";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).wrongTokenException$2(arg1, o0, o2, o1);
                    throw (Throwable) arg1;
                case 17:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o3 = "Unexpected token (%s) within Array, expected VALUE_NUMBER_INT";
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportInputMismatch(o2, o3, o1);
                case 18:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o1);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDate.class);
                    return arg1;
                case 20:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o1);
                    if (i1 == 0) { block = 26; continue; }
                case 21:
                    o1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._shape;
                    o2 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_INT;
                    if (o1 == o2) { block = 25; continue; }
                case 22:
                    i1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self).isLenient();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._failForNotLenient(arg1, arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDate.class);
                    return arg1;
                case 25:
                    lA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = api.java.time.LocalDate.ofEpochDay(lA1);
                    return arg1;
                case 26:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Expected array or string.";
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleUnexpectedToken(arg2, arg1, o1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.LocalDate.class);
                    return arg1;
            }
        }
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withDateFormat(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self).withDateFormat(arg1);
        return arg1;
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateDeserializer; */
    public static Object withDateFormat$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateDeserializer; */
    public static Object withLeniency$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) o0).$init$2(self, arg1);
        return o0;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withShape(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) self).withShape(arg1);
        return arg1;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/LocalDateDeserializer; */
    public static Object withShape$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer) o0).$init$3(self, arg1);
        return o0;
    }
}
