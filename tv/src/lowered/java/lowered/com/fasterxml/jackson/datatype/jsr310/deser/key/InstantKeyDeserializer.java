package lowered.com.fasterxml.jackson.datatype.jsr310.deser.key;

/** com.fasterxml.jackson.datatype.jsr310.deser.key.InstantKeyDeserializer */
public final class InstantKeyDeserializer {
    /** Lcom/fasterxml/jackson/datatype/jsr310/deser/key/InstantKeyDeserializer; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.InstantKeyDeserializer.$allocate();
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.InstantKeyDeserializer) o0).$init();
        api.com.fasterxml.jackson.datatype.jsr310.deser.key.InstantKeyDeserializer.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self).$init();
        return;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.InstantKeyDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/time/Instant; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.time.format.DateTimeFormatter.ISO_INSTANT;
                        o1 = api.com.fasterxml.jackson.datatype.jsr310.deser.key.a.$allocate();
                        ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.a) o1).$init();
                        o0 = ((api.java.time.format.DateTimeFormatter) o0).parse(arg1, o1);
                        o0 = bridge.Runtime.cast(o0, api.java.time.Instant.class);
                    } catch (caught.api.java.time.DateTimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.time.Instant.class;
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self)._handleDateTimeException(arg2, o1, o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.time.Instant.class);
                    return arg1;
            }
        }
    }
}
