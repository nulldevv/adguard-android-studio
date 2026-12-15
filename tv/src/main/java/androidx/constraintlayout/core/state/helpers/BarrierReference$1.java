package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.State$Direction;

/** BarrierReference.java */
class BarrierReference$1 {
    private BarrierReference$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$state$State$Direction;

    static {
        int[] caseByOrdinal = new int[State$Direction.values().length];
        $SwitchMap$androidx$constraintlayout$core$state$State$Direction = caseByOrdinal;

        try {
            caseByOrdinal[State$Direction.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Direction[State$Direction.START.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Direction[State$Direction.RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Direction[State$Direction.END.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Direction[State$Direction.TOP.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Direction[State$Direction.BOTTOM.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }
    }
}
