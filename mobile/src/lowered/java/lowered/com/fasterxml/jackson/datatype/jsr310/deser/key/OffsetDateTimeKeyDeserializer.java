package lowered.com.fasterxml.jackson.datatype.jsr310.deser.key;

/** com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetDateTimeKeyDeserializer */
public final class OffsetDateTimeKeyDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/key/OffsetDateTimeKeyDeserializer; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetDateTimeKeyDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetDateTimeKeyDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetDateTimeKeyDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self).$init();
        return;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.OffsetDateTimeKeyDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/OffsetDateTime; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME;
                        arg1 = api.java.time.OffsetDateTime.parse(arg1, o0);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.time.OffsetDateTime.class;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self)._handleDateTimeException(arg2, o1, o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.OffsetDateTime.class);
                    return arg1;
            }
        }
    }
}
