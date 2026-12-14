package com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt */
public final class StatisticsFragment$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.statistics.StatisticsFragment e;
    public final android.widget.ImageView i;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView j;
    public final android.widget.ImageView k;

    public StatisticsFragment$u(com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment, android.widget.ImageView imageView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView, android.widget.ImageView imageView2) {
        super(1);
        this.e = statisticsFragment;
        this.i = imageView;
        this.j = collapsingView;
        this.k = imageView2;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment = this.e;
        android.widget.ImageView imageView = this.i;
        kotlin.jvm.internal.p.f((Object) imageView, "$datePeriodOption");
        com.adguard.android.ui.fragment.statistics.StatisticsFragment.O(statisticsFragment, imageView, it);
        com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment2 = this.e;
        N4.Q item = com.adguard.android.ui.fragment.statistics.StatisticsFragment.H(statisticsFragment2);
        if (item == null) {
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment3 = this.e;
            N4.Q item2 = com.adguard.android.ui.fragment.statistics.StatisticsFragment.N(statisticsFragment3, it);
            com.adguard.android.ui.fragment.statistics.StatisticsFragment.M(statisticsFragment3, item2);
            h5.a item3 = h5.a.a;
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment4 = this.e;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = com.adguard.android.ui.fragment.statistics.StatisticsFragment.F(statisticsFragment4);
            if (animationView != null) {
                com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment5 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.statistics.StatisticsFragment.G(statisticsFragment5);
                if (recyclerView != null) {
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.j;
                    android.widget.ImageView imageView2 = this.k;
                    android.widget.ImageView imageView3 = this.i;
                    android.view.View[] array = new android.view.View[4];
                    array[0] = recyclerView;
                    array[1] = collapsingView;
                    array[2] = imageView2;
                    array[3] = imageView3;
                    com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a item4 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a(imageView2, imageView3);
                    item3.n((android.view.View) animationView, array, (t7.a) item4);
                    com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment6 = this.e;
                    android.widget.ImageView imageView4 = this.k;
                    kotlin.jvm.internal.p.f((Object) imageView4, "$option");
                    com.adguard.android.ui.fragment.statistics.StatisticsFragment.P(statisticsFragment6, (android.view.View) imageView4);
                    return;
                }
                kotlin.jvm.internal.p.x("recycler");
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.j;
                android.widget.ImageView imageView5 = this.k;
                android.widget.ImageView imageView6 = this.i;
                android.view.View[] array2 = new android.view.View[4];
                array2[0] = null;
                array2[1] = collapsingView2;
                array2[2] = imageView5;
                array2[3] = imageView6;
                com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a item5 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a(imageView5, imageView6);
                item3.n((android.view.View) animationView, array2, (t7.a) item5);
                com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment7 = this.e;
                android.widget.ImageView imageView7 = this.k;
                kotlin.jvm.internal.p.f((Object) imageView7, "$option");
                com.adguard.android.ui.fragment.statistics.StatisticsFragment.P(statisticsFragment7, (android.view.View) imageView7);
                return;
            }
            kotlin.jvm.internal.p.x("progress");
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment8 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = com.adguard.android.ui.fragment.statistics.StatisticsFragment.G(statisticsFragment8);
            if (recyclerView2 != null) {
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView3 = this.j;
                android.widget.ImageView imageView8 = this.k;
                android.widget.ImageView imageView9 = this.i;
                android.view.View[] array3 = new android.view.View[4];
                array3[0] = recyclerView2;
                array3[1] = collapsingView3;
                array3[2] = imageView8;
                array3[3] = imageView9;
                com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a item6 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a(imageView8, imageView9);
                item3.n((android.view.View) null, array3, (t7.a) item6);
                com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment9 = this.e;
                android.widget.ImageView imageView10 = this.k;
                kotlin.jvm.internal.p.f((Object) imageView10, "$option");
                com.adguard.android.ui.fragment.statistics.StatisticsFragment.P(statisticsFragment9, (android.view.View) imageView10);
                return;
            }
            kotlin.jvm.internal.p.x("recycler");
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView4 = this.j;
            android.widget.ImageView imageView11 = this.k;
            android.widget.ImageView imageView12 = this.i;
            android.view.View[] array4 = new android.view.View[4];
            array4[0] = null;
            array4[1] = collapsingView4;
            array4[2] = imageView11;
            array4[3] = imageView12;
            com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a item7 = new com.adguard.android.ui.fragment.statistics.StatisticsFragment$u$a(imageView11, imageView12);
            item3.n((android.view.View) null, array4, (t7.a) item7);
            com.adguard.android.ui.fragment.statistics.StatisticsFragment statisticsFragment10 = this.e;
            android.widget.ImageView imageView13 = this.k;
            kotlin.jvm.internal.p.f((Object) imageView13, "$option");
            com.adguard.android.ui.fragment.statistics.StatisticsFragment.P(statisticsFragment10, (android.view.View) imageView13);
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
