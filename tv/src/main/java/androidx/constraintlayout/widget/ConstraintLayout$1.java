package androidx.constraintlayout.widget;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/** ConstraintLayout.java */
class ConstraintLayout$1 {
    private ConstraintLayout$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;

    static {
        int[] caseByOrdinal = new int[ConstraintWidget$DimensionBehaviour.values().length];
        $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour = caseByOrdinal;

        try {
            caseByOrdinal[ConstraintWidget$DimensionBehaviour.FIXED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[ConstraintWidget$DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[ConstraintWidget$DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT
                .ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }
    }
}
