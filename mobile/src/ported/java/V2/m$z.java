package V2;

/** StatisticsViewModel.kt */
public final class m$z extends kotlin.jvm.internal.r implements t7.a {
    public final V2.m e;
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy i;

    public m$z(V2.m item, com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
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
        V2.m item = this.e;
        j1.c item2 = V2.m.h(item);
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.i;
        item2.U1(groupedStatisticsSortedBy);
        V2.m item3 = this.e;
        item3.u();
    }
}
