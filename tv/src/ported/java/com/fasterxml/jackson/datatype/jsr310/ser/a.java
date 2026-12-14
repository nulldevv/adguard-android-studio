package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class a implements java.util.function.ToLongFunction {
    public a() {}

    public final long applyAsLong(Object object) {
        java.time.Instant instant = (java.time.Instant) object;
        return instant.toEpochMilli();
    }
}
