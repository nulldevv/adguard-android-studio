package com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt */
public final class ApplicationStatisticsFragment$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment e;

    public ApplicationStatisticsFragment$p(com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment) {
        super(1);
        this.e = applicationStatisticsFragment;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.G(applicationStatisticsFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment2 = this.e;
            N4.Q item2 = com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.M(applicationStatisticsFragment2, it);
            com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.L(applicationStatisticsFragment2, item2);
            h5.a item3 = h5.a.a;
            com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment3 = this.e;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.E(applicationStatisticsFragment3);
            if (animationView != null) {
                com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment4 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.F(applicationStatisticsFragment4);
                if (recyclerView != null) {
                    h5.a.p(item3, (android.view.View) animationView, (android.view.View) recyclerView, (t7.a) null, 4, (Object) null);
                    return;
                }
                kotlin.jvm.internal.p.x("recycler");
                h5.a.p(item3, (android.view.View) animationView, (android.view.View) null, (t7.a) null, 4, (Object) null);
                return;
            }
            kotlin.jvm.internal.p.x("progress");
            com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment applicationStatisticsFragment5 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.F(applicationStatisticsFragment5);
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
