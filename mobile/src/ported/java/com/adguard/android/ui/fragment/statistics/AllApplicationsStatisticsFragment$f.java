package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import V2.a$b;
import C4.k;
import C4.f;
import C4.a;

/** AllApplicationsStatisticsFragment.kt */
public final class AllApplicationsStatisticsFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a$b e;
    public final com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment i;

    public AllApplicationsStatisticsFragment$f(a$b item, com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment) {
        super(1);
        this.e = item;
        this.i = allApplicationsStatisticsFragment;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.EA;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.FA;
        item3.g(value2);
        a$b item4 = this.e;
        com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment allApplicationsStatisticsFragment = this.i;
        com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a item5 = new com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a(item4, allApplicationsStatisticsFragment);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
