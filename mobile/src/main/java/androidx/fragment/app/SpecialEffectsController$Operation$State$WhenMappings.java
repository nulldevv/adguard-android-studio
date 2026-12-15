package androidx.fragment.app;

import androidx.fragment.app.SpecialEffectsController$Operation$State;

/** SpecialEffectsController.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class SpecialEffectsController$Operation$State$WhenMappings {
    private SpecialEffectsController$Operation$State$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] caseByOrdinal = new int[SpecialEffectsController$Operation$State.values().length];

        try {
            caseByOrdinal[SpecialEffectsController$Operation$State.REMOVED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[SpecialEffectsController$Operation$State.VISIBLE.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[SpecialEffectsController$Operation$State.GONE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[SpecialEffectsController$Operation$State.INVISIBLE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
    }
}
