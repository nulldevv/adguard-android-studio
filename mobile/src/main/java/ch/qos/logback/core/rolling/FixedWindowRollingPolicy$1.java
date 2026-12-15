package ch.qos.logback.core.rolling;

import ch.qos.logback.core.rolling.helper.CompressionMode;

class FixedWindowRollingPolicy$1 {
    private FixedWindowRollingPolicy$1() {}

    static final int[] $SwitchMap$ch$qos$logback$core$rolling$helper$CompressionMode;

    static {
        int[] caseByOrdinal = new int[CompressionMode.values().length];
        $SwitchMap$ch$qos$logback$core$rolling$helper$CompressionMode = caseByOrdinal;

        try {
            caseByOrdinal[CompressionMode.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$rolling$helper$CompressionMode[CompressionMode.GZ.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$ch$qos$logback$core$rolling$helper$CompressionMode[CompressionMode.ZIP.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
