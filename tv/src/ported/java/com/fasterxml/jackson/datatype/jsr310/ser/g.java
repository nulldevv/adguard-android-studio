package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class g implements java.util.function.ToLongFunction {
    public g() {}

    public final long applyAsLong(Object object) {
        java.time.ZonedDateTime zonedDateTime = (java.time.ZonedDateTime) object;
        return com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer.a(zonedDateTime);
    }
}
