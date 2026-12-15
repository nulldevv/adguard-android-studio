package S2;

import com.adguard.android.management.https.HttpsFilteringMode;

/** HttpsExclusionsViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class a$c {
    private a$c() {}

    public static final int[] a;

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
    }
}
