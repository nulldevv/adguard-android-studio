package com.fasterxml.jackson.datatype.jsr310.util;

/** R8$$SyntheticClass */
public final class b implements java.util.function.Function {
    public b() {}

    public final Object apply(Object object) {
        java.time.Duration duration = (java.time.Duration) object;
        Long item = com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter.a(duration);
        return item;
    }
}
