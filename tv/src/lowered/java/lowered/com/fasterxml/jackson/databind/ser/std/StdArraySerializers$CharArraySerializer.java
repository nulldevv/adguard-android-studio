package lowered.com.fasterxml.jackson.databind.ser.std;

/** StdArraySerializers.java (com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer) */
public final class StdArraySerializers$CharArraySerializer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = char[].class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        return;
    }

    /** _writeArrayContents(Lcom/fasterxml/jackson/core/JsonGenerator;[C)V */
    public static void _writeArrayContents(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = 1;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeString(arg2, i1, i2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.STRING;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitArrayFormat(arg1, arg2, o0);
        return;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        arg1 = "array";
        iA2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
        arg2 = "string";
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg2);
        o1 = "type";
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) o0).put(o1, arg2);
        arg2 = "items";
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).set(arg2, o0);
        return arg1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, char[].class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;[C)Z */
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
        arg1 = bridge.Runtime.cast(arg1, char[].class);
        ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize([CLcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS;
                    iA3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    iA3 = java.lang.reflect.Array.getLength(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1, iA3);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer) self)._writeArrayContents(arg2, arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    block = 3; continue;
                case 2:
                    iA3 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1, i0, iA3);
                case 3:
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, char[].class);
        ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }

    /** serializeWithType([CLcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS;
                    iA3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer) self)._writeArrayContents(arg2, arg1);
                    block = 3; continue;
                case 2:
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, arg3);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1, i1, i0);
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, arg3);
                    return;
            }
        }
    }
}
