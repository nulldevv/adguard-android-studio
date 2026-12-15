package lowered.com.fasterxml.jackson.databind.cfg;

/** MapperConfigBase.java (com.fasterxml.jackson.databind.cfg.MapperConfigBase) */
public abstract class MapperConfigBase {
    public static int AUTO_DETECT_MASK;
    public static int DEFAULT_MAPPER_FEATURES;
    /** Lcom/fasterxml/jackson/databind/cfg/ConfigOverride; */
    public static Object EMPTY_OVERRIDE;
    /** Lcom/fasterxml/jackson/databind/cfg/ContextAttributes; */
    public Object _attributes;
    /** Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides; */
    public Object _configOverrides;
    /** Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver; */
    public Object _mixIns;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _rootName;
    /** Lcom/fasterxml/jackson/databind/util/RootNameLookup; */
    public Object _rootNames;
    /** Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver; */
    public Object _subtypeResolver;
    /** Ljava/lang/Class; */
    public Object _view;

    /** _withBase(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public abstract Object _withBase(Object arg1);

    /** _withMapperFeatures(I)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public abstract Object _withMapperFeatures(int arg1);

    /** with(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public abstract Object with$(Object arg1);

    /** with(Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public abstract Object with$$(Object arg1);

    /** withRootName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public abstract Object withRootName$(Object arg1);

    /** withView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public abstract Object withView(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.cfg.ConfigOverride.empty();
        api.com.fasterxml.jackson.databind.cfg.MapperConfigBase.EMPTY_OVERRIDE = o0;
        o0 = api.com.fasterxml.jackson.databind.MapperFeature.class;
        i0 = api.com.fasterxml.jackson.databind.cfg.MapperConfig.collectFeatureDefaults(o0);
        api.com.fasterxml.jackson.databind.cfg.MapperConfigBase.DEFAULT_MAPPER_FEATURES = i0;
        o0 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_FIELDS;
        i0 = ((api.com.fasterxml.jackson.databind.MapperFeature) o0).getMask();
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_GETTERS;
        i1 = ((api.com.fasterxml.jackson.databind.MapperFeature) o1).getMask();
        i0 = i0 | i1;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_IS_GETTERS;
        i1 = ((api.com.fasterxml.jackson.databind.MapperFeature) o1).getMask();
        i0 = i0 | i1;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_SETTERS;
        i1 = ((api.com.fasterxml.jackson.databind.MapperFeature) o1).getMask();
        i0 = i0 | i1;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_CREATORS;
        i1 = ((api.com.fasterxml.jackson.databind.MapperFeature) o1).getMask();
        i0 = i0 | i1;
        api.com.fasterxml.jackson.databind.cfg.MapperConfigBase.AUTO_DETECT_MASK = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = api.com.fasterxml.jackson.databind.cfg.MapperConfigBase.DEFAULT_MAPPER_FEATURES;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1, i0);
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = arg3;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = arg2;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = arg1;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = arg1;
        arg1 = api.com.fasterxml.jackson.databind.cfg.ContextAttributes.getEmpty();
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = arg1;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg5;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._mixIns;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootNames;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootName;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._view;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;I)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init$2(arg1, arg2);
        oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._mixIns;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootNames;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootName;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._view;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = oA2;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._mixIns;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootNames;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = o0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._view;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._mixIns;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootNames;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootName;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._view;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._mixIns;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootNames;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootName;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._view;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = o0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootNames;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootName;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._view;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._mixIns;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = o0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootNames;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootName;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._view;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;)V */
    public static void initialize$9(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1)._base;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).copy();
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1, o0);
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = arg3;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = arg2;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = arg4;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootName;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._view;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = arg1;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg5;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase;Ljava/lang/Class;)V */
    public static void initialize$10(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._mixIns;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootNames;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames = o0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._rootName;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName = o0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._attributes;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides = arg1;
        return;
    }

    /** copy()Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }

    /** findConfigOverride(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/ConfigOverride; */
    public static Object findConfigOverride(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).findOverride(arg1);
        return arg1;
    }

    /** findMixInClassFor(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object findMixInClassFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).findMixInClassFor(arg1);
        return arg1;
    }

    /** findRootName(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object findRootName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.RootNameLookup) o0).findRootName(arg1, self);
                    return arg1;
            }
        }
    }

    /** findRootName(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object findRootName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootNames;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.RootNameLookup) o0).findRootName$2(arg1, self);
                    return arg1;
            }
        }
    }

    /** getActiveView()Ljava/lang/Class; */
    public static Object getActiveView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view;
        return o0;
    }

    /** getAttributes()Lcom/fasterxml/jackson/databind/cfg/ContextAttributes; */
    public static Object getAttributes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes;
        return o0;
    }

    /** getConfigOverride(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/ConfigOverride; */
    public static Object getConfigOverride(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).findOverride(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.MapperConfigBase.EMPTY_OVERRIDE;
                case 2:
                    return arg1;
            }
        }
    }

    /** getDefaultInclusion(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object getDefaultInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getConfigOverride(arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg2).getIncludeAsProperty();
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getDefaultPropertyInclusion(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).withOverrides(arg2);
                    return arg1;
            }
        }
    }

    /** getDefaultMergeable()Ljava/lang/Boolean; */
    public static Object getDefaultMergeable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).getDefaultMergeable();
        return o0;
    }

    /** getDefaultMergeable(Ljava/lang/Class;)Ljava/lang/Boolean; */
    public static Object getDefaultMergeable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).findOverride(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg1).getMergeable();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) arg1).getDefaultMergeable();
                    return arg1;
            }
        }
    }

    /** getDefaultPropertyFormat(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object getDefaultPropertyFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).findFormatDefaults(arg1);
        return arg1;
    }

    /** getDefaultPropertyIgnorals(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object getDefaultPropertyIgnorals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).findOverride(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg1).getIgnorals();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getDefaultPropertyIgnorals(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object getDefaultPropertyIgnorals$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getAnnotationIntrospector();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyIgnoralByName(self, arg2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getDefaultPropertyIgnorals(arg1);
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.merge(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** getDefaultPropertyInclusion()Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object getDefaultPropertyInclusion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).getDefaultInclusion();
        return o0;
    }

    /** getDefaultPropertyInclusion(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object getDefaultPropertyInclusion$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getConfigOverride(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg1).getInclude();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getDefaultPropertyInclusion();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).withOverrides(arg1);
                    return arg1;
            }
        }
    }

    /** getDefaultPropertyInclusions(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/annotation/JsonIncludeProperties$Value; */
    public static Object getDefaultPropertyInclusions(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getAnnotationIntrospector();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findPropertyInclusionByName(self, arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** getDefaultSetterInfo()Lcom/fasterxml/jackson/annotation/JsonSetter$Value; */
    public static Object getDefaultSetterInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).getDefaultSetterInfo();
        return o0;
    }

    /** getDefaultVisibilityChecker()Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object getDefaultVisibilityChecker(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).getDefaultVisibility();
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i2 = api.com.fasterxml.jackson.databind.cfg.MapperConfigBase.AUTO_DETECT_MASK;
                    i1 = i1 & i2;
                    if (i1 == i2) { block = 11; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_FIELDS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NONE;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o0).withFieldVisibility(o1);
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_GETTERS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NONE;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o0).withGetterVisibility(o1);
                case 5:
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_IS_GETTERS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o1);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NONE;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o0).withIsGetterVisibility(o1);
                case 7:
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_SETTERS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o1);
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NONE;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o0).withSetterVisibility(o1);
                case 9:
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_CREATORS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).isEnabled(o1);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NONE;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o0).withCreatorVisibility(o1);
                case 11:
                    return o0;
            }
        }
    }

    /** getDefaultVisibilityChecker(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object getDefaultVisibilityChecker$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getDefaultVisibilityChecker();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getAnnotationIntrospector();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findAutoDetectVisibility(arg2, o0);
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) arg2).findOverride(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg1).getVisibility();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o0).withOverrides(arg1);
                case 4:
                    return o0;
            }
        }
    }

    /** getFullRootName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getFullRootName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName;
        return o0;
    }

    /** getRootName()Ljava/lang/String; */
    public static Object getRootName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).getSimpleName();
                case 3:
                    return o0;
            }
        }
    }

    /** getSubtypeResolver()Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver; */
    public static Object getSubtypeResolver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver;
        return o0;
    }

    /** mixInCount()I */
    public static int mixInCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._mixIns;
        i0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).localSize();
        return i0;
    }

    /** with(Lcom/fasterxml/jackson/databind/MapperFeature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public static Object with(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).with(arg1, arg2);
        return arg1;
    }

    /** with([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/Base64Variant;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).with$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withAnnotationIntrospector(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/MapperFeature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$5(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.MapperFeature) arg1).getMask();
                    iA1 = iA1 | arg2;
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.MapperFeature) arg1).getMask();
                    iA1 = ~iA1;
                    iA1 = iA1 & arg2;
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    if (iA1 != arg2) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withMapperFeatures(iA1);
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/PropertyNamingStrategy;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withPropertyNamingStrategy(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/cfg/HandlerInstantiator;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withHandlerInstantiator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy$Provider;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withAccessorNaming(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withClassIntrospector(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$10(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withTypeResolverBuilder(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/type/TypeFactory;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$11(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withTypeFactory(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$12(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withDateFormat(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Ljava/util/Locale;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$13(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).with$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with(Ljava/util/TimeZone;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$14(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).with$4(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** with([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$15(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i3 = ((api.com.fasterxml.jackson.databind.MapperFeature) o3).getMask();
                    i0 = i0 | i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    if (i0 != iA1) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withMapperFeatures(i0);
                    return arg1;
            }
        }
    }

    /** withAppendedAnnotationIntrospector(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withAppendedAnnotationIntrospector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withAppendedAnnotationIntrospector(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** withAttribute(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withAttribute(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getAttributes();
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ContextAttributes) o0).withSharedAttribute(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).with$12(arg1);
        return arg1;
    }

    /** withAttributes(Ljava/util/Map;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withAttributes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getAttributes();
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ContextAttributes) o0).withSharedAttributes(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).with$12(arg1);
        return arg1;
    }

    /** withInsertedAnnotationIntrospector(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withInsertedAnnotationIntrospector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.BaseSettings) o0).withInsertedAnnotationIntrospector(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withBase(arg1);
        return arg1;
    }

    /** withRootName(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withRootName(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).withRootName$2(arg1);
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).withRootName$2(arg1);
                    return arg1;
            }
        }
    }

    /** without([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public static Object without(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).without(arg1);
        return arg1;
    }

    /** without([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object without$2(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i3 = ((api.com.fasterxml.jackson.databind.MapperFeature) o3).getMask();
                    i3 = ~i3;
                    i0 = i0 & i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    if (i0 != iA1) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._withMapperFeatures(i0);
                    return arg1;
            }
        }
    }

    /** withoutAttribute(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withoutAttribute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getAttributes();
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.ContextAttributes) o0).withoutSharedAttribute(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).with$12(arg1);
        return arg1;
    }
}
