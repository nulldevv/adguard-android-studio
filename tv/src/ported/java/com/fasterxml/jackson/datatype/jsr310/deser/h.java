package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class h implements java.util.function.BiFunction {
    public h() {}

    public final Object apply(Object object, Object object2) {
        java.time.ZonedDateTime zonedDateTime = (java.time.ZonedDateTime) object;
        java.time.ZoneId zoneId = (java.time.ZoneId) object2;
        java.time.ZonedDateTime zonedDateTime2 = zonedDateTime.withZoneSameInstant(zoneId);
        return zonedDateTime2;
    }
}
