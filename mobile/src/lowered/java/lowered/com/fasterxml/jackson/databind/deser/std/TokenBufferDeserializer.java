package lowered.com.fasterxml.jackson.databind.deser.std;

/** TokenBufferDeserializer.java (com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer) */
public final class TokenBufferDeserializer {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(o0);
        return;
    }

    /** createBufferInstance(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/util/TokenBuffer; */
    public static Object createBufferInstance(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
        ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(arg1);
        return o0;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/util/TokenBuffer; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer) self).createBufferInstance(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.Untyped;
        return o0;
    }
}
