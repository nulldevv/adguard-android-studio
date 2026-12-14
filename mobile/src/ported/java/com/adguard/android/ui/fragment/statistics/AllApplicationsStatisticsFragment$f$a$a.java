package com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt */
public final class AllApplicationsStatisticsFragment$f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$a e;

    static {
        com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$a item = new com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f$a$a();
        e = item;
    }

    public AllApplicationsStatisticsFragment$f$a$a() {
        super(2);
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI, com.adguard.android.storage.DatePeriod period) {
        kotlin.jvm.internal.p.g((Object) constructRTI, "constructRTI");
        kotlin.jvm.internal.p.g((Object) period, "period");
        android.content.Context context = ((android.view.View) constructRTI).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        String text = g.e.a(period, context);
        constructRTI.setMiddleTitle(text);
        constructRTI.setCompoundButtonTalkback(text);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        com.adguard.android.storage.DatePeriod datePeriod = (com.adguard.android.storage.DatePeriod) object2;
        this.a(constructRTI, datePeriod);
        e7.E item = e7.E.a;
        return item;
    }
}
