package androidx.fragment.app;

import androidx.fragment.app.SpecialEffectsController$Operation$LifecycleImpact;

/** SpecialEffectsController.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class SpecialEffectsController$Operation$WhenMappings {
    private SpecialEffectsController$Operation$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] caseByOrdinal = new int[SpecialEffectsController$Operation$LifecycleImpact.values().length];

        try {
            caseByOrdinal[SpecialEffectsController$Operation$LifecycleImpact.ADDING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[SpecialEffectsController$Operation$LifecycleImpact.REMOVING.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[SpecialEffectsController$Operation$LifecycleImpact.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
    }
}
