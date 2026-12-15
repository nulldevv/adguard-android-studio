package lowered.com.fasterxml.jackson.databind.ser.impl;

/** MapEntrySerializer.java (com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) */
public final class MapEntrySerializer {
    /** Ljava/lang/Object; */
    public static Object MARKER_FOR_EMPTY;
    /** Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap; */
    public Object _dynamicValueSerializers;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _entryType;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _keySerializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _keyType;
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    public boolean _suppressNulls;
    /** Ljava/lang/Object; */
    public Object _suppressableValue;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _valueSerializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _valueType;
    public boolean _valueTypeIsStatic;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object _valueTypeSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY;
        api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.MARKER_FOR_EMPTY = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._entryType = arg1;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keyType = arg2;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType = arg3;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueTypeIsStatic = arg4;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueTypeSerializer = arg5;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._property = arg6;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressNulls = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/MapEntrySerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i7 = 0;
        o6 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) arg1)._suppressableValue;
        i7 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) arg1)._suppressNulls;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o0).$init(o1, o2, o3, o4, o5, o6, i7);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/impl/MapEntrySerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Object;Z)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        int iA2 = 0, iA3 = 0;
        arg2 = api.java.util.Map.class;
        iA3 = 0;
        arg3 = null;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(arg2, iA3);
        arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) arg1)._entryType;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._entryType = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) arg1)._keyType;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keyType = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) arg1)._valueType;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) arg1)._valueTypeIsStatic;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueTypeIsStatic = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) arg1)._valueTypeSerializer;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueTypeSerializer = arg2;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keySerializer = arg4;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueSerializer = arg5;
        arg2 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) arg1)._property;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._property = arg1;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue = arg6;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressNulls = arg7;
        return;
    }

    /** _findAndAddDynamic(Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddSecondarySerializer(arg2, arg3, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers = arg3;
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
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddSecondarySerializer$2(arg2, arg3, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers = arg3;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).serializer;
                    return arg1;
            }
        }
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i7 = 0;
        o8 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._property;
        o4 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keySerializer;
        o5 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueSerializer;
        o6 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue;
        i7 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressNulls;
        o0 = o8;
        o1 = self;
        o3 = arg1;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o0).$init(o1, o2, o3, o4, o5, o6, i7);
        return o8;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    i1 = 0;
                    o1 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o2 = o1;
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                case 3:
                    if (o2 == null) { block = 11; continue; }
                case 4:
                    if (o0 == null) { block = 11; continue; }
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findKeySerializer(o2);
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(o2, o3);
                    block = 8; continue;
                case 7:
                    o3 = o1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findContentSerializer(o2);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(o2, o0);
                    block = 12; continue;
                case 10:
                    o0 = o1;
                    block = 12; continue;
                case 11:
                    o0 = o1;
                    o3 = o0;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueSerializer;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findContextualConvertingSerializer(arg1, arg2, o0);
                    if (o0 != null) { block = 18; continue; }
                case 15:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueTypeIsStatic;
                    if (i2 == 0) { block = 18; continue; }
                case 16:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType;
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).isJavaLangObject();
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findContentValueSerializer(o0, arg2);
                case 18:
                    o7 = o0;
                    if (o3 != null) { block = 20; continue; }
                case 19:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keySerializer;
                case 20:
                    if (o3 != null) { block = 23; continue; }
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keyType;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findKeySerializer(o0, arg2);
                case 22:
                    o6 = o0;
                    block = 24; continue;
                case 23:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).handleSecondaryContextualization(o3, arg2);
                    block = 22; continue;
                case 24:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue;
                    i2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressNulls;
                    if (arg2 == null) { block = 45; continue; }
                case 25:
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o3 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).findPropertyInclusion(o3, o1);
                    if (o3 == null) { block = 45; continue; }
                case 26:
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o3).getContentInclusion();
                    o5 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o4 == o5) { block = 45; continue; }
                case 27:
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                    i2 = ((api.java.lang.Enum) o4).ordinal();
                    i0 = ((int[]) o0)[i2];
                    i2 = 1;
                    if (i0 == i2) { block = 42; continue; }
                case 28:
                    i4 = 2;
                    if (i0 == i4) { block = 40; continue; }
                case 29:
                    i4 = 3;
                    if (i0 == i4) { block = 39; continue; }
                case 30:
                    i4 = 4;
                    if (i0 == i4) { block = 36; continue; }
                case 31:
                    iA1 = 5;
                    if (i0 == iA1) { block = 34; continue; }
                case 32:
                    iA1 = 0;
                    arg1 = null;
                case 33:
                    i9 = iA1;
                    o8 = o1;
                    block = 46; continue;
                case 34:
                    o8 = o1;
                case 35:
                    i9 = i2;
                    block = 46; continue;
                case 36:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o3).getContentFilter();
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterInstance(o1, o0);
                    if (o1 != null) { block = 38; continue; }
                case 37:
                    block = 34; continue;
                case 38:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterSuppressNulls(o1);
                    block = 33; continue;
                case 39:
                    o1 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.MARKER_FOR_EMPTY;
                    block = 34; continue;
                case 40:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType;
                    iA1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg1).isReferenceType();
                    if (iA1 == 0) { block = 34; continue; }
                case 41:
                    o1 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.MARKER_FOR_EMPTY;
                    block = 34; continue;
                case 42:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType;
                    o1 = api.com.fasterxml.jackson.databind.util.BeanUtil.getDefaultValue(arg1);
                    if (o1 == null) { block = 34; continue; }
                case 43:
                    arg1 = ((api.java.lang.Object) o1).$getClass();
                    iA1 = ((api.java.lang.Class) arg1).isArray();
                    if (iA1 == 0) { block = 34; continue; }
                case 44:
                    o1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.getArrayComparator(o1);
                    block = 34; continue;
                case 45:
                    o8 = o0;
                    block = 35; continue;
                case 46:
                    o4 = self;
                    o5 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o4).withResolved(o5, o6, o7, o8, i9);
                    return arg1;
            }
        }
    }

    /** getContentSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getContentSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueSerializer;
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType;
        return o0;
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** hasSingleElement(Ljava/util/Map$Entry;)Z */
    public static int hasSingleElement$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/util/Map$Entry;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressNulls;
                    return iA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueSerializer;
                    if (o0 != null) { block = 10; continue; }
                case 5:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o2).serializerFor(o0);
                    if (o2 != null) { block = 9; continue; }
                case 6:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers;
                        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._findAndAddDynamic(o2, o0, arg1);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    return i1;
                case 9:
                    o0 = o2;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue;
                    o2 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.MARKER_FOR_EMPTY;
                    if (o1 != o2) { block = 12; continue; }
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).isEmpty(arg1, arg2);
                    return iA1;
                case 12:
                    iA1 = ((api.java.lang.Object) o1).$equals(arg2);
                    return iA1;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/util/Map$Entry;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartObject(arg1);
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self).serializeDynamic(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndObject();
        return;
    }

    /** serializeDynamic(Ljava/util/Map$Entry;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeDynamic(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueTypeSerializer;
                    o1 = ((api.java.util.Map$Entry) arg1).getKey();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keyType;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._property;
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findNullKeySerializer(o2, o3);
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keySerializer;
                case 3:
                    o3 = ((api.java.util.Map$Entry) arg1).getValue();
                    if (o3 != null) { block = 7; continue; }
                case 4:
                    i4 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressNulls;
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getDefaultNullValueSerializer();
                    block = 19; continue;
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueSerializer;
                    if (o4 != null) { block = 13; continue; }
                case 8:
                    o4 = ((api.java.lang.Object) o3).$getClass();
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers;
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o5).serializerFor(o4);
                    if (o5 != null) { block = 12; continue; }
                case 9:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType;
                    i5 = ((api.com.fasterxml.jackson.databind.JavaType) o5).hasGenericTypes();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers;
                    o6 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueType;
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).constructSpecializedType(o6, o4);
                    o4 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._findAndAddDynamic$2(o5, o4, arg3);
                    block = 13; continue;
                case 11:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._dynamicValueSerializers;
                    o4 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._findAndAddDynamic(o5, o4, arg3);
                    block = 13; continue;
                case 12:
                    o4 = o5;
                case 13:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue;
                    if (o5 == null) { block = 19; continue; }
                case 14:
                    o6 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.MARKER_FOR_EMPTY;
                    if (o5 != o6) { block = 17; continue; }
                case 15:
                    i5 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).isEmpty(arg3, o3);
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue;
                    i5 = ((api.java.lang.Object) o5).$equals(o3);
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    return;
                case 19:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o2).serialize(o1, arg2, arg3);
                    if (o0 != null) { block = 22; continue; }
                case 20:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).serialize(o3, arg2, arg3);
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        arg2 = caughtError;
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 22:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).serializeWithType(o3, arg2, arg3, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 23:
                    block = 25; continue;
                case 24:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg2, arg1, o0);
                case 25:
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }

    /** serializeWithType(Ljava/util/Map$Entry;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o0);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self).serializeDynamic(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
        return;
    }

    /** withContentInclusion(Ljava/lang/Object;Z)Lcom/fasterxml/jackson/databind/ser/impl/MapEntrySerializer; */
    public static Object withContentInclusion(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressableValue;
                    if (o0 != arg1) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._suppressNulls;
                    if (i0 != arg2) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._property;
                    o4 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueTypeSerializer;
                    o5 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._keySerializer;
                    o6 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueSerializer;
                    o1 = o0;
                    o2 = self;
                    o7 = arg1;
                    i8 = arg2;
                    ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o1).$init(o2, o3, o4, o5, o6, o7, i8);
                    return o0;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Object;Z)Lcom/fasterxml/jackson/databind/ser/impl/MapEntrySerializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i7 = 0;
        o8 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.$allocate();
        o3 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) self)._valueTypeSerializer;
        o0 = o8;
        o1 = self;
        o2 = arg1;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        i7 = arg5;
        ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o0).$init(o1, o2, o3, o4, o5, o6, i7);
        return o8;
    }
}
