package lowered.com.fasterxml.jackson.databind.ser.std;

/** AsArraySerializerBase.java (com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) */
public abstract class AsArraySerializerBase {
    /** Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap; */
    public Object _dynamicSerializers;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _elementSerializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _elementType;
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    public boolean _staticTyping;
    /** Ljava/lang/Boolean; */
    public Object _unwrapSingle;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object _valueTypeSerializer;

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serializeContents(Object arg1, Object arg2, Object arg3);

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/AsArraySerializerBase; */
    public abstract Object withResolved$(Object arg1, Object arg2, Object arg3, Object arg4);

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/AsArraySerializerBase;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) arg1)._unwrapSingle;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) o0).$init(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/AsArraySerializerBase;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init$3(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) arg1)._elementType;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType = o0;
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) arg1)._staticTyping;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._staticTyping = iA1;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer = arg3;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer = arg4;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._dynamicSerializers = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle = arg5;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i7 = 0;
        i7 = 0;
        o7 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) o0).$init(o1, o2, i3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(arg1, i0);
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType = arg2;
                    if (arg3 != 0) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isFinal();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._staticTyping = i0;
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer = arg4;
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property = arg5;
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer = arg6;
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._dynamicSerializers = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle = arg7;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i5 = 0, i7 = 0;
        i5 = 0;
        o5 = null;
        i7 = 0;
        o7 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        o4 = arg4;
        o6 = arg5;
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) o0).$init(o1, o2, i3, o4, o5, o6, o7);
        return;
    }

    /** _findAndAddDynamic(Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddSecondarySerializer(arg2, arg3, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._dynamicSerializers = arg3;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).serializer;
                    return arg1;
            }
        }
    }

    /** _findAndAddDynamic(Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddSecondarySerializer$2(arg2, arg3, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._dynamicSerializers = arg3;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).serializer;
                    return arg1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o0).findContentValueSerializer(o1, o2);
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitArrayFormat(arg1, arg2, o0, o1);
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) o0).forProperty(arg2);
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg2 == null) { block = 6; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    o3 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    if (o3 == null) { block = 6; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findContentSerializer(o3);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(o3, o2);
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o3);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o3).getFeature(o1);
                case 9:
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findContextualConvertingSerializer(arg1, arg2, o2);
                    if (o2 != null) { block = 16; continue; }
                case 12:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                    if (o3 == null) { block = 16; continue; }
                case 13:
                    i4 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._staticTyping;
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).isJavaLangObject();
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findContentValueSerializer(o2, arg2);
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
                    if (o2 != arg1) { block = 22; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._property;
                    if (arg2 != arg1) { block = 22; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._valueTypeSerializer;
                    if (arg1 != o0) { block = 22; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
                    iA1 = api.java.util.Objects.$equals(arg1, o1);
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    return self;
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).withResolved(arg2, o0, o2, o1);
                    return arg1;
            }
        }
    }

    /** getContentSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getContentSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementType;
        return o0;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "array";
                    i0 = 1;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg2, i0);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._elementSerializer;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.jsonschema.SchemaAware ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsonschema.SchemaAware.class);
                    o2 = ((api.com.fasterxml.jackson.databind.jsonschema.SchemaAware) o0).getSchema(arg1, o2);
                case 3:
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.com.fasterxml.jackson.databind.jsonschema.JsonSchema.getDefaultSchemaNode();
                case 5:
                    arg1 = "items";
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg2).set(arg1, o2);
                case 6:
                    return arg2;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).hasSingleElement(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o0);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
        ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).serializeContents(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
        return;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/ser/std/AsArraySerializerBase; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self)._unwrapSingle;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase) self).withResolved(arg1, arg2, arg3, o0);
        return arg1;
    }
}
