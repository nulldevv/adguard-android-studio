package com.fasterxml.jackson.datatype.jsr310.util;

/** R8$$SyntheticClass */
public final class c implements java.util.function.Function {
    public c() {}

    public final Object apply(Object object) {
        java.time.Duration duration = (java.time.Duration) object;
        long value = duration.toMillis();
        Long item = Long.valueOf(value);
        return item;
    }
}
