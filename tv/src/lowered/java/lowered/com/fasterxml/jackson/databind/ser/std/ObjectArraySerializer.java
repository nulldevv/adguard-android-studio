package lowered.com.fasterxml.jackson.databind.ser.std;

/** ObjectArraySerializer.java (com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) */
public final class ObjectArraySerializer {
    /** Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap; */
    public Object _dynamicSerializers;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _elementSerializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _elementType;
    public boolean _staticTyping;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object _valueTypeSerializer;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object[].class;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).$init(o0);
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._staticTyping = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer = arg3;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._dynamicSerializers = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer = arg4;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/ObjectArraySerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).$init(arg1, arg2, arg5);
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) arg1)._elementType;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer = arg3;
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) arg1)._staticTyping;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._staticTyping = iA1;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._dynamicSerializers = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer = arg4;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/ObjectArraySerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self).$init$2(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) arg1)._elementType;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType = o0;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) arg1)._staticTyping;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._staticTyping = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) arg1)._dynamicSerializers;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._dynamicSerializers = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) arg1)._elementSerializer;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer = arg1;
        return;
    }

    /** _findAndAddDynamic(Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddSecondarySerializer(arg2, arg3, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._dynamicSerializers = arg3;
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
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddSecondarySerializer$2(arg2, arg3, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._dynamicSerializers = arg3;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).serializer;
                    return arg1;
            }
        }
    }

    /** _withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _withResolved(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer.$allocate();
        o3 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer;
        o4 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer;
        o0 = o6;
        o1 = self;
        o2 = arg1;
        o5 = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType;
        i2 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._staticTyping;
        o3 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer;
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) o0).$init(o1, i2, arg1, o3);
        return o0;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectArrayFormat(arg2);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findContentValueSerializer(o0, o1);
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor) arg2).itemsFormat(o1, o0);
                case 4:
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) o0).forProperty(arg2);
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg2 == null) { block = 6; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).findContentSerializer(o2);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(o2, o3);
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
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findContextualConvertingSerializer(arg1, arg2, o2);
                    if (o2 != null) { block = 16; continue; }
                case 12:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType;
                    if (o3 == null) { block = 16; continue; }
                case 13:
                    i4 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._staticTyping;
                    if (i4 == 0) { block = 16; continue; }
                case 14:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).isJavaLangObject();
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType;
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findContentValueSerializer(o2, arg2);
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).withResolved(arg2, o0, o2, o1);
                    return arg1;
            }
        }
    }

    /** getContentSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getContentSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer;
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType;
        return o0;
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** hasSingleElement([Ljava/lang/Object;)Z */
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
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Object[].class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;[Ljava/lang/Object;)Z */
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
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize([Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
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
                    ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).serializeContents(arg1, arg2, arg3);
                    return;
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartArray(arg1, i0);
                    ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).serializeContents(arg1, arg2, arg3);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndArray();
                    return;
            }
        }
    }

    /** serializeContents(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
        ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).serializeContents(arg1, arg2, arg3);
        return;
    }

    /** serializeContents([Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeContents$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).serializeContentsUsing(arg1, arg2, arg3, o1);
                    return;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self).serializeTypedContents(arg1, arg2, arg3);
                    return;
                case 6:
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 7:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._dynamicSerializers;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        if (i1 >= i0) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        o2 = ((Object[]) arg1)[i1];
                        if (o2 != null) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                        block = 17; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o4 = ((api.java.lang.Object) o2).$getClass();
                        o5 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o3).serializerFor(o4);
                        if (o5 != null) { block = 16; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType;
                        i5 = ((api.com.fasterxml.jackson.databind.JavaType) o5).hasGenericTypes();
                        if (i5 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementType;
                        o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).constructSpecializedType(o5, o4);
                        o5 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._findAndAddDynamic(o3, o4, arg3);
                        block = 16; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 15:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._findAndAddDynamic$2(o3, o4, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o5).serialize(o2, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    i1 = i1 + 1;
                    block = 8; continue;
                case 18:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg1, o2, i1);
                case 19:
                    return;
            }
        }
    }

    /** serializeContentsUsing([Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void serializeContentsUsing(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i2 >= i0) { block = 10; continue; }
                case 2:
                    try {
                        o3 = ((Object[]) arg1)[i2];
                        if (o3 != null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        if (o1 != null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).serialize(o3, arg2, arg3);
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).serializeWithType(o3, arg2, arg3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg1, o3, i2);
                case 10:
                    return;
            }
        }
    }

    /** serializeTypedContents([Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeTypedContents(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 1:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._dynamicSerializers;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        if (i2 >= i0) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((Object[]) arg1)[i2];
                        if (o3 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.java.lang.Object) o3).$getClass();
                        o6 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o4).serializerFor(o5);
                        if (o6 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._findAndAddDynamic$2(o4, o5, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o6).serializeWithType(o3, arg2, arg3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 10:
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg1, o3, i2);
                case 11:
                    return;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ser/std/ObjectArraySerializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._property;
                    if (o0 != arg1) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._elementSerializer;
                    if (arg3 != o0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) self)._valueTypeSerializer;
                    if (o0 != arg2) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ArraySerializerBase) self)._unwrapSingle;
                    i0 = api.java.util.Objects.$equals(o0, arg4);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }
}
