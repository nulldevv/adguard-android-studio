package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class j implements java.util.function.ToLongFunction {
    public j() {}

    public final long applyAsLong(Object object) {
        java.time.ZonedDateTime zonedDateTime = (java.time.ZonedDateTime) object;
        return com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeWithZoneIdSerializer.a(zonedDateTime);
    }
}
