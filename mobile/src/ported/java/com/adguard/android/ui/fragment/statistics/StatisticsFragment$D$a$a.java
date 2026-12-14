package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$D$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.StatisticsFragment$D$a$a e;

    static {
        com.adguard.android.ui.fragment.statistics.StatisticsFragment$D$a$a item = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$D$a$a();
        e = item;
    }

    public StatisticsFragment$D$a$a() {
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
        int value = m2.a.a(period);
        p5.d$a.a((p5.d) constructRTI, value, false, 2, (Object) null);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        com.adguard.android.storage.DatePeriod datePeriod = (com.adguard.android.storage.DatePeriod) object2;
        this.a(constructRTI, datePeriod);
        e7.E item = e7.E.a;
        return item;
    }
}
