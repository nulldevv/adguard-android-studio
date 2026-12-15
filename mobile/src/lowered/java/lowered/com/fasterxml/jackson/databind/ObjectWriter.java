package lowered.com.fasterxml.jackson.databind;

/** ObjectWriter.java (com.fasterxml.jackson.databind.ObjectWriter) */
public final class ObjectWriter {
    /** Lcom/fasterxml/jackson/core/PrettyPrinter; */
    public static Object NULL_PRETTY_PRINTER;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public Object _config;
    /** Lcom/fasterxml/jackson/core/JsonFactory; */
    public Object _generatorFactory;
    /** Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings; */
    public Object _generatorSettings;
    /** Lcom/fasterxml/jackson/databind/ObjectWriter$Prefetch; */
    public Object _prefetch;
    /** Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public Object _serializerFactory;
    /** Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider; */
    public Object _serializerProvider;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter.$allocate();
        ((api.com.fasterxml.jackson.core.util.MinimalPrettyPrinter) o0).$init();
        api.com.fasterxml.jackson.databind.ObjectWriter.NULL_PRETTY_PRINTER = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/databind/SerializationConfig;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializerProvider;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializerFactory;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerFactory = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._jsonFactory;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory = arg1;
        arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.empty;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings = arg1;
        arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.empty;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/core/FormatSchema;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializerProvider;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializerFactory;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerFactory = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._jsonFactory;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory = arg1;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.empty;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) arg1).$init(arg2, arg3, arg2, arg2);
                case 3:
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings = arg1;
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.empty;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/PrettyPrinter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializerProvider;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._serializerFactory;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerFactory = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) arg1)._jsonFactory;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory = arg1;
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.empty;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) arg1).$init(arg4, arg2, arg2, arg2);
                case 3:
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings = arg1;
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.empty;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch = arg1;
                    block = 8; continue;
                case 5:
                    arg1 = api.java.lang.Object.class;
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).hasRawClass(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.empty;
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) arg1).forRootType(self, arg3);
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch = arg1;
                    block = 8; continue;
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch.empty;
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withStaticTyping();
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) arg1).forRootType(self, arg2);
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch = arg1;
                case 8:
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectWriter;Lcom/fasterxml/jackson/core/JsonFactory;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._config;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.SORT_PROPERTIES_ALPHABETICALLY;
        i2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg2).requiresPropertyOrdering();
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with(o1, i2);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._serializerProvider;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider = o0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._serializerFactory;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerFactory = o0;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._generatorSettings;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._prefetch;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectWriter;Lcom/fasterxml/jackson/databind/SerializationConfig;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._serializerProvider;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._serializerFactory;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._generatorFactory;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._generatorSettings;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._prefetch;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectWriter;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings;Lcom/fasterxml/jackson/databind/ObjectWriter$Prefetch;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._serializerProvider;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._serializerFactory;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerFactory = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) arg1)._generatorFactory;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory = arg1;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings = arg3;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch = arg4;
        return;
    }

    /** _writeCloseable(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void _writeCloseable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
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
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider();
                        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o1).serialize(arg1, arg2, o2);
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

    /** _configureGenerator(Lcom/fasterxml/jackson/core/JsonGenerator;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object _configureGenerator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).initialize(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings;
        ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).initialize(arg1);
        return arg1;
    }

    /** _new(Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings;Lcom/fasterxml/jackson/databind/ObjectWriter$Prefetch;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object _new(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings;
                    if (o0 != arg1) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
                    if (o0 != arg2) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.ObjectWriter.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).$init$2(self, o1, arg1, arg2);
                    return o0;
            }
        }
    }

    /** _new(Lcom/fasterxml/jackson/databind/ObjectWriter;Lcom/fasterxml/jackson/core/JsonFactory;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object _new$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectWriter.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).$init$2(arg1, arg2);
        return o0;
    }

    /** _new(Lcom/fasterxml/jackson/databind/ObjectWriter;Lcom/fasterxml/jackson/databind/SerializationConfig;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object _new$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ObjectWriter.$allocate();
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).$init$3(arg1, arg2);
                    return o0;
            }
        }
    }

    /** _newSequenceWriter(ZLcom/fasterxml/jackson/core/JsonGenerator;Z)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object _newSequenceWriter(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = api.com.fasterxml.jackson.databind.SequenceWriter.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider();
        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._configureGenerator(arg2);
        o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
        ((api.com.fasterxml.jackson.databind.SequenceWriter) o0).$init(o1, arg2, arg3, o2);
        oA1 = ((api.com.fasterxml.jackson.databind.SequenceWriter) o0).init(arg1);
        return oA1;
    }

    /** _serializerProvider()Lcom/fasterxml/jackson/databind/ser/DefaultSerializerProvider; */
    public static Object _serializerProvider(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerFactory;
        o0 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).createInstance(o1, o2);
        return o0;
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
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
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
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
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
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.CLOSE_CLOSEABLE;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = (arg2 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._writeCloseable(arg1, arg2);
                    return;
                case 3:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider();
                        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o0).serialize(arg1, arg2, o1);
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
        o0 = "type";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = "visitor";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg2);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider();
        ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).acceptJsonFormatVisitor(arg1, arg2);
        return;
    }

    /** acceptJsonFormatVisitor(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;)V */
    public static void acceptJsonFormatVisitor$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "type";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = "visitor";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg2);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self).acceptJsonFormatVisitor(arg1, arg2);
        return;
    }

    /** canSerialize(Ljava/lang/Class;)Z */
    public static int canSerialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = "type";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider();
        i1 = 0;
        o1 = null;
        iA1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).hasSerializerFor(arg1, o1);
        return iA1;
    }

    /** canSerialize(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z */
    public static int canSerialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "type";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider();
        iA1 = ((api.com.fasterxml.jackson.databind.ser.DefaultSerializerProvider) o0).hasSerializerFor(arg1, arg2);
        return iA1;
    }

    /** createGenerator(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "out";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._configureGenerator(arg1);
        return arg1;
    }

    /** createGenerator(Ljava/io/File;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "outputFile";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator$2(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._configureGenerator(arg1);
        return arg1;
    }

    /** createGenerator(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "out";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        o1 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator(arg1, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._configureGenerator(arg1);
        return arg1;
    }

    /** createGenerator(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "out";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._configureGenerator(arg1);
        return arg1;
    }

    /** createGenerator(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "w";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).createGenerator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._configureGenerator(arg1);
        return arg1;
    }

    /** forType(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object forType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        arg1 = ((api.com.fasterxml.jackson.core.type.TypeReference) arg1).getType();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).forType(arg1);
        return arg1;
    }

    /** forType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object forType$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o1).forRootType(self, arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new(o0, arg1);
        return arg1;
    }

    /** forType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object forType$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).forType(arg1);
        return arg1;
    }

    /** getAttributes()Lcom/fasterxml/jackson/databind/cfg/ContextAttributes; */
    public static Object getAttributes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getAttributes();
        return o0;
    }

    /** getConfig()Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public static Object getConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        return o0;
    }

    /** getFactory()Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object getFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        return o0;
    }

    /** getTypeFactory()Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public static Object getTypeFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        return o0;
    }

    /** hasPrefetchedSerializer()Z */
    public static int hasPrefetchedSerializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
        i0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o0).hasSerializer();
        return i0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).isEnabled$3(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).isEnabled(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamWriteFeature;)Z */
    public static int isEnabled$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0).isEnabled$4(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/MapperFeature;)Z */
    public static int isEnabled$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/SerializationFeature;)Z */
    public static int isEnabled$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        iA1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(arg1);
        return iA1;
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }

    /** with(Lcom/fasterxml/jackson/core/Base64Variant;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$2(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$5(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/FormatSchema;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._verifySchemaType(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).with(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new(arg1, o0);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/JsonFactory;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = self;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$3(self, arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$6(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/PrettyPrinter;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).with$2(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new(arg1, o0);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/StreamWriteFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$7(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$6(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/core/io/CharacterEscapes;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$8(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).with$3(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new(arg1, o0);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$9(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/SerializationFeature;[Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$10(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/cfg/ContextAttributes;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$11(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$4(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Lcom/fasterxml/jackson/databind/ser/FilterProvider;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$12(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).getFilterProvider();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withFilters(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
                    return arg1;
            }
        }
    }

    /** with(Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$13(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).with$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Ljava/util/Locale;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$14(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$8(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** with(Ljava/util/TimeZone;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object with$15(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).with$10(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withAttribute(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withAttribute(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).withAttribute(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withAttributes(Ljava/util/Map;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withAttributes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).withAttributes(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withDefaultPrettyPrinter()Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withDefaultPrettyPrinter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).getDefaultPrettyPrinter();
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).with$2(o0);
        return o0;
    }

    /** withFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withFeatures(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withFeatures([Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withFeatures$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withFeatures$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withFeatures([Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withFeatures$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withFeatures$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withRootName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withRootName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withRootName(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withRootName(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withRootName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).withRootName(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withRootValueSeparator(Lcom/fasterxml/jackson/core/SerializableString;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withRootValueSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).withRootValueSeparator(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new(arg1, o0);
        return arg1;
    }

    /** withRootValueSeparator(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withRootValueSeparator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorSettings;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).withRootValueSeparator$2(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new(arg1, o0);
        return arg1;
    }

    /** withSchema(Lcom/fasterxml/jackson/core/FormatSchema;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withSchema(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).with$3(arg1);
        return arg1;
    }

    /** withType(Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withType(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).forType$2(arg1);
        return arg1;
    }

    /** withType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withType$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).forType(arg1);
        return arg1;
    }

    /** withType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withType$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).forType$3(arg1);
        return arg1;
    }

    /** withView(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withView(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object without(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).without$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object without$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).without$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/core/StreamWriteFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object without$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).without$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object without$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).without(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** without(Lcom/fasterxml/jackson/databind/SerializationFeature;[Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object without$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).without(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withoutAttribute(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withoutAttribute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).withoutAttribute(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.SerializationConfig.class);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/core/FormatFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withoutFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withoutFeatures(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withoutFeatures$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withoutFeatures$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withoutFeatures([Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withoutFeatures$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withoutFeatures$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, arg1);
        return arg1;
    }

    /** withoutRootName()Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object withoutRootName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
        o1 = api.com.fasterxml.jackson.databind.PropertyName.NO_NAME;
        o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).withRootName(o1);
        o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._new$2(self, o0);
        return o0;
    }

    /** writeValue(Lcom/fasterxml/jackson/core/JsonGenerator;Ljava/lang/Object;)V */
    public static void writeValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "g";
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
                    ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._configureGenerator(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.CLOSE_CLOSEABLE;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(o1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i0 = (arg2 instanceof api.java.io.Closeable ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.io.Closeable.class);
                case 3:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
                        o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider();
                        ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o1).serialize(arg1, arg2, o2);
                        arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
                        o1 = api.com.fasterxml.jackson.databind.SerializationFeature.FLUSH_AFTER_WRITE_VALUE;
                        iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg2).isEnabled(o1);
                        if (iA2 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    ((api.java.io.Closeable) o0).close();
                    block = 11; continue;
                case 8:
                    iA2 = 0;
                    arg2 = null;
                    api.com.fasterxml.jackson.databind.util.ClassUtil.closeOnFailAndThrowAsIOE(arg2, o0, arg1);
                    return;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._prefetch;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._serializerProvider();
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$Prefetch) o0).serialize(arg1, arg2, o1);
                    arg2 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._config;
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.FLUSH_AFTER_WRITE_VALUE;
                    iA2 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg2).isEnabled(o0);
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).flush();
                case 11:
                    return;
            }
        }
    }

    /** writeValue(Ljava/io/DataOutput;Ljava/lang/Object;)V */
    public static void writeValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._writeValueAndClose(arg1, arg2);
        return;
    }

    /** writeValue(Ljava/io/File;Ljava/lang/Object;)V */
    public static void writeValue$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator(arg1, o0);
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._writeValueAndClose(arg1, arg2);
        return;
    }

    /** writeValue(Ljava/io/OutputStream;Ljava/lang/Object;)V */
    public static void writeValue$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator$2(arg1, o0);
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._writeValueAndClose(arg1, arg2);
        return;
    }

    /** writeValue(Ljava/io/Writer;Ljava/lang/Object;)V */
    public static void writeValue$5(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator$2(arg1);
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._writeValueAndClose(arg1, arg2);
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
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1)._getBufferRecycler();
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).$init(o1);
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator$2(o0, o1);
                        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._writeValueAndClose(o1, arg1);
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
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._generatorFactory;
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1)._getBufferRecycler();
                    ((api.com.fasterxml.jackson.core.io.SegmentedStringWriter) o0).$init(o1);
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator$2(o0);
                        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._writeValueAndClose(o1, arg1);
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

    /** writeValues(Lcom/fasterxml/jackson/core/JsonGenerator;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "g";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._configureGenerator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i0, arg1, i0);
        return arg1;
    }

    /** writeValues(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValues$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator(arg1);
        i0 = 1;
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i1, arg1, i0);
        return arg1;
    }

    /** writeValues(Ljava/io/File;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValues$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator(arg1, o0);
        i0 = 1;
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i1, arg1, i0);
        return arg1;
    }

    /** writeValues(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValues$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator$2(arg1, o0);
        i0 = 1;
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i1, arg1, i0);
        return arg1;
    }

    /** writeValues(Ljava/io/Writer;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValues$5(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator$2(arg1);
        i0 = 1;
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i1, arg1, i0);
        return arg1;
    }

    /** writeValuesAsArray(Lcom/fasterxml/jackson/core/JsonGenerator;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValuesAsArray(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "gen";
        ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._assertNotNull(o0, arg1);
        i0 = 1;
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i0, arg1, i1);
        return arg1;
    }

    /** writeValuesAsArray(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValuesAsArray$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i0, arg1, i0);
        return arg1;
    }

    /** writeValuesAsArray(Ljava/io/File;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValuesAsArray$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator(arg1, o0);
        i0 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i0, arg1, i0);
        return arg1;
    }

    /** writeValuesAsArray(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValuesAsArray$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator$2(arg1, o0);
        i0 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i0, arg1, i0);
        return arg1;
    }

    /** writeValuesAsArray(Ljava/io/Writer;)Lcom/fasterxml/jackson/databind/SequenceWriter; */
    public static Object writeValuesAsArray$5(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self).createGenerator$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) self)._newSequenceWriter(i0, arg1, i0);
        return arg1;
    }
}
