package lowered.com.fasterxml.jackson.databind;

/** DeserializationConfig.java (com.fasterxml.jackson.databind.DeserializationConfig) */
public final class DeserializationConfig {
    public static final int DESER_FEATURE_DEFAULTS = 0;
    public static final long serialVersionUID = 2L;
    /** Lcom/fasterxml/jackson/databind/cfg/CoercionConfigs; */
    public Object _coercionConfigs;
    /** Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector; */
    public Object _ctorDetector;
    public int _deserFeatures;
    public int _formatReadFeatures;
    public int _formatReadFeaturesToChange;
    /** Lcom/fasterxml/jackson/databind/node/JsonNodeFactory; */
    public Object _nodeFactory;
    public int _parserFeatures;
    public int _parserFeaturesToChange;
    /** Lcom/fasterxml/jackson/databind/util/LinkedNode; */
    public Object _problemHandlers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.class;
        i0 = api.com.fasterxml.jackson.databind.cfg.MapperConfig.collectFeatureDefaults(o0);
        api.com.fasterxml.jackson.databind.DeserializationConfig.DESER_FEATURE_DEFAULTS = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;IIIIII)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) throws Throwable {
        Object oA2 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = arg3;
        oA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = oA2;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg1;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = arg4;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = arg5;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = arg6;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = arg7;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$2(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1);
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = i0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = o0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = o0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = o0;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$3(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$4(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        o6 = api.com.fasterxml.jackson.databind.cfg.CoercionConfigs.$allocate();
        ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o6).$init();
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$5(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;Lcom/fasterxml/jackson/databind/cfg/CoercionConfigs;)V */
    public static void initialize$9(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1, arg2, arg3, arg4, arg5);
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg6;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)V */
    public static void initialize$10(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1);
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = i0;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = o0;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/util/LinkedNode;)V */
    public static void initialize$11(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1);
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = i0;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)V */
    public static void initialize$12(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$6(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._deserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._problemHandlers;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._nodeFactory;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._coercionConfigs;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._ctorDetector;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._parserFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeatures;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1)._formatReadFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;)V */
    public static void initialize$13(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.cfg.CoercionConfigs.$allocate();
        ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o6).$init();
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$2(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;Lcom/fasterxml/jackson/databind/cfg/CoercionConfigs;)V */
    public static void initialize$14(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$2(arg1, arg2, arg3, arg4, arg5);
        iA1 = api.com.fasterxml.jackson.databind.DeserializationConfig.DESER_FEATURE_DEFAULTS;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers = arg1;
        arg2 = api.com.fasterxml.jackson.databind.node.JsonNodeFactory.instance;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory = arg2;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector = arg1;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs = arg6;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures = iA1;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange = iA1;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures = iA1;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange = iA1;
        return;
    }

    /** _withJsonReadFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object _withJsonReadFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i3 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i5 = 0;
                    o5 = null;
                    i10 = i0;
                    i11 = i1;
                    i12 = i2;
                    i13 = i3;
                case 1:
                    if (i5 >= i4) { block = 6; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i5];
                    i1 = ((api.com.fasterxml.jackson.core.FormatFeature) o0).getMask();
                    i12 = i12 | i1;
                    i13 = i13 | i1;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.core.json.JsonReadFeature ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.json.JsonReadFeature.class);
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o0).mappedFeature();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
                    i1 = i10 | i0;
                    i0 = i0 | i11;
                    i11 = i0;
                    i10 = i1;
                case 5:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    if (iA1 != i12) { block = 11; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    if (iA1 != i13) { block = 11; continue; }
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    if (iA1 != i10) { block = 11; continue; }
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    if (iA1 != i11) { block = 11; continue; }
                case 10:
                    arg1 = self;
                    block = 12; continue;
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i8 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    o6 = arg1;
                    o7 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o6).$init(o7, i8, i9, i10, i11, i12, i13);
                case 12:
                    return arg1;
            }
        }
    }

    /** _withoutJsonReadFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object _withoutJsonReadFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i3 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i5 = 0;
                    o5 = null;
                    i10 = i0;
                    i11 = i1;
                    i12 = i2;
                    i13 = i3;
                case 1:
                    if (i5 >= i4) { block = 6; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i5];
                    i1 = ((api.com.fasterxml.jackson.core.FormatFeature) o0).getMask();
                    i2 = ~i1;
                    i12 = i12 & i2;
                    i13 = i13 | i1;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.core.json.JsonReadFeature ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.json.JsonReadFeature.class);
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o0).mappedFeature();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
                    i1 = ~i0;
                    i1 = i1 & i10;
                    i0 = i0 | i11;
                    i11 = i0;
                    i10 = i1;
                case 5:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    if (iA1 != i12) { block = 11; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    if (iA1 != i13) { block = 11; continue; }
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    if (iA1 != i10) { block = 11; continue; }
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    if (iA1 != i11) { block = 11; continue; }
                case 10:
                    arg1 = self;
                    block = 12; continue;
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i8 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    o6 = arg1;
                    o7 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o6).$init(o7, i8, i9, i10, i11, i12, i13);
                case 12:
                    return arg1;
            }
        }
    }

    /** _withBase(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object _withBase(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** _withBase(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object _withBase$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._withBase(arg1);
        return arg1;
    }

    /** _withMapperFeatures(I)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object _withMapperFeatures(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
        i3 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
        i4 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
        i5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
        i6 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
        i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
        o0 = o8;
        o1 = self;
        i2 = arg1;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init(o1, i2, i3, i4, i5, i6, i7);
        return o8;
    }

    /** _withMapperFeatures(I)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object _withMapperFeatures$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._withMapperFeatures(arg1);
        return oA1;
    }

    /** findCoercionAction(Lcom/fasterxml/jackson/databind/type/LogicalType;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/cfg/CoercionInputShape;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object findCoercionAction(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o0).findCoercion(self, arg1, arg2, arg3);
        return arg1;
    }

    /** findCoercionFromBlankString(Lcom/fasterxml/jackson/databind/type/LogicalType;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/cfg/CoercionAction;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object findCoercionFromBlankString(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._coercionConfigs;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o0).findCoercionFromBlankString(self, arg1, arg2, arg3);
        return arg1;
    }

    /** findTypeDeserializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object findTypeDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).introspectClassAnnotations(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getClassInfo();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getAnnotationIntrospector();
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findTypeResolver(self, o0, arg1);
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getDefaultTyper(arg1);
                    i0 = 0;
                    o0 = null;
                    if (o1 != null) { block = 4; continue; }
                case 2:
                    return o0;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getSubtypeResolver();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o2).collectAndResolveSubtypesByTypeId(self, o0);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o1).buildTypeDeserializer(self, arg1, o0);
                    return arg1;
            }
        }
    }

    /** getBaseSettings()Lcom/fasterxml/jackson/databind/cfg/BaseSettings; */
    public static Object getBaseSettings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._base;
        return o0;
    }

    /** getConstructorDetector()Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector; */
    public static Object getConstructorDetector(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector.DEFAULT;
                case 2:
                    return o0;
            }
        }
    }

    /** getDeserializationFeatures()I */
    public static int getDeserializationFeatures(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
        return i0;
    }

    /** getNodeFactory()Lcom/fasterxml/jackson/databind/node/JsonNodeFactory; */
    public static Object getNodeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory;
        return o0;
    }

    /** getProblemHandlers()Lcom/fasterxml/jackson/databind/util/LinkedNode; */
    public static Object getProblemHandlers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers;
        return o0;
    }

    /** hasDeserializationFeatures(I)Z */
    public static int hasDeserializationFeatures(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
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
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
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

    /** initialize(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object initialize$15(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).overrideStdFeatures(i1, i0);
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).overrideFormatFeatures(i1, i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** initialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/FormatSchema;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object initialize$16(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).overrideStdFeatures(i1, i0);
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).overrideFormatFeatures(i1, i0);
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setSchema(arg2);
                case 6:
                    return arg1;
            }
        }
    }

    /** introspect(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspect(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getClassIntrospector();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector) o0).forDeserialization(self, arg1, self);
        return arg1;
    }

    /** introspectForBuilder(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspectForBuilder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getClassIntrospector();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector) o0).forDeserializationWithBuilder(self, arg1, self);
        return arg1;
    }

    /** introspectForBuilder(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspectForBuilder$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getClassIntrospector();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector) o0).forDeserializationWithBuilder(self, arg1, self, arg2);
        return arg1;
    }

    /** introspectForCreation(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspectForCreation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getClassIntrospector();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector) o0).forCreation(self, arg1, self);
        return arg1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonParser$Feature;Lcom/fasterxml/jackson/core/JsonFactory;)Z */
    public static int isEnabled(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    iA1 = iA1 & iA2;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
                case 5:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg2).isEnabled(arg1);
                    return iA1;
            }
        }
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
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

    /** requiresFullValue()Z */
    public static int requiresFullValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS;
        i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
        i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).enabledIn(i1);
        return i0;
    }

    /** useRootWrapping()Z */
    public static int useRootWrapping(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).isEmpty();
                    i0 = i0 ^ 1;
                    return i0;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.UNWRAP_ROOT_VALUE;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self).isEnabled(o0);
                    return i0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.core.json.JsonReadFeature ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    o0 = new api.com.fasterxml.jackson.core.FormatFeature[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._withJsonReadFeatures(o0);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i1 = ((api.com.fasterxml.jackson.core.FormatFeature) arg1).getMask();
                    i8 = i0 | i1;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    iA1 = ((api.com.fasterxml.jackson.core.FormatFeature) arg1).getMask();
                    i9 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    if (iA1 != i8) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    if (iA1 != i9) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 6:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    i6 = i0 | i1;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    i7 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    if (iA1 != i6) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    if (iA1 != i7) { block = 3; continue; }
                case 2:
                    arg1 = self;
                    block = 4; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 4:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object with$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) arg1).getMask();
                    i4 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    if (i4 != iA1) { block = 2; continue; }
                case 1:
                    arg1 = self;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o1 = arg1;
                    o2 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).$init(o2, i3, i4, i5, i6, i7, i8);
                case 3:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/DeserializationFeature;[Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object with$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) arg1).getMask();
                    iA1 = iA1 | i0;
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i5 = iA1;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    arg1 = ((Object[]) arg2)[i1];
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) arg1).getMask();
                    i5 = i5 | iA1;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    if (i5 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 6:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object with$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._ctorDetector;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$2(self, arg1);
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object with$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._attributes;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$3(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object with$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$4(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object with$8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._nodeFactory;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$5(self, arg1);
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$9(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self).with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$10(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self).with$2(arg1);
        return arg1;
    }

    /** withFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((Object[]) arg1)[i1];
                    i0 = (o0 instanceof api.com.fasterxml.jackson.core.json.JsonReadFeature ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._withJsonReadFeatures(arg1);
                    return arg1;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i10 = i0;
                    i11 = i2;
                case 4:
                    if (i1 >= i3) { block = 6; continue; }
                case 5:
                    o0 = ((Object[]) arg1)[i1];
                    i0 = ((api.com.fasterxml.jackson.core.FormatFeature) o0).getMask();
                    i10 = i10 | i0;
                    i11 = i11 | i0;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    if (iA1 != i10) { block = 9; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    if (iA1 != i11) { block = 9; continue; }
                case 8:
                    arg1 = self;
                    block = 10; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    o4 = arg1;
                    o5 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o4).$init(o5, i6, i7, i8, i9, i10, i11);
                case 10:
                    return arg1;
            }
        }
    }

    /** withFeatures([Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withFeatures$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                    i8 = i0;
                    i9 = i1;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i3];
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
                    i8 = i8 | i0;
                    i9 = i9 | i0;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    if (iA1 != i8) { block = 6; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    if (iA1 != i9) { block = 6; continue; }
                case 5:
                    arg1 = self;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i10 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i11 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o4 = arg1;
                    o5 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o4).$init(o5, i6, i7, i8, i9, i10, i11);
                case 7:
                    return arg1;
            }
        }
    }

    /** withFeatures([Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withFeatures$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i6 = i0;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i2];
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).getMask();
                    i6 = i6 | i0;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    if (i6 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i5 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i10 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o3 = arg1;
                    o4 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o3).$init(o4, i5, i6, i7, i8, i9, i10);
                case 6:
                    return arg1;
            }
        }
    }

    /** withHandler(Lcom/fasterxml/jackson/databind/deser/DeserializationProblemHandler;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withHandler(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers;
                    i0 = api.com.fasterxml.jackson.databind.util.LinkedNode.contains(o0, arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    o1 = api.com.fasterxml.jackson.databind.util.LinkedNode.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers;
                    ((api.com.fasterxml.jackson.databind.util.LinkedNode) o1).$init(arg1, o2);
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$6(self, o1);
                    return o0;
            }
        }
    }

    /** withNoProblemHandlers()Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withNoProblemHandlers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._problemHandlers;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$6(self, o1);
                    return o0;
            }
        }
    }

    /** withRootName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withRootName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    return self;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._rootName;
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$7(self, arg1);
                    return o0;
            }
        }
    }

    /** withRootName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withRootName$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self).withRootName(arg1);
        return arg1;
    }

    /** withView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._view;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).$init$8(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** withView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withView$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self).withView(arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object without(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.core.json.JsonReadFeature ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    o0 = new api.com.fasterxml.jackson.core.FormatFeature[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._withoutJsonReadFeatures(o0);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i1 = ((api.com.fasterxml.jackson.core.FormatFeature) arg1).getMask();
                    i1 = ~i1;
                    i8 = i0 & i1;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    iA1 = ((api.com.fasterxml.jackson.core.FormatFeature) arg1).getMask();
                    i9 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    if (iA1 != i8) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    if (iA1 != i9) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 6:
                    return arg1;
            }
        }
    }

    /** without(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object without$2(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    i1 = ~i1;
                    i6 = i0 & i1;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    i7 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    if (iA1 != i6) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    if (iA1 != i7) { block = 3; continue; }
                case 2:
                    arg1 = self;
                    block = 4; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 4:
                    return arg1;
            }
        }
    }

    /** without(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object without$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) arg1).getMask();
                    iA1 = ~iA1;
                    i4 = i0 & iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    if (i4 != iA1) { block = 2; continue; }
                case 1:
                    arg1 = self;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o1 = arg1;
                    o2 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).$init(o2, i3, i4, i5, i6, i7, i8);
                case 3:
                    return arg1;
            }
        }
    }

    /** without(Lcom/fasterxml/jackson/databind/DeserializationFeature;[Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object without$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) arg1).getMask();
                    iA1 = ~iA1;
                    iA1 = iA1 & i0;
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i5 = iA1;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    arg1 = ((Object[]) arg2)[i1];
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) arg1).getMask();
                    iA1 = ~iA1;
                    i5 = i5 & iA1;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    if (i5 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 6:
                    return arg1;
            }
        }
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withoutFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((Object[]) arg1)[i1];
                    i0 = (o0 instanceof api.com.fasterxml.jackson.core.json.JsonReadFeature ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._withoutJsonReadFeatures(arg1);
                    return arg1;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i10 = i0;
                    i11 = i2;
                case 4:
                    if (i1 >= i3) { block = 6; continue; }
                case 5:
                    o0 = ((Object[]) arg1)[i1];
                    i0 = ((api.com.fasterxml.jackson.core.FormatFeature) o0).getMask();
                    i2 = ~i0;
                    i10 = i10 & i2;
                    i11 = i11 | i0;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    if (iA1 != i10) { block = 9; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    if (iA1 != i11) { block = 9; continue; }
                case 8:
                    arg1 = self;
                    block = 10; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    o4 = arg1;
                    o5 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o4).$init(o5, i6, i7, i8, i9, i10, i11);
                case 10:
                    return arg1;
            }
        }
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withoutFeatures$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                    i8 = i0;
                    i9 = i1;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i3];
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o0).getMask();
                    i1 = ~i0;
                    i8 = i8 & i1;
                    i9 = i9 | i0;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    if (iA1 != i8) { block = 6; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    if (iA1 != i9) { block = 6; continue; }
                case 5:
                    arg1 = self;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i10 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i11 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o4 = arg1;
                    o5 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o4).$init(o5, i6, i7, i8, i9, i10, i11);
                case 7:
                    return arg1;
            }
        }
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object withoutFeatures$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i6 = i0;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i2];
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationFeature) o0).getMask();
                    i0 = ~i0;
                    i6 = i6 & i0;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._deserFeatures;
                    if (i6 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.DeserializationConfig.$allocate();
                    i5 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._parserFeaturesToChange;
                    i9 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeatures;
                    i10 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) self)._formatReadFeaturesToChange;
                    o3 = arg1;
                    o4 = self;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o3).$init(o4, i5, i6, i7, i8, i9, i10);
                case 6:
                    return arg1;
            }
        }
    }
}
