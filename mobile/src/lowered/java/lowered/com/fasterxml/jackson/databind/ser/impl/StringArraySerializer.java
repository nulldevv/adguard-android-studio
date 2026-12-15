package lowered.com.fasterxml.jackson.databind.ser.impl;

/** StringArraySerializer.java (com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) */
public final class StringArraySerializer {
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object VALUE_TYPE;
    /** Lcom/fasterxml/jackson/databind/ser/impl/StringArraySerializer; */
    public static Object instance;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _elementSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.defaultInstance();
        o1 = api.java.lang.String.class;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).uncheckedSimpleType(o1);
        api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.VALUE_TYPE = o0;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) o0).$init();
        api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.instance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.java.lang.String[].class;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).$init(o0);
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self)._elementSerializer = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/StringArraySerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).$init(arg1, arg2, arg4);
        ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self)._elementSerializer = arg3;
        return;
    }

    /** serializeContentsSlow([Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void serializeContentsSlow(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                    block = 5; continue;
                case 4:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).serialize(o2, arg2, arg3);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** _withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _withResolved(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self)._elementSerializer;
        ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) o0).$init(self, arg1, o1, arg2);
        return o0;
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        return self;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes.STRING;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitArrayFormat(arg1, arg2, o0);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    o2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    if (o2 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findContentSerializer(o2);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(o2, o1);
                    block = 5; continue;
                case 4:
                    o1 = o0;
                case 5:
                    o2 = api.java.lang.String[].class;
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatFeature(arg1, arg2, o2, o3);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self)._elementSerializer;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findContextualConvertingSerializer(arg1, arg2, o1);
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = api.java.lang.String.class;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findContentValueSerializer$2(o1, arg2);
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).isDefaultSerializer(o1);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = o1;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self)._elementSerializer;
                    if (o0 != arg1) { block = 15; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle;
                    iA1 = api.java.util.Objects.$equals(o2, arg1);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    return self;
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) arg1).$init(self, arg2, o0, o2);
                    return arg1;
            }
        }
    }

    /** getContentSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getContentSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self)._elementSerializer;
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.VALUE_TYPE;
        return o0;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        arg1 = "array";
        iA2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
        arg2 = "string";
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg2);
        o0 = "items";
        arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).set(o0, arg2);
        return arg1;
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** hasSingleElement([Ljava/lang/String;)Z */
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
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String[].class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;[Ljava/lang/String;)Z */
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
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
        ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize([Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle;
                    o2 = api.java.lang.Boolean.TRUE;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1, i0);
                    ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
        ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self).serializeContents(arg1, arg2, arg3);
        return;
    }

    /** serializeContents([Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self)._elementSerializer;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer) self).serializeContentsSlow(arg1, arg2, arg3, o1);
                    return;
                case 4:
                    iA3 = 0;
                    arg3 = null;
                case 5:
                    if (iA3 >= i0) { block = 10; continue; }
                case 6:
                    o1 = ((Object[]) arg1)[iA3];
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(o1);
                case 9:
                    iA3 = iA3 + 1;
                    block = 5; continue;
                case 10:
                    return;
            }
        }
    }
}
