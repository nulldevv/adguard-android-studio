package com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt */
public final class SubdomainStatisticsFragment$q$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.storage.DatePeriod e;
    public final com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment i;
    public final String j;
    public final String k;
    public final String l;

    public SubdomainStatisticsFragment$q$a$b(com.adguard.android.storage.DatePeriod datePeriod, com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment, String text, String text2, String text3) {
        super(2);
        this.e = datePeriod;
        this.i = subdomainStatisticsFragment;
        this.j = text;
        this.k = text2;
        this.l = text3;
    }

    public final void a(com.adguard.android.storage.DatePeriod newPeriod, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) newPeriod, "newPeriod");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.storage.DatePeriod datePeriod = this.e;
        if (newPeriod != datePeriod) {
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment = this.i;
            V2.n item = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.D(subdomainStatisticsFragment);
            String text = this.j;
            String text2 = this.k;
            String text3 = this.l;
            item.j(newPeriod, text, text2, text3);
            ((y4.d) dialog).dismiss();
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.storage.DatePeriod datePeriod = (com.adguard.android.storage.DatePeriod) object;
        y4.b item = (y4.b) object2;
        this.a(datePeriod, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
