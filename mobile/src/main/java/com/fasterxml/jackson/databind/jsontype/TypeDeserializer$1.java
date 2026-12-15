package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.core.JsonToken;

/** TypeDeserializer.java */
class TypeDeserializer$1 {
    private TypeDeserializer$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;

    static {
        int[] caseByOrdinal = new int[JsonToken.values().length];
        $SwitchMap$com$fasterxml$jackson$core$JsonToken = caseByOrdinal;

        try {
            caseByOrdinal[JsonToken.VALUE_STRING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
