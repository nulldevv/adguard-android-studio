package lowered.com.fasterxml.jackson.databind.ser;

/** DefaultSerializerProvider.java (com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) */
public abstract class DefaultSerializerProvider {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/core/JsonGenerator; */
    public transient Object _generator;
    /** Ljava/util/ArrayList; */
    public transient Object _objectIdGenerators;
    /** Ljava/util/Map; */
    public transient Object _seenObjectIds;

    /** createInstance(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/ser/SerializerFactory;)Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider; */
    public abstract Object createInstance(Object arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self).$init();
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/ser/SerializerFactory;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self).$init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.SerializerProvider) self).$init(arg1);
        return;
    }

    /** _serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void _serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg3).serialize(arg2, arg1, self);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg2 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._wrapAsIOE(arg1, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void _serialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartObject();
                        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                        arg4 = ((api.com.fasterxml.jackson.databind.PropertyName) arg4).simpleAsEncoded(o0);
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName$2(arg4);
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg3).serialize(arg2, arg1, self);
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEndObject();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg2 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._wrapAsIOE(arg1, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _wrapAsIOE(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Exception;)Ljava/io/IOException; */
    public static Object _wrapAsIOE(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.java.io.IOException.class);
                    return arg2;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[no message for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) arg2).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o1).$init(arg1, o0, arg2);
                    return o1;
            }
        }
    }

    /** _createObjectIdMap()Ljava/util/Map; */
    public static Object _createObjectIdMap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.USE_EQUALITY_FOR_OBJECT_ID;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    return o0;
                case 2:
                    o0 = api.java.util.IdentityHashMap.$allocate();
                    ((api.java.util.IdentityHashMap) o0).$init();
                    return o0;
            }
        }
    }

    /** _serializeNull(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void _serializeNull(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).getDefaultNullValueSerializer();
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(o1, arg1, self);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._wrapAsIOE(arg1, o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg2).setProvider(self);
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findValueSerializer(arg1, o0);
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).acceptJsonFormatVisitor(arg2, arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "A class must be provided";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** cachedSerializersCount()I */
    public static int cachedSerializersCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
        i0 = ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).size();
        return i0;
    }

    /** copy()Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "DefaultSerializerProvider sub-class not overriding copy()";
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** findObjectId(Ljava/lang/Object;Lcom/fasterxml/jackson/annotation/ObjectIdGenerator;)Lcom/fasterxml/jackson/databind/ser/impl/WritableObjectId; */
    public static Object findObjectId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._seenObjectIds;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._createObjectIdMap();
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._seenObjectIds = o0;
                    block = 4; continue;
                case 2:
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._objectIdGenerators;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 8;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._objectIdGenerators = o0;
                    block = 11; continue;
                case 6:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 7:
                    if (i1 >= i0) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._objectIdGenerators;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.annotation.ObjectIdGenerator.class);
                    i3 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator) o2).canUseFor(arg2);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 11:
                    i2 = 0;
                    o2 = null;
                case 12:
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    o2 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator) arg2).newForSerialization(self);
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._objectIdGenerators;
                    ((api.java.util.ArrayList) arg2).add(o2);
                case 14:
                    arg2 = api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.WritableObjectId) arg2).$init(o2);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._seenObjectIds;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    return arg2;
            }
        }
    }

    /** flushCachedSerializers()V */
    public static void flushCachedSerializers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._serializerCache;
        ((api.com.fasterxml.jackson.databind.ser.SerializerCache) o0).flush();
        return;
    }

    /** generateJsonSchema(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/jsonschema/JsonSchema; */
    public static Object generateJsonSchema(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findValueSerializer$2(arg1, o0);
                    i2 = (o1 instanceof api.com.fasterxml.jackson.databind.jsonschema.SchemaAware ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.jsonschema.SchemaAware.class);
                    o0 = ((api.com.fasterxml.jackson.databind.jsonschema.SchemaAware) o1).getSchema(self, o0);
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.jsonschema.JsonSchema.getDefaultSchemaNode();
                case 3:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.node.ObjectNode ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.jsonschema.JsonSchema.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
                    ((api.com.fasterxml.jackson.databind.jsonschema.JsonSchema) arg1).$init(o0);
                    return arg1;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " would not be serialized as a JSON object and therefore has no schema";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getGenerator()Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object getGenerator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._generator;
        return o0;
    }

    /** hasSerializerFor(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z */
    public static int hasSerializerFor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Object.class;
                    i1 = 1;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_EMPTY_BEANS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(o2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._findExplicitUntypedSerializer(arg1);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = i0;
                case 8:
                    return i1;
                case 9:
                    arg1 = caughtError;
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    ((api.java.util.concurrent.atomic.AtomicReference) arg2).set(arg1);
                    block = 14; continue;
                case 11:
                    throw (Throwable) arg1;
                case 12:
                    arg1 = caughtError;
                    if (arg2 == null) { block = 14; continue; }
                case 13:
                    ((api.java.util.concurrent.atomic.AtomicReference) arg2).set(arg1);
                case 14:
                    return i0;
            }
        }
    }

    /** includeFilterInstance(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object includeFilterInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).getHandlerInstantiator();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o1).includeFilterInstance(o0, arg1, arg2);
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).canOverrideAccessModifiers();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg2, iA1);
                case 7:
                    return o0;
            }
        }
    }

    /** includeFilterSuppressNulls(Ljava/lang/Object;)Z */
    public static int includeFilterSuppressNulls(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    try {
                        iA1 = ((api.java.lang.Object) arg1).$equals(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return iA1;
                case 5:
                    o0 = caughtError;
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o0);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "Problem determining whether filter of type \'%s\' should filter out `null` values: (%s) %s";
                    o1 = api.java.lang.String.format(o2, o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self).reportBadDefinition(arg1, o1, o0);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** serializePolymorphic(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializePolymorphic(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA3 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._generator = arg1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serializeNull(arg1);
                    return;
                case 2:
                    if (arg3 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    o1 = ((api.java.lang.Object) arg2).$getClass();
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._reportIncompatibleRootType(arg2, arg3);
                case 5:
                    if (arg4 != null) { block = 10; continue; }
                case 6:
                    iA4 = 0;
                    arg4 = null;
                    if (arg3 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isContainerType();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findValueSerializer(arg3, arg4);
                    block = 10; continue;
                case 9:
                    arg3 = ((api.java.lang.Object) arg2).$getClass();
                    arg4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findValueSerializer$2(arg3, arg4);
                case 10:
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg3).getFullRootName();
                    if (arg3 != null) { block = 13; continue; }
                case 11:
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_ROOT_VALUE;
                    iA3 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg3).isEnabled(o0);
                    if (iA3 == 0) { block = 16; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartObject();
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.java.lang.Object) arg2).$getClass();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).findRootName$2(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).simpleAsEncoded(o1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName$2(o0);
                    block = 16; continue;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) arg3).isEmpty();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    iA3 = 0;
                    arg3 = null;
                    block = 16; continue;
                case 15:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeStartObject();
                    arg3 = ((api.com.fasterxml.jackson.databind.PropertyName) arg3).getSimpleName();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeFieldName(arg3);
                    iA3 = 1;
                case 16:
                    try {
                        ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).serializeWithType(arg2, arg1, self, arg5);
                        if (iA3 == 0) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 17:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeEndObject();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 20; continue;
                case 19:
                    arg2 = caughtError;
                    block = 21; continue;
                case 20:
                    return;
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._wrapAsIOE(arg1, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** serializeValue(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void serializeValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._generator = arg1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serializeNull(arg1);
                    return;
                case 2:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findTypedValueSerializer$2(o0, i1, o2);
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o2).getFullRootName();
                    if (o2 != null) { block = 5; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o3 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_ROOT_VALUE;
                    i2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o2).isEnabled(o3);
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o2).findRootName$2(o0);
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, o1, o0);
                    return;
                case 5:
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) o2).isEmpty();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, o1, o2);
                    return;
                case 7:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, o1);
                    return;
            }
        }
    }

    /** serializeValue(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void serializeValue$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._generator = arg1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serializeNull(arg1);
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    o1 = ((api.java.lang.Object) arg2).$getClass();
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._reportIncompatibleRootType(arg2, arg3);
                case 4:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findTypedValueSerializer(arg3, i0, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o1).getFullRootName();
                    if (o1 != null) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_ROOT_VALUE;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o1).isEnabled(o2);
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o1).findRootName(arg3);
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, o0, arg3);
                    return;
                case 7:
                    iA3 = ((api.com.fasterxml.jackson.databind.PropertyName) o1).isEmpty();
                    if (iA3 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, o0, o1);
                    return;
                case 9:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, o0);
                    return;
            }
        }
    }

    /** serializeValue(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void serializeValue$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._generator = arg1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serializeNull(arg1);
                    return;
                case 2:
                    if (arg3 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    o1 = ((api.java.lang.Object) arg2).$getClass();
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._reportIncompatibleRootType(arg2, arg3);
                case 5:
                    if (arg4 != null) { block = 7; continue; }
                case 6:
                    iA4 = 1;
                    i0 = 0;
                    o0 = null;
                    arg4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self).findTypedValueSerializer(arg3, iA4, o0);
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getFullRootName();
                    if (o0 != null) { block = 13; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_ROOT_VALUE;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(o1);
                    if (i0 == 0) { block = 15; continue; }
                case 9:
                    if (arg3 != null) { block = 11; continue; }
                case 10:
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg3).findRootName$2(o0);
                    block = 12; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).findRootName(arg3);
                case 12:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, arg4, arg3);
                    return;
                case 13:
                    iA3 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).isEmpty();
                    if (iA3 != 0) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, arg4, o0);
                    return;
                case 15:
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) self)._serialize(arg1, arg2, arg4);
                    return;
            }
        }
    }

    /** serializerInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object serializerInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = (arg2 instanceof api.com.fasterxml.jackson.databind.JsonSerializer ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    block = 17; continue;
                case 4:
                    i1 = (arg2 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getType();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "AnnotationIntrospector returned serializer definition of type ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.java.lang.Object) arg2).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "; expected type JsonSerializer or Class<JsonSerializer> instead";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self).reportBadDefinition(o1, o2);
                case 6:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class.class);
                    o1 = api.com.fasterxml.jackson.databind.JsonSerializer$None.class;
                    if (arg2 == o1) { block = 18; continue; }
                case 7:
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(arg2);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o1 = api.com.fasterxml.jackson.databind.JsonSerializer.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg2);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getType();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "AnnotationIntrospector returned Class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "; expected Class<JsonSerializer>";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) self).reportBadDefinition(o1, o2);
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).getHandlerInstantiator();
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o1).serializerInstance(o0, arg1, arg2);
                case 14:
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._config;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg2, iA1);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    block = 17; continue;
                case 16:
                    arg2 = o0;
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) self)._handleResolvable(arg2);
                    return arg1;
                case 18:
                    return o0;
            }
        }
    }
}
