package lowered.com.fasterxml.jackson.databind.ser.std;

/** NumberSerializers.java (com.fasterxml.jackson.databind.ser.std.NumberSerializers$LongSerializer) */
public final class NumberSerializers$LongSerializer {

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
        o1 = "number";
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$Base) self).$init(arg1, o0, o1);
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        long l0 = 0L;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Long.class);
        l0 = ((api.java.lang.Long) arg1).longValue();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(l0);
        return;
    }
}
