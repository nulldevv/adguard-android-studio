package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.State$Chain;

/** HorizontalChainReference.java */
class HorizontalChainReference$1 {
    private HorizontalChainReference$1() {}

    static final int[] $SwitchMap$androidx$constraintlayout$core$state$State$Chain;

    static {
        int[] caseByOrdinal = new int[State$Chain.values().length];
        $SwitchMap$androidx$constraintlayout$core$state$State$Chain = caseByOrdinal;

        try {
            caseByOrdinal[State$Chain.SPREAD.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Chain[State$Chain.SPREAD_INSIDE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$core$state$State$Chain[State$Chain.PACKED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }
    }
}
