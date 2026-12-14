package com.fasterxml.jackson.datatype.jsr310.util;

/** R8$$SyntheticClass */
public final class e implements java.util.function.Function {
    public e() {}

    public final Object apply(Object object) {
        java.time.Duration duration = (java.time.Duration) object;
        long value = duration.toMinutes();
        Long item = Long.valueOf(value);
        return item;
    }
}
