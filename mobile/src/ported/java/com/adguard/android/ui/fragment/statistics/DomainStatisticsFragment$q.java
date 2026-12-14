package com.adguard.android.ui.fragment.statistics;

/** DomainStatisticsFragment.kt */
public final class DomainStatisticsFragment$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment e;

    public DomainStatisticsFragment$q(com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment) {
        super(1);
        this.e = domainStatisticsFragment;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.C(domainStatisticsFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment2 = this.e;
            N4.Q item2 = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.H(domainStatisticsFragment2, it);
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.G(domainStatisticsFragment2, item2);
            h5.a item3 = h5.a.a;
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment3 = this.e;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.A(domainStatisticsFragment3);
            if (animationView != null) {
                com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment4 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.B(domainStatisticsFragment4);
                if (recyclerView != null) {
                    h5.a.p(item3, (android.view.View) animationView, (android.view.View) recyclerView, (t7.a) null, 4, (Object) null);
                    return;
                }
                kotlin.jvm.internal.p.x("recycler");
                h5.a.p(item3, (android.view.View) animationView, (android.view.View) null, (t7.a) null, 4, (Object) null);
                return;
            }
            kotlin.jvm.internal.p.x("progress");
            com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment domainStatisticsFragment5 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.B(domainStatisticsFragment5);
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
