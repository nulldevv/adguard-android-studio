package com.fasterxml.jackson.datatype.jsr310.deser.key;

import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.SignStyle;
import java.time.temporal.ChronoField;

public class YearMonthKeyDeserializer extends Jsr310KeyDeserializer {
    private static final DateTimeFormatter FORMATTER = new DateTimeFormatterBuilder()
        .appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD)
        .appendLiteral('-')
        .appendValue(ChronoField.MONTH_OF_YEAR, 2)
        .toFormatter();
    public static final YearMonthKeyDeserializer INSTANCE = new YearMonthKeyDeserializer();

    public YearMonth deserialize(String text, DeserializationContext deserializationContext) {
        try {
            return YearMonth.parse(text, FORMATTER);
        } catch (DateTimeException dateTimeException) {
            return (YearMonth)this._handleDateTimeException(deserializationContext, YearMonth.class, dateTimeException, text);
        }
    }
}
