package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.Year;

public class YearKeyDeserializer extends Jsr310KeyDeserializer {
    public static final YearKeyDeserializer INSTANCE = new YearKeyDeserializer();

    public Year deserialize(String text, DeserializationContext deserializationContext) {
        try {
            return Year.of(Integer.parseInt(text));
        } catch (NumberFormatException numberFormatException) {
            return (Year)this._handleDateTimeException(deserializationContext, Year.class, new DateTimeException("Number format exception", numberFormatException), text);
        } catch (DateTimeException dateTimeException) {
            return (Year)this._handleDateTimeException(deserializationContext, Year.class, dateTimeException, text);
        }
    }
}
