package lowered.com.fasterxml.jackson.databind;

/** DeserializationContext.java (com.fasterxml.jackson.databind.DeserializationContext) */
public abstract class DeserializationContext {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/util/ArrayBuilders; */
    public transient Object _arrayBuilders;
    /** Lcom/fasterxml/jackson/databind/cfg/ContextAttributes; */
    public transient Object _attributes;
    /** Lcom/fasterxml/jackson/databind/deser/DeserializerCache; */
    public Object _cache;
    /** Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public Object _config;
    /** Lcom/fasterxml/jackson/databind/util/LinkedNode; */
    public Object _currentType;
    /** Ljava/text/DateFormat; */
    public transient Object _dateFormat;
    /** Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public Object _factory;
    public int _featureFlags;
    /** Lcom/fasterxml/jackson/databind/InjectableValues; */
    public Object _injectableValues;
    /** Lcom/fasterxml/jackson/databind/util/ObjectBuffer; */
    public transient Object _objectBuffer;
    /** Lcom/fasterxml/jackson/core/JsonParser; */
    public transient Object _parser;
    /** Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public Object _readCapabilities;
    /** Ljava/lang/Class; */
    public Object _view;

    /** checkUnresolvedObjectId()V */
    public abstract void checkUnresolvedObjectId();

    /** deserializerInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public abstract Object deserializerInstance(Object arg1, Object arg2);

    /** findObjectId(Ljava/lang/Object;Lcom/fasterxml/jackson/annotation/ObjectIdGenerator;Lcom/fasterxml/jackson/annotation/ObjectIdResolver;)Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId; */
    public abstract Object findObjectId(Object arg1, Object arg2, Object arg3);

    /** keyDeserializerInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public abstract Object keyDeserializerInstance(Object arg1, Object arg2);

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.fasterxml.jackson.databind.DatabindContext) self).$init();
        o0 = api.com.fasterxml.jackson.databind.deser.DeserializerCache.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) o0).$init();
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache = o0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._factory;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory = o0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._config;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config = o0;
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._featureFlags;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags = i0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._readCapabilities;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._readCapabilities = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._view;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._view = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._injectableValues = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.DatabindContext) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._cache;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._factory;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._readCapabilities = arg1;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg2).getDeserializationFeatures();
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags = iA2;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._view = arg1;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser = arg1;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._injectableValues = arg1;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._attributes = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/InjectableValues;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.DatabindContext) self).$init();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._cache;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache = o0;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._factory;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory = arg1;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg3).getReadCapabilities();
                case 3:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._readCapabilities = arg1;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config = arg2;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg2).getDeserializationFeatures();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags = iA1;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg2).getActiveView();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._view = arg1;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser = arg3;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._injectableValues = arg4;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg2).getAttributes();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._attributes = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.com.fasterxml.jackson.databind.DatabindContext) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._cache;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache = o0;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._config;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._featureFlags;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._readCapabilities;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._readCapabilities = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._view;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._view = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._parser;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._injectableValues;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._injectableValues = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._attributes = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/deser/DeserializerCache;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.DatabindContext) self).$init();
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory = arg1;
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.com.fasterxml.jackson.databind.deser.DeserializerCache.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) arg2).$init();
                case 3:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache = arg2;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags = iA1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._readCapabilities = arg1;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config = arg1;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._injectableValues = arg1;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._view = arg1;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._attributes = arg1;
                    return;
                case 4:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "Cannot pass null DeserializerFactory";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _getDateFormat()Ljava/text/DateFormat; */
    public static Object _getDateFormat(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._dateFormat;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getDateFormat();
                    o0 = ((api.java.text.DateFormat) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.text.DateFormat.class);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._dateFormat = o0;
                    return o0;
            }
        }
    }

    /** _isCompatible(Ljava/lang/Class;Ljava/lang/Object;)Z */
    public static int _isCompatible(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    i1 = ((api.java.lang.Class) arg1).isInstance(arg2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i1 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.wrapperType(arg1);
                    iA1 = ((api.java.lang.Class) arg1).isInstance(arg2);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    return i0;
            }
        }
    }

    /** _shapeForToken(Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/String; */
    public static Object _shapeForToken(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 10; continue;
                        case 2: block = 10; continue;
                        case 3: block = 10; continue;
                        case 4: block = 9; continue;
                        case 5: block = 9; continue;
                        case 6: block = 8; continue;
                        case 7: block = 8; continue;
                        case 8: block = 7; continue;
                        case 9: block = 6; continue;
                        case 10: block = 5; continue;
                        case 11: block = 4; continue;
                        case 12: block = 3; continue;
                    }
                case 2:
                    arg1 = "[Unavailable value]";
                    return arg1;
                case 3:
                    arg1 = "Null value";
                    return arg1;
                case 4:
                    arg1 = "String value";
                    return arg1;
                case 5:
                    arg1 = "Integer value";
                    return arg1;
                case 6:
                    arg1 = "Floating-point value";
                    return arg1;
                case 7:
                    arg1 = "Embedded Object";
                    return arg1;
                case 8:
                    arg1 = "Boolean value";
                    return arg1;
                case 9:
                    arg1 = "Array value";
                    return arg1;
                case 10:
                    arg1 = "Object value";
                    return arg1;
                case 11:
                    arg1 = "<end of input>";
                    return arg1;
            }
        }
    }

    /** canOverrideAccessModifiers()Z */
    public static int canOverrideAccessModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).canOverrideAccessModifiers();
        return i0;
    }

    /** constructCalendar(Ljava/util/Date;)Ljava/util/Calendar; */
    public static Object constructCalendar(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getTimeZone();
        o0 = api.java.util.Calendar.getInstance$2(o0);
        ((api.java.util.Calendar) o0).setTime(arg1);
        return o0;
    }

    /** constructSpecializedType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructSpecializedType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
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
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructSpecializedType(arg1, arg2, i1);
                    return arg1;
            }
        }
    }

    /** constructType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** endOfInputException(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object endOfInputException(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Unexpected end-of-input when trying to deserialize a ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.Class) arg1).getName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from(o0, arg1, o1);
        return arg1;
    }

    /** extractScalarFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Class;)Ljava/lang/String; */
    public static Object extractScalarFromObject(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(arg3);
        arg2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._shapeForToken(arg2);
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
        arg2 = "Cannot deserialize value of type %s from %s (token `JsonToken.START_OBJECT`)";
        arg1 = api.java.lang.String.format(arg2, arg1);
        iA2 = 0;
        arg2 = null;
        arg2 = new api.java.lang.Object[iA2];
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportInputMismatch(arg3, arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** findClass(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object findClass(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getTypeFactory();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).findClass(arg1);
        return arg1;
    }

    /** findCoercionAction(Lcom/fasterxml/jackson/databind/type/LogicalType;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/cfg/CoercionInputShape;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object findCoercionAction(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).findCoercionAction(arg1, arg2, arg3);
        return arg1;
    }

    /** findCoercionFromBlankString(Lcom/fasterxml/jackson/databind/type/LogicalType;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/cfg/CoercionAction;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object findCoercionFromBlankString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).findCoercionFromBlankString(arg1, arg2, arg3);
        return arg1;
    }

    /** findContextualValueDeserializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findContextualValueDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) o0).findValueDeserializer(self, o1, arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).handleSecondaryContextualization(o0, arg2, arg1);
                case 2:
                    return o0;
            }
        }
    }

    /** findInjectableValue(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object findInjectableValue(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._injectableValues;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.classOf(arg1);
                    o1 = "No \'injectableValues\' configured, cannot inject value with id [%s]";
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = api.java.lang.String.format(o1, o2);
                    ((api.com.fasterxml.jackson.databind.DatabindContext) self).reportBadDefinition$2(o0, o1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._injectableValues;
                    arg1 = ((api.com.fasterxml.jackson.databind.InjectableValues) o0).findInjectableValue(arg1, self, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** findKeyDeserializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public static Object findKeyDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) o0).findKeyDeserializer(self, o1, arg1);
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ContextualKeyDeserializer) arg1).createContextual(self, arg2);
                case 2:
                    return arg1;
            }
        }
    }

    /** findNonContextualValueDeserializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findNonContextualValueDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache;
        o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) o0).findValueDeserializer(self, o1, arg1);
        return arg1;
    }

    /** findRootValueDeserializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findRootValueDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) o0).findValueDeserializer(self, o1, arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).handleSecondaryContextualization(o0, o1, arg1);
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory;
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) o2).findTypeDeserializer(o3, arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg1).forProperty(o1);
                    o1 = api.com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer) o1).$init(arg1, o0);
                    return o1;
                case 4:
                    return o0;
            }
        }
    }

    /** getActiveView()Ljava/lang/Class; */
    public static Object getActiveView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._view;
        return o0;
    }

    /** getAnnotationIntrospector()Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public static Object getAnnotationIntrospector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getAnnotationIntrospector();
        return o0;
    }

    /** getArrayBuilders()Lcom/fasterxml/jackson/databind/util/ArrayBuilders; */
    public static Object getArrayBuilders(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._arrayBuilders;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ArrayBuilders) o0).$init();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._arrayBuilders = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._arrayBuilders;
                    return o0;
            }
        }
    }

    /** getAttribute(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getAttribute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._attributes;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ContextAttributes) o0).getAttribute(arg1);
        return arg1;
    }

    /** getBase64Variant()Lcom/fasterxml/jackson/core/Base64Variant; */
    public static Object getBase64Variant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getBase64Variant();
        return o0;
    }

    /** getConfig()Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object getConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        return o0;
    }

    /** getConfig()Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public static Object getConfig$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getConfig();
        return o0;
    }

    /** getContextualType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContextualType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JavaType.class);
                case 3:
                    return o0;
            }
        }
    }

    /** getDateFormat()Ljava/text/DateFormat; */
    public static Object getDateFormat(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._getDateFormat();
        return o0;
    }

    /** getDefaultPropertyFormat(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object getDefaultPropertyFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getDefaultPropertyFormat(arg1);
        return arg1;
    }

    /** getDeserializationFeatures()I */
    public static int getDeserializationFeatures(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags;
        return i0;
    }

    /** getFactory()Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public static Object getFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory;
        return o0;
    }

    /** getLocale()Ljava/util/Locale; */
    public static Object getLocale(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getLocale();
        return o0;
    }

    /** getNodeFactory()Lcom/fasterxml/jackson/databind/node/JsonNodeFactory; */
    public static Object getNodeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        return o0;
    }

    /** getParser()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object getParser(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        return o0;
    }

    /** getTimeZone()Ljava/util/TimeZone; */
    public static Object getTimeZone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTimeZone();
        return o0;
    }

    /** getTypeFactory()Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object getTypeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        return o0;
    }

    /** handleBadMerge(Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void handleBadMerge(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.IGNORE_MERGE_FOR_UNMERGEABLE;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg1).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).constructType(arg1);
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Invalid configuration: values of type %s cannot be merged";
                    o0 = api.java.lang.String.format(o1, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
                    arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(o1, o0, arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleInstantiationProblem(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object; */
    public static Object handleInstantiationProblem(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getProblemHandlers();
                case 1:
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o1).handleInstantiationProblem(self, arg1, arg2, arg3);
                    o2 = api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
                    if (o1 == o2) { block = 6; continue; }
                case 3:
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._isCompatible(arg1, o1);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).constructType(arg1);
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(arg1);
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(o1);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o1};
                    o3 = "DeserializationProblemHandler.handleInstantiationProblem() for type %s returned value of type %s";
                    o1 = api.java.lang.String.format(o3, o1);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportBadDefinition(o2, o1);
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).next();
                    block = 1; continue;
                case 7:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfIOE(arg3);
                    arg2 = api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).isEnabled$2(arg2);
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg3);
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).instantiationException(arg1, arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleMissingInstantiator(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object handleMissingInstantiator(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
                case 2:
                    arg4 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg4, arg5);
                    arg5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    arg5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg5).getProblemHandlers();
                case 3:
                    if (arg5 == null) { block = 9; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg5).value();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o0).handleMissingInstantiator(o1, o2, o3, o4, o5);
                    o1 = api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
                    if (o0 == o1) { block = 8; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._isCompatible(arg1, o0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).constructType(arg1);
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(arg1);
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(o0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o0};
                    o2 = "DeserializationProblemHandler.handleMissingInstantiator() for type %s returned value of type %s";
                    o0 = api.java.lang.String.format(o2, o0);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportBadDefinition(o1, o0);
                case 8:
                    arg5 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg5).next();
                    block = 3; continue;
                case 9:
                    if (arg2 != null) { block = 11; continue; }
                case 10:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg4};
                    arg3 = "Cannot construct instance of %s: %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).reportBadDefinition$2(arg1, arg2);
                    return arg1;
                case 11:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) arg2).canInstantiate();
                    if (iA2 != 0) { block = 13; continue; }
                case 12:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg4};
                    arg3 = "Cannot construct instance of %s (no Creators, like default constructor, exist): %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).reportBadDefinition$2(arg1, arg2);
                    return arg1;
                case 13:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg4};
                    arg3 = "Cannot construct instance of %s (although at least one Creator exists): %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    iA3 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.Object[iA3];
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportInputMismatch(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** handleMissingTypeId(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object handleMissingTypeId(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getProblemHandlers();
                case 1:
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o1).handleMissingTypeId(self, arg1, arg2, arg3);
                    if (o1 == null) { block = 8; continue; }
                case 3:
                    arg2 = api.java.lang.Void.class;
                    iA2 = ((api.com.fasterxml.jackson.databind.JavaType) o1).hasRawClass(arg2);
                    iA3 = 0;
                    arg3 = null;
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    return arg3;
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    iA2 = ((api.com.fasterxml.jackson.databind.JavaType) o1).isTypeOrSubTypeOf(arg2);
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "problem handler tried to resolve into non-subtype: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o1);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).invalidTypeIdException(arg1, arg3, arg2);
                    throw (Throwable) arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).next();
                    block = 1; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).missingTypeIdException(arg1, arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handlePrimaryContextualization(Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object handlePrimaryContextualization(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.deser.ContextualDeserializer ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.LinkedNode.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType;
                    ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).$init(arg3, o1);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType = o0;
                case 2:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.ContextualDeserializer.class);
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.ContextualDeserializer) arg1).createContextual(self, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType;
                    arg2 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg2).next();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType = arg2;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType;
                    arg2 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg2).next();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType = arg2;
                    throw (Throwable) arg1;
                case 5:
                    return arg1;
            }
        }
    }

    /** handleSecondaryContextualization(Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object handleSecondaryContextualization(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.deser.ContextualDeserializer ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.LinkedNode.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType;
                    ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).$init(arg3, o1);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType = o0;
                case 2:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.ContextualDeserializer.class);
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.ContextualDeserializer) arg1).createContextual(self, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType;
                    arg2 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg2).next();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType = arg2;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType;
                    arg2 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg2).next();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._currentType = arg2;
                    throw (Throwable) arg1;
                case 5:
                    return arg1;
            }
        }
    }

    /** handleUnexpectedToken(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object; */
    public static Object handleUnexpectedToken(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i4 = 0;
        o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).currentToken();
        i0 = 0;
        o0 = null;
        o5 = new api.java.lang.Object[i0];
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleUnexpectedToken(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** handleUnexpectedToken(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/JsonToken;Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object handleUnexpectedToken$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg4, arg5);
                    arg5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    arg5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg5).getProblemHandlers();
                case 1:
                    if (arg5 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg5).value();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o0).handleUnexpectedToken(o1, o2, o3, o4, o5);
                    o1 = api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
                    if (o0 == o1) { block = 6; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._isCompatible(o1, o0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(o0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o0};
                    o1 = "DeserializationProblemHandler.handleUnexpectedToken() for type %s returned value of type %s";
                    o0 = api.java.lang.String.format(o1, o0);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportBadDefinition(arg1, o0);
                case 6:
                    arg5 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg5).next();
                    block = 1; continue;
                case 7:
                    if (arg4 != null) { block = 11; continue; }
                case 8:
                    arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
                    if (arg2 != null) { block = 10; continue; }
                case 9:
                    arg5 = "Unexpected end-of-input when trying read value of type %s";
                    arg4 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    arg4 = api.java.lang.String.format(arg5, arg4);
                    block = 11; continue;
                case 10:
                    arg5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._shapeForToken(arg2);
                    arg4 = new api.java.lang.Object[] {(api.java.lang.Object) arg4, (api.java.lang.Object) arg5, (api.java.lang.Object) arg2};
                    arg5 = "Cannot deserialize value of type %s from %s (token `JsonToken.%s`)";
                    arg4 = api.java.lang.String.format(arg5, arg4);
                case 11:
                    if (arg2 == null) { block = 14; continue; }
                case 12:
                    iA2 = ((api.com.fasterxml.jackson.core.JsonToken) arg2).isScalarValue();
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg3).getText();
                case 14:
                    iA2 = 0;
                    arg2 = null;
                    arg2 = new api.java.lang.Object[iA2];
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportInputMismatch$2(arg1, arg4, arg2);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** handleUnexpectedToken(Ljava/lang/Class;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object; */
    public static Object handleUnexpectedToken$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0, iA1 = 0;
        o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).constructType(arg1);
        o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).currentToken();
        iA1 = 0;
        arg1 = null;
        o5 = new api.java.lang.Object[iA1];
        i4 = 0;
        o4 = null;
        o0 = self;
        o3 = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleUnexpectedToken(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** handleUnexpectedToken(Ljava/lang/Class;Lcom/fasterxml/jackson/core/JsonToken;Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object handleUnexpectedToken$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).constructType(arg1);
        o0 = self;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleUnexpectedToken(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** handleUnknownProperty(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Object;Ljava/lang/String;)Z */
    public static int handleUnknownProperty(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getProblemHandlers();
                case 1:
                    i1 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o4 = self;
                    o5 = arg1;
                    o6 = arg2;
                    o7 = arg3;
                    o8 = arg4;
                    i2 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o3).handleUnknownProperty(o4, o5, o6, o7, o8);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).next();
                    block = 1; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).isEnabled$2(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    return i1;
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    block = 10; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg2).getKnownPropertyNames();
                case 10:
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
                    arg1 = api.com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException.from(arg2, arg3, arg4, arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleUnknownTypeId(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object handleUnknownTypeId(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getProblemHandlers();
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o4 = self;
                    o5 = arg1;
                    o6 = arg2;
                    o7 = arg3;
                    o8 = arg4;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o3).handleUnknownTypeId(o4, o5, o6, o7, o8);
                    if (o2 == null) { block = 8; continue; }
                case 3:
                    arg3 = api.java.lang.Void.class;
                    iA3 = ((api.com.fasterxml.jackson.databind.JavaType) o2).hasRawClass(arg3);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    iA3 = ((api.com.fasterxml.jackson.databind.JavaType) o2).isTypeOrSubTypeOf(arg3);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "problem handler tried to resolve into non-subtype: ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o2);
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).invalidTypeIdException(arg1, arg2, arg3);
                    throw (Throwable) arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).next();
                    block = 1; continue;
                case 9:
                    arg3 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_INVALID_SUBTYPE;
                    iA3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).isEnabled$2(arg3);
                    if (iA3 != 0) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).invalidTypeIdException(arg1, arg2, arg4);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleWeirdKey(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object handleWeirdKey(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
                    arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    arg4 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg4).getProblemHandlers();
                case 1:
                    if (arg4 == null) { block = 9; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg4).value();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o0).handleWeirdKey(self, arg1, arg2, arg3);
                    o1 = api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
                    if (o0 == o1) { block = 8; continue; }
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    iA3 = ((api.java.lang.Class) arg1).isInstance(o0);
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(arg1);
                    arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(o0);
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) arg4};
                    arg4 = "DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s";
                    arg3 = api.java.lang.String.format(arg4, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).weirdStringException(arg2, arg1, arg3);
                    throw (Throwable) arg1;
                case 7:
                    return o0;
                case 8:
                    arg4 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg4).next();
                    block = 1; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).weirdKeyException(arg1, arg2, arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleWeirdNativeValue(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object; */
    public static Object handleWeirdNativeValue(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getProblemHandlers();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                case 1:
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).value();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o2).handleWeirdNativeValue(self, arg1, arg2, arg3);
                    o3 = api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
                    if (o2 == o3) { block = 8; continue; }
                case 3:
                    if (o2 == null) { block = 7; continue; }
                case 4:
                    iA2 = ((api.java.lang.Class) o1).isInstance(o2);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(arg1);
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(o2);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg2 = "DeserializationProblemHandler.handleWeirdNativeValue() for type %s returned value of type %s";
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg1);
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from(arg3, arg1);
                    throw (Throwable) arg1;
                case 7:
                    return o2;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) o0).next();
                    block = 1; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).weirdNativeValueException(arg2, o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleWeirdNumberValue(Ljava/lang/Class;Ljava/lang/Number;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object handleWeirdNumberValue(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
                    arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    arg4 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg4).getProblemHandlers();
                case 1:
                    if (arg4 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg4).value();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o0).handleWeirdNumberValue(self, arg1, arg2, arg3);
                    o1 = api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
                    if (o0 == o1) { block = 6; continue; }
                case 3:
                    iA3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._isCompatible(arg1, o0);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(arg1);
                    arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(o0);
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) arg4};
                    arg4 = "DeserializationProblemHandler.handleWeirdNumberValue() for type %s returned value of type %s";
                    arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg4, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).weirdNumberException(arg2, arg1, arg3);
                    throw (Throwable) arg1;
                case 6:
                    arg4 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg4).next();
                    block = 1; continue;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).weirdNumberException(arg2, arg1, arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleWeirdStringValue(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object handleWeirdStringValue(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
                    arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    arg4 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg4).getProblemHandlers();
                case 1:
                    if (arg4 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg4).value();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler) o0).handleWeirdStringValue(self, arg1, arg2, arg3);
                    o1 = api.com.fasterxml.jackson.databind.deser.DeserializationProblemHandler.NOT_HANDLED;
                    if (o0 == o1) { block = 6; continue; }
                case 3:
                    iA3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._isCompatible(arg1, o0);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(arg1);
                    arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassDescription(o0);
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) arg4};
                    arg4 = "DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s";
                    arg3 = api.java.lang.String.format(arg4, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).weirdStringException(arg2, arg1, arg3);
                    throw (Throwable) arg1;
                case 6:
                    arg4 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg4).next();
                    block = 1; continue;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).weirdStringException(arg2, arg1, arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** hasDeserializationFeatures(I)Z */
    public static int hasDeserializationFeatures(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags;
                    i0 = i0 & arg1;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** hasSomeOfFeatures(I)Z */
    public static int hasSomeOfFeatures(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** hasValueDeserializerFor(Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/concurrent/atomic/AtomicReference;)Z */
    public static int hasValueDeserializerFor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._cache;
                        o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._factory;
                        iA1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) o0).hasValueDeserializerFor(self, o1, arg1);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA1;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    ((api.java.util.concurrent.atomic.AtomicReference) arg2).set(arg1);
                    block = 9; continue;
                case 6:
                    throw (Throwable) arg1;
                case 7:
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    ((api.java.util.concurrent.atomic.AtomicReference) arg2).set(arg1);
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** instantiationException(Ljava/lang/Class;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object instantiationException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg2};
        o1 = "Cannot construct instance of %s: %s";
        arg2 = api.java.lang.String.format(o1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).constructType(arg1);
        arg1 = api.com.fasterxml.jackson.databind.exc.ValueInstantiationException.from(o0, arg2, arg1);
        return arg1;
    }

    /** instantiationException(Ljava/lang/Class;Ljava/lang/Throwable;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object instantiationException$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = "N/A";
                    block = 4; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg2);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o0);
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o0};
                    o1 = "Cannot construct instance of %s, problem: %s";
                    o0 = api.java.lang.String.format(o1, o0);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).constructType(arg1);
                    arg1 = api.com.fasterxml.jackson.databind.exc.ValueInstantiationException.from(o1, o0, arg1, arg2);
                    return arg1;
            }
        }
    }

    /** invalidTypeIdException(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object invalidTypeIdException(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o0};
        o1 = "Could not resolve type id \'%s\' as a subtype of %s";
        o0 = api.java.lang.String.format(o1, o0);
        o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._colonConcat(o0, arg3);
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidTypeIdException.from(o1, arg3, arg1, arg2);
        return arg1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamReadCapability;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._readCapabilities;
        iA1 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) o0).isEnabled(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._featureFlags;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) arg1).getMask();
                    iA1 = iA1 & i0;
                    if (iA1 == 0) { block = 2; continue; }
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

    /** isEnabled(Lcom/fasterxml/jackson/databind/MapperFeature;)Z */
    public static int isEnabled$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** leaseObjectBuffer()Lcom/fasterxml/jackson/databind/util/ObjectBuffer; */
    public static Object leaseObjectBuffer(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._objectBuffer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ObjectBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o0).$init();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._objectBuffer = o1;
                case 3:
                    return o0;
            }
        }
    }

    /** mappingException(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object mappingException(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).currentToken();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).mappingException(arg1, o0);
        return arg1;
    }

    /** mappingException(Ljava/lang/Class;Lcom/fasterxml/jackson/core/JsonToken;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object mappingException$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
        arg2 = "Cannot deserialize instance of %s out of %s token";
        arg1 = api.java.lang.String.format(arg2, arg1);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from(o0, arg1);
        return arg1;
    }

    /** mappingException(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object mappingException$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from(o0, arg1);
        return arg1;
    }

    /** mappingException(Ljava/lang/String;[Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object mappingException$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg1, arg2);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from(o0, arg1);
        return arg1;
    }

    /** missingTypeIdException(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object missingTypeIdException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "Missing type id when trying to resolve subtype of %s";
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        o0 = api.java.lang.String.format(o0, o1);
        o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._colonConcat(o0, arg2);
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidTypeIdException.from(o1, arg2, arg1, o0);
        return arg1;
    }

    /** parseDate(Ljava/lang/String;)Ljava/util/Date; */
    public static Object parseDate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._getDateFormat();
                        arg1 = ((api.java.text.DateFormat) o0).parse(arg1);
                    } catch (caught.api.java.text.ParseException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o0);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0};
                    o0 = "Failed to parse Date value \'%s\': %s";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.java.lang.IllegalArgumentException) o1).$init(arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** readPropertyValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readPropertyValue(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).findContextualValueDeserializer(arg3, arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg3);
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf$2(arg2);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    arg2 = "Could not find JsonDeserializer for type %s (via property %s)";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportBadDefinition(arg3, arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, self);
                    return arg1;
            }
        }
    }

    /** readPropertyValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readPropertyValue$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getTypeFactory();
        arg3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).readPropertyValue(arg1, arg2, arg3);
        return arg1;
    }

    /** readTree(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg1).missingNode();
                    return arg1;
                case 3:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg1).nullNode();
                    return arg1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.JsonNode.class;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(o1);
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).findRootValueDeserializer(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, self);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
                    return arg1;
            }
        }
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).findRootValueDeserializer(arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not find JsonDeserializer for type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportBadDefinition(arg2, o1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, self);
                    return arg1;
            }
        }
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getTypeFactory();
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).readValue(arg1, arg2);
        return arg1;
    }

    /** reportBadCoercion(Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportBadCoercion(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg4, arg5);
        arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidFormatException.from(arg4, arg1, arg3, arg2);
        throw (Throwable) arg1;
    }

    /** reportBadDefinition(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object reportBadDefinition(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(o0, arg2, arg1);
        throw (Throwable) arg1;
    }

    /** reportBadMerge(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Ljava/lang/Object; */
    public static Object reportBadMerge(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self).handleBadMerge(arg1);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** reportBadPropertyDefinition(Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportBadPropertyDefinition(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
        arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf$2(arg2);
        o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg1).getBeanClass();
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o0);
        o1 = "Invalid definition for property %s (of type %s): %s";
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg4, (api.java.lang.Object) o0, (api.java.lang.Object) arg3};
        arg3 = api.java.lang.String.format(o1, arg3);
        arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(arg4, arg3, arg1, arg2);
        throw (Throwable) arg1;
    }

    /** reportBadTypeDefinition(Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportBadTypeDefinition(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg1).getBeanClass();
        arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg3);
        o0 = "Invalid type definition for type %s: %s";
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) arg2};
        arg2 = api.java.lang.String.format(o0, arg2);
        arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(arg3, arg2, arg1, o0);
        throw (Throwable) arg1;
    }

    /** reportInputMismatch(Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportInputMismatch(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg3);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA3 = 0;
                    arg3 = null;
                    block = 3; continue;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg1).getType();
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
                    arg2 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from$2(o0, arg3, arg2);
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg1).getMember();
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg3).getDeclaringClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg1).getName();
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) arg2).prependPath(arg3, arg1);
                case 6:
                    throw (Throwable) arg2;
            }
        }
    }

    /** reportInputMismatch(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportInputMismatch$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from$2(arg3, arg1, arg2);
        throw (Throwable) arg1;
    }

    /** reportInputMismatch(Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportInputMismatch$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg1).handledType();
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from(arg3, arg1, arg2);
        throw (Throwable) arg1;
    }

    /** reportInputMismatch(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportInputMismatch$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg2, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from(arg3, arg1, arg2);
        throw (Throwable) arg1;
    }

    /** reportMappingException(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportMappingException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg1, arg2);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from(o0, arg1);
        throw (Throwable) arg1;
    }

    /** reportMissingContent(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportMissingContent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        iA2 = 0;
        arg2 = null;
        o0 = "No content to map due to end-of-input";
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from$2(arg1, arg2, o0);
        throw (Throwable) arg1;
    }

    /** reportPropertyInputMismatch(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportPropertyInputMismatch(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportPropertyInputMismatch(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** reportPropertyInputMismatch(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportPropertyInputMismatch$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
                    arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
                    arg3 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from(arg4, arg1, arg3);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) arg3).prependPath(arg1, arg2);
                case 2:
                    throw (Throwable) arg3;
            }
        }
    }

    /** reportTrailingTokens(Ljava/lang/Class;Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/JsonToken;)Ljava/lang/Object; */
    public static Object reportTrailingTokens(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o0};
        o0 = "Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`";
        arg3 = api.java.lang.String.format(o0, arg3);
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from(arg2, arg1, arg3);
        throw (Throwable) arg1;
    }

    /** reportUnknownProperty(Ljava/lang/Object;Ljava/lang/String;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void reportUnknownProperty(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).isEnabled$2(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    iA3 = 0;
                    arg3 = null;
                    block = 4; continue;
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).getKnownPropertyNames();
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
                    arg1 = api.com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException.from(o0, arg1, arg2, arg3);
                    throw (Throwable) arg1;
                case 5:
                    return;
            }
        }
    }

    /** reportUnresolvedObjectId(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object reportUnresolvedObjectId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg2);
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).propertyName;
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o0};
        o0 = "No Object Id found for an instance of %s, to assign to property \'%s\'";
        arg2 = api.java.lang.String.format(o0, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).idProperty;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Object[i0];
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportInputMismatch$3(arg1, arg2, o0);
        return arg1;
    }

    /** reportWrongTokenException(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportWrongTokenException(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).wrongTokenException(arg1, arg2, arg3);
        throw (Throwable) arg1;
    }

    /** reportWrongTokenException(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportWrongTokenException$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
        arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).wrongTokenException(arg4, arg1, arg2, arg3);
        throw (Throwable) arg1;
    }

    /** reportWrongTokenException(Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportWrongTokenException$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
        arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg1).handledType();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).wrongTokenException$2(arg4, arg1, arg2, arg3);
        throw (Throwable) arg1;
    }

    /** reportWrongTokenException(Ljava/lang/Class;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportWrongTokenException$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._format(arg3, arg4);
        arg4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).wrongTokenException$2(arg4, arg1, arg2, arg3);
        throw (Throwable) arg1;
    }

    /** returnObjectBuffer(Lcom/fasterxml/jackson/databind/util/ObjectBuffer;)V */
    public static void returnObjectBuffer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._objectBuffer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) arg1).initialCapacity();
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._objectBuffer;
                    i1 = ((api.com.fasterxml.jackson.databind.util.ObjectBuffer) o1).initialCapacity();
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._objectBuffer = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setAttribute(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/DatabindContext; */
    public static Object setAttribute(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).setAttribute(arg1, arg2);
        return arg1;
    }

    /** setAttribute(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/DeserializationContext; */
    public static Object setAttribute$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._attributes;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ContextAttributes) o0).withPerCallAttribute(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._attributes = arg1;
        return self;
    }

    /** unknownTypeException(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object unknownTypeException(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg1);
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) o0};
        o0 = "Could not resolve type id \'%s\' into a subtype of %s";
        arg2 = api.java.lang.String.format(o0, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._colonConcat(arg2, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from$2(arg3, arg1, arg2);
        return arg1;
    }

    /** weirdKeyException(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object weirdKeyException(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg1);
        o2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._quotedString(arg2);
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) arg3};
        o1 = "Cannot deserialize Map key of type %s from String %s: %s";
        arg3 = api.java.lang.String.format(o1, arg3);
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidFormatException.from(o0, arg3, arg2, arg1);
        return arg1;
    }

    /** weirdNativeValueException(Ljava/lang/Object;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object weirdNativeValueException(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg2);
        o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg1);
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
        o2 = "Cannot deserialize value of type %s from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type %s: incompatible types";
        o1 = api.java.lang.String.format(o2, o1);
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidFormatException.from(o0, o1, arg1, arg2);
        return arg1;
    }

    /** weirdNumberException(Ljava/lang/Number;Ljava/lang/Class;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object weirdNumberException(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg2);
        o2 = api.java.lang.String.valueOf(arg1);
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) arg3};
        o1 = "Cannot deserialize value of type %s from number %s: %s";
        arg3 = api.java.lang.String.format(o1, arg3);
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidFormatException.from(o0, arg3, arg1, arg2);
        return arg1;
    }

    /** weirdStringException(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object weirdStringException(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(arg2);
        o1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._quotedString(arg1);
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) arg3};
        o0 = "Cannot deserialize value of type %s from String %s: %s";
        arg3 = api.java.lang.String.format(o0, arg3);
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._parser;
        arg1 = api.com.fasterxml.jackson.databind.exc.InvalidFormatException.from(o0, arg3, arg1, arg2);
        return arg1;
    }

    /** wrongTokenException(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrongTokenException(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).wrongTokenException(arg1, o0, arg2, arg3);
        return arg1;
    }

    /** wrongTokenException(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrongTokenException$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg3};
        o0 = "Unexpected token (%s), expected %s";
        arg3 = api.java.lang.String.format(o0, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._colonConcat(arg3, arg4);
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from$2(arg1, arg2, arg3);
        return arg1;
    }

    /** wrongTokenException(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Class;Lcom/fasterxml/jackson/core/JsonToken;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public static Object wrongTokenException$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg3};
        o0 = "Unexpected token (%s), expected %s";
        arg3 = api.java.lang.String.format(o0, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._colonConcat(arg3, arg4);
        arg1 = api.com.fasterxml.jackson.databind.exc.MismatchedInputException.from(arg1, arg2, arg3);
        return arg1;
    }
}
