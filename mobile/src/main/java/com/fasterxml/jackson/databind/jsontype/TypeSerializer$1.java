package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.JsonTypeInfo$As;

/** TypeSerializer.java */
class TypeSerializer$1 {
    private TypeSerializer$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;

    static {
        int[] caseByOrdinal = new int[JsonTypeInfo$As.values().length];
        $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As = caseByOrdinal;

        try {
            caseByOrdinal[JsonTypeInfo$As.EXISTING_PROPERTY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As[JsonTypeInfo$As.EXTERNAL_PROPERTY.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As[JsonTypeInfo$As.PROPERTY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As[JsonTypeInfo$As.WRAPPER_ARRAY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As[JsonTypeInfo$As.WRAPPER_OBJECT.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
