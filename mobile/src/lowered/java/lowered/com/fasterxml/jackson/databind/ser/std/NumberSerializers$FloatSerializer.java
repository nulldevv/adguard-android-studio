package lowered.com.fasterxml.jackson.databind.ser.std;

/** NumberSerializers.java (com.fasterxml.jackson.databind.ser.std.NumberSerializers$FloatSerializer) */
public final class NumberSerializers$FloatSerializer {
    /** Lcom/fasterxml/jackson/databind/ser/std/NumberSerializers$FloatSerializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$FloatSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$FloatSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$FloatSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT;
        o1 = "number";
        o2 = api.java.lang.Float.class;
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$Base) self).$init(o2, o0, o1);
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
        iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(Float.intBitsToFloat(iA1));
        return;
    }
}
