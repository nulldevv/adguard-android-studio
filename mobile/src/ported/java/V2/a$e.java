package V2;

/** AllApplicationsStatisticsViewModel.kt */
public final class a$e extends kotlin.jvm.internal.r implements t7.a {
    public final V2.a e;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy i;

    public a$e(V2.a item, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        super(0);
        this.e = item;
        this.i = groupedStatisticsSortedBy;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V2.a item = this.e;
        j1.c item2 = V2.a.e(item);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.i;
        item2.U1(groupedStatisticsSortedBy);
        V2.a item3 = this.e;
        item3.g();
    }
}
