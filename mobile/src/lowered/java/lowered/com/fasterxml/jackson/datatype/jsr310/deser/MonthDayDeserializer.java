package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** MonthDayDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) */
public final class MonthDayDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/MonthDayDeserializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) o0).$init(o1);
        api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/MonthDayDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init$3(arg1, arg2);
        return;
    }

    /** <init>(Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.MonthDay.class;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(o0, arg1);
        return;
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/time/MonthDay; */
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
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.MonthDay.class);
                    return arg1;
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                        if (arg1 != null) { block = 5; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.java.time.MonthDay.parse(arg3);
                        return arg1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.java.time.MonthDay.parse(arg3, arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleDateTimeException(arg2, arg1, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.MonthDay.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/MonthDay; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartObjectToken();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).isExpectedStartArrayToken();
                    if (i1 == 0) { block = 22; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 != o2) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 7:
                    if (o1 == o0) { block = 9; continue; }
                case 8:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o1 != o0) { block = 13; continue; }
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) self).deserialize(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o1 == o2) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handleMissingEndArrayForSingle(arg1, arg2);
                case 12:
                    return o0;
                case 13:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o1 == o0) { block = 15; continue; }
                case 14:
                    o1 = "month";
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._reportWrongToken(arg2, o0, o1);
                case 15:
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    i3 = -1;
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextIntValue(i3);
                    if (i4 != i3) { block = 19; continue; }
                case 16:
                    i3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i3 != 0) { block = 18; continue; }
                case 17:
                    o3 = "day";
                    ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._reportWrongToken(arg2, o0, o3);
                case 18:
                    i4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                case 19:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != o2) { block = 21; continue; }
                case 20:
                    arg1 = api.java.time.MonthDay.of(i1, i4);
                    return arg1;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o1 = "Expected array to end";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).wrongTokenException$2(arg1, o0, o2, o1);
                    throw (Throwable) arg1;
                case 22:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o1);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.MonthDay.class);
                    return arg1;
                case 24:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    o0 = new api.com.fasterxml.jackson.core.JsonToken[] {(api.com.fasterxml.jackson.core.JsonToken) o0, (api.com.fasterxml.jackson.core.JsonToken) o1};
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleUnexpectedToken(arg2, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.MonthDay.class);
                    return arg1;
            }
        }
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withDateFormat(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) self).withDateFormat(arg1);
        return arg1;
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/MonthDayDeserializer; */
    public static Object withDateFormat$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) o0).$init(arg1);
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/MonthDayDeserializer; */
    public static Object withLeniency$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withShape(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.MonthDayDeserializer) self).withShape(arg1);
        return arg1;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/MonthDayDeserializer; */
    public static Object withShape$2(Object self, Object arg1) throws Throwable {
        return self;
    }
}
