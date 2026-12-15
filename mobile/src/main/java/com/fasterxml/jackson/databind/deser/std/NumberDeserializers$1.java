package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.cfg.CoercionAction;

/** NumberDeserializers.java */
class NumberDeserializers$1 {
    private NumberDeserializers$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;

    static {
        int[] caseByOrdinal = new int[CoercionAction.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction = caseByOrdinal;

        try {
            caseByOrdinal[CoercionAction.Fail.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction[CoercionAction.AsNull.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction[CoercionAction.AsEmpty.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
