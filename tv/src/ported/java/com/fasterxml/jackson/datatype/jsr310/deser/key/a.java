package com.fasterxml.jackson.datatype.jsr310.deser.key;

/** R8$$SyntheticClass */
public final class a implements java.time.temporal.TemporalQuery {
    public a() {}

    public final Object queryFrom(java.time.temporal.TemporalAccessor temporalAccessor) {
        java.time.Instant instant = java.time.Instant.from(temporalAccessor);
        return instant;
    }
}
