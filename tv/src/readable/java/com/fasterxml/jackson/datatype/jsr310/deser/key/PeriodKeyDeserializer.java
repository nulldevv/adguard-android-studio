package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.Period;

public class PeriodKeyDeserializer extends Jsr310KeyDeserializer {
    public static final PeriodKeyDeserializer INSTANCE = new PeriodKeyDeserializer();

    private PeriodKeyDeserializer() {
    }

    public Period deserialize(String text, DeserializationContext deserializationContext) {
        try {
            return Period.parse(text);
        } catch (DateTimeException dateTimeException) {
            return (Period)this._handleDateTimeException(deserializationContext, Period.class, dateTimeException, text);
        }
    }
}
