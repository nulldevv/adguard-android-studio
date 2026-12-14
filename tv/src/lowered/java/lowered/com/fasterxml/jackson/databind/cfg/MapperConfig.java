package lowered.com.fasterxml.jackson.databind.cfg;

/** com.fasterxml.jackson.databind.cfg.MapperConfig */
public abstract class MapperConfig {
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object EMPTY_FORMAT;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object EMPTY_INCLUDE;
    public static final long serialVersionUID = 2L;
    /** Lcom/fasterxml/jackson/databind/cfg/BaseSettings; */
    public Object _base;
    public int _mapperFeatures;

    /** findConfigOverride(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/ConfigOverride; */
    public abstract Object findConfigOverride(Object arg1);

    /** findRootName(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public abstract Object findRootName(Object arg1);

    /** findRootName(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public abstract Object findRootName$(Object arg1);

    /** getActiveView()Ljava/lang/Class; */
    public abstract Object getActiveView();

    /** getAttributes()Lcom/fasterxml/jackson/databind/cfg/ContextAttributes; */
    public abstract Object getAttributes();

    /** getConfigOverride(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/ConfigOverride; */
    public abstract Object getConfigOverride(Object arg1);

    /** getDefaultInclusion(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public abstract Object getDefaultInclusion$(Object arg1, Object arg2);

    /** getDefaultMergeable()Ljava/lang/Boolean; */
    public abstract Object getDefaultMergeable();

    /** getDefaultMergeable(Ljava/lang/Class;)Ljava/lang/Boolean; */
    public abstract Object getDefaultMergeable$(Object arg1);

    /** getDefaultPropertyFormat(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public abstract Object getDefaultPropertyFormat(Object arg1);

    /** getDefaultPropertyIgnorals(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public abstract Object getDefaultPropertyIgnorals(Object arg1);

    /** getDefaultPropertyIgnorals(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public abstract Object getDefaultPropertyIgnorals$(Object arg1, Object arg2);

    /** getDefaultPropertyInclusion()Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public abstract Object getDefaultPropertyInclusion$();

    /** getDefaultPropertyInclusion(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public abstract Object getDefaultPropertyInclusion$$(Object arg1);

    /** getDefaultPropertyInclusions(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/annotation/JsonIncludeProperties$Value; */
    public abstract Object getDefaultPropertyInclusions(Object arg1, Object arg2);

    /** getDefaultSetterInfo()Lcom/fasterxml/jackson/annotation/JsonSetter$Value; */
    public abstract Object getDefaultSetterInfo();

    /** getDefaultVisibilityChecker()Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public abstract Object getDefaultVisibilityChecker();

    /** getDefaultVisibilityChecker(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public abstract Object getDefaultVisibilityChecker$(Object arg1, Object arg2);

    /** getSubtypeResolver()Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver; */
    public abstract Object getSubtypeResolver();

    /** useRootWrapping()Z */
    public abstract boolean useRootWrapping();

    /** with(Lcom/fasterxml/jackson/databind/MapperFeature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public abstract Object with(Object arg1, boolean arg2);

    /** with([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public abstract Object with$(Object[] arg1);

    /** without([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public abstract Object without(Object[] arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
        api.com.fasterxml.jackson.databind.cfg.MapperConfig.EMPTY_INCLUDE = o0;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.empty();
        api.com.fasterxml.jackson.databind.cfg.MapperConfig.EMPTY_FORMAT = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base = arg1;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1)._base;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base = o0;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1)._mapperFeatures;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;I)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1)._base;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base = arg1;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base = arg2;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1)._mapperFeatures;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures = iA1;
        return;
    }

    /** collectFeatureDefaults(Ljava/lang/Class;)I */
    public static int collectFeatureDefaults(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getEnumConstants();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum[].class);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i1];
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.cfg.ConfigFeature.class);
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.ConfigFeature) o3).enabledByDefault();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i3 = ((api.com.fasterxml.jackson.databind.cfg.ConfigFeature) o3).getMask();
                    i2 = i2 | i3;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** canOverrideAccessModifiers()Z */
    public static int canOverrideAccessModifiers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS;
        i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o0);
        return i0;
    }

    /** compileString(Ljava/lang/String;)Lcom/fasterxml/jackson/core/SerializableString; */
    public static Object compileString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
        ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(arg1);
        return o0;
    }

    /** constructSpecializedType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructSpecializedType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getTypeFactory();
        i1 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructSpecializedType(arg1, arg2, i1);
        return arg1;
    }

    /** constructType(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getTypeFactory();
        arg1 = ((api.com.fasterxml.jackson.core.type.TypeReference) arg1).getType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        return arg1;
    }

    /** constructType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getTypeFactory();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        return arg1;
    }

    /** getAccessorNaming()Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy$Provider; */
    public static Object getAccessorNaming(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getAccessorNaming();
        return o0;
    }

    /** getAnnotationIntrospector()Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public static Object getAnnotationIntrospector(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.USE_ANNOTATIONS;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getAnnotationIntrospector();
                    return o0;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector.instance;
                    return o0;
            }
        }
    }

    /** getBase64Variant()Lcom/fasterxml/jackson/core/Base64Variant; */
    public static Object getBase64Variant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getBase64Variant();
        return o0;
    }

    /** getClassIntrospector()Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector; */
    public static Object getClassIntrospector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getClassIntrospector();
        return o0;
    }

    /** getDateFormat()Ljava/text/DateFormat; */
    public static Object getDateFormat(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getDateFormat();
        return o0;
    }

    /** getDefaultInclusion(Ljava/lang/Class;Ljava/lang/Class;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object getDefaultInclusion(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getConfigOverride(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg1).getInclude();
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getConfigOverride(arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg2).getIncludeAsProperty();
        arg1 = new api.com.fasterxml.jackson.annotation.JsonInclude$Value[] {(api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg3, (api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1, (api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2};
        arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.mergeAll(arg1);
        return arg1;
    }

    /** getDefaultPropertyInclusion(Ljava/lang/Class;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object getDefaultPropertyInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getConfigOverride(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg1).getInclude();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    return arg2;
            }
        }
    }

    /** getDefaultTyper(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object getDefaultTyper(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) arg1).getTypeResolverBuilder();
        return arg1;
    }

    /** getHandlerInstantiator()Lcom/fasterxml/jackson/databind/cfg/HandlerInstantiator; */
    public static Object getHandlerInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getHandlerInstantiator();
        return o0;
    }

    /** getLocale()Ljava/util/Locale; */
    public static Object getLocale(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getLocale();
        return o0;
    }

    /** getPolymorphicTypeValidator()Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator; */
    public static Object getPolymorphicTypeValidator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getPolymorphicTypeValidator();
                    o1 = api.com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator.instance;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator) o0).$init();
                case 3:
                    return o0;
            }
        }
    }

    /** getPropertyNamingStrategy()Lcom/fasterxml/jackson/databind/PropertyNamingStrategy; */
    public static Object getPropertyNamingStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getPropertyNamingStrategy();
        return o0;
    }

    /** getTimeZone()Ljava/util/TimeZone; */
    public static Object getTimeZone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getTimeZone();
        return o0;
    }

    /** getTypeFactory()Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object getTypeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).getTypeFactory();
        return o0;
    }

    /** hasExplicitTimeZone()Z */
    public static int hasExplicitTimeZone(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        i0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).hasExplicitTimeZone();
        return i0;
    }

    /** hasMapperFeatures(I)Z */
    public static int hasMapperFeatures(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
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

    /** introspectClassAnnotations(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspectClassAnnotations(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getClassIntrospector();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector) o0).forClassAnnotations(self, arg1, self);
        return arg1;
    }

    /** introspectClassAnnotations(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspectClassAnnotations$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).introspectClassAnnotations$2(arg1);
        return arg1;
    }

    /** introspectDirectClassAnnotations(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspectDirectClassAnnotations(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getClassIntrospector();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector) o0).forDirectClassAnnotations(self, arg1, self);
        return arg1;
    }

    /** introspectDirectClassAnnotations(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspectDirectClassAnnotations$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).introspectDirectClassAnnotations(arg1);
        return arg1;
    }

    /** isAnnotationProcessingEnabled()Z */
    public static int isAnnotationProcessingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.MapperFeature.USE_ANNOTATIONS;
        i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o0);
        return i0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/MapperFeature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
        iA1 = ((api.com.fasterxml.jackson.databind.MapperFeature) arg1).enabledIn(i0);
        return iA1;
    }

    /** shouldSortPropertiesAlphabetically()Z */
    public static int shouldSortPropertiesAlphabetically(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.MapperFeature.SORT_PROPERTIES_ALPHABETICALLY;
        i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o0);
        return i0;
    }

    /** typeIdResolverInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver; */
    public static Object typeIdResolverInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getHandlerInstantiator();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o0).typeIdResolverInstance(self, arg1, arg2);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg2, iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.jsontype.TypeIdResolver.class);
                    return arg1;
            }
        }
    }

    /** typeResolverBuilderInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object typeResolverBuilderInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getHandlerInstantiator();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o0).typeResolverBuilderInstance(self, arg1, arg2);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg2, iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder.class);
                    return arg1;
            }
        }
    }
}
