package lowered.com.fasterxml.jackson.databind;

/** com.fasterxml.jackson.databind.SerializationConfig */
public final class SerializationConfig {
    /** Lcom/fasterxml/jackson/core/PrettyPrinter; */
    public static Object DEFAULT_PRETTY_PRINTER;
    public static final int SER_FEATURE_DEFAULTS = 0;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/core/PrettyPrinter; */
    public Object _defaultPrettyPrinter;
    /** Lcom/fasterxml/jackson/databind/ser/FilterProvider; */
    public Object _filterProvider;
    public int _formatWriteFeatures;
    public int _formatWriteFeaturesToChange;
    public int _generatorFeatures;
    public int _generatorFeaturesToChange;
    public int _serFeatures;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.$allocate();
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0).$init();
        api.com.fasterxml.jackson.databind.SerializationConfig.DEFAULT_PRETTY_PRINTER = o0;
        o0 = api.com.fasterxml.jackson.databind.SerializationFeature.class;
        i0 = api.com.fasterxml.jackson.databind.cfg.MapperConfig.collectFeatureDefaults(o0);
        api.com.fasterxml.jackson.databind.SerializationConfig.SER_FEATURE_DEFAULTS = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;IIIIII)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) throws Throwable {
        Object oA2 = null;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = arg3;
        oA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = oA2;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg1;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = arg4;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = arg5;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = arg6;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = arg7;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/core/PrettyPrinter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1);
        i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = i0;
        o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = o0;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$2(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$3(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$4(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1)._subtypeResolver;
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init$2(o1, o2, o3, o4, o5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$5(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;)V */
    public static void initialize$9(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1, arg2, arg3, arg4, arg5);
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/ser/FilterProvider;)V */
    public static void initialize$10(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init(arg1);
        i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = i0;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Ljava/lang/Class;)V */
    public static void initialize$11(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$6(arg1, arg2);
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._serFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._filterProvider;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._defaultPrettyPrinter;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._generatorFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA2;
        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeatures;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1)._formatWriteFeaturesToChange;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver;Lcom/fasterxml/jackson/databind/util/RootNameLookup;Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides;)V */
    public static void initialize$12(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$init$2(arg1, arg2, arg3, arg4, arg5);
        iA1 = api.com.fasterxml.jackson.databind.SerializationConfig.SER_FEATURE_DEFAULTS;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider = arg1;
        arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.DEFAULT_PRETTY_PRINTER;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures = iA1;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange = iA1;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures = iA1;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange = iA1;
        return;
    }

    /** _withJsonWriteFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object _withJsonWriteFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i3 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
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
                    i1 = (o0 instanceof api.com.fasterxml.jackson.core.json.JsonWriteFeature ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.json.JsonWriteFeature.class);
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o0).mappedFeature();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0).getMask();
                    i1 = i10 | i0;
                    i0 = i0 | i11;
                    i11 = i0;
                    i10 = i1;
                case 5:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    if (iA1 != i12) { block = 11; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    if (iA1 != i13) { block = 11; continue; }
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    if (iA1 != i10) { block = 11; continue; }
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    if (iA1 != i11) { block = 11; continue; }
                case 10:
                    arg1 = self;
                    block = 12; continue;
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i8 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    o6 = arg1;
                    o7 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o6).$init(o7, i8, i9, i10, i11, i12, i13);
                case 12:
                    return arg1;
            }
        }
    }

    /** _withoutJsonWriteFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object _withoutJsonWriteFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i3 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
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
                    i1 = (o0 instanceof api.com.fasterxml.jackson.core.json.JsonWriteFeature ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.json.JsonWriteFeature.class);
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o0).mappedFeature();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0).getMask();
                    i1 = ~i0;
                    i1 = i1 & i10;
                    i0 = i0 | i11;
                    i11 = i0;
                    i10 = i1;
                case 5:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    if (iA1 != i12) { block = 11; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    if (iA1 != i13) { block = 11; continue; }
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    if (iA1 != i10) { block = 11; continue; }
                case 9:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    if (iA1 != i11) { block = 11; continue; }
                case 10:
                    arg1 = self;
                    block = 12; continue;
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i8 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    o6 = arg1;
                    o7 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o6).$init(o7, i8, i9, i10, i11, i12, i13);
                case 12:
                    return arg1;
            }
        }
    }

    /** _withBase(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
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
                    o0 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init$2(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** _withBase(Lcom/fasterxml/jackson/databind/cfg/BaseSettings;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object _withBase$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._withBase(arg1);
        return arg1;
    }

    /** _withMapperFeatures(I)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object _withMapperFeatures(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
        i3 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
        i4 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
        i5 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
        i6 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
        i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
        o0 = o8;
        o1 = self;
        i2 = arg1;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init(o1, i2, i3, i4, i5, i6, i7);
        return o8;
    }

    /** _withMapperFeatures(I)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object _withMapperFeatures$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._withMapperFeatures(arg1);
        return oA1;
    }

    /** constructDefaultPrettyPrinter()Lcom/fasterxml/jackson/core/PrettyPrinter; */
    public static Object constructDefaultPrettyPrinter(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.core.util.Instantiatable ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.util.Instantiatable.class);
                    o0 = ((api.com.fasterxml.jackson.core.util.Instantiatable) o0).createInstance();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.PrettyPrinter.class);
                case 2:
                    return o0;
            }
        }
    }

    /** getDefaultPrettyPrinter()Lcom/fasterxml/jackson/core/PrettyPrinter; */
    public static Object getDefaultPrettyPrinter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter;
        return o0;
    }

    /** getFilterProvider()Lcom/fasterxml/jackson/databind/ser/FilterProvider; */
    public static Object getFilterProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider;
        return o0;
    }

    /** getSerializationFeatures()I */
    public static int getSerializationFeatures(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
        return i0;
    }

    /** getSerializationInclusion()Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object getSerializationInclusion(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).getDefaultPropertyInclusion();
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).getValueInclusion();
                    o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                case 2:
                    return o0;
            }
        }
    }

    /** hasSerializationFeatures(I)Z */
    public static int hasSerializationFeatures(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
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

    /** initialize(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void initialize$13(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.INDENT_OUTPUT;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).enabledIn(i1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).getPrettyPrinter();
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self).constructDefaultPrettyPrinter();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setPrettyPrinter(o0);
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_BIGDECIMAL_AS_PLAIN;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).enabledIn(i1);
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    i2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_BIGDECIMAL_AS_PLAIN;
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0).getMask();
                    i2 = i2 | i0;
                    i1 = i1 | i0;
                case 8:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).overrideStdFeatures(i2, i1);
                case 9:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).overrideFormatFeatures(i1, i0);
                case 11:
                    return;
            }
        }
    }

    /** introspect(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object introspect(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self).getClassIntrospector();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector) o0).forSerialization(self, arg1, self);
        return arg1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;Lcom/fasterxml/jackson/core/JsonFactory;)Z */
    public static int isEnabled(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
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
                    iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg2).isEnabled$3(arg1);
                    return iA1;
            }
        }
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/SerializationFeature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationFeature) arg1).getMask();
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
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_ROOT_VALUE;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self).isEnabled(o0);
                    return i0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.core.json.JsonWriteFeature ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    o0 = new api.com.fasterxml.jackson.core.FormatFeature[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._withJsonWriteFeatures(o0);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i1 = ((api.com.fasterxml.jackson.core.FormatFeature) arg1).getMask();
                    i8 = i0 | i1;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    iA1 = ((api.com.fasterxml.jackson.core.FormatFeature) arg1).getMask();
                    i9 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    if (iA1 != i8) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    if (iA1 != i9) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 6:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    i6 = i0 | i1;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    i7 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    if (iA1 != i6) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    if (iA1 != i7) { block = 3; continue; }
                case 2:
                    arg1 = self;
                    block = 4; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 4:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object with$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationFeature) arg1).getMask();
                    i4 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    if (i4 != iA1) { block = 2; continue; }
                case 1:
                    arg1 = self;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o1 = arg1;
                    o2 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o1).$init(o2, i3, i4, i5, i6, i7, i8);
                case 3:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/SerializationFeature;[Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object with$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationFeature) arg1).getMask();
                    iA1 = iA1 | i0;
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                    i5 = iA1;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    arg1 = ((Object[]) arg2)[i1];
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationFeature) arg1).getMask();
                    i5 = i5 | iA1;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    if (i5 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 6:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object with$5(Object self, Object arg1) throws Throwable {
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
                    o0 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init$3(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object with$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._subtypeResolver;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init$4(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** with(Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object with$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self).$parent$with(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.SerializationConfig.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with(arg1);
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).without(arg1);
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$8(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self).with$4(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$9(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self).with$3(arg1);
        return arg1;
    }

    /** with(Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object with$10(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self).with$2(arg1);
        return arg1;
    }

    /** withDefaultPrettyPrinter(Lcom/fasterxml/jackson/core/PrettyPrinter;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object withDefaultPrettyPrinter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._defaultPrettyPrinter;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init$5(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** withFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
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
                    i0 = (o0 instanceof api.com.fasterxml.jackson.core.json.JsonWriteFeature ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._withJsonWriteFeatures(arg1);
                    return arg1;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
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
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    if (iA1 != i10) { block = 9; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    if (iA1 != i11) { block = 9; continue; }
                case 8:
                    arg1 = self;
                    block = 10; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    o4 = arg1;
                    o5 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o4).$init(o5, i6, i7, i8, i9, i10, i11);
                case 10:
                    return arg1;
            }
        }
    }

    /** withFeatures([Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object withFeatures$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                    i8 = i0;
                    i9 = i1;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i3];
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0).getMask();
                    i8 = i8 | i0;
                    i9 = i9 | i0;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    if (iA1 != i8) { block = 6; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    if (iA1 != i9) { block = 6; continue; }
                case 5:
                    arg1 = self;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i10 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i11 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o4 = arg1;
                    o5 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o4).$init(o5, i6, i7, i8, i9, i10, i11);
                case 7:
                    return arg1;
            }
        }
    }

    /** withFeatures([Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object withFeatures$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i6 = i0;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i2];
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).getMask();
                    i6 = i6 | i0;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    if (i6 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i5 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i10 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o3 = arg1;
                    o4 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o3).$init(o4, i5, i6, i7, i8, i9, i10);
                case 6:
                    return arg1;
            }
        }
    }

    /** withFilters(Lcom/fasterxml/jackson/databind/ser/FilterProvider;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object withFilters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._filterProvider;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init$6(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** withPropertyInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object withPropertyInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) self)._configOverrides;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).setDefaultInclusion(arg1);
        return self;
    }

    /** withRootName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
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
                    o0 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init$7(self, arg1);
                    return o0;
            }
        }
    }

    /** withRootName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withRootName$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self).withRootName(arg1);
        return arg1;
    }

    /** withView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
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
                    o0 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).$init$8(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** withView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MapperConfigBase; */
    public static Object withView$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self).withView(arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object without(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.core.json.JsonWriteFeature ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    o0 = new api.com.fasterxml.jackson.core.FormatFeature[i0];
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._withoutJsonWriteFeatures(o0);
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i1 = ((api.com.fasterxml.jackson.core.FormatFeature) arg1).getMask();
                    i1 = ~i1;
                    i8 = i0 & i1;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    iA1 = ((api.com.fasterxml.jackson.core.FormatFeature) arg1).getMask();
                    i9 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    if (iA1 != i8) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    if (iA1 != i9) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 6:
                    return arg1;
            }
        }
    }

    /** without(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object without$2(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    i1 = ~i1;
                    i6 = i0 & i1;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    i7 = i0 | iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    if (iA1 != i6) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    if (iA1 != i7) { block = 3; continue; }
                case 2:
                    arg1 = self;
                    block = 4; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 4:
                    return arg1;
            }
        }
    }

    /** without(Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object without$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationFeature) arg1).getMask();
                    iA1 = ~iA1;
                    i4 = i0 & iA1;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    if (i4 != iA1) { block = 2; continue; }
                case 1:
                    arg1 = self;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i5 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o1 = arg1;
                    o2 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o1).$init(o2, i3, i4, i5, i6, i7, i8);
                case 3:
                    return arg1;
            }
        }
    }

    /** without(Lcom/fasterxml/jackson/databind/SerializationFeature;[Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object without$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationFeature) arg1).getMask();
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
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationFeature) arg1).getMask();
                    iA1 = ~iA1;
                    i5 = i5 & iA1;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    if (i5 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i6 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o2 = arg1;
                    o3 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o2).$init(o3, i4, i5, i6, i7, i8, i9);
                case 6:
                    return arg1;
            }
        }
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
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
                    i0 = (o0 instanceof api.com.fasterxml.jackson.core.json.JsonWriteFeature ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._withoutJsonWriteFeatures(arg1);
                    return arg1;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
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
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    if (iA1 != i10) { block = 9; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    if (iA1 != i11) { block = 9; continue; }
                case 8:
                    arg1 = self;
                    block = 10; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    o4 = arg1;
                    o5 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o4).$init(o5, i6, i7, i8, i9, i10, i11);
                case 10:
                    return arg1;
            }
        }
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object withoutFeatures$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                    i8 = i0;
                    i9 = i1;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i3];
                    i0 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o0).getMask();
                    i1 = ~i0;
                    i8 = i8 & i1;
                    i9 = i9 | i0;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    if (iA1 != i8) { block = 6; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    if (iA1 != i9) { block = 6; continue; }
                case 5:
                    arg1 = self;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i10 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i11 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o4 = arg1;
                    o5 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o4).$init(o5, i6, i7, i8, i9, i10, i11);
                case 7:
                    return arg1;
            }
        }
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object withoutFeatures$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i6 = i0;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) arg1)[i2];
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationFeature) o0).getMask();
                    i0 = ~i0;
                    i6 = i6 & i0;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._serFeatures;
                    if (i6 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationConfig.$allocate();
                    i5 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) self)._mapperFeatures;
                    i7 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeatures;
                    i8 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._generatorFeaturesToChange;
                    i9 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeatures;
                    i10 = ((api.com.fasterxml.jackson.databind.SerializationConfig) self)._formatWriteFeaturesToChange;
                    o3 = arg1;
                    o4 = self;
                    ((api.com.fasterxml.jackson.databind.SerializationConfig) o3).$init(o4, i5, i6, i7, i8, i9, i10);
                case 6:
                    return arg1;
            }
        }
    }
}
