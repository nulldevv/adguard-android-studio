package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class d implements java.util.function.ToLongFunction {
    public d() {}

    public final long applyAsLong(Object object) {
        java.time.OffsetDateTime offsetDateTime = (java.time.OffsetDateTime) object;
        return com.fasterxml.jackson.datatype.jsr310.ser.OffsetDateTimeSerializer.a(offsetDateTime);
    }
}
