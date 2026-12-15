package com.fasterxml.jackson.datatype.jsr310.ser;

import com.fasterxml.jackson.annotation.JsonFormat$Shape;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class OffsetDateTimeSerializer extends InstantSerializerBase {
    public static final OffsetDateTimeSerializer INSTANCE = new OffsetDateTimeSerializer();
    private static final long serialVersionUID = 1L;

    public OffsetDateTimeSerializer() {
        super(OffsetDateTime.class, new d(), new e(), new f(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    public OffsetDateTimeSerializer(OffsetDateTimeSerializer offsetDateTimeSerializer, Boolean value, Boolean value2, DateTimeFormatter dateTimeFormatter) {
        super(offsetDateTimeSerializer, value, value2, dateTimeFormatter);
    }

    public OffsetDateTimeSerializer(OffsetDateTimeSerializer offsetDateTimeSerializer, Boolean value, DateTimeFormatter dateTimeFormatter) {
        this(offsetDateTimeSerializer, value, null, dateTimeFormatter);
    }

    public static long a(OffsetDateTime offsetDateTime) {
        return lambda$new$0(offsetDateTime);
    }

    private static long lambda$new$0(OffsetDateTime offsetDateTime) {
        return offsetDateTime.toInstant().toEpochMilli();
    }

    public JSR310FormattedSerializerBase withFeatures(Boolean value, Boolean value2) {
        return new OffsetDateTimeSerializer(this, super._useTimestamp, value2, super._formatter);
    }

    public JSR310FormattedSerializerBase withFormat(Boolean value, DateTimeFormatter dateTimeFormatter, JsonFormat$Shape shape) {
        return new OffsetDateTimeSerializer(this, value, dateTimeFormatter);
    }
}
