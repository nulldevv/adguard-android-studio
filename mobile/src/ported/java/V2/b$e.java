package V2;

/** AllCompaniesStatisticsViewModel.kt */
public final class b$e extends kotlin.jvm.internal.r implements t7.a {
    public final V2.b e;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy i;
    public final String j;

    public b$e(V2.b item, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, String text) {
        super(0);
        this.e = item;
        this.i = groupedStatisticsSortedBy;
        this.j = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V2.b item = this.e;
        j1.c item2 = V2.b.d(item);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.i;
        item2.D1(groupedStatisticsSortedBy);
        V2.b item3 = this.e;
        String text = this.j;
        item3.g(text);
    }
}
