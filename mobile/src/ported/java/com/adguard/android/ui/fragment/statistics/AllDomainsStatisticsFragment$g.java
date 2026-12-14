package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import V2.c$a;
import C4.k;
import C4.f;
import C4.a;

/** AllDomainsStatisticsFragment.kt */
public final class AllDomainsStatisticsFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final c$a e;
    public final com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment i;
    public final String j;

    public AllDomainsStatisticsFragment$g(c$a item, com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment, String text) {
        super(1);
        this.e = item;
        this.i = allDomainsStatisticsFragment;
        this.j = text;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.O5;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.P5;
        item3.g(value2);
        c$a item4 = this.e;
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment allDomainsStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$g$a item5 = new com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$g$a(item4, allDomainsStatisticsFragment, text);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
