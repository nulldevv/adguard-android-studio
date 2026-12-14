package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class g implements java.util.function.Function {
    public g() {}

    public final Object apply(Object object) {
        java.time.temporal.TemporalAccessor temporalAccessor = (java.time.temporal.TemporalAccessor) object;
        java.time.Instant instant = java.time.Instant.from(temporalAccessor);
        return instant;
    }
}
