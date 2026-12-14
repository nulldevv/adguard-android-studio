package com.fasterxml.jackson.datatype.jsr310.util;

/** DurationUnitConverter.java */
public class DurationUnitConverter {
    private static final java.util.Map UNITS;
    final com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization serialization;

    static {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.time.temporal.ChronoUnit chronoUnit = java.time.temporal.ChronoUnit.NANOS;
        String text = ((Enum) chronoUnit).name();
        com.fasterxml.jackson.datatype.jsr310.util.a item = new com.fasterxml.jackson.datatype.jsr310.util.a();
        java.util.function.Function function = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.deserializer((java.time.temporal.TemporalUnit) chronoUnit);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization((java.util.function.Function) item, function);
        ((java.util.Map) linkedHashMap).put((Object) text, (Object) durationSerialization);
        java.time.temporal.ChronoUnit chronoUnit2 = java.time.temporal.ChronoUnit.MICROS;
        String text2 = ((Enum) chronoUnit2).name();
        com.fasterxml.jackson.datatype.jsr310.util.b item2 = new com.fasterxml.jackson.datatype.jsr310.util.b();
        java.util.function.Function function2 = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.deserializer((java.time.temporal.TemporalUnit) chronoUnit2);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization2 = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization((java.util.function.Function) item2, function2);
        ((java.util.Map) linkedHashMap).put((Object) text2, (Object) durationSerialization2);
        java.time.temporal.ChronoUnit chronoUnit3 = java.time.temporal.ChronoUnit.MILLIS;
        String text3 = ((Enum) chronoUnit3).name();
        com.fasterxml.jackson.datatype.jsr310.util.c item3 = new com.fasterxml.jackson.datatype.jsr310.util.c();
        java.util.function.Function function3 = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.deserializer((java.time.temporal.TemporalUnit) chronoUnit3);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization3 = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization((java.util.function.Function) item3, function3);
        ((java.util.Map) linkedHashMap).put((Object) text3, (Object) durationSerialization3);
        java.time.temporal.ChronoUnit chronoUnit4 = java.time.temporal.ChronoUnit.SECONDS;
        String text4 = ((Enum) chronoUnit4).name();
        com.fasterxml.jackson.datatype.jsr310.util.d item4 = new com.fasterxml.jackson.datatype.jsr310.util.d();
        java.util.function.Function function4 = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.deserializer((java.time.temporal.TemporalUnit) chronoUnit4);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization4 = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization((java.util.function.Function) item4, function4);
        ((java.util.Map) linkedHashMap).put((Object) text4, (Object) durationSerialization4);
        java.time.temporal.ChronoUnit chronoUnit5 = java.time.temporal.ChronoUnit.MINUTES;
        String text5 = ((Enum) chronoUnit5).name();
        com.fasterxml.jackson.datatype.jsr310.util.e item5 = new com.fasterxml.jackson.datatype.jsr310.util.e();
        java.util.function.Function function5 = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.deserializer((java.time.temporal.TemporalUnit) chronoUnit5);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization5 = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization((java.util.function.Function) item5, function5);
        ((java.util.Map) linkedHashMap).put((Object) text5, (Object) durationSerialization5);
        java.time.temporal.ChronoUnit chronoUnit6 = java.time.temporal.ChronoUnit.HOURS;
        String text6 = ((Enum) chronoUnit6).name();
        com.fasterxml.jackson.datatype.jsr310.util.f item6 = new com.fasterxml.jackson.datatype.jsr310.util.f();
        java.util.function.Function function6 = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.deserializer((java.time.temporal.TemporalUnit) chronoUnit6);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization6 = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization((java.util.function.Function) item6, function6);
        ((java.util.Map) linkedHashMap).put((Object) text6, (Object) durationSerialization6);
        java.time.temporal.ChronoUnit chronoUnit7 = java.time.temporal.ChronoUnit.HALF_DAYS;
        String text7 = ((Enum) chronoUnit7).name();
        com.fasterxml.jackson.datatype.jsr310.util.g item7 = new com.fasterxml.jackson.datatype.jsr310.util.g();
        java.util.function.Function function7 = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.deserializer((java.time.temporal.TemporalUnit) chronoUnit7);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization7 = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization((java.util.function.Function) item7, function7);
        ((java.util.Map) linkedHashMap).put((Object) text7, (Object) durationSerialization7);
        java.time.temporal.ChronoUnit chronoUnit8 = java.time.temporal.ChronoUnit.DAYS;
        String text8 = ((Enum) chronoUnit8).name();
        com.fasterxml.jackson.datatype.jsr310.util.h item8 = new com.fasterxml.jackson.datatype.jsr310.util.h();
        java.util.function.Function function8 = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.deserializer((java.time.temporal.TemporalUnit) chronoUnit8);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization8 = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization((java.util.function.Function) item8, function8);
        ((java.util.Map) linkedHashMap).put((Object) text8, (Object) durationSerialization8);
        UNITS = linkedHashMap;
    }

    public DurationUnitConverter(com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization) {
        this.serialization = durationSerialization;
    }

    public static Long a(java.time.Duration duration) {
        return com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.lambda$static$0(duration);
    }

    public static Long b(java.time.Duration duration) {
        return com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.lambda$static$1(duration);
    }

    public static String descForAllowed() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\"");
        java.util.Map map = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.UNITS;
        java.util.Set set = map.keySet();
        java.util.stream.Stream stream = ((java.util.Collection) set).stream();
        java.util.stream.Collector collector = java.util.stream.Collectors.joining((CharSequence) "\", \"");
        Object object = stream.collect(collector);
        String text = (String) object;
        stringBuilder.append(text);
        stringBuilder.append("\"");
        return stringBuilder.toString();
    }

    public static com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter from(String text) {
        java.util.Map map = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.UNITS;
        Object object = map.get((Object) text);
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization = (com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization) object;
        if (durationSerialization != null) {
            com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter durationUnitConverter = new com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter(durationSerialization);
            return durationUnitConverter;
        }
        return null;
    }

    private static Long lambda$static$0(java.time.Duration duration) {
        long value = duration.toNanos();
        long value2 = (value / 1000L);
        return Long.valueOf(value2);
    }

    private static Long lambda$static$1(java.time.Duration duration) {
        long value = duration.toHours();
        long value2 = (value / 12L);
        return Long.valueOf(value2);
    }

    public long convert(java.time.Duration duration) {
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization = this.serialization;
        java.util.function.Function function = durationSerialization.serializer;
        Object object = function.apply((Object) duration);
        Long item = (Long) object;
        return item.longValue();
    }

    public java.time.Duration convert(long value) {
        com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization durationSerialization = this.serialization;
        java.util.function.Function function = durationSerialization.deserializer;
        Long item = Long.valueOf(value);
        Object object = function.apply((Object) item);
        return (java.time.Duration) object;
    }
}
