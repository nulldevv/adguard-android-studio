package lowered.com.fasterxml.jackson.datatype.jsr310.deser.key;

/** com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer */
public final class MonthDayKeyDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/key/MonthDayKeyDeserializer; */
    public static Object INSTANCE;
    /** Ljava/time/format/DateTimeFormatter; */
    public static Object PARSER;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer.INSTANCE = o0;
        o0 = api.java.time.format.DateTimeFormatterBuilder.$allocate();
        ((api.java.time.format.DateTimeFormatterBuilder) o0).$init();
        o1 = "--";
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).appendLiteral(o1);
        o1 = api.java.time.temporal.ChronoField.MONTH_OF_YEAR;
        i2 = 2;
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).appendValue(o1, i2);
        i1 = 45;
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).appendLiteral(i1);
        o1 = api.java.time.temporal.ChronoField.DAY_OF_MONTH;
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).appendValue(o1, i2);
        o0 = ((api.java.time.format.DateTimeFormatterBuilder) o0).toFormatter();
        api.com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer.PARSER = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self).$init();
        return;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/MonthDay; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.MonthDayKeyDeserializer.PARSER;
                        arg1 = api.java.time.MonthDay.parse(arg1, o0);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.time.MonthDay.class;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self)._handleDateTimeException(arg2, o1, o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.MonthDay.class);
                    return arg1;
            }
        }
    }
}
