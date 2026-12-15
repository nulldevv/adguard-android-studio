package o2;

import Y0.a;

/** LowLevelSettingActions.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class O$r$a {
    private O$r$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[Y0.a.values().length];

        try {
            caseByOrdinal[Y0.a.IncorrectSyntax.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Y0.a.ValueOutOfRange.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Y0.a.FirstPortGreater.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Y0.a.Written.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
