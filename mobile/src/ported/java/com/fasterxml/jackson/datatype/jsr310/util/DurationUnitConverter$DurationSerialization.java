package com.fasterxml.jackson.datatype.jsr310.util;

/** DurationUnitConverter.java */
public class DurationUnitConverter$DurationSerialization {
    final java.util.function.Function deserializer;
    final java.util.function.Function serializer;

    public DurationUnitConverter$DurationSerialization(java.util.function.Function function, java.util.function.Function function2) {
        this.serializer = function;
        this.deserializer = function2;
    }

    public static java.time.Duration a(java.time.temporal.TemporalUnit temporalUnit, Long item) {
        return com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.lambda$deserializer$0(temporalUnit, item);
    }

    public static java.util.function.Function deserializer(java.time.temporal.TemporalUnit temporalUnit) {
        com.fasterxml.jackson.datatype.jsr310.util.i item = new com.fasterxml.jackson.datatype.jsr310.util.i(temporalUnit);
        return item;
    }

    private static java.time.Duration lambda$deserializer$0(java.time.temporal.TemporalUnit temporalUnit, Long item) {
        long value = item.longValue();
        return java.time.Duration.of(value, temporalUnit);
    }
}
