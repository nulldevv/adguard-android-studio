package J;

import com.adguard.android.management.https.HttpsFilteringMode;

/** HttpsFilteringManagerImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class j$e {
    private j$e() {}

    public static final int[] a;
    public static final int[] b;

    static {
        int[] caseByOrdinal = new int[HttpsFilteringMode.values().length];

        try {
            caseByOrdinal[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[q.values().length];

        try {
            caseByOrdinal[q.Personal.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[q.Intermediate.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        b = caseByOrdinal;
    }
}
