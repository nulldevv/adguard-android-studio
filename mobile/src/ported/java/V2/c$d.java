package V2;

/** AllDomainsStatisticsViewModel.kt */
public final class c$d extends kotlin.jvm.internal.r implements t7.a {
    public final V2.c e;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy i;
    public final String j;

    public c$d(V2.c item, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, String text) {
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
        V2.c item = this.e;
        j1.c item2 = V2.c.c(item);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.i;
        item2.n2(groupedStatisticsSortedBy);
        V2.c item3 = this.e;
        String text = this.j;
        item3.e(text);
    }
}
