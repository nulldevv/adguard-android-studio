package lowered.com.fasterxml.jackson.databind.ser.std;

/** NumberSerializers.java (com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntegerSerializer) */
public final class NumberSerializers$IntegerSerializer {

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
        o1 = "integer";
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$Base) self).$init(arg1, o0, o1);
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
        iA1 = ((api.java.lang.Integer) arg1).intValue();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(iA1);
        return;
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntegerSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }
}
