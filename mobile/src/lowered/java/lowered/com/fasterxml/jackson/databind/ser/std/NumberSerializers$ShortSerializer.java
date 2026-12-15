package lowered.com.fasterxml.jackson.databind.ser.std;

/** NumberSerializers.java (com.fasterxml.jackson.databind.ser.std.NumberSerializers$ShortSerializer) */
public final class NumberSerializers$ShortSerializer {
    /** Lcom/fasterxml/jackson/databind/ser/std/NumberSerializers$ShortSerializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$ShortSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$ShortSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$ShortSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
        o1 = "number";
        o2 = api.java.lang.Short.class;
        ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$Base) self).$init(o2, o0, o1);
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Short.class);
        iA1 = ((api.java.lang.Short) arg1).shortValue();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber$2(iA1);
        return;
    }
}
