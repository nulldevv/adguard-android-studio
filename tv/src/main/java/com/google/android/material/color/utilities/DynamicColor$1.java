package com.google.android.material.color.utilities;

/** DynamicColor.java */
class DynamicColor$1 {
    private DynamicColor$1() {}

    static final int[] $SwitchMap$com$google$android$material$color$utilities$TonePolarity;

    static {
        int[] caseByOrdinal = new int[TonePolarity.values().length];
        $SwitchMap$com$google$android$material$color$utilities$TonePolarity = caseByOrdinal;

        try {
            caseByOrdinal[TonePolarity.DARKER.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$com$google$android$material$color$utilities$TonePolarity[TonePolarity.LIGHTER.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$com$google$android$material$color$utilities$TonePolarity[TonePolarity.NO_PREFERENCE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
