package com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredWebsitesFragment.kt */
public final class HttpsFilteredWebsitesFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.ImageView e;
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment i;
    public final androidx.recyclerview.widget.RecyclerView j;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView k;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView l;

    public HttpsFilteredWebsitesFragment$b(android.widget.ImageView imageView, com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = imageView;
        this.i = httpsFilteredWebsitesFragment;
        this.j = recyclerView;
        this.k = animationView;
        this.l = collapsingView;
    }

    public final void a(C5.b rowsHolder) {
        kotlin.jvm.internal.p.g((Object) rowsHolder, "rowsHolder");
        Object object = rowsHolder.a();
        S2.c$a item = (S2.c$a) object;
        if (item != null) {
            android.widget.ImageView imageView = this.e;
            kotlin.jvm.internal.p.f((Object) imageView, "$icon");
            X4.a item2 = item.a();
            X4.b.g(imageView, item2);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment = this.i;
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment.G(httpsFilteredWebsitesFragment, rowsHolder);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment2 = this.i;
            A2.b item3 = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment.D(httpsFilteredWebsitesFragment2);
            if (item3 == null) {
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment3 = this.i;
                N4.Q item4 = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment.C(httpsFilteredWebsitesFragment3);
                if (item4 == null) {
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment4 = this.i;
                    androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
                    kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment5 = this.i;
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a item5 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a(rowsHolder, httpsFilteredWebsitesFragment5);
                    N4.Q item6 = N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item5, 2, (Object) null);
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment.F(httpsFilteredWebsitesFragment4, item6);
                    h5.a item7 = h5.a.a;
                    com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.k;
                    kotlin.jvm.internal.p.f((Object) animationView, "$preloader");
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.l;
                    androidx.recyclerview.widget.RecyclerView recyclerView2 = this.j;
                    android.view.View[] array = new android.view.View[2];
                    array[0] = collapsingView;
                    array[1] = recyclerView2;
                    h5.a.q(item7, (android.view.View) animationView, array, (t7.a) null, 4, (Object) null);
                    return;
                }
                item4.a();
                return;
            }
            item3.c();
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment6 = this.i;
            N4.Q item8 = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment.C(httpsFilteredWebsitesFragment6);
            if (item8 == null) {
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment7 = this.i;
                androidx.recyclerview.widget.RecyclerView recyclerView3 = this.j;
                kotlin.jvm.internal.p.f((Object) recyclerView3, "$recyclerView");
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment httpsFilteredWebsitesFragment8 = this.i;
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a item9 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment$b$a(rowsHolder, httpsFilteredWebsitesFragment8);
                N4.Q item10 = N4.K.d(recyclerView3, (N4.T) null, (kotlin.jvm.functions.Function1) item9, 2, (Object) null);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredWebsitesFragment.F(httpsFilteredWebsitesFragment7, item10);
                h5.a item11 = h5.a.a;
                com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = this.k;
                kotlin.jvm.internal.p.f((Object) animationView2, "$preloader");
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.l;
                androidx.recyclerview.widget.RecyclerView recyclerView4 = this.j;
                android.view.View[] array2 = new android.view.View[2];
                array2[0] = collapsingView2;
                array2[1] = recyclerView4;
                h5.a.q(item11, (android.view.View) animationView2, array2, (t7.a) null, 4, (Object) null);
                return;
            }
            item8.a();
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
