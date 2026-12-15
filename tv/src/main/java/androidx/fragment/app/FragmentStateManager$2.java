package androidx.fragment.app;

import androidx.lifecycle.Lifecycle$State;

/** FragmentStateManager.java */
class FragmentStateManager$2 {
    private FragmentStateManager$2() {}

    static final int[] $SwitchMap$androidx$lifecycle$Lifecycle$State;

    static {
        int[] caseByOrdinal = new int[Lifecycle$State.values().length];
        $SwitchMap$androidx$lifecycle$Lifecycle$State = caseByOrdinal;

        try {
            caseByOrdinal[Lifecycle$State.RESUMED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$lifecycle$Lifecycle$State[Lifecycle$State.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            $SwitchMap$androidx$lifecycle$Lifecycle$State[Lifecycle$State.CREATED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            $SwitchMap$androidx$lifecycle$Lifecycle$State[Lifecycle$State.INITIALIZED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }
    }
}
