package V2;

/** AllCompaniesStatisticsViewModel.kt */
public final class b$b {
    public final java.util.List a;
    public final com.adguard.android.storage.DatePeriod b;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy c;

    public b$b(java.util.List companies, com.adguard.android.storage.DatePeriod selectedDatePeriod, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy selectedSortedBy) {
        kotlin.jvm.internal.p.g((Object) companies, "companies");
        kotlin.jvm.internal.p.g((Object) selectedDatePeriod, "selectedDatePeriod");
        kotlin.jvm.internal.p.g((Object) selectedSortedBy, "selectedSortedBy");
        this.a = companies;
        this.b = selectedDatePeriod;
        this.c = selectedSortedBy;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final com.adguard.android.storage.DatePeriod b() {
        return this.b;
    }

    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy c() {
        return this.c;
    }
}
