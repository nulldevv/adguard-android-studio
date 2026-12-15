package androidx.navigation.fragment;

import androidx.lifecycle.Lifecycle$Event;

/** DialogFragmentNavigator.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class DialogFragmentNavigator$observer$1$WhenMappings {
    private DialogFragmentNavigator$observer$1$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] caseByOrdinal = new int[Lifecycle$Event.values().length];

        try {
            caseByOrdinal[Lifecycle$Event.ON_CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_RESUME.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_STOP.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_DESTROY.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
    }
}
