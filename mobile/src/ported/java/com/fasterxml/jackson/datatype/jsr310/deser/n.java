package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class n implements java.util.function.BiFunction {
    public n() {}

    public final Object apply(Object object, Object object2) {
        java.time.OffsetDateTime offsetDateTime = (java.time.OffsetDateTime) object;
        java.time.ZoneId zoneId = (java.time.ZoneId) object2;
        java.time.OffsetDateTime offsetDateTime2 = com.fasterxml.jackson.datatype.jsr310.deser.InstantDeserializer.b(offsetDateTime, zoneId);
        return offsetDateTime2;
    }
}
