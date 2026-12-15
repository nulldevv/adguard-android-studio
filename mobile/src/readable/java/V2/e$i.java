package V2;

import com.adguard.android.storage.DatePeriod;

/** ApplicationStatisticsViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$i {
    private e$i() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[DatePeriod.values().length];

        try {
            caseByOrdinal[DatePeriod.Today.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[DatePeriod.LastWeek.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[DatePeriod.LastMonth.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[DatePeriod.AllTime.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
    }
}
