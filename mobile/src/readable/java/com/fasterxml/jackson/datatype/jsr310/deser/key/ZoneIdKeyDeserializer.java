package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.ZoneId;

public class ZoneIdKeyDeserializer extends Jsr310KeyDeserializer {
    public static final ZoneIdKeyDeserializer INSTANCE = new ZoneIdKeyDeserializer();

    private ZoneIdKeyDeserializer() {
    }

    public Object deserialize(String text, DeserializationContext deserializationContext) {
        try {
            return ZoneId.of(text);
        } catch (DateTimeException dateTimeException) {
            return this._handleDateTimeException(deserializationContext, ZoneId.class, dateTimeException, text);
        }
    }
}
