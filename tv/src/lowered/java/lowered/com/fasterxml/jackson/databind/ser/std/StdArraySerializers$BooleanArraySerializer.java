package lowered.com.fasterxml.jackson.databind.ser.std;

/** StdArraySerializers.java (com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer) */
public final class StdArraySerializers$BooleanArraySerializer {
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object VALUE_TYPE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.defaultInstance();
        o1 = api.java.lang.Boolean.class;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).uncheckedSimpleType(o1);
        api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer.VALUE_TYPE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = boolean[].class;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/StdArraySerializers$BooleanArraySerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).$init(arg1, arg2, arg3);
        return;
    }

    /** _withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _withResolved(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.BOOLEAN;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitArrayFormat(arg1, arg2, o0);
        return;
    }

    /** getContentSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getContentSerializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer.VALUE_TYPE;
        return o0;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        arg1 = "array";
        iA2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
        arg2 = "boolean";
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg2);
        o0 = "items";
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).set(o0, arg2);
        return arg1;
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, boolean[].class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** hasSingleElement([Z)Z */
    public static int hasSingleElement$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, boolean[].class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;[Z)Z */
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
        arg1 = bridge.Runtime.cast(arg1, boolean[].class);
        ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize([ZLcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._shouldUnwrapSingle(arg3);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1, i0);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, boolean[].class);
        ((api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer) self).serializeContents(arg1, arg2, arg3);
        return;
    }

    /** serializeContents([ZLcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA3) { block = 3; continue; }
                case 2:
                    i1 = ((byte[]) arg1)[i0];
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeBoolean(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
