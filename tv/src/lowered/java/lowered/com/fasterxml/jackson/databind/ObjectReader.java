package lowered.com.fasterxml.jackson.databind;

/** ObjectReader.java (com.fasterxml.jackson.databind.ObjectReader) */
public final class ObjectReader {
    public static final long serialVersionUID = 2L;
    /** Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public Object _config;
    /** Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public Object _context;
    /** Lcom/fasterxml/jackson/databind/deser/DataFormatReaders; */
    public Object _dataFormatReaders;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public Object _filter;
    /** Lcom/fasterxml/jackson/databind/InjectableValues; */
    public Object _injectableValues;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public transient Object _jsonNodeType;
    /** Lcom/fasterxml/jackson/core/JsonFactory; */
    public Object _parserFactory;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _rootDeserializer;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object _rootDeserializers;
    /** Lcom/fasterxml/jackson/core/FormatSchema; */
    public Object _schema;
    public boolean _unwrapRoot;
    /** Ljava/lang/Object; */
    public Object _valueToUpdate;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _valueType;

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        ((api.com.fasterxml.jackson.databind.ObjectReader) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Object;Lcom/fasterxml/jackson/core/FormatSchema;Lcom/fasterxml/jackson/databind/InjectableValues;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.com.fasterxml.jackson.core.ObjectCodec) self).$init();
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config = arg2;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._deserializationContext;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._context = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._rootDeserializers;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._jsonFactory;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory = arg1;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType = arg3;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate = arg4;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema = arg5;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues = arg6;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg2).useRootWrapping();
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._unwrapRoot = iA1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._prefetchRootDeserializer(arg3);
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders = arg1;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._filter = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/JsonFactory;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.core.ObjectCodec) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._config;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.SORT_PROPERTIES_ALPHABETICALLY;
        i2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg2).requiresPropertyOrdering();
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with(o1, i2);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._context;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._context = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._rootDeserializers;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers = o0;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._valueType;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._rootDeserializer;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._valueToUpdate;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._schema;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._injectableValues;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._unwrapRoot;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._unwrapRoot = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._dataFormatReaders;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._filter;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._filter = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/filter/TokenFilter;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.core.ObjectCodec) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._config;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._context;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._context = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._rootDeserializers;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._parserFactory;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._valueType;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._rootDeserializer;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._valueToUpdate;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._schema;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._injectableValues;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues = o0;
        i0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._unwrapRoot;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._unwrapRoot = i0;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._dataFormatReaders;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders = arg1;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._filter = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.com.fasterxml.jackson.core.ObjectCodec) self).$init();
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config = arg2;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._context;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._context = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._rootDeserializers;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._parserFactory;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._valueType;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._rootDeserializer;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._valueToUpdate;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._schema;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._injectableValues;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues = o0;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg2).useRootWrapping();
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._unwrapRoot = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._dataFormatReaders;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._filter;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._filter = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Object;Lcom/fasterxml/jackson/core/FormatSchema;Lcom/fasterxml/jackson/databind/InjectableValues;Lcom/fasterxml/jackson/databind/deser/DataFormatReaders;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.com.fasterxml.jackson.core.ObjectCodec) self).$init();
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config = arg2;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._context;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._context = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._rootDeserializers;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._parserFactory;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory = o0;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType = arg3;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer = arg4;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate = arg5;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema = arg6;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues = arg7;
        iA2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg2).useRootWrapping();
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._unwrapRoot = iA2;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders = arg8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._filter;
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._filter = arg1;
        return;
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

    /** _bind(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _bind(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDeserializationContext(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._initForReading(o0, arg1);
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o1 != o2) { block = 3; continue; }
                case 1:
                    if (arg2 != null) { block = 7; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findRootDeserializer(o0);
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg2).getNullValue(o0);
                    block = 7; continue;
                case 3:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                    if (o1 == o2) { block = 7; continue; }
                case 4:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findRootDeserializer(o0);
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o0).readRootValue(arg1, arg2, o1, o2);
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).clearCurrentToken();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).isEnabled(o2);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._verifyNoTrailingTokens(arg1, o0, o1);
                case 9:
                    return arg2;
            }
        }
    }

    /** _bindAndClose(Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object; */
    public static Object _bindAndClose(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDeserializationContext(arg1);
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._initForReading(o0, arg1);
                        o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        if (o1 != o2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                        if (o1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findRootDeserializer(o0);
                        o1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).getNullValue(o0);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        if (o1 == o2) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o2 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                        if (o1 != o2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findRootDeserializer(o0);
                        o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                        o1 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o0).readRootValue(arg1, o1, o2, o3);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                        o3 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS;
                        i2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o2).isEnabled(o3);
                        if (i2 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._verifyNoTrailingTokens(arg1, o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                case 13:
                    return o1;
                case 14:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    o1 = caughtError;
                    if (arg1 == null) { block = 19; continue; }
                case 16:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 19; continue;
                case 18:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) o0).addSuppressed(arg1);
                case 19:
                    throw (Throwable) o1;
            }
        }
    }

    /** _bindAndCloseAsTree(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _bindAndCloseAsTree(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAsTree(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                case 3:
                    return o0;
                case 4:
                    o0 = caughtError;
                case 5:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    o1 = caughtError;
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonParser) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) o0).addSuppressed(arg1);
                case 10:
                    throw (Throwable) o1;
            }
        }
    }

    /** _bindAndReadValues(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object _bindAndReadValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDeserializationContext(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._initForMultiRead(o0, arg1);
        ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findRootDeserializer(o0);
        i2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._newIterator(arg1, o0, o1, i2);
        return arg1;
    }

    /** _bindAsTree(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _bindAsTree(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setSchema(o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).getNodeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) arg1).missingNode();
                    return arg1;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDeserializationContext(arg1);
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o0 != o2) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).nullNode();
                    block = 8; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._jsonNodeType();
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findTreeDeserializer(o1);
                    i3 = 0;
                    o3 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o1).readRootValue(arg1, o0, o2, o3);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o3 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o2).isEnabled(o3);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._jsonNodeType();
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._verifyNoTrailingTokens(arg1, o1, o2);
                case 10:
                    return o0;
            }
        }
    }

    /** _bindAsTreeOrNull(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _bindAsTreeOrNull(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).setSchema(o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDeserializationContext(arg1);
                    o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    if (o0 != o3) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
                    o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).nullNode();
                    block = 8; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._jsonNodeType();
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findTreeDeserializer(o2);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o2).readRootValue(arg1, o0, o3, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonNode.class);
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o3 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).isEnabled(o3);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._jsonNodeType();
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._verifyNoTrailingTokens(arg1, o2, o1);
                case 10:
                    return o0;
            }
        }
    }

    /** _considerFilter(Lcom/fasterxml/jackson/core/JsonParser;Z)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object _considerFilter(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._filter;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.filter.FilteringParserDelegate.class;
                    i0 = ((api.java.lang.Class) o0).isInstance(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.core.filter.FilteringParserDelegate.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._filter;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.ONLY_INCLUDE_ALL;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) o0).$init(arg1, o1, o2, arg2);
                    arg1 = o0;
                case 4:
                    return arg1;
            }
        }
    }

    /** _detectBindAndClose(Lcom/fasterxml/jackson/databind/deser/DataFormatReaders$Match;Z)Ljava/lang/Object; */
    public static Object _detectBindAndClose(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).hasMatch();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUnkownFormat(o0, arg1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).createParserWithMatch();
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    oA2 = api.com.fasterxml.jackson.core.JsonParser$Feature.AUTO_CLOSE_SOURCE;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).enable(oA2);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).getReader();
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._bindAndClose(o0);
                    return arg1;
            }
        }
    }

    /** _detectBindAndClose([BII)Ljava/lang/Object; */
    public static Object _detectBindAndClose$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1, arg2, arg3);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).hasMatch();
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUnkownFormat(oA2, arg1);
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).createParserWithMatch();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).getReader();
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._bindAndClose(oA2);
                    return arg1;
            }
        }
    }

    /** _detectBindAndCloseAsTree(Ljava/io/InputStream;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object _detectBindAndCloseAsTree(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1);
                    i0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).hasMatch();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUnkownFormat(o0, arg1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).createParserWithMatch();
                    o1 = api.com.fasterxml.jackson.core.JsonParser$Feature.AUTO_CLOSE_SOURCE;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).enable(o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).getReader();
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._bindAndCloseAsTree(o0);
                    return arg1;
            }
        }
    }

    /** _detectBindAndReadValues(Lcom/fasterxml/jackson/databind/deser/DataFormatReaders$Match;Z)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object _detectBindAndReadValues(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).hasMatch();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUnkownFormat(o0, arg1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).createParserWithMatch();
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    oA2 = api.com.fasterxml.jackson.core.JsonParser$Feature.AUTO_CLOSE_SOURCE;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).enable(oA2);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$Match) arg1).getReader();
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg1)._bindAndReadValues(o0);
                    return arg1;
            }
        }
    }

    /** _findRootDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findRootDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    o2 = "No value type configured for ObjectReader";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o1, o2);
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers;
                    o1 = ((api.java.util.concurrent.ConcurrentHashMap) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findRootValueDeserializer(o0);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot find a deserializer for type ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o0, o2);
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers;
                    ((api.java.util.concurrent.ConcurrentHashMap) arg1).put(o0, o1);
                    return o1;
            }
        }
    }

    /** _findTreeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findTreeDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._jsonNodeType();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers;
                    o1 = ((api.java.util.concurrent.ConcurrentHashMap) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    if (o1 != null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findRootValueDeserializer(o0);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot find a deserializer for type ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o0, o2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers;
                    ((api.java.util.concurrent.ConcurrentHashMap) arg1).put(o0, o1);
                case 4:
                    return o1;
            }
        }
    }

    /** _initForMultiRead(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonParser;)V */
    public static void _initForMultiRead(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).initialize(arg2, o0);
        return;
    }

    /** _initForReading(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _initForReading(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
                    ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg2, o1);
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).currentToken();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg2).nextToken();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "No content to map due to end-of-input";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$2(arg2, o2, o1);
                case 3:
                    return o0;
            }
        }
    }

    /** _inputStream(Ljava/io/File;)Ljava/io/InputStream; */
    public static Object _inputStream(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.io.FileInputStream.$allocate();
        ((api.java.io.FileInputStream) o0).$init(arg1);
        arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o0, arg1);
        return arg1;
    }

    /** _inputStream(Ljava/net/URL;)Ljava/io/InputStream; */
    public static Object _inputStream$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.net.URL) arg1).openStream();
        return arg1;
    }

    /** _jsonNodeType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _jsonNodeType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._jsonNodeType;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).getTypeFactory();
                    o1 = api.com.fasterxml.jackson.databind.JsonNode.class;
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(o1);
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._jsonNodeType = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** _new(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/JsonFactory;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object _new(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectReader.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectReader) o0).$init$2(arg1, arg2);
        return o0;
    }

    /** _new(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object _new$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectReader.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectReader) o0).$init$3(arg1, arg2);
        return o0;
    }

    /** _new(Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Object;Lcom/fasterxml/jackson/core/FormatSchema;Lcom/fasterxml/jackson/databind/InjectableValues;Lcom/fasterxml/jackson/databind/deser/DataFormatReaders;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object _new$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o9 = api.com.fasterxml.jackson.databind.ObjectReader.$allocate();
        o0 = o9;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        o8 = arg8;
        ((api.com.fasterxml.jackson.databind.ObjectReader) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
        return o9;
    }

    /** _newIterator(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JsonDeserializer;Z)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object _newIterator(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0;
        o7 = api.com.fasterxml.jackson.databind.MappingIterator.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
        o6 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
        o0 = o7;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        i5 = arg4;
        ((api.com.fasterxml.jackson.databind.MappingIterator) o0).$init(o1, o2, o3, o4, i5, o6);
        return o7;
    }

    /** _prefetchRootDeserializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _prefetchRootDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.DeserializationFeature.EAGER_DESERIALIZER_FETCH;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).isEnabled(o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers;
                    o0 = ((api.java.util.concurrent.ConcurrentHashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDummyDeserializationContext();
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o1).findRootValueDeserializer(arg1);
                        if (o0 == null) { block = 6; continue; }
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializers;
                        ((api.java.util.concurrent.ConcurrentHashMap) o1).put(arg1, o0);
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    return o0;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _reportUndetectableSource(Ljava/lang/Object;)V */
    public static void _reportUndetectableSource(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonParseException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Cannot use source of type ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getName();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = " with format auto-detection: must be byte- not char-based";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.JsonParseException) o0).$init(o1, arg1);
        throw (Throwable) o0;
    }

    /** _reportUnkownFormat(Lcom/fasterxml/jackson/databind/deser/DataFormatReaders;Lcom/fasterxml/jackson/databind/deser/DataFormatReaders$Match;)V */
    public static void _reportUnkownFormat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        arg2 = api.com.fasterxml.jackson.core.JsonParseException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Cannot detect format from input, does not look like any of detectable formats ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) arg1).$toString();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonParseException) arg2).$init(o0, arg1);
        throw (Throwable) arg2;
    }

    /** _verifyNoTrailingTokens(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void _verifyNoTrailingTokens(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.rawClass(arg3);
                    if (arg3 != null) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    arg3 = ((api.java.lang.Object) o1).$getClass();
                case 4:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportTrailingTokens(arg3, arg1, o0);
                case 5:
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
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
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
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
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

    /** _with(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object _with(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._new(self, arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o1).with(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) o0).withFormatDetection(arg1);
                case 4:
                    return o0;
            }
        }
    }

    /** at(Lcom/fasterxml/jackson/core/JsonPointer;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object at(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "pointer";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = api.com.fasterxml.jackson.databind.ObjectReader.$allocate();
        o1 = api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter.$allocate();
        ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) o1).$init(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectReader) o0).$init$4(self, o1);
        return o0;
    }

    /** at(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object at$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "pointerExpr";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = api.com.fasterxml.jackson.databind.ObjectReader.$allocate();
        o1 = api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter.$allocate();
        ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) o1).$init$2(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectReader) o0).$init$4(self, o1);
        return o0;
    }

    /** createArrayNode()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object createArrayNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createArrayNode();
        return o0;
    }

    /** createArrayNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object createArrayNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).arrayNode();
        return o0;
    }

    /** createDeserializationContext(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public static Object createDeserializationContext(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._context;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o0).createInstance(o1, arg1, o2);
        return arg1;
    }

    /** createDummyDeserializationContext()Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public static Object createDummyDeserializationContext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._context;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) o0).createDummyInstance(o1);
        return o0;
    }

    /** createNonBlockingByteArrayParser()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createNonBlockingByteArrayParser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        o1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createNonBlockingByteArrayParser();
        o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(o1, o2);
        return o0;
    }

    /** createObjectNode()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object createObjectNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createObjectNode();
        return o0;
    }

    /** createObjectNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object createObjectNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).objectNode();
        return o0;
    }

    /** createParser(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$7(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, o1);
        return arg1;
    }

    /** createParser(Ljava/io/File;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, o1);
        return arg1;
    }

    /** createParser(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "in";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$2(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, o1);
        return arg1;
    }

    /** createParser(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "r";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$3(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, o1);
        return arg1;
    }

    /** createParser(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$4(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, o1);
        return arg1;
    }

    /** createParser(Ljava/net/URL;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$5(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, o1);
        return arg1;
    }

    /** createParser([B)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$6(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, o1);
        return arg1;
    }

    /** createParser([BII)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$8(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser(arg1, arg2, arg3);
        oA2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, oA2);
        return arg1;
    }

    /** createParser([C)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$8(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, o1);
        return arg1;
    }

    /** createParser([CII)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$10(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        o0 = "content";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).createParser$2(arg1, arg2, arg3);
        oA2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).initialize(arg1, oA2);
        return arg1;
    }

    /** forType(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object forType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        arg1 = ((api.com.fasterxml.jackson.core.type.TypeReference) arg1).getType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg1);
        return arg1;
    }

    /** forType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object forType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).$equals(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    o5 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._prefetchRootDeserializer(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).withType(arg1);
                case 5:
                    o9 = o0;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o6 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                    o7 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
                    o8 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues;
                    o1 = self;
                    o2 = self;
                    o4 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o1)._new(o2, o3, o4, o5, o6, o7, o8, o9);
                    return arg1;
            }
        }
    }

    /** forType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object forType$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg1);
        return arg1;
    }

    /** getAttributes()Lcom/fasterxml/jackson/databind/cfg/ContextAttributes; */
    public static Object getAttributes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getAttributes();
        return o0;
    }

    /** getConfig()Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public static Object getConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        return o0;
    }

    /** getFactory()Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object getFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        return o0;
    }

    /** getInjectableValues()Lcom/fasterxml/jackson/databind/InjectableValues; */
    public static Object getInjectableValues(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues;
        return o0;
    }

    /** getTypeFactory()Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object getTypeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        return o0;
    }

    /** getValueType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getValueType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
        return o0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).isEnabled(arg1, o1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamReadFeature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).isEnabled(arg1, o1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Z */
    public static int isEnabled$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/MapperFeature;)Z */
    public static int isEnabled$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** missingNode()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object missingNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).missingNode();
        return o0;
    }

    /** missingNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object missingNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).missingNode();
        return o0;
    }

    /** nullNode()Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object nullNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).nullNode();
        return o0;
    }

    /** nullNode()Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object nullNode$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getNodeFactory();
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).nullNode();
        return o0;
    }

    /** readTree(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/TreeNode; */
    public static Object readTree(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAsTreeOrNull(arg1);
        return arg1;
    }

    /** readTree(Ljava/io/DataInput;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndCloseAsTree(arg1);
                    return arg1;
            }
        }
    }

    /** readTree(Ljava/io/InputStream;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndCloseAsTree(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$2(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndCloseAsTree(arg1);
                    return arg1;
            }
        }
    }

    /** readTree(Ljava/io/Reader;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$3(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndCloseAsTree(arg1);
                    return arg1;
            }
        }
    }

    /** readTree(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$4(arg1);
                        i0 = 0;
                        o0 = null;
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndCloseAsTree(arg1);
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** readTree([B)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "json";
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$5(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndCloseAsTree(arg1);
                    return arg1;
            }
        }
    }

    /** readTree([BII)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object readTree$7(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser(arg1, arg2, arg3);
                    arg2 = 0;
                    oA2 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndCloseAsTree(arg1);
                    return arg1;
            }
        }
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;)Ljava/lang/Object; */
    public static Object readValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bind(arg1, o0);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/ResolvedType;)Ljava/lang/Object; */
    public static Object readValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JavaType.class);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue(arg1);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/lang/Object; */
    public static Object readValue$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue(arg1);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object readValue$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue(arg1);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue(arg1);
        return arg1;
    }

    /** readValue(Lcom/fasterxml/jackson/databind/JsonNode;)Ljava/lang/Object; */
    public static Object readValue$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "content";
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).treeAsTokens(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    return arg1;
            }
        }
    }

    /** readValue(Lcom/fasterxml/jackson/databind/JsonNode;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$7(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue$2(arg1);
        return arg1;
    }

    /** readValue(Ljava/io/DataInput;)Ljava/lang/Object; */
    public static Object readValue$8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    return arg1;
            }
        }
    }

    /** readValue(Ljava/io/DataInput;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$9(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue$3(arg1);
        return arg1;
    }

    /** readValue(Ljava/io/File;)Ljava/lang/Object; */
    public static Object readValue$10(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._inputStream(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1);
                    i0 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndClose(arg1, i0);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$6(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    return arg1;
            }
        }
    }

    /** readValue(Ljava/io/File;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$11(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue$4(arg1);
        return arg1;
    }

    /** readValue(Ljava/io/InputStream;)Ljava/lang/Object; */
    public static Object readValue$12(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndClose(arg1, i1);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$2(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    return arg1;
            }
        }
    }

    /** readValue(Ljava/io/InputStream;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$13(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue$5(arg1);
        return arg1;
    }

    /** readValue(Ljava/io/Reader;)Ljava/lang/Object; */
    public static Object readValue$14(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$3(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    return arg1;
            }
        }
    }

    /** readValue(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$15(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue$6(arg1);
        return arg1;
    }

    /** readValue(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object readValue$16(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$4(arg1);
                        i0 = 0;
                        o0 = null;
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    } catch (caught.api.com.fasterxml.jackson.core.JsonProcessingException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** readValue(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$17(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue$7(arg1);
        return arg1;
    }

    /** readValue(Ljava/net/URL;)Ljava/lang/Object; */
    public static Object readValue$18(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._inputStream$2(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1);
                    i0 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndClose(arg1, i0);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$7(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    return arg1;
            }
        }
    }

    /** readValue(Ljava/net/URL;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$19(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue$8(arg1);
        return arg1;
    }

    /** readValue([B)Ljava/lang/Object; */
    public static Object readValue$20(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndClose(arg1, i1, i0);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$5(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    return arg1;
            }
        }
    }

    /** readValue([BII)Ljava/lang/Object; */
    public static Object readValue$21(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndClose(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser(arg1, arg2, arg3);
                    arg2 = 0;
                    oA2 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndClose(arg1);
                    return arg1;
            }
        }
    }

    /** readValue([BIILjava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$22(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        arg4 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg4);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg4).readValue(arg1, arg2, arg3);
        return arg1;
    }

    /** readValue([BLjava/lang/Class;)Ljava/lang/Object; */
    public static Object readValue$23(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValue$9(arg1);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDeserializationContext(arg1);
        o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findRootDeserializer(o0);
        i2 = 0;
        o2 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._newIterator(arg1, o0, o1, i2);
        return arg1;
    }

    /** readValues(Ljava/io/DataInput;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser(arg1);
                    i0 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndReadValues(arg1);
                    return arg1;
            }
        }
    }

    /** readValues(Ljava/io/File;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._inputStream(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndReadValues(arg1, i0);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$6(arg1);
                    i0 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndReadValues(arg1);
                    return arg1;
            }
        }
    }

    /** readValues(Ljava/io/InputStream;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndReadValues(arg1, i0);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$2(arg1);
                    i0 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndReadValues(arg1);
                    return arg1;
            }
        }
    }

    /** readValues(Ljava/io/Reader;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$3(arg1);
                    i0 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDeserializationContext(arg1);
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._initForMultiRead(o1, arg1);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findRootDeserializer(o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._newIterator(arg1, o1, o2, i0);
                    return arg1;
            }
        }
    }

    /** readValues(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._reportUndetectableSource(arg1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$4(arg1);
                    i0 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i0);
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createDeserializationContext(arg1);
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._initForMultiRead(o1, arg1);
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._findRootDeserializer(o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._newIterator(arg1, o1, o2, i0);
                    return arg1;
            }
        }
    }

    /** readValues(Ljava/net/URL;)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._inputStream$2(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndReadValues(arg1, i1);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser$7(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, i1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndReadValues(arg1);
                    return arg1;
            }
        }
    }

    /** readValues([B)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "src";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).readValues(arg1, i1, i0);
        return arg1;
    }

    /** readValues([BII)Lcom/fasterxml/jackson/databind/MappingIterator; */
    public static Object readValues$9(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).findFormat(arg1, arg2, arg3);
                    arg2 = 0;
                    oA2 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._detectBindAndReadValues(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).createParser(arg1, arg2, arg3);
                    arg2 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._considerFilter(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._bindAndReadValues(arg1);
                    return arg1;
            }
        }
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/ResolvedType;)Ljava/util/Iterator; */
    public static Object readValues$10(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JavaType.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).readValues(arg1, arg2);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/type/TypeReference;)Ljava/util/Iterator; */
    public static Object readValues$11(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$2(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValues(arg1);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/util/Iterator; */
    public static Object readValues$12(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValues(arg1);
        return arg1;
    }

    /** readValues(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Class;)Ljava/util/Iterator; */
    public static Object readValues$13(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "p";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType$3(arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) arg2).readValues(arg1);
        return arg1;
    }

    /** treeAsTokens(Lcom/fasterxml/jackson/core/TreeNode;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object treeAsTokens(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "n";
        ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).withValueToUpdate(o0);
        o1 = api.com.fasterxml.jackson.databind.node.TreeTraversingParser.$allocate();
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
        ((api.com.fasterxml.jackson.databind.node.TreeTraversingParser) o1).$init(arg1, o0);
        return o1;
    }

    /** treeToValue(Lcom/fasterxml/jackson/core/TreeNode;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object treeToValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "n";
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._assertNotNull(o0, arg1);
                case 1:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).treeAsTokens(arg1);
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).readValue(arg1, arg2);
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

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }

    /** with(Lcom/fasterxml/jackson/core/Base64Variant;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$2(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$6(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/FormatSchema;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    ((api.com.fasterxml.jackson.databind.ObjectReader) self)._verifySchemaType(arg1);
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o4 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    o5 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer;
                    o6 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                    o8 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues;
                    o9 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    o1 = self;
                    o2 = self;
                    o7 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o1)._new(o2, o3, o4, o5, o6, o7, o8, o9);
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/JsonFactory;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._parserFactory;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._new$2(self, arg1);
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1).getCodec();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonFactory) arg1).setCodec(o0);
                case 4:
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$7(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/StreamReadFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$7(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$7(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/DeserializationFeature;[Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$9(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/InjectableValues;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$10(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o4 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    o5 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer;
                    o6 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                    o7 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
                    o9 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    o1 = self;
                    o2 = self;
                    o8 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o1)._new(o2, o3, o4, o5, o6, o7, o8, o9);
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$11(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$12(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).with$5(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Ljava/util/Locale;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$13(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$8(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** with(Ljava/util/TimeZone;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object with$14(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$10(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withAttribute(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withAttribute(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).withAttribute(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withAttributes(Ljava/util/Map;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withAttributes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).withAttributes(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withFeatures(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withFeatures([Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withFeatures$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withFeatures$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withFeatures([Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withFeatures$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withFeatures$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withFormatDetection(Lcom/fasterxml/jackson/databind/deser/DataFormatReaders;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withFormatDetection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o2 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
        o4 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer;
        o5 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
        o6 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
        o7 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues;
        o0 = self;
        o1 = self;
        o8 = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o0)._new(o1, o2, o3, o4, o5, o6, o7, o8);
        return arg1;
    }

    /** withFormatDetection([Lcom/fasterxml/jackson/databind/ObjectReader;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withFormatDetection$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).$init(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).withFormatDetection(o0);
        return arg1;
    }

    /** withHandler(Lcom/fasterxml/jackson/databind/deser/DeserializationProblemHandler;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withHandler(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withHandler(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withRootName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withRootName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withRootName(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withRootName(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withRootName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).withRootName(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withType(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        arg1 = ((api.com.fasterxml.jackson.core.type.TypeReference) arg1).getType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg1);
        return arg1;
    }

    /** withType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withType$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg1);
        return arg1;
    }

    /** withType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withType$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg1);
        return arg1;
    }

    /** withType(Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withType$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self).forType(arg1);
        return arg1;
    }

    /** withValueToUpdate(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withValueToUpdate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueToUpdate;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o4 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    o5 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer;
                    o7 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
                    o8 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues;
                    o9 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = self;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o1)._new(o2, o3, o4, o5, o6, o7, o8, o9);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._valueType;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(o1);
                case 6:
                    o4 = o0;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
                    o5 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._rootDeserializer;
                    o7 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._schema;
                    o8 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._injectableValues;
                    o9 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._dataFormatReaders;
                    o1 = self;
                    o2 = self;
                    o6 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o1)._new(o2, o3, o4, o5, o6, o7, o8, o9);
                    return arg1;
            }
        }
    }

    /** withView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withView(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object without(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).without$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object without$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).without$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/core/StreamReadFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object without$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).without$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object without$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).without(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/databind/DeserializationFeature;[Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object without$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).without(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withoutAttribute(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withoutAttribute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).withoutAttribute(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.DeserializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withoutFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withoutFeatures(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withoutFeatures$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withoutFeatures$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withoutFeatures$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withoutFeatures$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(arg1);
        return arg1;
    }

    /** withoutRootName()Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object withoutRootName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._config;
        o1 = api.com.fasterxml.jackson.databind.PropertyName.NO_NAME;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).withRootName(o1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectReader) self)._with(o0);
        return o0;
    }

    /** writeTree(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/core/TreeNode;)V */
    public static void writeTree(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** writeValue(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void writeValue(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Not implemented for ObjectReader";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }
}
