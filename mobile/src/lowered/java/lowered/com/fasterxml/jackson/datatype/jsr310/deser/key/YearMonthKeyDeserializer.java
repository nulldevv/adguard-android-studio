package lowered.com.fasterxml.jackson.datatype.jsr310.deser.key;

/** com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer */
public final class YearMonthKeyDeserializer {
    /** Ljava/time/format/DateTimeFormatter; */
    public static Object FORMATTER;
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/key/YearMonthKeyDeserializer; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer.INSTANCE = o0;
        o0 = api.java.time.format.DateTimeFormatterBuilder.$allocate();
        ((api.java.time.format.DateTimeFormatterBuilder) o0).$init();
        o1 = api.java.time.temporal.ChronoField.YEAR;
        i2 = 10;
        o3 = api.java.time.format.SignStyle.EXCEEDS_PAD;
        i4 = 4;
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).appendValue(o1, i4, i2, o3);
        i1 = 45;
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).appendLiteral(i1);
        o1 = api.java.time.temporal.ChronoField.MONTH_OF_YEAR;
        i2 = 2;
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).appendValue(o1, i2);
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).toFormatter();
        api.com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer.FORMATTER = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self).$init();
        return;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/YearMonth; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.YearMonthKeyDeserializer.FORMATTER;
                        arg1 = api.java.time.YearMonth.parse(arg1, o0);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.time.YearMonth.class;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self)._handleDateTimeException(arg2, o1, o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.YearMonth.class);
                    return arg1;
            }
        }
    }
}
