package com.fasterxml.jackson.datatype.jsr310.ser;

/** R8$$SyntheticClass */
public final class h implements java.util.function.ToLongFunction {
    public h() {}

    public final long applyAsLong(Object object) {
        java.time.ZonedDateTime zonedDateTime = (java.time.ZonedDateTime) object;
        return ((java.time.chrono.ChronoZonedDateTime) zonedDateTime).toEpochSecond();
    }
}
