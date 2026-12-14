package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class c implements java.util.function.ToIntFunction {
    public c() {}

    public final int applyAsInt(Object object) {
        java.time.Instant instant = (java.time.Instant) object;
        return instant.getNano();
    }
}
