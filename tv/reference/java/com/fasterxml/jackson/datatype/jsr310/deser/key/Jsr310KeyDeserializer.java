package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.KeyDeserializer;
import java.io.IOException;
import java.time.DateTimeException;

/* JADX INFO: loaded from: classes2.dex */
abstract class Jsr310KeyDeserializer extends KeyDeserializer {
    public <T> T _handleDateTimeException(DeserializationContext deserializationContext, Class<?> cls, DateTimeException dateTimeException, String str) throws JsonMappingException {
        try {
            return (T) deserializationContext.handleWeirdKey(cls, str, "Failed to deserialize %s: (%s) %s", cls.getName(), dateTimeException.getClass().getName(), dateTimeException.getMessage());
        } catch (JsonMappingException e9) {
            e9.initCause(dateTimeException);
            throw e9;
        } catch (IOException e10) {
            if (e10.getCause() == null) {
                e10.initCause(dateTimeException);
            }
            throw JsonMappingException.fromUnexpectedIOE(e10);
        }
    }

    public abstract Object deserialize(String str, DeserializationContext deserializationContext);

    @Override // com.fasterxml.jackson.databind.KeyDeserializer
    public final Object deserializeKey(String str, DeserializationContext deserializationContext) {
        if ("".equals(str)) {
            return null;
        }
        return deserialize(str, deserializationContext);
    }
}
