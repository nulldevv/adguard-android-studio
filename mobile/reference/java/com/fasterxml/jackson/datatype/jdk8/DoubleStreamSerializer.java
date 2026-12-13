package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.function.DoubleConsumer;
import java.util.stream.DoubleStream;

/* JADX INFO: loaded from: classes3.dex */
public class DoubleStreamSerializer extends StdSerializer<DoubleStream> {
    public static final DoubleStreamSerializer INSTANCE = new DoubleStreamSerializer();
    private static final long serialVersionUID = 1;

    private DoubleStreamSerializer() {
        super(DoubleStream.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$0(JsonGenerator jsonGenerator, double d10) {
        try {
            jsonGenerator.writeNumber(d10);
        } catch (IOException e10) {
            throw new WrappedIOException(e10);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public void serialize(DoubleStream doubleStream, final JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        try {
            try {
                jsonGenerator.writeStartArray();
                doubleStream.forEachOrdered(new DoubleConsumer() { // from class: com.fasterxml.jackson.datatype.jdk8.a
                    @Override // java.util.function.DoubleConsumer
                    public final void accept(double d10) {
                        DoubleStreamSerializer.lambda$serialize$0(jsonGenerator, d10);
                    }
                });
                jsonGenerator.writeEndArray();
                doubleStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (doubleStream != null) {
                        try {
                            doubleStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } catch (WrappedIOException e10) {
            throw e10.getCause();
        }
    }
}
