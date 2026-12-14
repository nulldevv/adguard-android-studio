package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class i implements java.util.function.ToIntFunction {
    public i() {}

    public final int applyAsInt(Object object) {
        java.time.ZonedDateTime zonedDateTime = (java.time.ZonedDateTime) object;
        return zonedDateTime.getNano();
    }
}
