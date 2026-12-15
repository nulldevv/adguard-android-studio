package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.ZoneOffset;

public class ZoneOffsetKeyDeserializer extends Jsr310KeyDeserializer {
    public static final ZoneOffsetKeyDeserializer INSTANCE = new ZoneOffsetKeyDeserializer();

    private ZoneOffsetKeyDeserializer() {
    }

    public ZoneOffset deserialize(String text, DeserializationContext deserializationContext) {
        try {
            return ZoneOffset.of(text);
        } catch (DateTimeException dateTimeException) {
            return (ZoneOffset)this._handleDateTimeException(deserializationContext, ZoneOffset.class, dateTimeException, text);
        }
    }
}
