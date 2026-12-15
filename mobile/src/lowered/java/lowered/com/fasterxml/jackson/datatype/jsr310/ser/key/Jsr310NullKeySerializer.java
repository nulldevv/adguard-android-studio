package lowered.com.fasterxml.jackson.datatype.jsr310.ser.key;

/** Jsr310NullKeySerializer.java (com.fasterxml.jackson.datatype.jsr310.ser.key.Jsr310NullKeySerializer) */
public final class Jsr310NullKeySerializer {
    public static final String NULL_KEY = "";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonSerializer) self).$init();
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(arg1);
                    return;
                case 2:
                    arg1 = "Jsr310NullKeySerializer is only for serializing null values.";
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from$2(arg2, arg1);
                    throw (Throwable) arg1;
            }
        }
    }
}
