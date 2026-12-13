package com.fasterxml.jackson.datatype.jsr310.deser.key;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.SignStyle;
import java.time.temporal.ChronoField;

/* JADX INFO: loaded from: classes3.dex */
public class YearMonthKeyDeserializer extends Jsr310KeyDeserializer {
    public static final YearMonthKeyDeserializer INSTANCE = new YearMonthKeyDeserializer();
    private static final DateTimeFormatter FORMATTER = new DateTimeFormatterBuilder().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral(CoreConstants.DASH_CHAR).appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer
    public YearMonth deserialize(String str, DeserializationContext deserializationContext) {
        try {
            return YearMonth.parse(str, FORMATTER);
        } catch (DateTimeException e10) {
            return (YearMonth) _handleDateTimeException(deserializationContext, YearMonth.class, e10, str);
        }
    }
}
