package lowered.com.fasterxml.jackson.core;

/** com.fasterxml.jackson.core.TSFBuilder */
public abstract class TSFBuilder {
    public static int DEFAULT_FACTORY_FEATURE_FLAGS;
    public static int DEFAULT_GENERATOR_FEATURE_FLAGS;
    public static int DEFAULT_PARSER_FEATURE_FLAGS;
    public int _factoryFeatures;
    /** Lcom/fasterxml/jackson/core/io/InputDecorator; */
    public Object _inputDecorator;
    /** Lcom/fasterxml/jackson/core/io/OutputDecorator; */
    public Object _outputDecorator;
    public int _streamReadFeatures;
    public int _streamWriteFeatures;

    /** build()Lcom/fasterxml/jackson/core/JsonFactory; */
    public abstract Object build();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.collectDefaults();
        api.com.fasterxml.jackson.core.TSFBuilder.DEFAULT_FACTORY_FEATURE_FLAGS = i0;
        i0 = api.com.fasterxml.jackson.core.JsonParser$Feature.collectDefaults();
        api.com.fasterxml.jackson.core.TSFBuilder.DEFAULT_PARSER_FEATURE_FLAGS = i0;
        i0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.collectDefaults();
        api.com.fasterxml.jackson.core.TSFBuilder.DEFAULT_GENERATOR_FEATURE_FLAGS = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = api.com.fasterxml.jackson.core.TSFBuilder.DEFAULT_FACTORY_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._factoryFeatures = i0;
        i0 = api.com.fasterxml.jackson.core.TSFBuilder.DEFAULT_PARSER_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = i0;
        i0 = api.com.fasterxml.jackson.core.TSFBuilder.DEFAULT_GENERATOR_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = i0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._inputDecorator = o0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._outputDecorator = o0;
        return;
    }

    /** <init>(III)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._factoryFeatures = arg1;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = arg2;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = arg3;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonFactory;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._factoryFeatures;
        i1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._parserFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self).$init(i0, i1, iA1);
        return;
    }

    /** _failNonJSON(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object _failNonJSON(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Feature ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.Object) arg1).$getClass();
        o2 = ((api.java.lang.Class) o2).getName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "#";
        ((api.java.lang.StringBuilder) o1).append(o2);
        arg1 = ((api.java.lang.Object) arg1).$toString();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = " not supported for non-JSON backend";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** _legacyDisable(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)V */
    public static void _legacyDisable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    iA1 = ~iA1;
                    iA1 = iA1 & i0;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = iA1;
                case 2:
                    return;
            }
        }
    }

    /** _legacyDisable(Lcom/fasterxml/jackson/core/JsonParser$Feature;)V */
    public static void _legacyDisable$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    iA1 = ~iA1;
                    iA1 = iA1 & i0;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = iA1;
                case 2:
                    return;
            }
        }
    }

    /** _legacyEnable(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)V */
    public static void _legacyEnable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    iA1 = iA1 | i0;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = iA1;
                case 2:
                    return;
            }
        }
    }

    /** _legacyEnable(Lcom/fasterxml/jackson/core/JsonParser$Feature;)V */
    public static void _legacyEnable$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    iA1 = iA1 | i0;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = iA1;
                case 2:
                    return;
            }
        }
    }

    /** _this()Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object _this(Object self) throws Throwable {
        return self;
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonFactory$Feature;Z)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object configure(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self).enable(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self).disable(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/StreamReadFeature;Z)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object configure$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self).enable$2(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self).disable$2(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/StreamWriteFeature;Z)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object configure$3(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self).enable$3(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self).disable$3(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/json/JsonReadFeature;Z)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object configure$4(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;Z)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object configure$5(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/JsonFactory$Feature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._factoryFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) arg1).getMask();
        iA1 = ~iA1;
        iA1 = iA1 & i0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._factoryFeatures = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/StreamReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
        arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
        iA1 = ~iA1;
        iA1 = iA1 & i0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/StreamReadFeature;[Lcom/fasterxml/jackson/core/StreamReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
                    arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    iA1 = ~iA1;
                    iA1 = iA1 & i0;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = iA1;
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[i0];
                    i2 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
                    o1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) o1).mappedFeature();
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o1).getMask();
                    i1 = ~i1;
                    i1 = i1 & i2;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = i1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** disable(Lcom/fasterxml/jackson/core/StreamWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$4(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
        arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
        iA1 = ~iA1;
        iA1 = iA1 & i0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/StreamWriteFeature;[Lcom/fasterxml/jackson/core/StreamWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
                    arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    iA1 = ~iA1;
                    iA1 = iA1 & i0;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = iA1;
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[i0];
                    i2 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
                    o1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) o1).mappedFeature();
                    i1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o1).getMask();
                    i1 = ~i1;
                    i1 = i1 & i2;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = i1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$6(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;[Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$7(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$8(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;[Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$9(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/JsonFactory$Feature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._factoryFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) arg1).getMask();
        iA1 = iA1 | i0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._factoryFeatures = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/StreamReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
        arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
        iA1 = iA1 | i0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/StreamReadFeature;[Lcom/fasterxml/jackson/core/StreamReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
                    arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
                    iA1 = iA1 | i0;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = iA1;
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[i0];
                    i2 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
                    o1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) o1).mappedFeature();
                    i1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) o1).getMask();
                    i1 = i1 | i2;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures = i1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** enable(Lcom/fasterxml/jackson/core/StreamWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$4(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
        arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
        iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
        iA1 = iA1 | i0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = iA1;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/StreamWriteFeature;[Lcom/fasterxml/jackson/core/StreamWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
                    arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
                    iA1 = iA1 | i0;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = iA1;
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[i0];
                    i2 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
                    o1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) o1).mappedFeature();
                    i1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) o1).getMask();
                    i1 = i1 | i2;
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures = i1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$6(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;[Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$7(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$8(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;[Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$9(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._failNonJSON(arg1);
        return arg1;
    }

    /** factoryFeaturesMask()I */
    public static int factoryFeaturesMask(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._factoryFeatures;
        return i0;
    }

    /** inputDecorator(Lcom/fasterxml/jackson/core/io/InputDecorator;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object inputDecorator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._inputDecorator = arg1;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
        return arg1;
    }

    /** inputDecorator()Lcom/fasterxml/jackson/core/io/InputDecorator; */
    public static Object inputDecorator$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._inputDecorator;
        return o0;
    }

    /** outputDecorator(Lcom/fasterxml/jackson/core/io/OutputDecorator;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object outputDecorator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._outputDecorator = arg1;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._this();
        return arg1;
    }

    /** outputDecorator()Lcom/fasterxml/jackson/core/io/OutputDecorator; */
    public static Object outputDecorator$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._outputDecorator;
        return o0;
    }

    /** streamReadFeatures()I */
    public static int streamReadFeatures(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamReadFeatures;
        return i0;
    }

    /** streamWriteFeatures()I */
    public static int streamWriteFeatures(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) self)._streamWriteFeatures;
        return i0;
    }
}
