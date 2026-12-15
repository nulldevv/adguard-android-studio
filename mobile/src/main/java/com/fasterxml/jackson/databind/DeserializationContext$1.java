package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonToken;

/** DeserializationContext.java */
class DeserializationContext$1 {
    private DeserializationContext$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;

    static {
        int[] caseByOrdinal = new int[JsonToken.values().length];
        $SwitchMap$com$fasterxml$jackson$core$JsonToken = caseByOrdinal;

        try {
            caseByOrdinal[JsonToken.START_OBJECT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.END_OBJECT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.START_ARRAY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.END_ARRAY.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.NOT_AVAILABLE.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }
    }
}
