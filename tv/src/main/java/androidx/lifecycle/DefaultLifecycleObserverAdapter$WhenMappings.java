package androidx.lifecycle;

import androidx.lifecycle.Lifecycle$Event;

/** DefaultLifecycleObserverAdapter.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class DefaultLifecycleObserverAdapter$WhenMappings {
    private DefaultLifecycleObserverAdapter$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] caseByOrdinal = new int[Lifecycle$Event.values().length];

        try {
            caseByOrdinal[Lifecycle$Event.ON_CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_START.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_RESUME.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_PAUSE.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_STOP.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_DESTROY.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[Lifecycle$Event.ON_ANY.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
    }
}
