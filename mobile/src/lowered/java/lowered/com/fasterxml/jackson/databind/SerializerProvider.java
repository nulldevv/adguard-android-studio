package lowered.com.fasterxml.jackson.databind;

/** SerializerProvider.java (com.fasterxml.jackson.databind.SerializerProvider) */
public abstract class SerializerProvider {
    public static boolean CACHE_UNKNOWN_MAPPINGS;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object DEFAULT_NULL_KEY_SERIALIZER;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object DEFAULT_UNKNOWN_SERIALIZER;
    /** Lcom/fasterxml/jackson/databind/cfg/ContextAttributes; */
    public transient Object _attributes;
    /** Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public Object _config;
    /** Ljava/text/DateFormat; */
    public Object _dateFormat;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _keySerializer;
    /** Lcom/fasterxml/jackson/databind/ser/impl/ReadOnlyClassToSerializerMap; */
    public Object _knownSerializers;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _nullKeySerializer;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _nullValueSerializer;
    /** Ljava/lang/Class; */
    public Object _serializationView;
    /** Lcom/fasterxml/jackson/databind/ser/SerializerCache; */
    public Object _serializerCache;
    /** Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public Object _serializerFactory;
    public boolean _stdNullValueSerializer;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _unknownTypeSerializer;

    /** findObjectId(Ljava/lang/Object;Lcom/fasterxml/jackson/annotation/ObjectIdGenerator;)Lcom/fasterxml/jackson/databind/ser/impl/WritableObjectId; */
    public abstract Object findObjectId(Object arg1, Object arg2);

    /** includeFilterInstance(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Ljava/lang/Class;)Ljava/lang/Object; */
    public abstract Object includeFilterInstance(Object arg1, Object arg2);

    /** includeFilterSuppressNulls(Ljava/lang/Object;)Z */
    public abstract boolean includeFilterSuppressNulls(Object arg1);

    /** serializerInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public abstract Object serializerInstance(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.FailingSerializer.$allocate();
        o1 = "Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)";
        ((api.com.fasterxml.jackson.databind.ser.impl.FailingSerializer) o0).$init(o1);
        api.com.fasterxml.jackson.databind.SerializerProvider.DEFAULT_NULL_KEY_SERIALIZER = o0;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.UnknownSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.UnknownSerializer) o0).$init();
        api.com.fasterxml.jackson.databind.SerializerProvider.DEFAULT_UNKNOWN_SERIALIZER = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.DatabindContext) self).$init();
        o0 = api.com.fasterxml.jackson.databind.SerializerProvider.DEFAULT_UNKNOWN_SERIALIZER;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._unknownTypeSerializer = o0;
        o0 = api.com.fasterxml.jackson.databind.ser.std.NullSerializer.instance;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializerProvider.DEFAULT_NULL_KEY_SERIALIZER;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullKeySerializer = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config = o0;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerFactory = o0;
        o1 = api.com.fasterxml.jackson.databind.ser.SerializerCache.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o1).$init();
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache = o1;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers = o0;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializationView = o0;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._attributes = o0;
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._stdNullValueSerializer = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.fasterxml.jackson.databind.DatabindContext) self).$init();
        o0 = api.com.fasterxml.jackson.databind.SerializerProvider.DEFAULT_UNKNOWN_SERIALIZER;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._unknownTypeSerializer = o0;
        o0 = api.com.fasterxml.jackson.databind.ser.std.NullSerializer.instance;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializerProvider.DEFAULT_NULL_KEY_SERIALIZER;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullKeySerializer = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config = o0;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializationView = o0;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerFactory = o0;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers = o0;
        o0 = api.com.fasterxml.jackson.databind.ser.SerializerCache.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).$init();
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache = o0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._unknownTypeSerializer;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._unknownTypeSerializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._keySerializer;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._keySerializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._nullValueSerializer;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._nullKeySerializer;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullKeySerializer = o0;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._stdNullValueSerializer;
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._stdNullValueSerializer = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/ser/SerializerFactory;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.DatabindContext) self).$init();
                    o0 = api.com.fasterxml.jackson.databind.SerializerProvider.DEFAULT_UNKNOWN_SERIALIZER;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._unknownTypeSerializer = o0;
                    o0 = api.com.fasterxml.jackson.databind.ser.std.NullSerializer.instance;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer = o0;
                    o0 = api.com.fasterxml.jackson.databind.SerializerProvider.DEFAULT_NULL_KEY_SERIALIZER;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullKeySerializer = o0;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerFactory = arg3;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config = arg2;
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._serializerCache;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache = arg3;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._unknownTypeSerializer;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._unknownTypeSerializer = o1;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._keySerializer;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._keySerializer = o1;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._nullValueSerializer;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer = o1;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1)._nullKeySerializer;
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullKeySerializer = arg1;
                    if (o1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._stdNullValueSerializer = iA1;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg2).getActiveView();
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializationView = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg2).getAttributes();
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._attributes = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) arg3).getReadOnlyLookupMap();
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers = arg1;
                    return;
            }
        }
    }

    /** _createAndCacheUntypedSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _createAndCacheUntypedSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createUntypedSerializer(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o0);
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self).reportMappingProblem(o0, o1, o2);
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o1).addAndResolveNonTypedSerializer(arg1, o0, self);
                case 5:
                    return o0;
            }
        }
    }

    /** _createAndCacheUntypedSerializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _createAndCacheUntypedSerializer$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(arg1);
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createUntypedSerializer(o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o1);
                    i3 = 0;
                    o3 = null;
                    o3 = new api.java.lang.Object[i3];
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self).reportMappingProblem(o1, o2, o3);
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o2).addAndResolveNonTypedSerializer(arg1, o0, o1, self);
                case 6:
                    return o1;
            }
        }
    }

    /** _createUntypedSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _createUntypedSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerFactory) o0).createSerializer(self, arg1);
        return arg1;
    }

    /** _dateFormat()Ljava/text/DateFormat; */
    public static Object _dateFormat(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._dateFormat;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getDateFormat();
                    o0 = ((api.java.text.DateFormat) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.text.DateFormat.class);
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._dateFormat = o0;
                    return o0;
            }
        }
    }

    /** _findExplicitUntypedSerializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findExplicitUntypedSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer(arg1);
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).isUnknownTypeSerializer(o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** _handleContextualResolvable(Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _handleContextualResolvable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.ser.ResolvableSerializer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.ResolvableSerializer.class);
                    ((api.com.fasterxml.jackson.databind.ser.ResolvableSerializer) o0).resolve(self);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).handleSecondaryContextualization(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** _handleResolvable(Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _handleResolvable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.ser.ResolvableSerializer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.ResolvableSerializer.class);
                    ((api.com.fasterxml.jackson.databind.ser.ResolvableSerializer) o0).resolve(self);
                case 2:
                    return arg1;
            }
        }
    }

    /** _reportIncompatibleRootType(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void _reportIncompatibleRootType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isPrimitive();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.wrapperType(o0);
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg1};
                    o0 = "Incompatible types: declared root type (%s) vs %s";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self).reportBadDefinition(arg2, arg1);
                    return;
            }
        }
    }

    /** canOverrideAccessModifiers()Z */
    public static int canOverrideAccessModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).canOverrideAccessModifiers();
        return i0;
    }

    /** constructSpecializedType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructSpecializedType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).hasRawClass(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
                    i1 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructSpecializedType(arg1, arg2, i1);
                    return arg1;
            }
        }
    }

    /** defaultSerializeDateKey(JLcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void defaultSerializeDateKey(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.String.valueOf(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(oA1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._dateFormat();
                    o1 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o1).$init(arg1);
                    oA1 = ((api.java.text.DateFormat) o0).format(o1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(oA1);
                case 3:
                    return;
            }
        }
    }

    /** defaultSerializeDateKey(Ljava/util/Date;Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void defaultSerializeDateKey$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.util.Date) arg1).getTime();
                    arg1 = api.java.lang.String.valueOf(l0);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._dateFormat();
                    arg1 = ((api.java.text.DateFormat) o0).format(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName(arg1);
                case 3:
                    return;
            }
        }
    }

    /** defaultSerializeDateValue(JLcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void defaultSerializeDateValue(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._dateFormat();
                    o1 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o1).$init(arg1);
                    oA1 = ((api.java.text.DateFormat) o0).format(o1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(oA1);
                case 3:
                    return;
            }
        }
    }

    /** defaultSerializeDateValue(Ljava/util/Date;Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void defaultSerializeDateValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.util.Date) arg1).getTime();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(l0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._dateFormat();
                    arg1 = ((api.java.text.DateFormat) o0).format(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
                case 3:
                    return;
            }
        }
    }

    /** defaultSerializeField(Ljava/lang/String;Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void defaultSerializeField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg3).writeFieldName(arg1);
                    iA1 = 0;
                    arg1 = null;
                    if (arg2 != null) { block = 4; continue; }
                case 1:
                    iA2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._stdNullValueSerializer;
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg3).writeNull();
                    block = 5; continue;
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg2).serialize(arg1, arg3, self);
                    block = 5; continue;
                case 4:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    i1 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findTypedValueSerializer$2(o0, i1, arg1);
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(arg2, arg3, self);
                case 5:
                    return;
            }
        }
    }

    /** defaultSerializeNull(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void defaultSerializeNull(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._stdNullValueSerializer;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeNull();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer;
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(o1, arg1, self);
                case 3:
                    return;
            }
        }
    }

    /** defaultSerializeValue(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void defaultSerializeValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._stdNullValueSerializer;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
                    block = 5; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o0, arg2, self);
                    block = 5; continue;
                case 4:
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    i2 = 1;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findTypedValueSerializer$2(o1, i2, o0);
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(arg1, arg2, self);
                case 5:
                    return;
            }
        }
    }

    /** findContentValueSerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findContentValueSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getUnknownTypeSerializer(arg1);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).handleSecondaryContextualization(o0, arg2);
                    return arg1;
            }
        }
    }

    /** findContentValueSerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findContentValueSerializer$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).constructType(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer$2(o1);
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getUnknownTypeSerializer(arg1);
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).handleSecondaryContextualization(o0, arg2);
                    return arg1;
            }
        }
    }

    /** findKeySerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findKeySerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerFactory;
        o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._keySerializer;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerFactory) o0).createKeySerializer(self, arg1, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._handleContextualResolvable(arg1, arg2);
        return arg1;
    }

    /** findKeySerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findKeySerializer$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findKeySerializer(arg1, arg2);
        return arg1;
    }

    /** findNullKeySerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findNullKeySerializer(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullKeySerializer;
        return arg1;
    }

    /** findNullValueSerializer(Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findNullValueSerializer(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer;
        return arg1;
    }

    /** findPrimaryPropertySerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findPrimaryPropertySerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getUnknownTypeSerializer(arg1);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).handlePrimaryContextualization(o0, arg2);
                    return arg1;
            }
        }
    }

    /** findPrimaryPropertySerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findPrimaryPropertySerializer$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).constructType(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer$2(o1);
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getUnknownTypeSerializer(arg1);
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).handlePrimaryContextualization(o0, arg2);
                    return arg1;
            }
        }
    }

    /** findTypeSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object findTypeSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerFactory;
        o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.SerializerFactory) o0).createTypeSerializer(o1, arg1);
        return arg1;
    }

    /** findTypedValueSerializer(Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findTypedValueSerializer(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).typedValueSerializer(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).typedValueSerializer(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findValueSerializer(arg1, arg3);
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerFactory;
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.SerializerFactory) o1).createTypeSerializer(o2, arg1);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) o1).forProperty(arg3);
                    o1 = api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer) o1).$init(arg3, o0);
                    o0 = o1;
                case 6:
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    ((api.com.fasterxml.jackson.databind.ser.SerializerCache) oA2).addTypedSerializer(arg1, o0);
                case 8:
                    return o0;
            }
        }
    }

    /** findTypedValueSerializer(Ljava/lang/Class;ZLcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findTypedValueSerializer$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).typedValueSerializer$2(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).typedValueSerializer$2(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findValueSerializer$2(arg1, arg3);
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerFactory;
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o2).constructType(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.SerializerFactory) o1).createTypeSerializer(o2, o3);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) o1).forProperty(arg3);
                    o1 = api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.TypeWrappedSerializer) o1).$init(arg3, o0);
                    o0 = o1;
                case 6:
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    ((api.com.fasterxml.jackson.databind.ser.SerializerCache) oA2).addTypedSerializer$2(arg1, o0);
                case 8:
                    return o0;
            }
        }
    }

    /** findValueSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findValueSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer$2(arg1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getUnknownTypeSerializer(arg1);
                case 4:
                    return o0;
            }
        }
    }

    /** findValueSerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findValueSerializer$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.Object[i0];
                    o1 = "Null passed for `valueType` of `findValueSerializer()`";
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self).reportMappingProblem(o1, o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer$2(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer$2(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer$2(arg1);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getUnknownTypeSerializer(arg1);
                    return arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).handleSecondaryContextualization(o0, arg2);
                    return arg1;
            }
        }
    }

    /** findValueSerializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findValueSerializer$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).constructType(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer$2(o1);
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getUnknownTypeSerializer(arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** findValueSerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findValueSerializer$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._knownSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).constructType(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).untypedValueSerializer$2(o1);
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._createAndCacheUntypedSerializer(arg1);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getUnknownTypeSerializer(arg1);
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).handleSecondaryContextualization(o0, arg2);
                    return arg1;
            }
        }
    }

    /** getActiveView()Ljava/lang/Class; */
    public static Object getActiveView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializationView;
        return o0;
    }

    /** getAnnotationIntrospector()Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public static Object getAnnotationIntrospector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getAnnotationIntrospector();
        return o0;
    }

    /** getAttribute(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getAttribute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._attributes;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ContextAttributes) o0).getAttribute(arg1);
        return arg1;
    }

    /** getConfig()Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object getConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        return o0;
    }

    /** getConfig()Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public static Object getConfig$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getConfig();
        return o0;
    }

    /** getDefaultNullKeySerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getDefaultNullKeySerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullKeySerializer;
        return o0;
    }

    /** getDefaultNullValueSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getDefaultNullValueSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer;
        return o0;
    }

    /** getDefaultPropertyFormat(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object getDefaultPropertyFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getDefaultPropertyFormat(arg1);
        return arg1;
    }

    /** getDefaultPropertyInclusion(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object getDefaultPropertyInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getDefaultPropertyInclusion(arg1);
        return arg1;
    }

    /** getFilterProvider()Lcom/fasterxml/jackson/databind/ser/FilterProvider; */
    public static Object getFilterProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).getFilterProvider();
        return o0;
    }

    /** getGenerator()Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object getGenerator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getLocale()Ljava/util/Locale; */
    public static Object getLocale(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getLocale();
        return o0;
    }

    /** getSerializationView()Ljava/lang/Class; */
    public static Object getSerializationView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializationView;
        return o0;
    }

    /** getTimeZone()Ljava/util/TimeZone; */
    public static Object getTimeZone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTimeZone();
        return o0;
    }

    /** getTypeFactory()Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object getTypeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        return o0;
    }

    /** getUnknownTypeSerializer(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getUnknownTypeSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Object.class;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._unknownTypeSerializer;
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.UnknownSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.UnknownSerializer) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** handlePrimaryContextualization(Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object handlePrimaryContextualization(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.ser.ContextualSerializer ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.ser.ContextualSerializer.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.ContextualSerializer) arg1).createContextual(self, arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** handleSecondaryContextualization(Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object handleSecondaryContextualization(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.ser.ContextualSerializer ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.ser.ContextualSerializer.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.ContextualSerializer) arg1).createContextual(self, arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** hasSerializationFeatures(I)Z */
    public static int hasSerializationFeatures(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).hasSerializationFeatures(arg1);
        return arg1;
    }

    /** invalidTypeIdException(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object invalidTypeIdException(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o0};
        o1 = "Could not resolve type id \'%s\' as a subtype of %s";
        o0 = api.java.lang.String.format(o1, o0);
        i1 = 0;
        o1 = null;
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._colonConcat(o0, arg3);
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidTypeIdException.from(o1, arg3, arg1, arg2);
        return arg1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/MapperFeature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/SerializationFeature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** isUnknownTypeSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)Z */
    public static int isUnknownTypeSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._unknownTypeSerializer;
                    i1 = 1;
                    if (arg1 == o0) { block = 7; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_EMPTY_BEANS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).isEnabled(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.UnknownSerializer.class;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 7:
                    return i1;
            }
        }
    }

    /** mappingException(Ljava/lang/String;[Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object mappingException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getGenerator();
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg1, arg2);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from$2(o0, arg1);
        return arg1;
    }

    /** mappingException(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object mappingException$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getGenerator();
        arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg3);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from(o0, arg2, arg1);
        return arg1;
    }

    /** reportBadDefinition(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object reportBadDefinition(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getGenerator();
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from$2(o0, arg2, arg1);
        throw (Throwable) arg1;
    }

    /** reportBadDefinition(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/Object; */
    public static Object reportBadDefinition$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getGenerator();
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from$2(o0, arg2, arg1);
        ((api.java.lang.Throwable) arg1).initCause(arg3);
        throw (Throwable) arg1;
    }

    /** reportBadDefinition(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/Object; */
    public static Object reportBadDefinition$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getGenerator();
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).constructType(arg1);
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from$2(o0, arg2, arg1);
        ((api.java.lang.Throwable) arg1).initCause(arg3);
        throw (Throwable) arg1;
    }

    /** reportBadPropertyDefinition(Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportBadPropertyDefinition(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
                    arg4 = "N/A";
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).getName();
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._quotedString(o0);
                    block = 3; continue;
                case 2:
                    o0 = arg4;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg4 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg1).getBeanClass();
                    arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg4);
                case 5:
                    o1 = "Invalid definition for property %s (of type %s): %s";
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg4, (api.java.lang.Object) arg3};
                    arg3 = api.java.lang.String.format(o1, arg3);
                    arg4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getGenerator();
                    arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from$2(arg4, arg3, arg1, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** reportBadTypeDefinition(Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportBadTypeDefinition(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg1).getBeanClass();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o0);
                    block = 3; continue;
                case 2:
                    o0 = "N/A";
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg3);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg2};
                    arg3 = "Invalid type definition for type %s: %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getGenerator();
                    i0 = 0;
                    o0 = null;
                    arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from$2(arg3, arg2, arg1, o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** reportMappingProblem(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportMappingProblem(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).mappingException(arg1, arg2);
        throw (Throwable) arg1;
    }

    /** reportMappingProblem(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportMappingProblem$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getGenerator();
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from(arg3, arg2, arg1);
        throw (Throwable) arg1;
    }

    /** setAttribute(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/DatabindContext; */
    public static Object setAttribute(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).setAttribute(arg1, arg2);
        return arg1;
    }

    /** setAttribute(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/SerializerProvider; */
    public static Object setAttribute$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._attributes;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ContextAttributes) o0).withPerCallAttribute(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._attributes = arg1;
        return self;
    }

    /** setDefaultKeySerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void setDefaultKeySerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._keySerializer = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null JsonSerializer";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setNullKeySerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void setNullKeySerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullKeySerializer = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null JsonSerializer";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setNullValueSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void setNullValueSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._nullValueSerializer = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null JsonSerializer";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
