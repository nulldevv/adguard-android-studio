package lowered.com.fasterxml.jackson.databind;

/** ObjectMapper.java (com.fasterxml.jackson.databind.ObjectMapper) */
public final class ObjectMapper {
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public static Object DEFAULT_ANNOTATION_INTROSPECTOR;
    /** Lcom/fasterxml/jackson/databind/cfg/BaseSettings; */
    public static Object DEFAULT_BASE;
    public static final long serialVersionUID = 2L;
    /** Lcom/fasterxml/jackson/databind/cfg/CoercionConfigs; */
    public Object _coercionConfigs;
    /** Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides; */
    public Object _configOverrides;
    /** Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public Object _deserializationConfig;
    /** Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public Object _deserializationContext;
    /** Lcom/fasterxml/jackson/databind/InjectableValues; */
    public Object _injectableValues;
    /** Lcom/fasterxml/jackson/core/JsonFactory; */
    public Object _jsonFactory;
    /** Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver; */
    public Object _mixIns;
    /** Ljava/util/Set; */
    public Object _registeredModuleTypes;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object _rootDeserializers;
    /** Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public Object _serializationConfig;
    /** Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public Object _serializerFactory;
    /** Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider; */
    public Object _serializerProvider;
    /** Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver; */
    public Object _subtypeResolver;
    /** Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public Object _typeFactory;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i3 = 0, i5 = 0, i7 = 0, i9 = 0;
        o2 = api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) o2).$init();
        api.com.fasterxml.jackson.databind.ObjectMapper.DEFAULT_ANNOTATION_INTROSPECTOR = o2;
        o13 = api.com.fasterxml.jackson.databind.cfg.BaseSettings.$allocate();
        o4 = api.com.fasterxml.jackson.databind.type.TypeFactory.defaultInstance();
        o6 = api.com.fasterxml.jackson.databind.util.StdDateFormat.instance;
        o8 = api.java.util.Locale.getDefault();
        o10 = api.com.fasterxml.jackson.core.Base64Variants.getDefaultVariant();
        o11 = api.com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator.instance;
        o12 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) o12).$init();
        i1 = 0;
        o1 = null;
        i3 = 0;
        o3 = null;
        i5 = 0;
        o5 = null;
        i7 = 0;
        o7 = null;
        i9 = 0;
        o9 = null;
        o0 = o13;
        ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12);
        api.com.fasterxml.jackson.databind.ObjectMapper.DEFAULT_BASE = o13;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).$init(o0, o0, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonFactory;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).$init(arg1, o0, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonFactory;Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider;Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.ObjectCodec) self).$init();
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    i1 = 0x3f19999a;
                    i2 = 2;
                    i3 = 64;
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init(i3, Float.intBitsToFloat(i1), i2);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._rootDeserializers = o0;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.MappingJsonFactory.$allocate();
                    ((api.com.fasterxml.jackson.databind.MappingJsonFactory) arg1).$init(self);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory = arg1;
                    block = 4; continue;
                case 2:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory = arg1;
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1).getCodec();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonFactory) arg1).setCodec(self);
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) arg1).$init();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._subtypeResolver = arg1;
                    arg1 = api.com.fasterxml.jackson.databind.util.RootNameLookup.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.RootNameLookup) arg1).$init();
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.defaultInstance();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory = o0;
                    o6 = api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o6).$init(o0);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns = o6;
                    o0 = api.com.fasterxml.jackson.databind.ObjectMapper.DEFAULT_BASE;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).defaultClassIntrospector();
                    o7 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withClassIntrospector(o1);
                    o8 = api.com.fasterxml.jackson.databind.cfg.ConfigOverrides.$allocate();
                    ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o8).$init();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides = o8;
                    o9 = api.com.fasterxml.jackson.databind.cfg.CoercionConfigs.$allocate();
                    ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o9).$init();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._coercionConfigs = o9;
                    o10 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._subtypeResolver;
                    o0 = o10;
                    o1 = o7;
                    o3 = o6;
                    o4 = arg1;
                    o5 = o8;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init(o1, o2, o3, o4, o5);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = o10;
                    o10 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._subtypeResolver;
                    o0 = o10;
                    o6 = o9;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$2(o1, o2, o3, o4, o5, o6);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o10;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1).requiresPropertyOrdering();
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.SORT_PROPERTIES_ALPHABETICALLY;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o1);
                    i0 = i0 ^ iA1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self).configure(o1, iA1);
                case 6:
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    arg2 = api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider$Impl.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider$Impl) arg2).$init();
                case 8:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider = arg2;
                    if (arg3 != null) { block = 10; continue; }
                case 9:
                    arg3 = api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl.$allocate();
                    arg1 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.instance;
                    ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext$Impl) arg3).$init(arg1);
                case 10:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationContext = arg3;
                    arg1 = api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory.instance;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerFactory = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.ObjectCodec) self).$init();
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    i1 = 0x3f19999a;
                    i2 = 2;
                    i3 = 64;
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init(i3, Float.intBitsToFloat(i1), i2);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._rootDeserializers = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._jsonFactory;
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).copy();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory = o0;
                    ((api.com.fasterxml.jackson.core.JsonFactory) o0).setCodec(self);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._subtypeResolver;
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o0).copy();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._subtypeResolver = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._typeFactory;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._injectableValues;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._configOverrides;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).copy();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides = o0;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._coercionConfigs;
                    o7 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o1).copy();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._coercionConfigs = o7;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._mixIns;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o1).copy();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns = o1;
                    o8 = api.com.fasterxml.jackson.databind.util.RootNameLookup.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.RootNameLookup) o8).$init();
                    o9 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializationConfig;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._subtypeResolver;
                    o4 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns;
                    o1 = o9;
                    o5 = o8;
                    o6 = o0;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o1).$init$2(o2, o3, o4, o5, o6);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = o9;
                    o9 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._deserializationConfig;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._subtypeResolver;
                    o4 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns;
                    o1 = o9;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).$init(o2, o3, o4, o5, o6, o7);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o9;
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializerProvider;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).copy();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._deserializationContext;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o0).copy();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationContext = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializerFactory;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerFactory = o0;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._registeredModuleTypes;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._registeredModuleTypes = arg1;
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init(arg1);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._registeredModuleTypes = o0;
                case 3:
                    return;
            }
        }
    }

    /** _writeCloseable(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/SerializationConfig;)V */
    public static void _writeCloseable(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.io.Closeable.class);
                case 1:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(arg3);
                        ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) arg3).serializeValue(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.Closeable) o0).close();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).close();
                    return;
                case 4:
                    arg2 = caughtError;
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    arg2 = caughtError;
                case 6:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.closeOnFailAndThrowAsIOE(arg1, o0, arg2);
                    return;
            }
        }
    }

    /** _writeCloseableValue(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/SerializationConfig;)V */
    public static void _writeCloseableValue(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.io.Closeable.class);
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(arg3);
                        ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o1).serializeValue(arg1, arg2);
                        arg2 = api.com.fasterxml.jackson.databind.SerializationFeature.FLUSH_AFTER_WRITE_VALUE;
                        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg3).isEnabled(arg2);
                        if (iA2 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    ((api.java.io.Closeable) o0).close();
                    return;
                case 6:
                    iA2 = 0;
                    arg2 = null;
                    api.com.fasterxml.jackson.databind.util.ClassUtil.closeOnFailAndThrowAsIOE(arg2, o0, arg1);
                    return;
            }
        }
    }

    /** findModules()Ljava/util/List; */
    public static Object findModules() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper.findModules(o0);
        return o0;
    }

    /** findModules(Ljava/lang/ClassLoader;)Ljava/util/List; */
    public static Object findModules$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.com.fasterxml.jackson.databind.Module.class;
                    arg1 = api.com.fasterxml.jackson.databind.ObjectMapper.secureGetServiceLoader(o1, arg1);
                    arg1 = ((api.java.util.ServiceLoader) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.Module.class);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** secureGetServiceLoader(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader; */
    public static Object secureGetServiceLoader(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.System.getSecurityManager();
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.java.util.ServiceLoader.load(arg1);
                    block = 4; continue;
                case 3:
                    arg1 = api.java.util.ServiceLoader.load(arg1, arg2);
                case 4:
                    return arg1;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.ObjectMapper$2.$allocate();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper$2) o0).$init(arg2, arg1);
                    arg1 = api.java.security.AccessController.doPrivileged(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.ServiceLoader.class);
                    return arg1;
            }
        }
    }

    /** _assertNotNull(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void _assertNotNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "argument \"%s\" is null";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** _checkInvalidCopy(Ljava/lang/Class;)V */
    public static void _checkInvalidCopy(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed copy(): ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " (version: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).version();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ") does not override copy(); it has to";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _configAndWriteValue(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void _configAndWriteValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).initialize(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeValueAndClose(arg1, arg2);
        return;
    }

    /** _constructDefaultTypeResolverBuilder(Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object _constructDefaultTypeResolverBuilder(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder.construct(arg1, arg2);
        return arg1;
    }

    /** _convert(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object _convert(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(self, i1);
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    i1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).isEnabled(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).forceUseOfBigDecimal(i1);
                case 2:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                        o2 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_ROOT_VALUE;
                        o1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o1).without(o2);
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o1);
                        ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o1).serializeValue(o0, arg1);
                        arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).asParser();
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._initForReading(arg1, arg2);
                        o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o1 != o2) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createDeserializationContext(arg1, o0);
                        arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._findRootDeserializer(o0, arg2);
                        arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg2).getNullValue(o0);
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o1 == o2) { block = 9; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                        if (o1 != o2) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        block = 9; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createDeserializationContext(arg1, o0);
                        arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._findRootDeserializer(o0, arg2);
                        arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg2).deserialize(arg1, o0);
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        iA2 = 0;
                        arg2 = null;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    return arg2;
                case 12:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** _findRootDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findRootDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._rootDeserializers;
                    o0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findRootValueDeserializer(arg2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot find a deserializer for type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._rootDeserializers;
                    ((api.java.util.concurrent.ConcurrentHashMap) arg1).put(arg2, o0);
                    return o0;
            }
        }
    }

    /** _initForReading(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _initForReading(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._initForReading(arg1, o0);
        return arg1;
    }

    /** _initForReading(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _initForReading$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = "No content to map due to end-of-input";
                    arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from$2(arg1, arg2, o0);
                    throw (Throwable) arg1;
                case 4:
                    return o0;
            }
        }
    }

    /** _newReader(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object _newReader(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectReader.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectReader) o0).$init(self, arg1);
        return o0;
    }

    /** _newReader(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Object;Lcom/fasterxml/jackson/core/FormatSchema;Lcom/fasterxml/jackson/databind/InjectableValues;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object _newReader$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o7 = api.com.fasterxml.jackson.databind.ObjectReader.$allocate();
        o0 = o7;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        ((api.com.fasterxml.jackson.databind.ObjectReader) o0).$init(o1, o2, o3, o4, o5, o6);
        return o7;
    }

    /** _newWriter(Lcom/fasterxml/jackson/databind/SerializationConfig;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object _newWriter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectWriter.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).$init(self, arg1);
        return o0;
    }

    /** _newWriter(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/core/FormatSchema;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object _newWriter$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectWriter.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).$init(self, arg1, arg2);
        return o0;
    }

    /** _newWriter(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/PrettyPrinter;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object _newWriter$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectWriter.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).$init(self, arg1, arg2, arg3);
        return o0;
    }

    /** _readMapAndClose(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object _readMapAndClose(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createDeserializationContext(arg1, o0);
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._initForReading(arg1, arg2);
                        o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o2 != o3) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._findRootDeserializer(o1, arg2);
                        o2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o2).getNullValue(o1);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg2 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o3 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        i4 = 0;
                        o4 = null;
                        if (o2 == o3) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o3 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                        if (o2 != o3) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._findRootDeserializer(o1, arg2);
                        o2 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o1).readRootValue(arg1, arg2, o2, o4);
                        ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o1).checkUnresolvedObjectId();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        o2 = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        o3 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS;
                        i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).isEnabled(o3);
                        if (i0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._verifyNoTrailingTokens(arg1, o1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                case 12:
                    return o2;
                case 13:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    o0 = caughtError;
                    if (arg1 == null) { block = 18; continue; }
                case 15:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 18; continue;
                case 17:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                case 18:
                    throw (Throwable) o0;
            }
        }
    }

    /** _readTreeAndClose(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _readTreeAndClose(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.JsonNode.class;
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).constructType(o0);
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
                        ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).initialize(arg1);
                        o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).getNodeFactory();
                        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).missingNode();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    return o0;
                case 4:
                    o0 = caughtError;
                    block = 11; continue;
                case 5:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createDeserializationContext(arg1, o1);
                        o4 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o2 != o4) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).getNodeFactory();
                        o2 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o2).nullNode();
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._findRootDeserializer(o3, o0);
                        i4 = 0;
                        o4 = null;
                        o2 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o3).readRootValue(arg1, o0, o2, o4);
                        o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JsonNode.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o4 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS;
                        i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).isEnabled(o4);
                        if (i1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._verifyNoTrailingTokens(arg1, o3, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    return o2;
                case 11:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o1 = caughtError;
                    if (arg1 == null) { block = 16; continue; }
                case 13:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) o0).addSuppressed(arg1);
                case 16:
                    throw (Throwable) o1;
            }
        }
    }

    /** _readValue(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object _readValue(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._initForReading(arg2, arg3);
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createDeserializationContext(arg2, arg1);
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o0 != o2) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._findRootDeserializer(o1, arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getNullValue(o1);
                    block = 7; continue;
                case 2:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    i3 = 0;
                    o3 = null;
                    if (o0 == o2) { block = 6; continue; }
                case 3:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 != o2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._findRootDeserializer(o1, arg3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o1).readRootValue(arg2, arg3, o0, o3);
                    block = 7; continue;
                case 6:
                    o0 = o3;
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg2).clearCurrentToken();
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).isEnabled(o2);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._verifyNoTrailingTokens(arg2, o1, arg3);
                case 9:
                    return o0;
            }
        }
    }

    /** _serializerProvider(Lcom/fasterxml/jackson/databind/SerializationConfig;)Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider; */
    public static Object _serializerProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).createInstance(arg1, o1);
        return arg1;
    }

    /** _verifyNoTrailingTokens(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void _verifyNoTrailingTokens(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.rawClass(arg3);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportTrailingTokens(arg3, arg1, o0);
                case 2:
                    return;
            }
        }
    }

    /** _verifySchemaType(Lcom/fasterxml/jackson/core/FormatSchema;)V */
    public static void _verifySchemaType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).canUseSchema(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot use FormatSchema of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " for format ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1).getFormatName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** _writeValueAndClose(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void _writeValueAndClose(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.CLOSE_CLOSEABLE;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = (arg2 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeCloseable(arg1, arg2, o0);
                    return;
                case 3:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
                        ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).serializeValue(arg1, arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).close();
                    return;
                case 5:
                    arg2 = caughtError;
                    api.com.fasterxml.jackson.databind.util.ClassUtil.closeOnFailAndThrowAsIOE(arg1, arg2);
                    return;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).acceptJsonFormatVisitor(arg1, arg2);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "type must be provided";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;)V */
    public static void acceptJsonFormatVisitor$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).acceptJsonFormatVisitor(arg1, arg2);
        return;
    }

    /** activateDefaultTyping(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object activateDefaultTyping(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.OBJECT_AND_NON_CONCRETE;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).activateDefaultTyping(arg1, o0);
        return arg1;
    }

    /** activateDefaultTyping(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object activateDefaultTyping$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_ARRAY;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).activateDefaultTyping(arg1, arg2, o0);
        return arg1;
    }

    /** activateDefaultTyping(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object activateDefaultTyping$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXTERNAL_PROPERTY;
                    if (arg3 == o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._constructDefaultTypeResolverBuilder(arg2, arg1);
                    arg2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.CLASS;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).init(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).inclusion(arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).setDefaultTyping(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Cannot use includeAs of ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** activateDefaultTypingAsProperty(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object activateDefaultTypingAsProperty(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._constructDefaultTypeResolverBuilder(arg2, arg1);
        arg2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.CLASS;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).init(arg2, o0);
        arg2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.PROPERTY;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).inclusion(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).typeProperty(arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).setDefaultTyping(arg1);
        return arg1;
    }

    /** addHandler(Lcom/fasterxml/jackson/databind/deser/DeserializationProblemHandler;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object addHandler(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withHandler(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** addMixIn(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object addMixIn(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns;
        ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).addLocalDefinition(arg1, arg2);
        return self;
    }

    /** addMixInAnnotations(Ljava/lang/Class;Ljava/lang/Class;)V */
    public static void addMixInAnnotations(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).addMixIn(arg1, arg2);
        return;
    }

    /** canDeserialize(Lcom/fasterxml/jackson/databind/JavaType;)Z */
    public static int canDeserialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        i1 = 0;
        o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createDeserializationContext(o1, o0);
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).hasValueDeserializerFor(arg1, o1);
        return iA1;
    }

    /** canDeserialize(Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/concurrent/atomic/AtomicReference;)Z */
    public static int canDeserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createDeserializationContext(o0, o1);
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).hasValueDeserializerFor(arg1, arg2);
        return iA1;
    }

    /** canSerialize(Ljava/lang/Class;)Z */
    public static int canSerialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
        i1 = 0;
        o1 = null;
        iA1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).hasSerializerFor(arg1, o1);
        return iA1;
    }

    /** canSerialize(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z */
    public static int canSerialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
        iA1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).hasSerializerFor(arg1, arg2);
        return iA1;
    }

    /** clearProblemHandlers()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object clearProblemHandlers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withNoProblemHandlers();
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        return self;
    }

    /** coercionConfigDefaults()Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public static Object coercionConfigDefaults(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._coercionConfigs;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o0).defaultCoercions();
        return o0;
    }

    /** coercionConfigFor(Lcom/fasterxml/jackson/databind/type/LogicalType;)Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public static Object coercionConfigFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._coercionConfigs;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o0).findOrCreateCoercion(arg1);
        return arg1;
    }

    /** coercionConfigFor(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public static Object coercionConfigFor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._coercionConfigs;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o0).findOrCreateCoercion$2(arg1);
        return arg1;
    }

    /** configOverride(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MutableConfigOverride; */
    public static Object configOverride(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).findOrCreateOverride(arg1);
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;Z)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object configure(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        ((api.com.fasterxml.jackson.core.JsonFactory) o0).configure(arg1, arg2);
        return self;
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonParser$Feature;Z)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object configure$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        ((api.com.fasterxml.jackson.core.JsonFactory) o0).configure$2(arg1, arg2);
        return self;
    }

    /** configure(Lcom/fasterxml/jackson/databind/DeserializationFeature;Z)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object configure$3(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) oA2).with$3(arg1);
                    block = 3; continue;
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) oA2).without(arg1);
                case 3:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
                    return self;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/databind/MapperFeature;Z)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object configure$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
                    o1 = new api.com.fasterxml.jackson.databind.MapperFeature[] {(api.com.fasterxml.jackson.databind.MapperFeature) arg1};
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with(o1);
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.SerializationConfig.class);
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
                    o1 = new api.com.fasterxml.jackson.databind.MapperFeature[] {(api.com.fasterxml.jackson.databind.MapperFeature) arg1};
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).without(o1);
                    block = 2; continue;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = o0;
                    if (arg2 == 0) { block = 7; continue; }
                case 5:
                    oA2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
                    arg1 = new api.com.fasterxml.jackson.databind.MapperFeature[] {(api.com.fasterxml.jackson.databind.MapperFeature) arg1};
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) oA2).with(arg1);
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
                    block = 8; continue;
                case 7:
                    oA2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
                    arg1 = new api.com.fasterxml.jackson.databind.MapperFeature[] {(api.com.fasterxml.jackson.databind.MapperFeature) arg1};
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) oA2).without(arg1);
                    block = 6; continue;
                case 8:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
                    return self;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/databind/SerializationFeature;Z)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object configure$5(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) oA2).with(arg1);
                    block = 3; continue;
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) oA2).without(arg1);
                case 3:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
                    return self;
            }
        }
    }

    /** constructType(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "typeRef";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg1);
        return arg1;
    }

    /** constructType(Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "t";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        return arg1;
    }

    /** convertValue(Ljava/lang/Object;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object convertValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._convert(arg1, arg2);
        return arg1;
    }

    /** convertValue(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object convertValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._convert(arg1, arg2);
        return arg1;
    }

    /** convertValue(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object convertValue$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._convert(arg1, arg2);
        return arg1;
    }

    /** copy()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper.class;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._checkInvalidCopy(o0);
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).$init(self);
        return o0;
    }

    /** createArrayNode()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object createArrayNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createArrayNode();
        return o0;
    }

    /** createArrayNode()Lcom/fasterxml/jackson/databind/node/ArrayNode; */
    public static Object createArrayNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).arrayNode();
        return o0;
    }

    /** createDeserializationContext(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public static Object createDeserializationContext(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationContext;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o0).createInstance(arg2, arg1, o1);
        return arg1;
    }

    /** createGenerator(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "out";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator$2(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createGenerator(Ljava/io/File;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "outputFile";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator$2(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) arg2).initialize(arg1);
        return arg1;
    }

    /** createGenerator(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "out";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        o1 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator(arg1, o1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createGenerator(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "out";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) arg2).initialize(arg1);
        return arg1;
    }

    /** createGenerator(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "w";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createNonBlockingByteArrayParser()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createNonBlockingByteArrayParser(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        o1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createNonBlockingByteArrayParser();
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(o1);
        return o0;
    }

    /** createObjectNode()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object createObjectNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createObjectNode();
        return o0;
    }

    /** createObjectNode()Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object createObjectNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).objectNode();
        return o0;
    }

    /** createParser(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$7(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser(Ljava/io/File;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "in";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "r";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$4(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser(Ljava/net/URL;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$5(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser([B)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$6(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser([BII)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$8(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser([C)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$8(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** createParser([CII)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$10(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$2(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
        return arg1;
    }

    /** deactivateDefaultTyping()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object deactivateDefaultTyping(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).setDefaultTyping(o0);
        return o0;
    }

    /** defaultClassIntrospector()Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector; */
    public static Object defaultClassIntrospector(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) o0).$init();
        return o0;
    }

    /** disable(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).without(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** disable(Lcom/fasterxml/jackson/databind/DeserializationFeature;[Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object disable$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).without(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** disable(Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object disable$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).without(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** disable(Lcom/fasterxml/jackson/databind/SerializationFeature;[Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object disable$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).without(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** disable([Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object disable$5(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    ((api.com.fasterxml.jackson.core.JsonFactory) o3).disable$2(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** disable([Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object disable$6(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    ((api.com.fasterxml.jackson.core.JsonFactory) o3).disable$3(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** disable([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object disable$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).without(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).without(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** disableDefaultTyping()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object disableDefaultTyping(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).setDefaultTyping(o0);
        return o0;
    }

    /** enable(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$3(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/databind/DeserializationFeature;[Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enable$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enable$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/databind/SerializationFeature;[Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enable$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** enable([Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enable$5(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    ((api.com.fasterxml.jackson.core.JsonFactory) o3).enable$2(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** enable([Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enable$6(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    ((api.com.fasterxml.jackson.core.JsonFactory) o3).enable$3(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** enable([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enable$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** enableDefaultTyping()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enableDefaultTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getPolymorphicTypeValidator();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).activateDefaultTyping(o0);
        return o0;
    }

    /** enableDefaultTyping(Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enableDefaultTyping$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_ARRAY;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).enableDefaultTyping(arg1, o0);
        return arg1;
    }

    /** enableDefaultTyping(Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enableDefaultTyping$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getPolymorphicTypeValidator();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).activateDefaultTyping(o0, arg1, arg2);
        return arg1;
    }

    /** enableDefaultTypingAsProperty(Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object enableDefaultTypingAsProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getPolymorphicTypeValidator();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).activateDefaultTypingAsProperty(o0, arg1, arg2);
        return arg1;
    }

    /** findAndRegisterModules()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object findAndRegisterModules(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper.findModules();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).registerModules(o0);
        return o0;
    }

    /** findMixInClassFor(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object findMixInClassFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).findMixInClassFor(arg1);
        return arg1;
    }

    /** generateJsonSchema(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/jsonschema/JsonSchema; */
    public static Object generateJsonSchema(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).generateJsonSchema(arg1);
        return arg1;
    }

    /** getDateFormat()Ljava/text/DateFormat; */
    public static Object getDateFormat(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getDateFormat();
        return o0;
    }

    /** getDeserializationConfig()Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object getDeserializationConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        return o0;
    }

    /** getDeserializationContext()Lcom/fasterxml/jackson/databind/DeserializationContext; */
    public static Object getDeserializationContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationContext;
        return o0;
    }

    /** getFactory()Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object getFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        return o0;
    }

    /** getInjectableValues()Lcom/fasterxml/jackson/databind/InjectableValues; */
    public static Object getInjectableValues(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        return o0;
    }

    /** getJsonFactory()Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object getJsonFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getFactory();
        return o0;
    }

    /** getNodeFactory()Lcom/fasterxml/jackson/databind/node/JsonNodeFactory; */
    public static Object getNodeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        return o0;
    }

    /** getPolymorphicTypeValidator()Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator; */
    public static Object getPolymorphicTypeValidator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getBaseSettings();
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getPolymorphicTypeValidator();
        return o0;
    }

    /** getPropertyNamingStrategy()Lcom/fasterxml/jackson/databind/PropertyNamingStrategy; */
    public static Object getPropertyNamingStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getPropertyNamingStrategy();
        return o0;
    }

    /** getRegisteredModuleIds()Ljava/util/Set; */
    public static Object getRegisteredModuleIds(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._registeredModuleTypes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptySet();
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.Collections.unmodifiableSet(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** getSerializationConfig()Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object getSerializationConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        return o0;
    }

    /** getSerializerFactory()Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public static Object getSerializerFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerFactory;
        return o0;
    }

    /** getSerializerProvider()Lcom/fasterxml/jackson/databind/SerializerProvider; */
    public static Object getSerializerProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider;
        return o0;
    }

    /** getSerializerProviderInstance()Lcom/fasterxml/jackson/databind/SerializerProvider; */
    public static Object getSerializerProviderInstance(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
        return o0;
    }

    /** getSubtypeResolver()Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver; */
    public static Object getSubtypeResolver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._subtypeResolver;
        return o0;
    }

    /** getTypeFactory()Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object getTypeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        return o0;
    }

    /** getVisibilityChecker()Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object getVisibilityChecker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getDefaultVisibilityChecker();
        return o0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonFactory$Feature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).isEnabled$2(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(arg1, o1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Z */
    public static int isEnabled$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).isEnabled(arg1, o1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamReadFeature;)Z */
    public static int isEnabled$4(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).isEnabled$2(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamWriteFeature;)Z */
    public static int isEnabled$5(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).isEnabled$3(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Z */
    public static int isEnabled$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/MapperFeature;)Z */
    public static int isEnabled$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/SerializationFeature;)Z */
    public static int isEnabled$8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** missingNode()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object missingNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).missingNode();
        return o0;
    }

    /** missingNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object missingNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).missingNode();
        return o0;
    }

    /** mixInCount()I */
    public static int mixInCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns;
        i0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).localSize();
        return i0;
    }

    /** nullNode()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object nullNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).nullNode();
        return o0;
    }

    /** nullNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object nullNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).nullNode();
        return o0;
    }

    /** readTree(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object readTree(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "p";
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.JsonNode.class;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).constructType(o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readValue(o0, arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg1).nullNode();
                case 5:
                    return arg1;
            }
        }
    }

    /** readTree(Ljava/io/File;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "file";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readTreeAndClose(arg1);
        return arg1;
    }

    /** readTree(Ljava/io/InputStream;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "in";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readTreeAndClose(arg1);
        return arg1;
    }

    /** readTree(Ljava/io/Reader;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "r";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readTreeAndClose(arg1);
        return arg1;
    }

    /** readTree(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "content";
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$4(arg1);
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readTreeAndClose(arg1);
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** readTree(Ljava/net/URL;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "source";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$5(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readTreeAndClose(arg1);
        return arg1;
    }

    /** readTree([B)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$6(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readTreeAndClose(arg1);
        return arg1;
    }

    /** readTree([BII)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$8(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readTreeAndClose(arg1);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/ResolvedType;)Ljava/lang/Object; */
    public static Object readValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JavaType.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readValue(o0, arg1, arg2);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o1).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readValue(o0, arg1, arg2);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readValue(o0, arg1, arg2);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o1).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readValue(o0, arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/DataInput;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$7(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/DataInput;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$7(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/File;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$7(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/File;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$8(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/File;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$9(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/InputStream;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$10(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$2(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/InputStream;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$11(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$12(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$2(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/Reader;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$13(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$3(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/Reader;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$14(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$15(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$3(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/lang/String;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$16(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValue(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/lang/String;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$17(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "content";
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
                case 1:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$4(arg1);
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$18(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValue(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/net/URL;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$19(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$5(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/net/URL;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$20(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$5(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue(Ljava/net/URL;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$21(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$5(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue([BIILcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$22(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser(arg1, arg2, arg3);
        oA2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        oA2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) oA2).constructType$2(arg4);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, oA2);
        return arg1;
    }

    /** readValue([BIILcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$23(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg4);
        return arg1;
    }

    /** readValue([BIILjava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$24(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser(arg1, arg2, arg3);
        oA2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        oA2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) oA2).constructType(arg4);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, oA2);
        return arg1;
    }

    /** readValue([BLcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$25(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$6(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue([BLcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$26(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$6(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValue([BLjava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$27(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createParser$6(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._readMapAndClose(arg1, arg2);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/ResolvedType;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JavaType.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValues(arg1, arg2);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValues(arg1, arg2);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i6 = 0, i7 = 0;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o4 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createDeserializationContext(arg1, o0);
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._findRootDeserializer(o4, arg2);
        o0 = api.com.fasterxml.jackson.databind.MappingIterator.$allocate();
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = o0;
        o2 = arg2;
        o3 = arg1;
        ((api.com.fasterxml.jackson.databind.MappingIterator) o1).$init(o2, o3, o4, o5, i6, o7);
        return o0;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValues(arg1, arg2);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/ResolvedType;)Ljava/util/Iterator; */
    public static Object readValues$5(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValues$2(arg1, arg2);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/util/Iterator; */
    public static Object readValues$6(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValues$3(arg1, arg2);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Class;)Ljava/util/Iterator; */
    public static Object readValues$7(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValues$4(arg1, arg2);
        return arg1;
    }

    /** reader()Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newReader(o0);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) o0).with(o1);
        return o0;
    }

    /** reader(Lcom/fasterxml/jackson/core/Base64Variant;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$2(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newReader(arg1);
        return arg1;
    }

    /** reader(Lcom/fasterxml/jackson/core/FormatSchema;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._verifySchemaType(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        i3 = 0;
        o3 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i2 = 0;
        o2 = null;
        o0 = self;
        o4 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** reader(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg1);
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** reader(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newReader(arg1);
        return arg1;
    }

    /** reader(Lcom/fasterxml/jackson/databind/DeserializationFeature;[Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newReader(arg1);
        return arg1;
    }

    /** reader(Lcom/fasterxml/jackson/databind/InjectableValues;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i2 = 0;
        o2 = null;
        o0 = self;
        o5 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** reader(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        o2 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** reader(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newReader(arg1);
        return arg1;
    }

    /** reader(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$10(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newReader(o0);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o0).with$2(arg1);
        return arg1;
    }

    /** reader(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object reader$11(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** readerFor(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object readerFor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType$2(arg1);
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** readerFor(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object readerFor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        o2 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** readerFor(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object readerFor$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** readerForArrayOf(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object readerForArrayOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructArrayType(arg1);
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** readerForListOf(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object readerForListOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        o2 = api.java.util.List.class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructCollectionType(o2, arg1);
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** readerForMapOf(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object readerForMapOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        o2 = api.java.util.Map.class;
        o3 = api.java.lang.String.class;
        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructMapType(o2, o3, arg1);
        i4 = 0;
        o4 = null;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        i3 = 0;
        o3 = null;
        o0 = self;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0)._newReader(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** readerForUpdating(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object readerForUpdating(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i6 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
        o1 = ((api.java.lang.Object) arg1).$getClass();
        o4 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(o1);
        o3 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        i6 = 0;
        o6 = null;
        o7 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues;
        o2 = self;
        o5 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o2)._newReader(o3, o4, o5, o6, o7);
        return arg1;
    }

    /** readerWithView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object readerWithView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getDeserializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withView(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newReader(arg1);
        return arg1;
    }

    /** registerModule(Lcom/fasterxml/jackson/databind/Module;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object registerModule(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "module";
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.Module) arg1).getModuleName();
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.Module) arg1).version();
                    if (o0 == null) { block = 12; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.Module) arg1).getDependencies();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.Module.class);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self).registerModule(o1);
                    block = 3; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.IGNORE_DUPLICATE_MODULE_REGISTRATIONS;
                    i0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).isEnabled$4(o0);
                    if (i0 == 0) { block = 11; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.Module) arg1).getTypeId();
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._registeredModuleTypes;
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o1).$init();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._registeredModuleTypes = o1;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._registeredModuleTypes;
                    i0 = ((api.java.util.Set) o1).add(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    return self;
                case 11:
                    o0 = api.com.fasterxml.jackson.databind.ObjectMapper$1.$allocate();
                    ((api.com.fasterxml.jackson.databind.ObjectMapper$1) o0).$init(self);
                    ((api.com.fasterxml.jackson.databind.Module) arg1).setupModule(o0);
                    return self;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Module without defined version";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Module without defined name";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** registerModules(Ljava/lang/Iterable;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object registerModules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "modules";
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.Module.class);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self).registerModule(o0);
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** registerModules([Lcom/fasterxml/jackson/databind/Module;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object registerModules$2(Object self, Object arg1) throws Throwable {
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
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self).registerModule(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** registerSubtypes(Ljava/util/Collection;)V */
    public static void registerSubtypes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSubtypeResolver();
        ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o0).registerSubtypes(arg1);
        return;
    }

    /** registerSubtypes([Lcom/fasterxml/jackson/databind/jsontype/NamedType;)V */
    public static void registerSubtypes$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSubtypeResolver();
        ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o0).registerSubtypes$2(arg1);
        return;
    }

    /** registerSubtypes([Ljava/lang/Class;)V */
    public static void registerSubtypes$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSubtypeResolver();
        ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o0).registerSubtypes$3(arg1);
        return;
    }

    /** setAccessorNaming(Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy$Provider;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setAccessorNaming(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$3(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$3(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setAnnotationIntrospector(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setAnnotationIntrospector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$4(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$4(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setAnnotationIntrospectors(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setAnnotationIntrospectors(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$4(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).with$4(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setBase64Variant(Lcom/fasterxml/jackson/core/Base64Variant;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setBase64Variant(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$2(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$2(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setConfig(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setConfig(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "config";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setConfig(Lcom/fasterxml/jackson/databind/SerializationConfig;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setConfig$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "config";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setConstructorDetector(Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setConstructorDetector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$4(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setDateFormat(Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDateFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$5(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$2(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setDefaultLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDefaultLeniency(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).setDefaultLeniency(arg1);
        return self;
    }

    /** setDefaultMergeable(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDefaultMergeable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).setDefaultMergeable(arg1);
        return self;
    }

    /** setDefaultPrettyPrinter(Lcom/fasterxml/jackson/core/PrettyPrinter;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDefaultPrettyPrinter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withDefaultPrettyPrinter(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setDefaultPropertyInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Include;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDefaultPropertyInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.construct(arg1, arg1);
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).setDefaultInclusion(arg1);
        return self;
    }

    /** setDefaultPropertyInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDefaultPropertyInclusion$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).setDefaultInclusion(arg1);
        return self;
    }

    /** setDefaultSetterInfo(Lcom/fasterxml/jackson/annotation/JsonSetter$Value;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDefaultSetterInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).setDefaultSetterInfo(arg1);
        return self;
    }

    /** setDefaultTyping(Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDefaultTyping(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$6(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$6(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setDefaultVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setDefaultVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        arg1 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.construct(arg1);
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).setDefaultVisibility(arg1);
        return self;
    }

    /** setFilterProvider(Lcom/fasterxml/jackson/databind/ser/FilterProvider;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setFilterProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withFilters(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setFilters(Lcom/fasterxml/jackson/databind/ser/FilterProvider;)V */
    public static void setFilters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withFilters(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return;
    }

    /** setHandlerInstantiator(Lcom/fasterxml/jackson/databind/cfg/HandlerInstantiator;)Ljava/lang/Object; */
    public static Object setHandlerInstantiator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$7(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$7(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setInjectableValues(Lcom/fasterxml/jackson/databind/InjectableValues;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setInjectableValues(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._injectableValues = arg1;
        return self;
    }

    /** setLocale(Ljava/util/Locale;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$8(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$8(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setMixInAnnotations(Ljava/util/Map;)V */
    public static void setMixInAnnotations(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).setMixIns(arg1);
        return;
    }

    /** setMixInResolver(Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setMixInResolver(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).withOverrides(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns;
                    if (arg1 == o0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns = arg1;
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$9(o1, arg1);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
                    o0 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init(o1, arg1);
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = o0;
                case 2:
                    return self;
            }
        }
    }

    /** setMixIns(Ljava/util/Map;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setMixIns(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._mixIns;
        ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).setLocalDefinitions(arg1);
        return self;
    }

    /** setNodeFactory(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setNodeFactory(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$5(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setPolymorphicTypeValidator(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setPolymorphicTypeValidator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getBaseSettings();
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).with(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0)._withBase(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setPropertyInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setPropertyInclusion(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).setDefaultPropertyInclusion(arg1);
        return arg1;
    }

    /** setPropertyNamingStrategy(Lcom/fasterxml/jackson/databind/PropertyNamingStrategy;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setPropertyNamingStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$9(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$9(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = arg1;
        return self;
    }

    /** setSerializationInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Include;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setSerializationInclusion(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.construct(arg1, arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).setPropertyInclusion(arg1);
        return self;
    }

    /** setSerializerFactory(Lcom/fasterxml/jackson/databind/ser/SerializerFactory;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setSerializerFactory(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerFactory = arg1;
        return self;
    }

    /** setSerializerProvider(Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setSerializerProvider(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider = arg1;
        return self;
    }

    /** setSubtypeResolver(Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setSubtypeResolver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._subtypeResolver = arg1;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$2(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$3(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setTimeZone(Ljava/util/TimeZone;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setTimeZone(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$10(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$10(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setTypeFactory(Lcom/fasterxml/jackson/databind/type/TypeFactory;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setTypeFactory(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory = arg1;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$11(arg1);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._deserializationConfig = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$11(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializationConfig = arg1;
        return self;
    }

    /** setVisibility(Lcom/fasterxml/jackson/annotation/PropertyAccessor;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setVisibility(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).getDefaultVisibility();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o0).withVisibility(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) arg2).setDefaultVisibility(arg1);
        return self;
    }

    /** setVisibility(Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker;)Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object setVisibility$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).setDefaultVisibility(arg1);
        return self;
    }

    /** setVisibilityChecker(Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker;)V */
    public static void setVisibilityChecker(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).setVisibility(arg1);
        return;
    }

    /** tokenStreamFactory()Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object tokenStreamFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
        return o0;
    }

    /** treeAsTokens(Lcom/fasterxml/jackson/core/TreeNode;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object treeAsTokens(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "n";
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
        o0 = api.com.fasterxml.jackson.databind.node.TreeTraversingParser.$allocate();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
        ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) o0).$init(arg1, self);
        return o0;
    }

    /** treeToValue(Lcom/fasterxml/jackson/core/TreeNode;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object treeToValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        o1 = api.com.fasterxml.jackson.core.TreeNode.class;
                        i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg2);
                        if (i1 == 0) { block = 7; continue; }
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.lang.Object) arg1).$getClass();
                        i1 = ((api.java.lang.Class) arg2).isAssignableFrom(o1);
                        if (i1 == 0) { block = 7; continue; }
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        return arg1;
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.com.fasterxml.jackson.core.TreeNode) arg1).asToken();
                        o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o1 != o2) { block = 9; continue; }
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        return o0;
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                        if (o1 != o0) { block = 14; continue; }
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.node.POJONode ? 1 : 0);
                        if (i0 == 0) { block = 14; continue; }
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o0 = arg1;
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.node.POJONode.class);
                        o0 = ((api.com.fasterxml.jackson.databind.node.POJONode) o0).getPojo();
                        if (o0 == null) { block = 13; continue; }
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        i1 = ((api.java.lang.Class) arg2).isInstance(o0);
                        if (i1 == 0) { block = 14; continue; }
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        return o0;
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).treeAsTokens(arg1);
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readValue$2(arg1, arg2);
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    return arg1;
                case 16:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(o0, arg1);
                    throw (Throwable) arg2;
                case 17:
                    throw (Throwable) arg1;
            }
        }
    }

    /** updateValue(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object updateValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    if (arg2 == null) { block = 9; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(self, i1);
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    i1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).isEnabled(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).forceUseOfBigDecimal(i1);
                case 4:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                        o2 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_ROOT_VALUE;
                        o1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o1).without(o2);
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o1);
                        ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o1).serializeValue(o0, arg2);
                        arg2 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).asParser();
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readerForUpdating(arg1);
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1).readValue(arg2);
                        ((api.com.fasterxml.jackson.core.JsonParser) arg2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 9; continue;
                case 6:
                    arg1 = caughtError;
                    iA2 = (arg1 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonMappingException.class);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 9:
                    return arg1;
            }
        }
    }

    /** valueToTree(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object valueToTree(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg1).nullNode();
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(self, i1);
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS;
                    i1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).isEnabled(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).forceUseOfBigDecimal(i1);
                case 4:
                    try {
                        ((api.com.fasterxml.jackson.databind.ObjectMapper) self).writeValue(o0, arg1);
                        arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).asParser();
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).readTree(arg1);
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                        ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return o0;
                case 6:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }

    /** writeTree(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/core/TreeNode;)V */
    public static void writeTree(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "g";
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o1).serializeValue(arg1, arg2);
                    arg2 = api.com.fasterxml.jackson.databind.SerializationFeature.FLUSH_AFTER_WRITE_VALUE;
                    iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                case 2:
                    return;
            }
        }
    }

    /** writeTree(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/JsonNode;)V */
    public static void writeTree$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "g";
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o1).serializeValue(arg1, arg2);
                    arg2 = api.com.fasterxml.jackson.databind.SerializationFeature.FLUSH_AFTER_WRITE_VALUE;
                    iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                case 2:
                    return;
            }
        }
    }

    /** writeValue(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void writeValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "g";
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._assertNotNull(o0, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.INDENT_OUTPUT;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).getPrettyPrinter();
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).constructDefaultPrettyPrinter();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setPrettyPrinter(o1);
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.CLOSE_CLOSEABLE;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = (arg2 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeCloseableValue(arg1, arg2, o0);
                    block = 8; continue;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._serializerProvider(o0);
                    ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o1).serializeValue(arg1, arg2);
                    arg2 = api.com.fasterxml.jackson.databind.SerializationFeature.FLUSH_AFTER_WRITE_VALUE;
                    iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(arg2);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                case 8:
                    return;
            }
        }
    }

    /** writeValue(Ljava/io/DataOutput;Ljava/lang/Object;)V */
    public static void writeValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createGenerator(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeValueAndClose(arg1, arg2);
        return;
    }

    /** writeValue(Ljava/io/File;Ljava/lang/Object;)V */
    public static void writeValue$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createGenerator(arg1, o0);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeValueAndClose(arg1, arg2);
        return;
    }

    /** writeValue(Ljava/io/OutputStream;Ljava/lang/Object;)V */
    public static void writeValue$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createGenerator$2(arg1, o0);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeValueAndClose(arg1, arg2);
        return;
    }

    /** writeValue(Ljava/io/Writer;Ljava/lang/Object;)V */
    public static void writeValue$5(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createGenerator$2(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeValueAndClose(arg1, arg2);
        return;
    }

    /** writeValueAsBytes(Ljava/lang/Object;)[B */
    public static Object writeValueAsBytes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1)._getBufferRecycler();
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).$init(o1);
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createGenerator$2(o0, o1);
                        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeValueAndClose(o1, arg1);
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).release();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** writeValueAsString(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object writeValueAsString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.SegmentedStringWriter.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._jsonFactory;
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1)._getBufferRecycler();
                    ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) o0).$init(o1);
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).createGenerator$2(o0);
                        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._writeValueAndClose(o1, arg1);
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) o0).getAndClear();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** writer()Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0);
        return o0;
    }

    /** writer(Lcom/fasterxml/jackson/core/Base64Variant;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$2(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(arg1);
        return arg1;
    }

    /** writer(Lcom/fasterxml/jackson/core/FormatSchema;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._verifySchemaType(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, arg1);
        return arg1;
    }

    /** writer(Lcom/fasterxml/jackson/core/PrettyPrinter;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter.NULL_PRETTY_PRINTER;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, o1, arg1);
                    return arg1;
            }
        }
    }

    /** writer(Lcom/fasterxml/jackson/core/io/CharacterEscapes;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).with(arg1);
        return arg1;
    }

    /** writer(Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(arg1);
        return arg1;
    }

    /** writer(Lcom/fasterxml/jackson/databind/SerializationFeature;[Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$7(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(arg1);
        return arg1;
    }

    /** writer(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$4(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(arg1);
        return arg1;
    }

    /** writer(Lcom/fasterxml/jackson/databind/ser/FilterProvider;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withFilters(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(arg1);
        return arg1;
    }

    /** writer(Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writer$10(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(arg1);
        return arg1;
    }

    /** writerFor(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writerFor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = o1;
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).constructType$2(arg1);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, arg1, o1);
                    return arg1;
            }
        }
    }

    /** writerFor(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writerFor$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, arg1, o1);
        return arg1;
    }

    /** writerFor(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writerFor$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = o1;
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).constructType(arg1);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, arg1, o1);
                    return arg1;
            }
        }
    }

    /** writerWithDefaultPrettyPrinter()Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writerWithDefaultPrettyPrinter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        o1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).getDefaultPrettyPrinter();
        i2 = 0;
        o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, o2, o1);
        return o0;
    }

    /** writerWithType(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writerWithType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = o1;
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).constructType$2(arg1);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, arg1, o1);
                    return arg1;
            }
        }
    }

    /** writerWithType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writerWithType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, arg1, o1);
        return arg1;
    }

    /** writerWithType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writerWithType$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = o1;
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._typeFactory;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).constructType(arg1);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(o0, arg1, o1);
                    return arg1;
            }
        }
    }

    /** writerWithView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object writerWithView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self).getSerializationConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withView(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) self)._newWriter(arg1);
        return arg1;
    }
}
