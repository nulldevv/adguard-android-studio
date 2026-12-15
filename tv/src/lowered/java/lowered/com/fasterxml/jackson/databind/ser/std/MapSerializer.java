package lowered.com.fasterxml.jackson.databind.ser.std;

/** MapSerializer.java (com.fasterxml.jackson.databind.ser.std.MapSerializer) */
public final class MapSerializer {
    /** Ljava/lang/Object; */
    public static Object MARKER_FOR_EMPTY;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object UNSPECIFIED_TYPE;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap; */
    public Object _dynamicValueSerializers;
    /** Ljava/lang/Object; */
    public Object _filterId;
    /** Ljava/util/Set; */
    public Object _ignoredEntries;
    /** Ljava/util/Set; */
    public Object _includedEntries;
    /** Lcom/fasterxml/jackson/databind/util/IgnorePropertiesUtil$Checker; */
    public Object _inclusionChecker;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _keySerializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _keyType;
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    public boolean _sortKeys;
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
        o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
        api.com.fasterxml.jackson.databind.ser.std.MapSerializer.UNSPECIFIED_TYPE = o0;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY;
        api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/MapSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/MapSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Map.class;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(o0, i1);
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.Set) arg5).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA5 = 0;
                    arg5 = null;
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ignoredEntries = arg5;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._includedEntries = arg6;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._keyType;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueType;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType = o0;
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueTypeIsStatic;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeIsStatic = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueTypeSerializer;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer = o0;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer = arg3;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer = arg4;
                    arg3 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers = arg3;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._filterId;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._filterId = arg2;
                    iA2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._sortKeys;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._sortKeys = iA2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._suppressableValue;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue = arg2;
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._suppressNulls;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls = iA1;
                    arg1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.buildCheckerIfNeeded(arg5, arg6);
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/MapSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Ljava/lang/Object;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/MapSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Ljava/lang/Object;Z)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = api.java.util.Map.class;
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(o0, i1);
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._ignoredEntries;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ignoredEntries = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._includedEntries;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._includedEntries = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._keyType;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueType;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType = o0;
        i0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueTypeIsStatic;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeIsStatic = i0;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._keySerializer;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueSerializer;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._dynamicValueSerializers;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._property;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._filterId;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._filterId = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._sortKeys;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._sortKeys = iA2;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue = arg3;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls = arg4;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._inclusionChecker;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/MapSerializer;Ljava/lang/Object;Z)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = api.java.util.Map.class;
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(o0, i1);
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._ignoredEntries;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ignoredEntries = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._includedEntries;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._includedEntries = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._keyType;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueType;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType = o0;
        i0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueTypeIsStatic;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeIsStatic = i0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueTypeSerializer;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._keySerializer;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._valueSerializer;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer = o0;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._property;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property = o0;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._filterId = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._sortKeys = arg3;
        arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._suppressableValue;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._suppressNulls;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls = iA2;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1)._inclusionChecker;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker = arg1;
        return;
    }

    /** <init>(Ljava/util/Set;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i5 = 0;
        i2 = 0;
        o2 = null;
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        i5 = arg4;
        o6 = arg5;
        o7 = arg6;
        o8 = arg7;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).$init(o1, o2, o3, o4, i5, o6, o7, o8);
        return;
    }

    /** <init>(Ljava/util/Set;Ljava/util/Set;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Map.class;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.ser.ContainerSerializer) self).$init(o0, i1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.java.util.Set) arg1).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    arg1 = o0;
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ignoredEntries = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._includedEntries = arg2;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType = arg3;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType = arg4;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeIsStatic = arg5;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer = arg6;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer = arg7;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer = arg8;
                    arg3 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers = arg3;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property = o0;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._filterId = o0;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._sortKeys = i1;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue = o0;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls = i1;
                    arg1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.buildCheckerIfNeeded(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker = arg1;
                    return;
            }
        }
    }

    /** _findSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o0).serializerFor(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasGenericTypes();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
                    arg2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).constructSpecializedType(o1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findAndAddDynamic(o0, arg2, arg1);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findAndAddDynamic$2(o0, arg2, arg1);
                    return arg1;
            }
        }
    }

    /** construct(Ljava/util/Set;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object construct(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0;
        i1 = 0;
        o1 = null;
        o0 = arg1;
        o2 = arg2;
        i3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        arg1 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.construct(o0, o1, o2, i3, o4, o5, o6, o7);
        return arg1;
    }

    /** construct(Ljava/util/Set;Ljava/util/Set;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    o1 = arg8;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.UNSPECIFIED_TYPE;
                    o6 = o0;
                    o7 = o6;
                    block = 6; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getKeyType();
                    o3 = api.java.util.Properties.class;
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).hasRawClass(o3);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                case 4:
                    o7 = o0;
                    o6 = o2;
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getContentType();
                    block = 4; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    if (arg4 != 0) { block = 11; continue; }
                case 7:
                    if (o7 == null) { block = 10; continue; }
                case 8:
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o7).isFinal();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                case 10:
                    i8 = i0;
                    block = 14; continue;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getRawClass();
                    o3 = api.java.lang.Object.class;
                    if (o2 != o3) { block = 13; continue; }
                case 12:
                    block = 10; continue;
                case 13:
                    i8 = arg4;
                case 14:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.$allocate();
                    o3 = o0;
                    o4 = arg1;
                    o5 = arg2;
                    o9 = arg5;
                    o10 = arg6;
                    o11 = arg7;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o3).$init(o4, o5, o6, o7, i8, o9, o10, o11);
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).withFilterId(o1);
                case 16:
                    return o0;
            }
        }
    }

    /** construct([Ljava/lang/String;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object construct$3(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.arrayToSet(arg1);
        o1 = arg2;
        i2 = arg3;
        o3 = arg4;
        o4 = arg5;
        o5 = arg6;
        o6 = arg7;
        arg1 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.construct(o0, o1, i2, o3, o4, o5, o6);
        return arg1;
    }

    /** _ensureOverride()V */
    public static void _ensureOverride(Object self) throws Throwable {
        Object o0 = null;
        o0 = "N/A";
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ensureOverride(o0);
        return;
    }

    /** _ensureOverride(Ljava/lang/String;)V */
    public static void _ensureOverride$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.class;
        api.com.fasterxml.jackson.databind.util.ClassUtil.verifyMustOverride(o0, self, arg1);
        return;
    }

    /** _findAndAddDynamic(Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddSecondarySerializer(arg2, arg3, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers = arg3;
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
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddSecondarySerializer$2(arg2, arg3, o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers = arg3;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).serializer;
                    return arg1;
            }
        }
    }

    /** _hasNullKey(Ljava/util/Map;)Z */
    public static int _hasNullKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.HashMap ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    iA1 = ((api.java.util.Map) arg1).containsKey(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** _orderEntries(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)Ljava/util/Map; */
    public static Object _orderEntries(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.util.SortedMap ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._hasNullKey(arg1);
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._writeNullKeyedEntry(arg2, arg3, o1);
                    block = 4; continue;
                case 7:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.TreeMap) o0).put(o2, o1);
                    block = 4; continue;
                case 8:
                    return o0;
                case 9:
                    arg2 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) arg2).$init(arg1);
                    return arg2;
            }
        }
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object _withValueTypeSerializer(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._withValueTypeSerializer(arg1);
        return arg1;
    }

    /** _withValueTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object _withValueTypeSerializer$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = "_withValueTypeSerializer";
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ensureOverride(o0);
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue;
                    i2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).$init(self, arg1, o1, i2);
                    return o0;
            }
        }
    }

    /** _writeNullKeyedEntry(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)V */
    public static void _writeNullKeyedEntry(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).findNullKeySerializer(o0, o1);
                    if (arg3 != null) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).getDefaultNullValueSerializer();
                    block = 12; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findSerializer(arg2, arg3);
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue;
                    o3 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    if (o2 != o3) { block = 9; continue; }
                case 7:
                    i2 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).isEmpty(arg2, arg3);
                    if (i2 == 0) { block = 12; continue; }
                case 8:
                    return;
                case 9:
                    if (o2 == null) { block = 12; continue; }
                case 10:
                    i2 = ((api.java.lang.Object) o2).$equals(arg3);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    i2 = 0;
                    o2 = null;
                case 13:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(o2, arg1, arg2);
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(arg3, arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = caughtError;
                    o0 = "";
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg2, arg1, arg3, o0);
                case 16:
                    return;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectMapFormat(arg2);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonMapFormatVisitor) arg2).keyFormat(o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._dynamicValueSerializers;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findAndAddDynamic(o0, o1, arg1);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonMapFormatVisitor) arg2).valueFormat(o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i11 = 0, i12 = 0, iA1 = 0;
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
                    i3 = api.com.fasterxml.jackson.databind.ser.std.StdSerializer._neitherNull(o2, o0);
                    if (i3 == 0) { block = 10; continue; }
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findKeySerializer(o2);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(o2, o3);
                    block = 7; continue;
                case 6:
                    o3 = o1;
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findContentSerializer(o2);
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(o2, o4);
                    block = 11; continue;
                case 9:
                    o4 = o1;
                    block = 11; continue;
                case 10:
                    o3 = o1;
                    o4 = o3;
                case 11:
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                case 13:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findContextualConvertingSerializer(arg1, arg2, o4);
                    if (o4 != null) { block = 17; continue; }
                case 14:
                    i5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeIsStatic;
                    if (i5 == 0) { block = 17; continue; }
                case 15:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
                    i5 = ((api.com.fasterxml.jackson.databind.JavaType) o5).isJavaLangObject();
                    if (i5 != 0) { block = 17; continue; }
                case 16:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findContentValueSerializer(o4, arg2);
                case 17:
                    o8 = o4;
                    if (o3 != null) { block = 19; continue; }
                case 18:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
                case 19:
                    if (o3 != null) { block = 22; continue; }
                case 20:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findKeySerializer(o3, arg2);
                case 21:
                    o7 = o3;
                    block = 23; continue;
                case 22:
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).handleSecondaryContextualization(o3, arg2);
                    block = 21; continue;
                case 23:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ignoredEntries;
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._includedEntries;
                    i5 = api.com.fasterxml.jackson.databind.ser.std.StdSerializer._neitherNull(o2, o0);
                    i12 = 0;
                    o12 = null;
                    if (i5 == 0) { block = 39; continue; }
                case 24:
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o6 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyIgnoralByName(o5, o2);
                    o6 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o6).findIgnoredForSerialization();
                    i9 = api.com.fasterxml.jackson.databind.ser.std.StdSerializer._nonEmpty(o6);
                    if (i9 == 0) { block = 31; continue; }
                case 25:
                    if (o3 != null) { block = 27; continue; }
                case 26:
                    o3 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o3).$init();
                    block = 28; continue;
                case 27:
                    o9 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o9).$init(o3);
                    o3 = o9;
                case 28:
                    o6 = ((api.java.util.Set) o6).iterator();
                case 29:
                    i9 = ((api.java.util.Iterator) o6).hasNext();
                    if (i9 == 0) { block = 31; continue; }
                case 30:
                    o9 = ((api.java.util.Iterator) o6).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    ((api.java.util.Set) o3).add(o9);
                    block = 29; continue;
                case 31:
                    o5 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyInclusionByName(o5, o2);
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o5).getIncluded();
                    if (o5 == null) { block = 38; continue; }
                case 32:
                    if (o4 != null) { block = 34; continue; }
                case 33:
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init();
                    block = 35; continue;
                case 34:
                    o6 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o6).$init(o4);
                    o4 = o6;
                case 35:
                    o5 = ((api.java.util.Set) o5).iterator();
                case 36:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 38; continue; }
                case 37:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    ((api.java.util.Set) o4).add(o6);
                    block = 36; continue;
                case 38:
                    o5 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializationSortAlphabetically(o2);
                    o6 = api.java.lang.Boolean.TRUE;
                    i5 = ((api.java.lang.Boolean) o6).$equals(o5);
                    o9 = o3;
                    o10 = o4;
                    block = 40; continue;
                case 39:
                    o9 = o3;
                    o10 = o4;
                    i5 = i12;
                case 40:
                    o3 = api.java.util.Map.class;
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o3);
                    if (o4 == null) { block = 43; continue; }
                case 41:
                    o6 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.WRITE_SORTED_MAP_ENTRIES;
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o4).getFeature(o6);
                    if (o4 == null) { block = 43; continue; }
                case 42:
                    i4 = ((api.java.lang.Boolean) o4).booleanValue();
                    i11 = i4;
                    block = 44; continue;
                case 43:
                    i11 = i5;
                case 44:
                    o5 = self;
                    o6 = arg2;
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o5).withResolved(o6, o7, o8, o9, o10, i11);
                    if (o2 == null) { block = 47; continue; }
                case 45:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findFilterId(o2);
                    if (o0 == null) { block = 47; continue; }
                case 46:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o4).withFilterId(o0);
                case 47:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findIncludeOverrides(arg1, arg2, o3);
                    if (arg2 == null) { block = 66; continue; }
                case 48:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).getContentInclusion();
                    o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o0 == o2) { block = 66; continue; }
                case 49:
                    o2 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    i2 = 1;
                    if (i0 == i2) { block = 62; continue; }
                case 50:
                    i3 = 2;
                    if (i0 == i3) { block = 60; continue; }
                case 51:
                    i3 = 3;
                    if (i0 == i3) { block = 59; continue; }
                case 52:
                    i3 = 4;
                    if (i0 == i3) { block = 56; continue; }
                case 53:
                    iA1 = 5;
                    if (i0 == iA1) { block = 55; continue; }
                case 54:
                    block = 65; continue;
                case 55:
                    i12 = i2;
                    block = 65; continue;
                case 56:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).getContentFilter();
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterInstance(o1, arg2);
                    if (o1 != null) { block = 58; continue; }
                case 57:
                    block = 55; continue;
                case 58:
                    i12 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterSuppressNulls(o1);
                    block = 65; continue;
                case 59:
                    o1 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    block = 55; continue;
                case 60:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
                    iA1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg1).isReferenceType();
                    if (iA1 == 0) { block = 55; continue; }
                case 61:
                    o1 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    block = 55; continue;
                case 62:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
                    o1 = api.com.fasterxml.jackson.databind.util.BeanUtil.getDefaultValue(arg1);
                    if (o1 == null) { block = 55; continue; }
                case 63:
                    arg1 = ((api.java.lang.Object) o1).$getClass();
                    iA1 = ((api.java.lang.Class) arg1).isArray();
                    if (iA1 == 0) { block = 55; continue; }
                case 64:
                    o1 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.getArrayComparator(o1);
                    block = 55; continue;
                case 65:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o4).withContentInclusion(o1, i12);
                case 66:
                    return o4;
            }
        }
    }

    /** getContentSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getContentSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
        return o0;
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueType;
        return o0;
    }

    /** getKeySerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getKeySerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
        return o0;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg1 = "object";
        iA2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
        return arg1;
    }

    /** hasSingleElement(Ljava/lang/Object;)Z */
    public static int hasSingleElement(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).hasSingleElement(arg1);
        return iA1;
    }

    /** hasSingleElement(Ljava/util/Map;)Z */
    public static int hasSingleElement$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.Map) arg1).size();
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
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).isEmpty(arg1, arg2);
        return iA1;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/util/Map;)Z */
    public static int isEmpty$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg2).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    i3 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                    o4 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    if (o4 != o0) { block = 7; continue; }
                case 6:
                    i4 = i1;
                    block = 8; continue;
                case 7:
                    i4 = i2;
                case 8:
                    if (o3 == null) { block = 22; continue; }
                case 9:
                    o5 = ((api.java.util.Map) arg2).values();
                    o5 = ((api.java.util.Collection) o5).iterator();
                case 10:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 21; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o5).next();
                    if (o6 != null) { block = 15; continue; }
                case 12:
                    i6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 10; continue;
                case 14:
                    return i2;
                case 15:
                    if (i4 == 0) { block = 18; continue; }
                case 16:
                    i6 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o3).isEmpty(arg1, o6);
                    if (i6 != 0) { block = 10; continue; }
                case 17:
                    return i2;
                case 18:
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    i6 = ((api.java.lang.Object) o0).$equals(arg2);
                    if (i6 != 0) { block = 10; continue; }
                case 20:
                    return i2;
                case 21:
                    return i1;
                case 22:
                    o3 = ((api.java.util.Map) arg2).values();
                    o3 = ((api.java.util.Collection) o3).iterator();
                case 23:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 35; continue; }
                case 24:
                    o5 = ((api.java.util.Iterator) o3).next();
                    if (o5 != null) { block = 28; continue; }
                case 25:
                    i5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i5 == 0) { block = 27; continue; }
                case 26:
                    block = 23; continue;
                case 27:
                    return i2;
                case 28:
                    try {
                        o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findSerializer(arg1, o5);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 34; continue;
                    }
                case 29:
                    if (i4 == 0) { block = 32; continue; }
                case 30:
                    i5 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o6).isEmpty(arg1, o5);
                    if (i5 != 0) { block = 23; continue; }
                case 31:
                    return i2;
                case 32:
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    i5 = ((api.java.lang.Object) o0).$equals(arg2);
                    if (i5 != 0) { block = 23; continue; }
                case 34:
                    return i2;
                case 35:
                    return i1;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeStartObject(arg1);
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serializeWithoutTypeInfo(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeEndObject();
        return;
    }

    /** serializeFields(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeFields(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serializeTypedFields(arg1, arg2, arg3, o1);
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
                case 3:
                    try {
                        o2 = ((api.java.util.Map) arg1).entrySet();
                        o2 = ((api.java.util.Set) o2).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 4:
                    o3 = o1;
                case 5:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                        o5 = ((api.java.util.Map$Entry) o4).getValue();
                        o3 = ((api.java.util.Map$Entry) o4).getKey();
                        if (o3 != null) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                        o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                        o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findNullKeySerializer(o4, o6);
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).serialize(o1, arg2, arg3);
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg2 = caughtError;
                        o1 = o3;
                        block = 20; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker;
                        if (o4 == null) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i4 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o4).shouldIgnore(o3);
                        if (i4 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(o3, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        if (o5 != null) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                        if (o4 != null) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findSerializer(arg3, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).serialize(o5, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    block = 5; continue;
                case 19:
                    arg2 = caughtError;
                case 20:
                    o0 = api.java.lang.String.valueOf(o1);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, arg2, arg1, o0);
                case 21:
                    return;
            }
        }
    }

    /** serializeFieldsUsing(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void serializeFieldsUsing(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
                    o2 = ((api.java.util.Map) arg1).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker;
                    if (o5 == null) { block = 5; continue; }
                case 3:
                    i5 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o5).shouldIgnore(o4);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findNullKeySerializer(o5, o6);
                    i6 = 0;
                    o6 = null;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o5).serialize(o6, arg2, arg3);
                    block = 8; continue;
                case 7:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(o4, arg2, arg3);
                case 8:
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                    block = 1; continue;
                case 10:
                    if (o1 != null) { block = 13; continue; }
                case 11:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).serialize(o3, arg2, arg3);
                        block = 1; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o3 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).serializeWithType(o3, arg2, arg3, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    block = 1; continue;
                case 15:
                    o4 = api.java.lang.String.valueOf(o4);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, o3, arg1, o4);
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** serializeFilteredAnyProperties(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Ljava/util/Map;Lcom/fasterxml/jackson/databind/ser/PropertyFilter;Ljava/lang/Object;)V */
    public static void serializeFilteredAnyProperties(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapProperty.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) o0).$init(o1, o2);
                    o1 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    if (o1 != arg6) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = ((api.java.util.Map) arg4).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 27; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker;
                    if (o5 == null) { block = 8; continue; }
                case 6:
                    i5 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o5).shouldIgnore(o4);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findNullKeySerializer(o5, o6);
                    block = 11; continue;
                case 10:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
                case 11:
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    if (o3 != null) { block = 15; continue; }
                case 12:
                    i6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 4; continue;
                case 14:
                    o6 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getDefaultNullValueSerializer();
                    block = 23; continue;
                case 15:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                    if (o6 != null) { block = 17; continue; }
                case 16:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findSerializer(arg1, o3);
                case 17:
                    if (i1 == 0) { block = 20; continue; }
                case 18:
                    i7 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o6).isEmpty(arg1, o3);
                    if (i7 == 0) { block = 23; continue; }
                case 19:
                    block = 4; continue;
                case 20:
                    if (arg6 == null) { block = 23; continue; }
                case 21:
                    i7 = ((api.java.lang.Object) arg6).$equals(o3);
                    if (i7 == 0) { block = 23; continue; }
                case 22:
                    block = 4; continue;
                case 23:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) o0).reset(o4, o3, o5, o6);
                case 24:
                    try {
                        ((api.com.fasterxml.jackson.databind.ser.PropertyFilter) arg5).serializeAsField(arg3, arg2, arg1, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 4; continue;
                case 26:
                    o3 = caughtError;
                    o4 = api.java.lang.String.valueOf(o4);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg1, o3, arg4, o4);
                    block = 4; continue;
                case 27:
                    return;
            }
        }
    }

    /** serializeFilteredFields(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/ser/PropertyFilter;Ljava/lang/Object;)V */
    public static void serializeFilteredFields(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapProperty.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) o0).$init(o1, o2);
                    o1 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    if (o1 != arg5) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = ((api.java.util.Map) arg1).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 27; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker;
                    if (o5 == null) { block = 8; continue; }
                case 6:
                    i5 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o5).shouldIgnore(o4);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findNullKeySerializer(o5, o6);
                    block = 11; continue;
                case 10:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
                case 11:
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    if (o3 != null) { block = 15; continue; }
                case 12:
                    i6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 4; continue;
                case 14:
                    o6 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getDefaultNullValueSerializer();
                    block = 23; continue;
                case 15:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                    if (o6 != null) { block = 17; continue; }
                case 16:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findSerializer(arg3, o3);
                case 17:
                    if (i1 == 0) { block = 20; continue; }
                case 18:
                    i7 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o6).isEmpty(arg3, o3);
                    if (i7 == 0) { block = 23; continue; }
                case 19:
                    block = 4; continue;
                case 20:
                    if (arg5 == null) { block = 23; continue; }
                case 21:
                    i7 = ((api.java.lang.Object) arg5).$equals(o3);
                    if (i7 == 0) { block = 23; continue; }
                case 22:
                    block = 4; continue;
                case 23:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapProperty) o0).reset(o4, o3, o5, o6);
                case 24:
                    try {
                        ((api.com.fasterxml.jackson.databind.ser.PropertyFilter) arg4).serializeAsField(arg1, arg2, arg3, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 4; continue;
                case 26:
                    o3 = caughtError;
                    o4 = api.java.lang.String.valueOf(o4);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, o3, arg1, o4);
                    block = 4; continue;
                case 27:
                    return;
            }
        }
    }

    /** serializeOptionalFields(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)V */
    public static void serializeOptionalFields(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serializeTypedFields(arg1, arg2, arg3, arg4);
                    return;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    if (o0 != arg4) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.java.util.Map) arg1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 28; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findNullKeySerializer(o4, o5);
                    block = 13; continue;
                case 9:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker;
                    if (o4 == null) { block = 12; continue; }
                case 10:
                    i4 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o4).shouldIgnore(o3);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    block = 6; continue;
                case 12:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
                case 13:
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    if (o2 != null) { block = 17; continue; }
                case 14:
                    i5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    block = 6; continue;
                case 16:
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getDefaultNullValueSerializer();
                    block = 25; continue;
                case 17:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                    if (o5 != null) { block = 19; continue; }
                case 18:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findSerializer(arg3, o2);
                case 19:
                    if (i0 == 0) { block = 22; continue; }
                case 20:
                    i6 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o5).isEmpty(arg3, o2);
                    if (i6 == 0) { block = 25; continue; }
                case 21:
                    block = 6; continue;
                case 22:
                    if (arg4 == null) { block = 25; continue; }
                case 23:
                    i6 = ((api.java.lang.Object) arg4).$equals(o2);
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    block = 6; continue;
                case 25:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).serialize(o3, arg2, arg3);
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o5).serialize(o2, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 26:
                    block = 6; continue;
                case 27:
                    o2 = caughtError;
                    o3 = api.java.lang.String.valueOf(o3);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, o2, arg1, o3);
                    block = 6; continue;
                case 28:
                    return;
            }
        }
    }

    /** serializeTypedFields(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)V */
    public static void serializeTypedFields(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    if (o0 != arg4) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.java.util.Map) arg1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 27; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keyType;
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._property;
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).findNullKeySerializer(o4, o5);
                    block = 11; continue;
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._inclusionChecker;
                    if (o4 == null) { block = 10; continue; }
                case 8:
                    i4 = ((api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil$Checker) o4).shouldIgnore(o3);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    block = 4; continue;
                case 10:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._keySerializer;
                case 11:
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    if (o2 != null) { block = 15; continue; }
                case 12:
                    i5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    block = 4; continue;
                case 14:
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).getDefaultNullValueSerializer();
                    block = 23; continue;
                case 15:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                    if (o5 != null) { block = 17; continue; }
                case 16:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._findSerializer(arg3, o2);
                case 17:
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    i6 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o5).isEmpty(arg3, o2);
                    if (i6 == 0) { block = 23; continue; }
                case 19:
                    block = 4; continue;
                case 20:
                    if (arg4 == null) { block = 23; continue; }
                case 21:
                    i6 = ((api.java.lang.Object) arg4).$equals(o2);
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    block = 4; continue;
                case 23:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o4).serialize(o3, arg2, arg3);
                case 24:
                    try {
                        o4 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o5).serializeWithType(o2, arg2, arg3, o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 4; continue;
                case 26:
                    o2 = caughtError;
                    o3 = api.java.lang.String.valueOf(o3);
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, o2, arg1, o3);
                    block = 4; continue;
                case 27:
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }

    /** serializeWithType(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).setCurrentValue(arg1);
        o0 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o0);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serializeWithoutTypeInfo(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
        return;
    }

    /** serializeWithoutTypeInfo(Ljava/util/Map;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeWithoutTypeInfo(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg1).isEmpty();
                    if (i0 != 0) { block = 16; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._sortKeys;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = arg1;
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._orderEntries(arg1, arg2, arg3);
                    block = 4; continue;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._filterId;
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findPropertyFilter(arg3, arg1, o1);
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue;
                    o0 = self;
                    o2 = arg2;
                    o3 = arg3;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).serializeFilteredFields(o1, o2, o3, o4, o5);
                    block = 16; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue;
                    if (arg1 != null) { block = 15; continue; }
                case 10:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueSerializer;
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serializeFieldsUsing(o1, arg2, arg3, arg1);
                    block = 16; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serializeFields(o1, arg2, arg3);
                    block = 16; continue;
                case 15:
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).serializeOptionalFields(o1, arg2, arg3, arg1);
                case 16:
                    return;
            }
        }
    }

    /** withContentInclusion(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object withContentInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
        i2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
        ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).$init(self, o1, arg1, i2);
        return o0;
    }

    /** withContentInclusion(Ljava/lang/Object;Z)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object withContentInclusion$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressableValue;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._suppressNulls;
                    if (arg2 != i0) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    o0 = "withContentInclusion";
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ensureOverride(o0);
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._valueTypeSerializer;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).$init(self, o1, arg1, arg2);
                    return o0;
            }
        }
    }

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object withFilterId(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self).withFilterId(arg1);
        return arg1;
    }

    /** withFilterId(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object withFilterId$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._filterId;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = "withFilterId";
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ensureOverride(o0);
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.$allocate();
                    i1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._sortKeys;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).$init(self, arg1, i1);
                    return o0;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/util/Set;Ljava/util/Set;Z)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "withResolved";
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._ensureOverride(o0);
                    o0 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o1).$init(o2, o3, o4, o5, o6, o7);
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0)._sortKeys;
                    if (arg6 == iA1) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) self)._filterId;
                    ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg1).$init(o0, arg2, arg6);
                    o0 = arg1;
                case 2:
                    return o0;
            }
        }
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Ljava/util/Set;Z)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object withResolved$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0, i6 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        i6 = arg5;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) o0).withResolved(o1, o2, o3, o4, o5, i6);
        return arg1;
    }
}
