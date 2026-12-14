package com.adguard.android.ui.fragment.statistics;

/** DomainStatisticsFragment.kt */
public final class DomainStatisticsFragment$u$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.storage.DatePeriod e;
    public final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment i;
    public final String j;
    public final String k;

    public DomainStatisticsFragment$u$a$b(com.adguard.android.storage.DatePeriod datePeriod, com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment, String text, String text2) {
        super(2);
        this.e = datePeriod;
        this.i = domainStatisticsFragment;
        this.j = text;
        this.k = text2;
    }

    public final void a(com.adguard.android.storage.DatePeriod newPeriod, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) newPeriod, "newPeriod");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.storage.DatePeriod datePeriod = this.e;
        if (newPeriod != datePeriod) {
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment = this.i;
            V2.j item = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.D(domainStatisticsFragment);
            String text = this.j;
            String text2 = this.k;
            item.j(newPeriod, text, text2);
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
