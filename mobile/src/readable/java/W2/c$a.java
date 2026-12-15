package W2;

import com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;

/** AppsAndCompaniesStatisticsAssistant.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class c$a {
    private c$a() {}

    public static final int[] a;

    static {
        int[] caseByOrdinal = new int[GroupedStatisticsSortedBy.values().length];

        try {
            caseByOrdinal[GroupedStatisticsSortedBy.MostBlocked.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[GroupedStatisticsSortedBy.MostTracked.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[GroupedStatisticsSortedBy.MostRequested.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        a = caseByOrdinal;
    }
}
