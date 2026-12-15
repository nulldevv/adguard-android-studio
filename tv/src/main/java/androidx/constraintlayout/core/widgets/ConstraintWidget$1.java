package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/** ConstraintWidget.java */
class ConstraintWidget$1 {
    private ConstraintWidget$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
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
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        caseByOrdinal = new int[ConstraintAnchor$Type.values().length];
        $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = caseByOrdinal;

        try {
            caseByOrdinal[ConstraintAnchor$Type.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor$Type.TOP.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor$Type.RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor$Type.BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor$Type.BASELINE.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor$Type.CENTER.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor$Type.CENTER_X.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor$Type.CENTER_Y.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor$Type.NONE.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }
    }
}
