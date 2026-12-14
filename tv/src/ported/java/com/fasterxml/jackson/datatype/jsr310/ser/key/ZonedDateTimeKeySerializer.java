package com.fasterxml.jackson.datatype.jsr310.ser.key;

/** ZonedDateTimeKeySerializer.java */
public class ZonedDateTimeKeySerializer extends com.fasterxml.jackson.databind.JsonSerializer {
    public static final com.fasterxml.jackson.datatype.jsr310.ser.key.ZonedDateTimeKeySerializer INSTANCE;

    static {
        com.fasterxml.jackson.datatype.jsr310.ser.key.ZonedDateTimeKeySerializer zonedDateTimeKeySerializer = new com.fasterxml.jackson.datatype.jsr310.ser.key.ZonedDateTimeKeySerializer();
        INSTANCE = zonedDateTimeKeySerializer;
    }

    private ZonedDateTimeKeySerializer() {
        super();
    }

    private static boolean useNanos(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.SerializationFeature serializationFeature = com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS;
        return serializerProvider.isEnabled(serializationFeature);
    }

    private static boolean useTimestamps(com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.SerializationFeature serializationFeature = com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS;
        return serializerProvider.isEnabled(serializationFeature);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        java.time.ZonedDateTime zonedDateTime = (java.time.ZonedDateTime) object;
        this.serialize(zonedDateTime, jsonGenerator, serializerProvider);
    }

    public void serialize(java.time.ZonedDateTime zonedDateTime, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.SerializationFeature serializationFeature = com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_WITH_ZONE_ID;
        boolean flag = serializerProvider.isEnabled(serializationFeature);
        if (!flag) {
            boolean flag2 = com.fasterxml.jackson.datatype.jsr310.ser.key.ZonedDateTimeKeySerializer.useTimestamps(serializerProvider);
            if (!flag2) {
                java.time.format.DateTimeFormatter dateTimeFormatter = java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME;
                String text = dateTimeFormatter.format((java.time.temporal.TemporalAccessor) zonedDateTime);
                jsonGenerator.writeFieldName(text);
                return;
            }
            boolean flag3 = com.fasterxml.jackson.datatype.jsr310.ser.key.ZonedDateTimeKeySerializer.useNanos(serializerProvider);
            if (!flag3) {
                java.time.Instant instant = ((java.time.chrono.ChronoZonedDateTime) zonedDateTime).toInstant();
                long value = instant.toEpochMilli();
                String text2 = String.valueOf(value);
                jsonGenerator.writeFieldName(text2);
                return;
            }
            long value2 = ((java.time.chrono.ChronoZonedDateTime) zonedDateTime).toEpochSecond();
            int value3 = zonedDateTime.getNano();
            java.math.BigDecimal bigDecimal = com.fasterxml.jackson.datatype.jsr310.DecimalUtils.toBigDecimal(value2, value3);
            String text3 = bigDecimal.toString();
            jsonGenerator.writeFieldName(text3);
            return;
        }
        java.time.format.DateTimeFormatter dateTimeFormatter2 = java.time.format.DateTimeFormatter.ISO_ZONED_DATE_TIME;
        String text4 = dateTimeFormatter2.format((java.time.temporal.TemporalAccessor) zonedDateTime);
        jsonGenerator.writeFieldName(text4);
    }
}
