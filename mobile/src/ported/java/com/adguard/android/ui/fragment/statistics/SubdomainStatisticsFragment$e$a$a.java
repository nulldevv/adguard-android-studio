package com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt */
public final class SubdomainStatisticsFragment$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$d e;
    public final android.view.View i;

    public SubdomainStatisticsFragment$e$a$a(com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$d item, android.view.View view) {
        super(1);
        this.e = item;
        this.i = view;
    }

    public final void a(w4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$chart");
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$d item2 = this.e;
        java.util.Collection collection = item2.c();
        android.view.View view = this.i;
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$d item3 = this.e;
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$a$a$a item4 = new com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$a$a$a(view, item3);
        item.a(collection, (kotlin.jvm.functions.Function1) item4);
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$d item5 = this.e;
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$a$a$b item6 = new com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$e$a$a$b(item5);
        item.c((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        w4.b item = (w4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
