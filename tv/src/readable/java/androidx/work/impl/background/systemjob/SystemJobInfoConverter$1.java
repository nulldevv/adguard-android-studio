package androidx.work.impl.background.systemjob;

import androidx.work.NetworkType;

/** SystemJobInfoConverter.java */
class SystemJobInfoConverter$1 {
    private SystemJobInfoConverter$1() {}

    static final int[] $SwitchMap$androidx$work$NetworkType;

    static {
        int[] caseByOrdinal = new int[NetworkType.values().length];
        $SwitchMap$androidx$work$NetworkType = caseByOrdinal;

        try {
            caseByOrdinal[NetworkType.NOT_REQUIRED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$work$NetworkType[NetworkType.CONNECTED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$work$NetworkType[NetworkType.UNMETERED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$work$NetworkType[NetworkType.NOT_ROAMING.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$androidx$work$NetworkType[NetworkType.METERED.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
