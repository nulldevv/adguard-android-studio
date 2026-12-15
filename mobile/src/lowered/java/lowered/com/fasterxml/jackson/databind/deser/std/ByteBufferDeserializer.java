package lowered.com.fasterxml.jackson.databind.deser.std;

/** ByteBufferDeserializer.java (com.fasterxml.jackson.databind.deser.std.ByteBufferDeserializer) */
public final class ByteBufferDeserializer {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.nio.ByteBuffer.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(o0);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ByteBufferDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.nio.ByteBuffer.class);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ByteBufferDeserializer) self).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/nio/ByteBuffer; */
    public static Object deserialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBinaryValue();
        arg1 = api.java.nio.ByteBuffer.wrap(arg1);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer; */
    public static Object deserialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ByteBufferBackedOutputStream.$allocate();
        ((api.com.fasterxml.jackson.databind.util.ByteBufferBackedOutputStream) o0).$init(arg3);
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getBase64Variant();
        ((api.com.fasterxml.jackson.core.JsonParser) arg1).readBinaryValue(arg2, o0);
        ((api.java.io.OutputStream) o0).close();
        return arg3;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Binary;
        return o0;
    }
}
