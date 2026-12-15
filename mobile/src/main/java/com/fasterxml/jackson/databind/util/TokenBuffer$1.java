package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonParser$NumberType;
import com.fasterxml.jackson.core.JsonToken;

/** TokenBuffer.java */
class TokenBuffer$1 {
    private TokenBuffer$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
    static final int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;

    static {
        int[] caseByOrdinal = new int[JsonParser$NumberType.values().length];
        $SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType = caseByOrdinal;

        try {
            caseByOrdinal[JsonParser$NumberType.INT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType[JsonParser$NumberType.BIG_INTEGER.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType[JsonParser$NumberType.BIG_DECIMAL.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType[JsonParser$NumberType.FLOAT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType[JsonParser$NumberType.LONG.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        caseByOrdinal = new int[JsonToken.values().length];
        $SwitchMap$com$fasterxml$jackson$core$JsonToken = caseByOrdinal;

        try {
            caseByOrdinal[JsonToken.START_OBJECT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.END_OBJECT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.START_ARRAY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.END_ARRAY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError17) {
        }
    }
}
