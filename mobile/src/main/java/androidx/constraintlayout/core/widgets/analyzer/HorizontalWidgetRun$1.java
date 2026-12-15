package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType;

/** HorizontalWidgetRun.java */
class HorizontalWidgetRun$1 {
    private HorizontalWidgetRun$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType;

    static {
        int[] caseByOrdinal = new int[WidgetRun$RunType.values().length];
        $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType = caseByOrdinal;

        try {
            caseByOrdinal[WidgetRun$RunType.START.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[WidgetRun$RunType.END.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[WidgetRun$RunType.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
