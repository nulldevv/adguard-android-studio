package q;

/** ConflictCaseManagerImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$f {
    private c$f() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[d.values().length];

        try {
            caseByOrdinal[d.ConflictApplications.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[d.ConflictSamsungPayApplications.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[d.UnsupportedBrowsers.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
