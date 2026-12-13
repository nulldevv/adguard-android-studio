package com.fasterxml.jackson.datatype.jsr310.deser.key;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.databind.DeserializationContext;
import java.time.DateTimeException;
import java.time.MonthDay;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;

/* JADX INFO: loaded from: classes3.dex */
public class MonthDayKeyDeserializer extends Jsr310KeyDeserializer {
    public static final MonthDayKeyDeserializer INSTANCE = new MonthDayKeyDeserializer();
    private static final DateTimeFormatter PARSER = new DateTimeFormatterBuilder().appendLiteral("--").appendValue(ChronoField.MONTH_OF_YEAR, 2).appendLiteral(CoreConstants.DASH_CHAR).appendValue(ChronoField.DAY_OF_MONTH, 2).toFormatter();

    private MonthDayKeyDeserializer() {
    }

    @Override // com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer
    public MonthDay deserialize(String str, DeserializationContext deserializationContext) {
        try {
            return MonthDay.parse(str, PARSER);
        } catch (DateTimeException e10) {
            return (MonthDay) _handleDateTimeException(deserializationContext, MonthDay.class, e10, str);
        }
    }
}
