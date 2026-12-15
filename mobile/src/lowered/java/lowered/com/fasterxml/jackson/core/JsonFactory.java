package lowered.com.fasterxml.jackson.core;

/** JsonFactory.java (com.fasterxml.jackson.core.JsonFactory) */
public final class JsonFactory {
    public static final int DEFAULT_FACTORY_FEATURE_FLAGS = 0;
    public static final int DEFAULT_GENERATOR_FEATURE_FLAGS = 0;
    public static final int DEFAULT_PARSER_FEATURE_FLAGS = 0;
    public static final char DEFAULT_QUOTE_CHAR = 34;
    /** Lcom/fasterxml/jackson/core/SerializableString; */
    public static Object DEFAULT_ROOT_VALUE_SEPARATOR;
    public static final String FORMAT_NAME_JSON = "JSON";
    public static final long serialVersionUID = 2L;
    /** Lcom/fasterxml/jackson/core/sym/ByteQuadsCanonicalizer; */
    public transient Object _byteSymbolCanonicalizer;
    /** Lcom/fasterxml/jackson/core/io/CharacterEscapes; */
    public Object _characterEscapes;
    public int _factoryFeatures;
    public int _generatorFeatures;
    /** Lcom/fasterxml/jackson/core/io/InputDecorator; */
    public Object _inputDecorator;
    public int _maximumNonEscapedChar;
    /** Lcom/fasterxml/jackson/core/ObjectCodec; */
    public Object _objectCodec;
    /** Lcom/fasterxml/jackson/core/io/OutputDecorator; */
    public Object _outputDecorator;
    public int _parserFeatures;
    public char _quoteChar;
    /** Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer; */
    public transient Object _rootCharSymbols;
    /** Lcom/fasterxml/jackson/core/SerializableString; */
    public Object _rootValueSeparator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.collectDefaults();
        api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_FACTORY_FEATURE_FLAGS = i0;
        i0 = api.com.fasterxml.jackson.core.JsonParser$Feature.collectDefaults();
        api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_PARSER_FEATURE_FLAGS = i0;
        i0 = api.com.fasterxml.jackson.core.JsonGenerator$Feature.collectDefaults();
        api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_GENERATOR_FEATURE_FLAGS = i0;
        o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonFactory) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonFactory;Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.core.TokenStreamFactory) self).$init();
        o0 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer.createRoot();
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootCharSymbols = o0;
        o0 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer.createRoot();
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._byteSymbolCanonicalizer = o0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_FACTORY_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = i0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_PARSER_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = i0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_GENERATOR_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = i0;
        o0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator = o0;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec = arg2;
        iA2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._factoryFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._parserFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = iA2;
        iA2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._generatorFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = iA2;
        arg2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._inputDecorator;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator = arg2;
        arg2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._outputDecorator;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._outputDecorator = arg2;
        arg2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._characterEscapes;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._characterEscapes = arg2;
        arg2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._rootValueSeparator;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator = arg2;
        iA2 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._maximumNonEscapedChar;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._maximumNonEscapedChar = iA2;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._quoteChar;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._quoteChar = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonFactoryBuilder;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.fasterxml.jackson.core.TokenStreamFactory) self).$init();
        o0 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer.createRoot();
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootCharSymbols = o0;
        o0 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer.createRoot();
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._byteSymbolCanonicalizer = o0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_FACTORY_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = i0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_PARSER_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = i0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_GENERATOR_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = i0;
        o0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec = o0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._factoryFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = i0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._streamReadFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = i0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._streamWriteFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = i0;
        o0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._inputDecorator;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator = o0;
        o0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._outputDecorator;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._outputDecorator = o0;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) arg1)._characterEscapes;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._characterEscapes = o0;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) arg1)._rootValueSeparator;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator = o0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) arg1)._maximumNonEscapedChar;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._maximumNonEscapedChar = i0;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) arg1)._quoteChar;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._quoteChar = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/ObjectCodec;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.fasterxml.jackson.core.TokenStreamFactory) self).$init();
        o0 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer.createRoot();
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootCharSymbols = o0;
        o0 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer.createRoot();
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._byteSymbolCanonicalizer = o0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_FACTORY_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = i0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_PARSER_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = i0;
        i0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_GENERATOR_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = i0;
        o0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator = o0;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec = arg1;
        iA1 = 34;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._quoteChar = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/TSFBuilder;Z)V */
    public static void initialize$5(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.fasterxml.jackson.core.TokenStreamFactory) self).$init();
        oA2 = api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer.createRoot();
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootCharSymbols = oA2;
        oA2 = api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer.createRoot();
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._byteSymbolCanonicalizer = oA2;
        arg2 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_FACTORY_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = arg2;
        arg2 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_PARSER_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = arg2;
        arg2 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_GENERATOR_FEATURE_FLAGS;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = arg2;
        oA2 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator = oA2;
        arg2 = 0;
        oA2 = null;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec = oA2;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._factoryFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = i0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._streamReadFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = i0;
        i0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._streamWriteFeatures;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = i0;
        o0 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._inputDecorator;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator = o0;
        arg1 = ((api.com.fasterxml.jackson.core.TSFBuilder) arg1)._outputDecorator;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._outputDecorator = arg1;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._characterEscapes = oA2;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator = oA2;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._maximumNonEscapedChar = iA1;
        iA1 = 34;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._quoteChar = iA1;
        return;
    }

    /** _isJSONFactory()Z */
    public static int _isJSONFactory(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self).getFormatName();
                    o1 = "JSON";
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** _requireJSONFactory(Ljava/lang/String;)V */
    public static void _requireJSONFactory(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._isJSONFactory();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).getFormatName();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    arg1 = api.java.lang.String.format(arg1, o1);
                    ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** builder()Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object builder() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonFactoryBuilder.$allocate();
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) o0).$init();
        return o0;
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
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).version();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ") does not override copy(); it has to";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _createContext(Ljava/lang/Object;Z)Lcom/fasterxml/jackson/core/io/IOContext; */
    public static Object _createContext(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.io.IOContext.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._getBufferRecycler();
        ((api.com.fasterxml.jackson.core.io.IOContext) o0).$init(o1, arg1, arg2);
        return o0;
    }

    /** _createGenerator(Ljava/io/Writer;Lcom/fasterxml/jackson/core/io/IOContext;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object _createGenerator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator.$allocate();
                    i2 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures;
                    o3 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec;
                    i5 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._quoteChar;
                    o0 = o6;
                    o1 = arg2;
                    o4 = arg1;
                    ((api.com.fasterxml.jackson.core.json.WriterBasedJsonGenerator) o0).$init(o1, i2, o3, o4, i5);
                    iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._maximumNonEscapedChar;
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) o6).setHighestNonEscapedChar(iA1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._characterEscapes;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) o6).setCharacterEscapes(arg1);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator;
                    arg2 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR;
                    if (arg1 == arg2) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) o6).setRootValueSeparator(arg1);
                case 6:
                    return o6;
            }
        }
    }

    /** _createNonBlockingContext(Ljava/lang/Object;)Lcom/fasterxml/jackson/core/io/IOContext; */
    public static Object _createNonBlockingContext(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.core.io.IOContext.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._getBufferRecycler();
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.core.io.IOContext) o0).$init(o1, arg1, i2);
        return o0;
    }

    /** _createParser(Ljava/io/DataInput;Lcom/fasterxml/jackson/core/io/IOContext;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object _createParser(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i7 = 0;
        o0 = "InputData source not (yet?) supported for this format (%s)";
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._requireJSONFactory(o0);
        i7 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.skipUTF8BOM(arg1);
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._byteSymbolCanonicalizer;
        i1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
        o6 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o0).makeChild(i1);
        o0 = api.com.fasterxml.jackson.core.json.UTF8DataInputJsonParser.$allocate();
        i3 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
        o5 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec;
        o1 = o0;
        o2 = arg2;
        o4 = arg1;
        ((api.com.fasterxml.jackson.core.json.UTF8DataInputJsonParser) o1).$init(o2, i3, o4, o5, o6, i7);
        return o0;
    }

    /** _createParser(Ljava/io/InputStream;Lcom/fasterxml/jackson/core/io/IOContext;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object _createParser$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i5 = 0;
        o0 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.$allocate();
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0).$init(arg2, arg1);
        i1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
        o2 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec;
        o3 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._byteSymbolCanonicalizer;
        o4 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootCharSymbols;
        i5 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
        arg1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0).constructParser(i1, o2, o3, o4, i5);
        return arg1;
    }

    /** _createParser(Ljava/io/Reader;Lcom/fasterxml/jackson/core/io/IOContext;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object _createParser$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0;
        o6 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.$allocate();
        i2 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
        o4 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootCharSymbols;
        i1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
        o5 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o0).makeChild(i1);
        o0 = o6;
        o1 = arg2;
        o3 = arg1;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o0).$init(o1, i2, o3, o4, o5);
        return o6;
    }

    /** _createParser([BIILcom/fasterxml/jackson/core/io/IOContext;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object _createParser$4(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i5 = 0;
        o0 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.$allocate();
        ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0).$init(arg4, arg1, arg2, arg3);
        i1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
        o2 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec;
        o3 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._byteSymbolCanonicalizer;
        o4 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootCharSymbols;
        i5 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
        arg1 = ((api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper) o0).constructParser(i1, o2, o3, o4, i5);
        return arg1;
    }

    /** _createParser([CIILcom/fasterxml/jackson/core/io/IOContext;Z)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object _createParser$5(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = self;
        o11 = api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser.$allocate();
        i3 = ((api.com.fasterxml.jackson.core.JsonFactory) o0)._parserFeatures;
        o5 = ((api.com.fasterxml.jackson.core.JsonFactory) o0)._objectCodec;
        o1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0)._rootCharSymbols;
        i2 = ((api.com.fasterxml.jackson.core.JsonFactory) o0)._factoryFeatures;
        o6 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer) o1).makeChild(i2);
        i9 = arg2 + arg3;
        i4 = 0;
        o4 = null;
        o1 = o11;
        o2 = arg4;
        o7 = arg1;
        i8 = arg2;
        i10 = arg5;
        ((api.com.fasterxml.jackson.core.json.ReaderBasedJsonParser) o1).$init(o2, i3, o4, o5, o6, o7, i8, i9, i10);
        return o11;
    }

    /** _createUTF8Generator(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/io/IOContext;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object _createUTF8Generator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.com.fasterxml.jackson.core.json.UTF8JsonGenerator.$allocate();
                    i2 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures;
                    o3 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec;
                    i5 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._quoteChar;
                    o0 = o6;
                    o1 = arg2;
                    o4 = arg1;
                    ((api.com.fasterxml.jackson.core.json.UTF8JsonGenerator) o0).$init(o1, i2, o3, o4, i5);
                    iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._maximumNonEscapedChar;
                    if (iA1 <= 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) o6).setHighestNonEscapedChar(iA1);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._characterEscapes;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) o6).setCharacterEscapes(arg1);
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator;
                    arg2 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR;
                    if (arg1 == arg2) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.json.JsonGeneratorImpl) o6).setRootValueSeparator(arg1);
                case 6:
                    return o6;
            }
        }
    }

    /** _createWriter(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/JsonEncoding;Lcom/fasterxml/jackson/core/io/IOContext;)Ljava/io/Writer; */
    public static Object _createWriter(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.core.io.UTF8Writer.$allocate();
                    ((api.com.fasterxml.jackson.core.io.UTF8Writer) arg2).$init(arg3, arg1);
                    return arg2;
                case 2:
                    arg3 = api.java.io.OutputStreamWriter.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.core.JsonEncoding) arg2).getJavaName();
                    ((api.java.io.OutputStreamWriter) arg3).$init(arg1, arg2);
                    return arg3;
            }
        }
    }

    /** _decorate(Ljava/io/DataInput;Lcom/fasterxml/jackson/core/io/IOContext;)Ljava/io/DataInput; */
    public static Object _decorate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.io.InputDecorator) o0).decorate(arg2, arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** _decorate(Ljava/io/InputStream;Lcom/fasterxml/jackson/core/io/IOContext;)Ljava/io/InputStream; */
    public static Object _decorate$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.io.InputDecorator) o0).decorate$2(arg2, arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** _decorate(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/io/IOContext;)Ljava/io/OutputStream; */
    public static Object _decorate$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._outputDecorator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.io.OutputDecorator) o0).decorate(arg2, arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** _decorate(Ljava/io/Reader;Lcom/fasterxml/jackson/core/io/IOContext;)Ljava/io/Reader; */
    public static Object _decorate$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.io.InputDecorator) o0).decorate$3(arg2, arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** _decorate(Ljava/io/Writer;Lcom/fasterxml/jackson/core/io/IOContext;)Ljava/io/Writer; */
    public static Object _decorate$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._outputDecorator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.core.io.OutputDecorator) o0).decorate$2(arg2, arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    return arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** _getBufferRecycler()Lcom/fasterxml/jackson/core/util/BufferRecycler; */
    public static Object _getBufferRecycler(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonFactory$Feature.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING;
                    i1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) o0).enabledIn(i1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.util.BufferRecyclers.getBufferRecycler();
                    return o0;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.BufferRecycler.$allocate();
                    ((api.com.fasterxml.jackson.core.util.BufferRecycler) o0).$init();
                    return o0;
            }
        }
    }

    /** canHandleBinaryNatively()Z */
    public static int canHandleBinaryNatively(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canParseAsync()Z */
    public static int canParseAsync(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._isJSONFactory();
        return i0;
    }

    /** canUseCharArrays()Z */
    public static int canUseCharArrays(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** canUseSchema(Lcom/fasterxml/jackson/core/FormatSchema;)Z */
    public static int canUseSchema(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).getFormatName();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.FormatSchema) arg1).getSchemaType();
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonFactory$Feature;Z)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object configure(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).enable(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).disable(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;Z)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object configure$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).enable$2(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).disable$2(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonParser$Feature;Z)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object configure$3(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).enable$3(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).disable$3(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** copy()Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.core.JsonFactory.class;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._checkInvalidCopy(o0);
        o0 = api.com.fasterxml.jackson.core.JsonFactory.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.core.JsonFactory) o0).$init(self, o1);
        return o0;
    }

    /** createGenerator(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.com.fasterxml.jackson.core.TokenStreamFactory) self)._createDataOutputWrapper(arg1);
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createGenerator(arg1, o0);
        return arg1;
    }

    /** createGenerator(Ljava/io/DataOutput;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.TokenStreamFactory) self)._createDataOutputWrapper(arg1);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createGenerator(arg1, arg2);
        return arg1;
    }

    /** createGenerator(Ljava/io/File;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) o0).$init(arg1);
                    arg1 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o0, arg1);
                    i0 = 1;
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
                    ((api.com.fasterxml.jackson.core.io.IOContext) o0).setEncoding(arg2);
                    o1 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
                    if (arg2 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createUTF8Generator(arg1, o0);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createWriter(arg1, arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate$2(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createGenerator(arg1, o0);
                    return arg1;
            }
        }
    }

    /** createGenerator(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createGenerator(arg1, o0);
        return arg1;
    }

    /** createGenerator(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
                    ((api.com.fasterxml.jackson.core.io.IOContext) o0).setEncoding(arg2);
                    o1 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
                    if (arg2 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createUTF8Generator(arg1, o0);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createWriter(arg1, arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate$2(arg1, o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createGenerator(arg1, o0);
                    return arg1;
            }
        }
    }

    /** createGenerator(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createGenerator$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate$2(arg1, o0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createGenerator(arg1, o0);
        return arg1;
    }

    /** createJsonGenerator(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createJsonGenerator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonEncoding.UTF8;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createGenerator(arg1, o0);
        return arg1;
    }

    /** createJsonGenerator(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createJsonGenerator$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createGenerator(arg1, arg2);
        return arg1;
    }

    /** createJsonGenerator(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public static Object createJsonGenerator$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createGenerator(arg1);
        return arg1;
    }

    /** createJsonParser(Ljava/io/File;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createJsonParser(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser(arg1);
        return arg1;
    }

    /** createJsonParser(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createJsonParser$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser$2(arg1);
        return arg1;
    }

    /** createJsonParser(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createJsonParser$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser$3(arg1);
        return arg1;
    }

    /** createJsonParser(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createJsonParser$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser$4(arg1);
        return arg1;
    }

    /** createJsonParser(Ljava/net/URL;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createJsonParser$5(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser$5(arg1);
        return arg1;
    }

    /** createJsonParser([B)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createJsonParser$6(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser$6(arg1);
        return arg1;
    }

    /** createJsonParser([BII)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createJsonParser$7(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser(arg1, arg2, arg3);
        return arg1;
    }

    /** createNonBlockingByteArrayParser()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createNonBlockingByteArrayParser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = "Non-blocking source not (yet?) supported for this format (%s)";
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._requireJSONFactory(o0);
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createNonBlockingContext(o0);
        o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._byteSymbolCanonicalizer;
        i2 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
        o1 = ((api.com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer) o1).makeChild(i2);
        o2 = api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser.$allocate();
        i3 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
        ((api.com.fasterxml.jackson.core.json.async.NonBlockingJsonParser) o2).$init(o0, i3, o1);
        return o2;
    }

    /** createParser(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate$3(arg1, o0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser(arg1, o0);
        return arg1;
    }

    /** createParser(Ljava/io/File;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
        o1 = api.java.io.FileInputStream.$allocate();
        ((api.java.io.FileInputStream) o1).$init(arg1);
        arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o1, arg1);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate$4(arg1, o0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser$2(arg1, o0);
        return arg1;
    }

    /** createParser(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate$4(arg1, o0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser$2(arg1, o0);
        return arg1;
    }

    /** createParser(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate$5(arg1, o0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser$3(arg1, o0);
        return arg1;
    }

    /** createParser(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i3 = ((api.java.lang.String) arg1).length();
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    i0 = 32768;
                    if (i3 > i0) { block = 5; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self).canUseCharArrays();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 1;
                    o4 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
                    o1 = ((api.com.fasterxml.jackson.core.io.IOContext) o4).allocTokenBuffer(i3);
                    i0 = 0;
                    o0 = null;
                    ((api.java.lang.String) arg1).getChars(i0, i3, o1, i0);
                    i2 = 0;
                    o2 = null;
                    i5 = 1;
                    o0 = self;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o0)._createParser(o1, i2, i3, o4, i5);
                    return arg1;
                case 5:
                    o0 = api.java.io.StringReader.$allocate();
                    ((api.java.io.StringReader) o0).$init(arg1);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser$3(o0);
                    return arg1;
            }
        }
    }

    /** createParser(Ljava/net/URL;)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
        arg1 = ((api.com.fasterxml.jackson.core.TokenStreamFactory) self)._optimizedStreamFromURL(arg1);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._decorate$4(arg1, o0);
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser$2(arg1, o0);
        return arg1;
    }

    /** createParser([B)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    o1 = ((api.com.fasterxml.jackson.core.io.InputDecorator) o1).decorate(o0, arg1, i2, i3);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser$2(o1, o0);
                    return arg1;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser(arg1, i2, i1, o0);
                    return arg1;
            }
        }
    }

    /** createParser([BII)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$8(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.core.io.InputDecorator) o1).decorate(o0, arg1, arg2, arg3);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser$2(o1, o0);
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createParser(arg1, arg2, arg3, o0);
                    return arg1;
            }
        }
    }

    /** createParser([C)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$9(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser$2(arg1, i1, i0);
        return arg1;
    }

    /** createParser([CII)Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object createParser$10(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.io.CharArrayReader.$allocate();
                    ((api.java.io.CharArrayReader) o0).$init(arg1, arg2, arg3);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).createParser$3(o0);
                    return arg1;
                case 2:
                    i0 = 1;
                    o5 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._createContext(arg1, i0);
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1)._createParser(o2, i3, i4, o5, i6);
                    return arg1;
            }
        }
    }

    /** disable(Lcom/fasterxml/jackson/core/JsonFactory$Feature;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) arg1).getMask();
        iA1 = ~iA1;
        iA1 = iA1 & i0;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = iA1;
        return self;
    }

    /** disable(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object disable$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
        iA1 = ~iA1;
        iA1 = iA1 & i0;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = iA1;
        return self;
    }

    /** disable(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object disable$3(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
        iA1 = ~iA1;
        iA1 = iA1 & i0;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = iA1;
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/core/JsonFactory$Feature;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) arg1).getMask();
        iA1 = iA1 | i0;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures = iA1;
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object enable$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
        iA1 = iA1 | i0;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures = iA1;
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object enable$3(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
        iA1 = iA1 | i0;
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures = iA1;
        return self;
    }

    /** getCharacterEscapes()Lcom/fasterxml/jackson/core/io/CharacterEscapes; */
    public static Object getCharacterEscapes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._characterEscapes;
        return o0;
    }

    /** getCodec()Lcom/fasterxml/jackson/core/ObjectCodec; */
    public static Object getCodec(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec;
        return o0;
    }

    /** getFormatGeneratorFeatures()I */
    public static int getFormatGeneratorFeatures(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getFormatName()Ljava/lang/String; */
    public static Object getFormatName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = api.com.fasterxml.jackson.core.JsonFactory.class;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = "JSON";
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getFormatParserFeatures()I */
    public static int getFormatParserFeatures(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getFormatReadFeatureType()Ljava/lang/Class; */
    public static Object getFormatReadFeatureType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getFormatWriteFeatureType()Ljava/lang/Class; */
    public static Object getFormatWriteFeatureType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getGeneratorFeatures()I */
    public static int getGeneratorFeatures(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures;
        return i0;
    }

    /** getInputDecorator()Lcom/fasterxml/jackson/core/io/InputDecorator; */
    public static Object getInputDecorator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator;
        return o0;
    }

    /** getOutputDecorator()Lcom/fasterxml/jackson/core/io/OutputDecorator; */
    public static Object getOutputDecorator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._outputDecorator;
        return o0;
    }

    /** getParserFeatures()I */
    public static int getParserFeatures(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
        return i0;
    }

    /** getRootValueSeparator()Ljava/lang/String; */
    public static Object getRootValueSeparator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.SerializableString) o0).getValue();
                case 3:
                    return o0;
            }
        }
    }

    /** hasFormat(Lcom/fasterxml/jackson/core/format/InputAccessor;)Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object hasFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = api.com.fasterxml.jackson.core.JsonFactory.class;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactory) self).hasJSONFormat(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** hasJSONFormat(Lcom/fasterxml/jackson/core/format/InputAccessor;)Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public static Object hasJSONFormat(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper.hasJSONFormat(arg1);
        return arg1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonFactory$Feature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._factoryFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonFactory$Feature) arg1).getMask();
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

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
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

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Z */
    public static int isEnabled$3(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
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

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamReadFeature;)Z */
    public static int isEnabled$4(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._parserFeatures;
                    arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser$Feature) arg1).getMask();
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

    /** isEnabled(Lcom/fasterxml/jackson/core/StreamWriteFeature;)Z */
    public static int isEnabled$5(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._generatorFeatures;
                    arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator$Feature) arg1).getMask();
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

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.JsonFactory.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec;
        ((api.com.fasterxml.jackson.core.JsonFactory) o0).$init(self, o1);
        return o0;
    }

    /** rebuild()Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object rebuild(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Factory implementation for format (%s) MUST override `rebuild()` method";
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._requireJSONFactory(o0);
        o0 = api.com.fasterxml.jackson.core.JsonFactoryBuilder.$allocate();
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) o0).$init(self);
        return o0;
    }

    /** requiresCustomCodec()Z */
    public static int requiresCustomCodec(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** requiresPropertyOrdering()Z */
    public static int requiresPropertyOrdering(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** setCharacterEscapes(Lcom/fasterxml/jackson/core/io/CharacterEscapes;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object setCharacterEscapes(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._characterEscapes = arg1;
        return self;
    }

    /** setCodec(Lcom/fasterxml/jackson/core/ObjectCodec;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object setCodec(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._objectCodec = arg1;
        return self;
    }

    /** setInputDecorator(Lcom/fasterxml/jackson/core/io/InputDecorator;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object setInputDecorator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._inputDecorator = arg1;
        return self;
    }

    /** setOutputDecorator(Lcom/fasterxml/jackson/core/io/OutputDecorator;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object setOutputDecorator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonFactory) self)._outputDecorator = arg1;
        return self;
    }

    /** setRootValueSeparator(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object setRootValueSeparator(Object self, Object arg1) throws Throwable {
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
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonFactory) self)._rootValueSeparator = arg1;
                    return self;
            }
        }
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.json.PackageVersion.VERSION;
        return o0;
    }
}
