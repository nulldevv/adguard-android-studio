package com.adguard.android.ui.fragment.statistics;
import i5.d;
import e7.E;
import e.l;
import V2.b$b;
import C4.k;
import C4.f;
import C4.a;

/** AllCompaniesStatisticsFragment.kt */
public final class AllCompaniesStatisticsFragment$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b$b e;
    public final com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment i;
    public final String j;

    public AllCompaniesStatisticsFragment$f(b$b item, com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment, String text) {
        super(1);
        this.e = item;
        this.i = allCompaniesStatisticsFragment;
        this.j = text;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.EA;
        item2.h(value);
        f item3 = ((a) item).o();
        int value2 = l.FA;
        item3.g(value2);
        b$b item4 = this.e;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment allCompaniesStatisticsFragment = this.i;
        String text = this.j;
        com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$f$a item5 = new com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$f$a(item4, allCompaniesStatisticsFragment, text);
        item.A((kotlin.jvm.functions.Function1) item5);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
