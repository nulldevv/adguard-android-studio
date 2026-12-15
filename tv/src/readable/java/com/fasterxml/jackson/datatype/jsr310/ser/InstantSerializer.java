package com.fasterxml.jackson.datatype.jsr310.ser;

import com.fasterxml.jackson.annotation.JsonFormat$Shape;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

public class InstantSerializer extends InstantSerializerBase {
    public static final InstantSerializer INSTANCE = new InstantSerializer();
    private static final long serialVersionUID = 1L;

    public InstantSerializer() {
        super(Instant.class, new a(), new b(), new c(), null);
    }

    public InstantSerializer(InstantSerializer instantSerializer, Boolean value, Boolean value2, DateTimeFormatter dateTimeFormatter) {
        super(instantSerializer, value, value2, dateTimeFormatter);
    }

    public InstantSerializer(InstantSerializer instantSerializer, Boolean value, DateTimeFormatter dateTimeFormatter) {
        this(instantSerializer, value, null, dateTimeFormatter);
    }

    public JSR310FormattedSerializerBase withFeatures(Boolean value, Boolean value2) {
        return new InstantSerializer(this, super._useTimestamp, value2, super._formatter);
    }

    public JSR310FormattedSerializerBase withFormat(Boolean value, DateTimeFormatter dateTimeFormatter, JsonFormat$Shape shape) {
        return new InstantSerializer(this, value, dateTimeFormatter);
    }
}
