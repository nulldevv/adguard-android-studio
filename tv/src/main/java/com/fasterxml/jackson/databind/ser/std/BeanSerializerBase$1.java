package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat$Shape;

/** BeanSerializerBase.java */
class BeanSerializerBase$1 {
    private BeanSerializerBase$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;

    static {
        int[] caseByOrdinal = new int[JsonFormat$Shape.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape = caseByOrdinal;

        try {
            caseByOrdinal[JsonFormat$Shape.STRING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape[JsonFormat$Shape.NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape[JsonFormat$Shape.NUMBER_INT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
