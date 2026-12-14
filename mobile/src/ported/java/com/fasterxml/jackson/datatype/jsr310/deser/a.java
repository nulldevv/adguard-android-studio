package com.fasterxml.jackson.datatype.jsr310.deser;

/** R8$$SyntheticClass */
public final class a implements java.util.function.BiFunction {
    public a() {}

    public final Object apply(Object object, Object object2) {
        Long item = (Long) object;
        long value = item.longValue();
        Integer integer = (Integer) object2;
        int value2 = integer.intValue();
        long value3 = (long) value2;
        java.time.Duration duration = java.time.Duration.ofSeconds(value, value3);
        return duration;
    }
}
