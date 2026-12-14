package com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt */
public final class CompanyStatisticsFragment$y$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$a e;

    static {
        com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$a item = new com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y$a$a();
        e = item;
    }

    public CompanyStatisticsFragment$y$a$a() {
        super(2);
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI, com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkType) {
        kotlin.jvm.internal.p.g((Object) constructRTI, "constructRTI");
        kotlin.jvm.internal.p.g((Object) networkType, "networkType");
        android.content.Context context = ((android.view.View) constructRTI).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        String text = g.i.a(networkType, context);
        constructRTI.setMiddleTitle(text);
        constructRTI.setCompoundButtonTalkback(text);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI networkTypeForUI = (com.adguard.android.ui.viewmodel.statistics.support.NetworkTypeForUI) object2;
        this.a(constructRTI, networkTypeForUI);
        e7.E item = e7.E.a;
        return item;
    }
}
