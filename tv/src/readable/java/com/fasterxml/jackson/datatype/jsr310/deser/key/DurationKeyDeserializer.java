package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.Duration;

public class DurationKeyDeserializer extends Jsr310KeyDeserializer {
    public static final DurationKeyDeserializer INSTANCE = new DurationKeyDeserializer();

    private DurationKeyDeserializer() {
    }

    public Duration deserialize(String text, DeserializationContext deserializationContext) {
        try {
            return Duration.parse(text);
        } catch (DateTimeException dateTimeException) {
            return (Duration)this._handleDateTimeException(deserializationContext, Duration.class, dateTimeException, text);
        }
    }
}
