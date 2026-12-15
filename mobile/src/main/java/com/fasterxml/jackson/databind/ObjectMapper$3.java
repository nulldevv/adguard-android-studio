package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping;

/** ObjectMapper.java */
class ObjectMapper$3 {
    private ObjectMapper$3() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping;

    static {
        int[] caseByOrdinal = new int[ObjectMapper$DefaultTyping.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping = caseByOrdinal;

        try {
            caseByOrdinal[ObjectMapper$DefaultTyping.NON_CONCRETE_AND_ARRAYS.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping[ObjectMapper$DefaultTyping.OBJECT_AND_NON_CONCRETE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping[ObjectMapper$DefaultTyping.NON_FINAL.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping[ObjectMapper$DefaultTyping.EVERYTHING.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping[ObjectMapper$DefaultTyping.JAVA_LANG_OBJECT.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
