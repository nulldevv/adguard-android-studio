package lowered.com.fasterxml.jackson.databind.ser.std;

/** ByteArraySerializer.java (com.fasterxml.jackson.databind.ser.std.ByteArraySerializer) */
public final class ByteArraySerializer {
    public static final long serialVersionUID = 1L;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = byte[].class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        return;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectArrayFormat(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.INTEGER;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor) arg1).itemsFormat(arg2);
                case 2:
                    return;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        arg1 = "array";
        iA2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
        arg2 = "byte";
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg2);
        o0 = "items";
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).set(o0, arg2);
        return arg1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, byte[].class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.ByteArraySerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;[B)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, byte[].class);
        ((api.com.fasterxml.jackson.databind.ser.std.ByteArraySerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize([BLcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getConfig();
        arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg3).getBase64Variant();
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeBinary(arg3, arg1, i1, i0);
        return;
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, byte[].class);
        ((api.com.fasterxml.jackson.databind.ser.std.ByteArraySerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }

    /** serializeWithType([BLcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o0);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
        arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getConfig();
        arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg3).getBase64Variant();
        i1 = java.lang.reflect.Array.getLength(arg1);
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeBinary(arg3, arg1, i2, i1);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
        return;
    }
}
