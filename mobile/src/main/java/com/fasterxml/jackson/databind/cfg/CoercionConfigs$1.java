package com.fasterxml.jackson.databind.cfg;

/** CoercionConfigs.java */
class CoercionConfigs$1 {
    private CoercionConfigs$1() {}

    static final int[] $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionInputShape;

    static {
        int[] caseByOrdinal = new int[CoercionInputShape.values().length];
        $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionInputShape = caseByOrdinal;

        try {
            caseByOrdinal[CoercionInputShape.EmptyArray.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionInputShape[CoercionInputShape.Float.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionInputShape[CoercionInputShape.Integer.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
