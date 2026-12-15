package com.fasterxml.jackson.datatype.jsr310.ser;

import com.fasterxml.jackson.core.JsonToken;

/** LocalDateSerializer.java */
class LocalDateSerializer$1 {
    private LocalDateSerializer$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;

    static {
        int[] caseByOrdinal = new int[JsonToken.values().length];
        $SwitchMap$com$fasterxml$jackson$core$JsonToken = caseByOrdinal;

        try {
            caseByOrdinal[JsonToken.START_ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
