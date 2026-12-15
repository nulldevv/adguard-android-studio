package o2;

import o2.O$c;

/** LowLevelSettingActions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class O$d {
    private O$d() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[O$c.values().length];

        try {
            caseByOrdinal[O$c.Number.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[O$c.OneLine.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[O$c.MultiLine.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
