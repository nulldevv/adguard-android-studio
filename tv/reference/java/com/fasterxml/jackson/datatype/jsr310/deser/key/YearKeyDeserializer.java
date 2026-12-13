package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.Year;

/* JADX INFO: loaded from: classes2.dex */
public class YearKeyDeserializer extends Jsr310KeyDeserializer {
    public static final YearKeyDeserializer INSTANCE = new YearKeyDeserializer();

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer
    public Year deserialize(String str, DeserializationContext deserializationContext) {
        try {
            return Year.of(Integer.parseInt(str));
        } catch (NumberFormatException e9) {
            return (Year) _handleDateTimeException(deserializationContext, Year.class, new DateTimeException("Number format exception", e9), str);
        } catch (DateTimeException e10) {
            return (Year) _handleDateTimeException(deserializationContext, Year.class, e10, str);
        }
    }
}
