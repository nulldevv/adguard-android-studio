package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class k implements java.util.function.Function {
    public k() {}

    public final Object apply(Object object) {
        java.time.temporal.TemporalAccessor temporalAccessor = (java.time.temporal.TemporalAccessor) object;
        java.time.OffsetDateTime offsetDateTime = java.time.OffsetDateTime.from(temporalAccessor);
        return offsetDateTime;
    }
}
