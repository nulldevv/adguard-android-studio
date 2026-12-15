package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.cfg.CoercionAction;

/** EnumDeserializer.java */
class EnumDeserializer$1 {
    private EnumDeserializer$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;

    static {
        int[] caseByOrdinal = new int[CoercionAction.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction = caseByOrdinal;

        try {
            caseByOrdinal[CoercionAction.AsNull.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction[CoercionAction.AsEmpty.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction[CoercionAction.TryConvert.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
