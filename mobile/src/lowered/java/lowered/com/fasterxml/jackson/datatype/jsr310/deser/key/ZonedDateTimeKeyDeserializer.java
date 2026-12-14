package lowered.com.fasterxml.jackson.datatype.jsr310.deser.key;

/** com.fasterxml.jackson.datatype.jsr310.deser.key.ZonedDateTimeKeyDeserializer */
public final class ZonedDateTimeKeyDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/key/ZonedDateTimeKeyDeserializer; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.ZonedDateTimeKeyDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.ZonedDateTimeKeyDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.key.ZonedDateTimeKeyDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self).$init();
        return;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.ZonedDateTimeKeyDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/ZonedDateTime; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME;
                        arg1 = api.java.time.ZonedDateTime.parse(arg1, o0);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.time.ZonedDateTime.class;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self)._handleDateTimeException(arg2, o1, o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.ZonedDateTime.class);
                    return arg1;
            }
        }
    }
}
