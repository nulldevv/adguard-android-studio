package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.JsonGenerator$Feature;
import com.fasterxml.jackson.core.io.DataOutputAsStream;
import io.sentry.instrumentation.file.h$b;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.net.URL;

public abstract class TokenStreamFactory implements Versioned, Serializable {
    private static final long serialVersionUID = 2L;

    public OutputStream _createDataOutputWrapper(DataOutput dataOutput) {
        return new DataOutputAsStream(dataOutput);
    }

    public InputStream _optimizedStreamFromURL(URL uRL) throws java.io.FileNotFoundException, java.io.IOException {
        if ("file".equals(uRL.getProtocol())) {
            String host = uRL.getHost();
            if ((host == null || host.length() == 0) && uRL.getPath().indexOf(37) < 0) {
                String path = uRL.getPath();
                return h$b.c(new FileInputStream(path), path);
            }
        }

        return uRL.openStream();
    }

    public abstract boolean canHandleBinaryNatively();

    public abstract boolean canParseAsync();

    public abstract boolean canUseSchema(FormatSchema formatSchema);

    public abstract JsonGenerator createGenerator(DataOutput dataOutput);

    public abstract JsonGenerator createGenerator(DataOutput dataOutput, JsonEncoding jsonEncoding);

    public abstract JsonGenerator createGenerator(File file, JsonEncoding jsonEncoding);

    public abstract JsonGenerator createGenerator(OutputStream outputStream);

    public abstract JsonGenerator createGenerator(OutputStream outputStream, JsonEncoding jsonEncoding);

    public abstract JsonGenerator createGenerator(Writer writer);

    public abstract JsonParser createNonBlockingByteArrayParser();

    public abstract JsonParser createParser(DataInput dataInput);

    public abstract JsonParser createParser(File file);

    public abstract JsonParser createParser(InputStream inputStream);

    public abstract JsonParser createParser(Reader reader);

    public abstract JsonParser createParser(String text);

    public abstract JsonParser createParser(URL uRL);

    public abstract JsonParser createParser(byte[] bytes);

    public abstract JsonParser createParser(byte[] bytes, int number, int number2);

    public abstract JsonParser createParser(char[] characters);

    public abstract JsonParser createParser(char[] characters, int number, int number2);

    public abstract int getFormatGeneratorFeatures();

    public abstract String getFormatName();

    public abstract int getFormatParserFeatures();

    public abstract Class getFormatReadFeatureType();

    public abstract Class getFormatWriteFeatureType();

    public abstract int getGeneratorFeatures();

    public abstract int getParserFeatures();

    public abstract boolean isEnabled(JsonGenerator$Feature feature);

    public abstract boolean isEnabled(com.fasterxml.jackson.core.JsonParser$Feature feature);

    public abstract boolean requiresPropertyOrdering();
}
