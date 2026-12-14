package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class b implements java.util.function.ToLongFunction {
    public b() {}

    public final long applyAsLong(Object object) {
        java.time.Instant instant = (java.time.Instant) object;
        return instant.getEpochSecond();
    }
}
