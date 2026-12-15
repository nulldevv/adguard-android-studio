package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.motion.widget.MotionLayout$TransitionState;

/** MotionLayout.java */
class MotionLayout$5 {
    private MotionLayout$5() {}

    static final int[] $SwitchMap$androidx$constraintlayout$motion$widget$MotionLayout$TransitionState;

    static {
        int[] caseByOrdinal = new int[MotionLayout$TransitionState.values().length];
        $SwitchMap$androidx$constraintlayout$motion$widget$MotionLayout$TransitionState = caseByOrdinal;

        try {
            caseByOrdinal[MotionLayout$TransitionState.UNDEFINED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$motion$widget$MotionLayout$TransitionState[MotionLayout$TransitionState.SETUP.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$motion$widget$MotionLayout$TransitionState[MotionLayout$TransitionState.MOVING.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$constraintlayout$motion$widget$MotionLayout$TransitionState[MotionLayout$TransitionState.FINISHED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }
    }
}
