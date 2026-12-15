package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat$Shape;

/** NumberSerializer.java */
class NumberSerializer$1 {
    private NumberSerializer$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;

    static {
        int[] caseByOrdinal = new int[JsonFormat$Shape.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape = caseByOrdinal;

        try {
            caseByOrdinal[JsonFormat$Shape.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }
    }
}
