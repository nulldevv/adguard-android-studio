package com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.RecentActivityFragment e;
    public final String i;
    public final android.os.Parcelable j;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView k;

    public RecentActivityFragment$e(com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment, String text, android.os.Parcelable parcelable, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = recentActivityFragment;
        this.i = text;
        this.j = parcelable;
        this.k = collapsingView;
    }

    public final void a(V2.l$g configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.G(recentActivityFragment);
        if (animationView != null) {
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.I(recentActivityFragment2);
            if (recyclerView != null) {
                com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment3 = this.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.J(recentActivityFragment3);
                if (constructLEIT != null) {
                    com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment4 = this.e;
                    C5.c item = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.E(recentActivityFragment4);
                    item.b((Object) configuration);
                    com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment5 = this.e;
                    com.adguard.android.ui.fragment.statistics.RecentActivityFragment.O(recentActivityFragment5, configuration);
                    com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment6 = this.e;
                    com.adguard.android.ui.fragment.statistics.RecentActivityFragment.P(recentActivityFragment6, configuration);
                    com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment7 = this.e;
                    N4.Q item2 = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.H(recentActivityFragment7);
                    if (item2 == null) {
                        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment8 = this.e;
                        C5.c item3 = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.E(recentActivityFragment8);
                        N4.Q item4 = com.adguard.android.ui.fragment.statistics.RecentActivityFragment.S(recentActivityFragment8, item3, recyclerView);
                        com.adguard.android.ui.fragment.statistics.RecentActivityFragment.R(recentActivityFragment8, item4);
                        String text = this.i;
                        if (text == null) {
                            h5.a item5 = h5.a.a;
                            android.view.View[] array = new android.view.View[2];
                            array[0] = recyclerView;
                            array[1] = constructLEIT;
                            android.os.Parcelable parcelable = this.j;
                            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment9 = this.e;
                            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.k;
                            com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e$a item6 = new com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e$a(constructLEIT, parcelable, recyclerView, recentActivityFragment9, collapsingView);
                            item5.n((android.view.View) animationView, array, (t7.a) item6);
                            return;
                        }
                        constructLEIT.setText((CharSequence) text);
                        h5.a item7 = h5.a.a;
                        android.view.View[] array2 = new android.view.View[2];
                        array2[0] = recyclerView;
                        array2[1] = constructLEIT;
                        android.os.Parcelable parcelable2 = this.j;
                        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment10 = this.e;
                        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.k;
                        com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e$a item8 = new com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e$a(constructLEIT, parcelable2, recyclerView, recentActivityFragment10, collapsingView2);
                        item7.n((android.view.View) animationView, array2, (t7.a) item8);
                        return;
                    }
                    item2.a();
                    return;
                }
                return;
            }
            return;
        }
    }

    public Object invoke(Object object) {
        V2.l$g item = (V2.l$g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
