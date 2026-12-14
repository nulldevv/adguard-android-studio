package V2;

/** AllSubdomainsStatisticsViewModel.kt */
public final class d$d extends kotlin.jvm.internal.r implements t7.a {
    public final V2.d e;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy i;
    public final String j;
    public final String k;

    public d$d(V2.d item, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, String text, String text2) {
        super(0);
        this.e = item;
        this.i = groupedStatisticsSortedBy;
        this.j = text;
        this.k = text2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V2.d item = this.e;
        j1.c item2 = V2.d.c(item);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.i;
        item2.N0(groupedStatisticsSortedBy);
        V2.d item3 = this.e;
        String text = this.j;
        String text2 = this.k;
        item3.e(text, text2);
    }
}
