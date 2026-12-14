package com.fasterxml.jackson.datatype.jsr310.util;

/** R8$$SyntheticClass */
public final class i implements java.util.function.Function {
    public final java.time.temporal.TemporalUnit a;

    public i(java.time.temporal.TemporalUnit temporalUnit) {
        this.a = temporalUnit;
    }

    public final Object apply(Object object) {
        java.time.temporal.TemporalUnit temporalUnit = this.a;
        Long item = (Long) object;
        java.time.Duration duration = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter$DurationSerialization.a(temporalUnit, item);
        return duration;
    }
}
