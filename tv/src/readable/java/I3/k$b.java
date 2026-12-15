package I3;

import z3.a;
import z3.j;

/** SceneDialogViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class k$b {
    private k$b() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[j.values().length];

        try {
            caseByOrdinal[j.Ignore.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[j.Close.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[j.Default.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[z3.a.values().length];

        try {
            caseByOrdinal[z3.a.Default.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[z3.a.Custom.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        b = caseByOrdinal;
    }
}
