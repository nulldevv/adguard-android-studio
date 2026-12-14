package com.fasterxml.jackson.datatype.jsr310.util;

/** R8$$SyntheticClass */
public final class a implements java.util.function.Function {
    public a() {}

    public final Object apply(Object object) {
        java.time.Duration duration = (java.time.Duration) object;
        long value = duration.toNanos();
        Long item = Long.valueOf(value);
        return item;
    }
}
