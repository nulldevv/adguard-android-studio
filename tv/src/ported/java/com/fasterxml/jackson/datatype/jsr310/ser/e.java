package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class e implements java.util.function.ToLongFunction {
    public e() {}

    public final long applyAsLong(Object object) {
        java.time.OffsetDateTime offsetDateTime = (java.time.OffsetDateTime) object;
        return offsetDateTime.toEpochSecond();
    }
}
