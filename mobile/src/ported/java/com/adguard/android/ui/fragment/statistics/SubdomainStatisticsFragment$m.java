package com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt */
public final class SubdomainStatisticsFragment$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment e;

    public SubdomainStatisticsFragment$m(com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment) {
        super(1);
        this.e = subdomainStatisticsFragment;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.C(subdomainStatisticsFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment2 = this.e;
            N4.Q item2 = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.H(subdomainStatisticsFragment2, it);
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.G(subdomainStatisticsFragment2, item2);
            h5.a item3 = h5.a.a;
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment3 = this.e;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.A(subdomainStatisticsFragment3);
            if (animationView != null) {
                com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment4 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.B(subdomainStatisticsFragment4);
                if (recyclerView != null) {
                    h5.a.p(item3, (android.view.View) animationView, (android.view.View) recyclerView, (t7.a) null, 4, (Object) null);
                    return;
                }
                kotlin.jvm.internal.p.x("recycler");
                h5.a.p(item3, (android.view.View) animationView, (android.view.View) null, (t7.a) null, 4, (Object) null);
                return;
            }
            kotlin.jvm.internal.p.x("progress");
            com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment subdomainStatisticsFragment5 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.B(subdomainStatisticsFragment5);
            if (recyclerView2 != null) {
                h5.a.p(item3, (android.view.View) null, (android.view.View) recyclerView2, (t7.a) null, 4, (Object) null);
                return;
            }
            kotlin.jvm.internal.p.x("recycler");
            h5.a.p(item3, (android.view.View) null, (android.view.View) null, (t7.a) null, 4, (Object) null);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
