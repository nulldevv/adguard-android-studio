package com.fasterxml.jackson.datatype.jsr310.util;

/** R8$$SyntheticClass */
public final class f implements java.util.function.Function {
    public f() {}

    public final Object apply(Object object) {
        java.time.Duration duration = (java.time.Duration) object;
        long value = duration.toHours();
        Long item = Long.valueOf(value);
        return item;
    }
}
