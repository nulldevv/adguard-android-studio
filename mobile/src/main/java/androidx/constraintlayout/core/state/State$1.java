package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.State$Helper;

/** State.java */
class State$1 {
    private State$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$state$State$Helper;

    static {
        int[] caseByOrdinal = new int[State$Helper.values().length];
        $SwitchMap$androidx$constraintlayout$core$state$State$Helper = caseByOrdinal;

        try {
            caseByOrdinal[State$Helper.HORIZONTAL_CHAIN.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Helper[State$Helper.VERTICAL_CHAIN.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Helper[State$Helper.ALIGN_HORIZONTALLY.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Helper[State$Helper.ALIGN_VERTICALLY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Helper[State$Helper.BARRIER.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }
    }
}
