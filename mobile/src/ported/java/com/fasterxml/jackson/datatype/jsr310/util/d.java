package com.fasterxml.jackson.datatype.jsr310.util;

/** R8$$SyntheticClass */
public final class d implements java.util.function.Function {
    public d() {}

    public final Object apply(Object object) {
        java.time.Duration duration = (java.time.Duration) object;
        long value = duration.getSeconds();
        Long item = Long.valueOf(value);
        return item;
    }
}
