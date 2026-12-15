package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.MonthDay;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;

public class MonthDayKeyDeserializer extends Jsr310KeyDeserializer {
    public static final MonthDayKeyDeserializer INSTANCE = new MonthDayKeyDeserializer();
    private static final DateTimeFormatter PARSER = new DateTimeFormatterBuilder()
        .appendLiteral("--")
        .appendValue(ChronoField.MONTH_OF_YEAR, 2)
        .appendLiteral('-')
        .appendValue(ChronoField.DAY_OF_MONTH, 2)
        .toFormatter();

    private MonthDayKeyDeserializer() {
    }

    public MonthDay deserialize(String text, DeserializationContext deserializationContext) {
        try {
            return MonthDay.parse(text, PARSER);
        } catch (DateTimeException dateTimeException) {
            return (MonthDay)this._handleDateTimeException(deserializationContext, MonthDay.class, dateTimeException, text);
        }
    }
}
