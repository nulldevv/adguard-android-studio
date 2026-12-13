package com.fasterxml.jackson.datatype.jdk8;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.function.LongConsumer;
import java.util.stream.LongStream;

/* JADX INFO: loaded from: classes3.dex */
public class LongStreamSerializer extends StdSerializer<LongStream> {
    public static final LongStreamSerializer INSTANCE = new LongStreamSerializer();
    private static final long serialVersionUID = 1;

    private LongStreamSerializer() {
        super(LongStream.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$serialize$0(JsonGenerator jsonGenerator, long j10) {
        try {
            jsonGenerator.writeNumber(j10);
        } catch (IOException e10) {
            throw new WrappedIOException(e10);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public void serialize(LongStream longStream, final JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        try {
            try {
                jsonGenerator.writeStartArray();
                longStream.forEachOrdered(new LongConsumer() { // from class: com.fasterxml.jackson.datatype.jdk8.c
                    @Override // java.util.function.LongConsumer
                    public final void accept(long j10) {
                        LongStreamSerializer.lambda$serialize$0(jsonGenerator, j10);
                    }
                });
                jsonGenerator.writeEndArray();
                longStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (longStream != null) {
                        try {
                            longStream.close();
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
