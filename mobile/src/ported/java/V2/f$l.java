package V2;

/** CompanyStatisticsViewModel.kt */
public final class f$l extends kotlin.jvm.internal.r implements t7.a {
    public final V2.f e;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy i;
    public final String j;

    public f$l(V2.f item, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy, String text) {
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
        V2.f item = this.e;
        j1.c item2 = V2.f.h(item);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.i;
        item2.J2(groupedStatisticsSortedBy);
        V2.f item3 = this.e;
        String text = this.j;
        item3.l(text);
    }
}
