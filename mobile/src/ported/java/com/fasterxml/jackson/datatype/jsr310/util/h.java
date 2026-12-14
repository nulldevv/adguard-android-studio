package com.fasterxml.jackson.datatype.jsr310.util;

/** R8$$SyntheticClass */
public final class h implements java.util.function.Function {
    public h() {}

    public final Object apply(Object object) {
        java.time.Duration duration = (java.time.Duration) object;
        long value = duration.toDays();
        Long item = Long.valueOf(value);
        return item;
    }
}
