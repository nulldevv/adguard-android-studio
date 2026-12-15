package lowered.com.fasterxml.jackson.databind.ser.std;

/** NullSerializer.java (com.fasterxml.jackson.databind.ser.std.NullSerializer) */
public final class NullSerializer {
    /** Lcom/fasterxml/jackson/databind/ser/std/NullSerializer; */
    public static Object instance;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.NullSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.NullSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.NullSerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        return;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectNullFormat(arg2);
        return;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = "null";
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1);
        return arg1;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
        return;
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
        return;
    }
}
