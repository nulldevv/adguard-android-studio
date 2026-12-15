package I4;

import y4.a;
import y4.l;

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
        int[] caseByOrdinal = new int[l.values().length];

        try {
            caseByOrdinal[l.Ignore.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[l.Close.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[l.Default.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[y4.a.values().length];

        try {
            caseByOrdinal[y4.a.Default.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        try {
            caseByOrdinal[y4.a.Custom.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        b = caseByOrdinal;
    }
}
