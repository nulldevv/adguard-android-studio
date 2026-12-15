package androidx.lifecycle;

import androidx.lifecycle.Lifecycle$State;

/** Lifecycle.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 8, 0},
    xi = 48
)
public final class Lifecycle$Event$Companion$WhenMappings {
    private Lifecycle$Event$Companion$WhenMappings() {}

    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] caseByOrdinal = new int[Lifecycle$State.values().length];

        try {
            caseByOrdinal[Lifecycle$State.CREATED.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Lifecycle$State.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Lifecycle$State.RESUMED.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Lifecycle$State.DESTROYED.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[Lifecycle$State.INITIALIZED.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        $EnumSwitchMapping$0 = caseByOrdinal;
    }
}
