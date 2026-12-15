package com.fasterxml.jackson.datatype.jsr310.deser;

import com.fasterxml.jackson.databind.cfg.CoercionAction;

/** JSR310DeserializerBase.java */
class JSR310DeserializerBase$1 {
    private JSR310DeserializerBase$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;

    static {
        int[] caseByOrdinal = new int[CoercionAction.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction = caseByOrdinal;

        try {
            caseByOrdinal[CoercionAction.AsEmpty.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction[CoercionAction.TryConvert.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction[CoercionAction.AsNull.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
