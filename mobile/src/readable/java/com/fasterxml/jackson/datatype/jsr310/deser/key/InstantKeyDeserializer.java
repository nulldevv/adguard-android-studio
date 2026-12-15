package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

public class InstantKeyDeserializer extends Jsr310KeyDeserializer {
    public static final InstantKeyDeserializer INSTANCE = new InstantKeyDeserializer();

    private InstantKeyDeserializer() {
    }

    public Instant deserialize(String text, DeserializationContext deserializationContext) {
        try {
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_INSTANT;
            a value = new a();
            return (Instant)dateTimeFormatter.parse(text, value);
        } catch (DateTimeException dateTimeException) {
            return (Instant)this._handleDateTimeException(deserializationContext, Instant.class, dateTimeException, text);
        }
    }
}
