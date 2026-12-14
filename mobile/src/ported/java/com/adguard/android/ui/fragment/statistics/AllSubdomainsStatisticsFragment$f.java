package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import V2.d$a;
import C4.k;
import C4.f;
import C4.a;

/** AllSubdomainsStatisticsFragment.kt */
public final class AllSubdomainsStatisticsFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final d$a e;
    public final com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment i;
    public final String j;
    public final String k;

    public AllSubdomainsStatisticsFragment$f(d$a item, com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment, String text, String text2) {
        super(1);
        this.e = item;
        this.i = allSubdomainsStatisticsFragment;
        this.j = text;
        this.k = text2;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.EA;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.FA;
        item3.g(value2);
        d$a item4 = this.e;
        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment allSubdomainsStatisticsFragment = this.i;
        String text = this.j;
        String text2 = this.k;
        com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$f$a item5 = new com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$f$a(item4, allSubdomainsStatisticsFragment, text, text2);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
