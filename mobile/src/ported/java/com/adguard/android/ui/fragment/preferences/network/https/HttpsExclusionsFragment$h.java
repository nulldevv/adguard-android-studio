package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt */
public final class HttpsExclusionsFragment$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final android.widget.ImageView i;
    public final android.widget.TextView j;
    public final android.widget.TextView k;
    public final android.view.View l;
    public final androidx.recyclerview.widget.RecyclerView m;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView n;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView o;

    public HttpsExclusionsFragment$h(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, android.widget.ImageView imageView, android.widget.TextView textView, android.widget.TextView textView2, android.view.View view, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = httpsExclusionsFragment;
        this.i = imageView;
        this.j = textView;
        this.k = textView2;
        this.l = view;
        this.m = recyclerView;
        this.n = animationView;
        this.o = collapsingView;
    }

    public static void a(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, android.widget.ImageView imageView, android.widget.TextView textView, android.view.View view) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$h.c(httpsExclusionsFragment, imageView, textView, view);
    }

    public static final void c(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, android.widget.ImageView imageView, android.widget.TextView textView, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) httpsExclusionsFragment, "this$0");
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.F(httpsExclusionsFragment);
        if (httpsFilteringMode != null) {
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.C(httpsExclusionsFragment, httpsFilteringMode);
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.F(httpsExclusionsFragment);
            if (httpsFilteringMode2 != null) {
                kotlin.jvm.internal.p.d((Object) imageView);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.N(httpsExclusionsFragment, imageView, httpsFilteringMode2);
                if (textView == null) {
                    S2.a item = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
                    item.q(httpsFilteringMode2);
                    S2.a item2 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
                    item2.l(httpsFilteringMode2);
                    return;
                }
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.P(httpsExclusionsFragment, textView, httpsFilteringMode2);
                S2.a item3 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
                item3.q(httpsFilteringMode2);
                S2.a item4 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(httpsExclusionsFragment);
                item4.l(httpsFilteringMode2);
                return;
            }
            return;
        }
    }

    public final void b(C5.b configurationHolder) {
        kotlin.jvm.internal.p.g((Object) configurationHolder, "configurationHolder");
        Object object = configurationHolder.a();
        S2.a$a item = (S2.a$a) object;
        if (item != null) {
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = item.c();
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.L(httpsExclusionsFragment, httpsFilteringMode);
            com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = item.c();
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment2 = this.e;
            android.widget.ImageView imageView = this.i;
            kotlin.jvm.internal.p.f((Object) imageView, "$contextMenu");
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.N(httpsExclusionsFragment2, imageView, httpsFilteringMode2);
            android.widget.TextView textView = this.j;
            if (textView == null) {
                android.widget.TextView textView2 = this.k;
                if (textView2 == null) {
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment3 = this.e;
                    N4.Q item2 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.H(httpsExclusionsFragment3);
                    if (item2 == null) {
                        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment4 = this.e;
                        android.view.View view = this.l;
                        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.R(httpsExclusionsFragment4, view, configurationHolder);
                        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment5 = this.e;
                        androidx.recyclerview.widget.RecyclerView recyclerView = this.m;
                        kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
                        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment6 = this.e;
                        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.I(httpsExclusionsFragment6);
                        N4.Q item3 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.O(httpsExclusionsFragment5, configurationHolder, recyclerView, constructLEIT);
                        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.M(httpsExclusionsFragment5, item3);
                        h5.a item4 = h5.a.a;
                        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.n;
                        kotlin.jvm.internal.p.f((Object) animationView, "$preloader");
                        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.m;
                        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.o;
                        android.view.View[] array = new android.view.View[2];
                        array[0] = recyclerView2;
                        array[1] = collapsingView;
                        h5.a.q(item4, (android.view.View) animationView, array, (t7.a) null, 4, (Object) null);
                        return;
                    }
                    item2.a();
                    return;
                }
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment7 = this.e;
                android.widget.ImageView imageView2 = this.i;
                android.widget.TextView textView3 = this.j;
                Z1.d item5 = new Z1.d(httpsExclusionsFragment7, imageView2, textView3);
                ((android.view.View) textView2).setOnClickListener((android.view.View.OnClickListener) item5);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment8 = this.e;
                N4.Q item6 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.H(httpsExclusionsFragment8);
                if (item6 == null) {
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment9 = this.e;
                    android.view.View view2 = this.l;
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.R(httpsExclusionsFragment9, view2, configurationHolder);
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment10 = this.e;
                    androidx.recyclerview.widget.RecyclerView recyclerView3 = this.m;
                    kotlin.jvm.internal.p.f((Object) recyclerView3, "$recyclerView");
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment11 = this.e;
                    com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.I(httpsExclusionsFragment11);
                    N4.Q item7 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.O(httpsExclusionsFragment10, configurationHolder, recyclerView3, constructLEIT2);
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.M(httpsExclusionsFragment10, item7);
                    h5.a item8 = h5.a.a;
                    com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = this.n;
                    kotlin.jvm.internal.p.f((Object) animationView2, "$preloader");
                    androidx.recyclerview.widget.RecyclerView recyclerView4 = this.m;
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.o;
                    android.view.View[] array2 = new android.view.View[2];
                    array2[0] = recyclerView4;
                    array2[1] = collapsingView2;
                    h5.a.q(item8, (android.view.View) animationView2, array2, (t7.a) null, 4, (Object) null);
                    return;
                }
                item6.a();
                return;
            }
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment12 = this.e;
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.P(httpsExclusionsFragment12, textView, httpsFilteringMode2);
            android.widget.TextView textView4 = this.k;
            if (textView4 == null) {
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment13 = this.e;
                N4.Q item9 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.H(httpsExclusionsFragment13);
                if (item9 == null) {
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment14 = this.e;
                    android.view.View view3 = this.l;
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.R(httpsExclusionsFragment14, view3, configurationHolder);
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment15 = this.e;
                    androidx.recyclerview.widget.RecyclerView recyclerView5 = this.m;
                    kotlin.jvm.internal.p.f((Object) recyclerView5, "$recyclerView");
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment16 = this.e;
                    com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.I(httpsExclusionsFragment16);
                    N4.Q item10 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.O(httpsExclusionsFragment15, configurationHolder, recyclerView5, constructLEIT3);
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.M(httpsExclusionsFragment15, item10);
                    h5.a item11 = h5.a.a;
                    com.adguard.mobile.multikit.common.ui.view.AnimationView animationView3 = this.n;
                    kotlin.jvm.internal.p.f((Object) animationView3, "$preloader");
                    androidx.recyclerview.widget.RecyclerView recyclerView6 = this.m;
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView3 = this.o;
                    android.view.View[] array3 = new android.view.View[2];
                    array3[0] = recyclerView6;
                    array3[1] = collapsingView3;
                    h5.a.q(item11, (android.view.View) animationView3, array3, (t7.a) null, 4, (Object) null);
                    return;
                }
                item9.a();
                return;
            }
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment17 = this.e;
            android.widget.ImageView imageView3 = this.i;
            android.widget.TextView textView5 = this.j;
            Z1.d item12 = new Z1.d(httpsExclusionsFragment17, imageView3, textView5);
            ((android.view.View) textView4).setOnClickListener((android.view.View.OnClickListener) item12);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment18 = this.e;
            N4.Q item13 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.H(httpsExclusionsFragment18);
            if (item13 == null) {
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment19 = this.e;
                android.view.View view4 = this.l;
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.R(httpsExclusionsFragment19, view4, configurationHolder);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment20 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView7 = this.m;
                kotlin.jvm.internal.p.f((Object) recyclerView7, "$recyclerView");
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment21 = this.e;
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.I(httpsExclusionsFragment21);
                N4.Q item14 = com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.O(httpsExclusionsFragment20, configurationHolder, recyclerView7, constructLEIT4);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.M(httpsExclusionsFragment20, item14);
                h5.a item15 = h5.a.a;
                com.adguard.mobile.multikit.common.ui.view.AnimationView animationView4 = this.n;
                kotlin.jvm.internal.p.f((Object) animationView4, "$preloader");
                androidx.recyclerview.widget.RecyclerView recyclerView8 = this.m;
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView4 = this.o;
                android.view.View[] array4 = new android.view.View[2];
                array4[0] = recyclerView8;
                array4[1] = collapsingView4;
                h5.a.q(item15, (android.view.View) animationView4, array4, (t7.a) null, 4, (Object) null);
                return;
            }
            item13.a();
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
