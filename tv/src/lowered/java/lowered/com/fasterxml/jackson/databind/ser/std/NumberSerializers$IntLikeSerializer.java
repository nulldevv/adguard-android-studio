package lowered.com.fasterxml.jackson.databind.ser.std;

/** NumberSerializers.java (com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntLikeSerializer) */
public final class NumberSerializers$IntLikeSerializer {
    /** Lcom/fasterxml/jackson/databind/ser/std/NumberSerializers$IntLikeSerializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntLikeSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntLikeSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntLikeSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
        o1 = "integer";
        o2 = api.java.lang.Number.class;
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$Base) self).$init(o2, o0, o1);
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(iA1);
        return;
    }
}
