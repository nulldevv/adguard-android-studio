package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class f implements java.util.function.ToIntFunction {
    public f() {}

    public final int applyAsInt(Object object) {
        java.time.OffsetDateTime offsetDateTime = (java.time.OffsetDateTime) object;
        return offsetDateTime.getNano();
    }
}
