package lowered.com.fasterxml.jackson.datatype.jsr310.deser;

/** YearDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) */
public final class YearDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/YearDeserializer; */
    public static Object INSTANCE;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/datatype/jsr310/deser/YearDeserializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init$3(arg1, arg2);
        return;
    }

    /** <init>(Ljava/time/format/DateTimeFormatter;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.time.Year.class;
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self).$init(o0, arg1);
        return;
    }

    /** _fromNumber(Lcom/fasterxml/jackson/databind/DeserializationContext;I)Ljava/time/Year; */
    public static Object _fromNumber(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = api.java.time.Year.of(arg2);
        return arg1;
    }

    /** _fromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;)Ljava/time/Year; */
    public static Object _fromString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Year.class);
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.StreamReadCapability.UNTYPED_SCALARS;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$3(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._isValidTimestampString(arg3);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.com.fasterxml.jackson.core.io.NumberInput.parseInt(arg3);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self)._fromNumber(arg2, iA1);
                    return arg1;
                case 5:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DateTimeDeserializerBase) self)._formatter;
                        if (arg1 != null) { block = 8; continue; }
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg1 = api.java.time.Year.parse(arg3);
                        return arg1;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = api.java.time.Year.parse(arg3, arg1);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleDateTimeException(arg2, arg1, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Year.class);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/Year; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 2:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o2) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).extractScalarFromObject(arg1, self, o0);
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self)._fromString(arg1, arg2, o0);
                    return arg1;
                case 4:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                    if (o0 != o2) { block = 6; continue; }
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self)._fromNumber(arg2, iA1);
                    return arg1;
                case 6:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                    if (o0 != o3) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Year.class);
                    return arg1;
                case 8:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Year.class);
                    return arg1;
                case 10:
                    o0 = new api.com.fasterxml.jackson.core.JsonToken[] {(api.com.fasterxml.jackson.core.JsonToken) o1, (api.com.fasterxml.jackson.core.JsonToken) o2};
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.JSR310DeserializerBase) self)._handleUnexpectedToken(arg2, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Year.class);
                    return arg1;
            }
        }
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withDateFormat(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self).withDateFormat(arg1);
        return arg1;
    }

    /** withDateFormat(Ljava/time/format/DateTimeFormatter;)Lcom/fasterxml/jackson/datatype/jsr310/deser/YearDeserializer; */
    public static Object withDateFormat$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) o0).$init(arg1);
        return o0;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withLeniency(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DeserializerBase; */
    public static Object withLeniency$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self).withLeniency(arg1);
        return arg1;
    }

    /** withLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/datatype/jsr310/deser/YearDeserializer; */
    public static Object withLeniency$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) o0).$init(self, arg1);
        return o0;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/JSR310DateTimeDeserializerBase; */
    public static Object withShape(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.YearDeserializer) self).withShape(arg1);
        return arg1;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/datatype/jsr310/deser/YearDeserializer; */
    public static Object withShape$2(Object self, Object arg1) throws Throwable {
        return self;
    }
}
