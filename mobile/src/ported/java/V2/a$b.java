package V2;

/** AllApplicationsStatisticsViewModel.kt */
public final class a$b {
    public final java.util.List a;
    public final com.adguard.android.storage.DatePeriod b;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy c;

    public a$b(java.util.List statistics, com.adguard.android.storage.DatePeriod selectedDatePeriod, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy selectedSortedBy) {
        kotlin.jvm.internal.p.g((Object) statistics, "statistics");
        kotlin.jvm.internal.p.g((Object) selectedDatePeriod, "selectedDatePeriod");
        kotlin.jvm.internal.p.g((Object) selectedSortedBy, "selectedSortedBy");
        this.a = statistics;
        this.b = selectedDatePeriod;
        this.c = selectedSortedBy;
    }

    public final com.adguard.android.storage.DatePeriod a() {
        return this.b;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy b() {
        return this.c;
    }

    public final java.util.List c() {
        return this.a;
    }
}
