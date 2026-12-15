package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.cfg.CoercionAction;

/** BeanDeserializer.java */
class BeanDeserializer$1 {
    private BeanDeserializer$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;
    static final int[] $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;

    static {
        int[] caseByOrdinal = new int[CoercionAction.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction = caseByOrdinal;

        try {
            caseByOrdinal[CoercionAction.AsEmpty.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction[CoercionAction.AsNull.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction[CoercionAction.TryConvert.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        caseByOrdinal = new int[JsonToken.values().length];
        $SwitchMap$com$fasterxml$jackson$core$JsonToken = caseByOrdinal;

        try {
            caseByOrdinal[JsonToken.VALUE_STRING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.START_ARRAY.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$core$JsonToken[JsonToken.END_OBJECT.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }
    }
}
