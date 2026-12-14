package lowered.com.fasterxml.jackson.core;

/** com.fasterxml.jackson.core.TokenStreamFactory */
public abstract class TokenStreamFactory {
    public static final long serialVersionUID = 2L;

    /** canHandleBinaryNatively()Z */
    public abstract boolean canHandleBinaryNatively();

    /** canParseAsync()Z */
    public abstract boolean canParseAsync();

    /** canUseSchema(Lcom/fasterxml/jackson/core/FormatSchema;)Z */
    public abstract boolean canUseSchema(Object arg1);

    /** createGenerator(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object createGenerator(Object arg1);

    /** createGenerator(Ljava/io/DataOutput;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object createGenerator$(Object arg1, Object arg2);

    /** createGenerator(Ljava/io/File;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object createGenerator$$(Object arg1, Object arg2);

    /** createGenerator(Ljava/io/OutputStream;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object createGenerator$$$(Object arg1);

    /** createGenerator(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/JsonEncoding;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object createGenerator$$$$(Object arg1, Object arg2);

    /** createGenerator(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/JsonGenerator; */
    public abstract Object createGenerator$$$$$(Object arg1);

    /** createNonBlockingByteArrayParser()Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createNonBlockingByteArrayParser();

    /** createParser(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser(Object arg1);

    /** createParser(Ljava/io/File;)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$(Object arg1);

    /** createParser(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$$(Object arg1);

    /** createParser(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$$$(Object arg1);

    /** createParser(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$$$$(String arg1);

    /** createParser(Ljava/net/URL;)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$$$$$(Object arg1);

    /** createParser([B)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$$$$$$(byte[] arg1);

    /** createParser([BII)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$$$$$$$(byte[] arg1, int arg2, int arg3);

    /** createParser([C)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$$$$$$$$(char[] arg1);

    /** createParser([CII)Lcom/fasterxml/jackson/core/JsonParser; */
    public abstract Object createParser$$$$$$$$$(char[] arg1, int arg2, int arg3);

    /** getFormatGeneratorFeatures()I */
    public abstract int getFormatGeneratorFeatures();

    /** getFormatName()Ljava/lang/String; */
    public abstract String getFormatName();

    /** getFormatParserFeatures()I */
    public abstract int getFormatParserFeatures();

    /** getFormatReadFeatureType()Ljava/lang/Class; */
    public abstract Object getFormatReadFeatureType();

    /** getFormatWriteFeatureType()Ljava/lang/Class; */
    public abstract Object getFormatWriteFeatureType();

    /** getGeneratorFeatures()I */
    public abstract int getGeneratorFeatures();

    /** getParserFeatures()I */
    public abstract int getParserFeatures();

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Z */
    public abstract boolean isEnabled(Object arg1);

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Z */
    public abstract boolean isEnabled$(Object arg1);

    /** requiresPropertyOrdering()Z */
    public abstract boolean requiresPropertyOrdering();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _createDataOutputWrapper(Ljava/io/DataOutput;)Ljava/io/OutputStream; */
    public static Object _createDataOutputWrapper(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.DataOutputAsStream.$allocate();
        ((api.com.fasterxml.jackson.core.io.DataOutputAsStream) o0).$init(arg1);
        return o0;
    }

    /** _optimizedStreamFromURL(Ljava/net/URL;)Ljava/io/InputStream; */
    public static Object _optimizedStreamFromURL(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.net.URL) arg1).getProtocol();
                    o1 = "file";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.java.net.URL) arg1).getHost();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.lang.String) o0).length();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.net.URL) arg1).getPath();
                    i1 = 37;
                    i0 = ((api.java.lang.String) o0).indexOf(i1);
                    if (i0 >= 0) { block = 5; continue; }
                case 4:
                    o0 = api.java.io.FileInputStream.$allocate();
                    arg1 = ((api.java.net.URL) arg1).getPath();
                    ((api.java.io.FileInputStream) o0).$init$2(arg1);
                    arg1 = api.io.sentry.instrumentation.file.h$b.c(o0, arg1);
                    return arg1;
                case 5:
                    arg1 = ((api.java.net.URL) arg1).openStream();
                    return arg1;
            }
        }
    }
}
