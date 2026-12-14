package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class c implements java.util.function.Function {
    public c() {}

    public final Object apply(Object object) {
        java.time.temporal.TemporalAccessor temporalAccessor = (java.time.temporal.TemporalAccessor) object;
        java.time.ZonedDateTime zonedDateTime = java.time.ZonedDateTime.from(temporalAccessor);
        return zonedDateTime;
    }
}
