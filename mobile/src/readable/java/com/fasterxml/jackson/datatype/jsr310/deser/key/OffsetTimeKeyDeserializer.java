package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.OffsetTime;
import java.time.format.DateTimeFormatter;

public class OffsetTimeKeyDeserializer extends Jsr310KeyDeserializer {
    public static final OffsetTimeKeyDeserializer INSTANCE = new OffsetTimeKeyDeserializer();

    private OffsetTimeKeyDeserializer() {
    }

    public OffsetTime deserialize(String text, DeserializationContext deserializationContext) {
        try {
            return OffsetTime.parse(text, DateTimeFormatter.ISO_OFFSET_TIME);
        } catch (DateTimeException dateTimeException) {
            return (OffsetTime)this._handleDateTimeException(deserializationContext, OffsetTime.class, dateTimeException, text);
        }
    }
}
