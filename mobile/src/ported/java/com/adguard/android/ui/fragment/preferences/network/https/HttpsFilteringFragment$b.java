package com.adguard.android.ui.fragment.preferences.network.https;
import e7.E;
import e.f;
import X4.a;
import S2.d$a;
import N4.T;
import N4.Q;
import N4.K;
import C5.b;

/** HttpsFilteringFragment.kt */
public final class HttpsFilteringFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment e;
    public final android.view.View i;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView j;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView k;
    public final androidx.recyclerview.widget.RecyclerView l;

    public HttpsFilteringFragment$b(com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment httpsFilteringFragment, android.view.View view, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = httpsFilteringFragment;
        this.i = view;
        this.j = animationView;
        this.k = collapsingView;
        this.l = recyclerView;
    }

    public final void a(b holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        Object object = holder.a();
        d$a item = (d$a) object;
        if (item != null) {
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment httpsFilteringFragment = this.e;
            android.widget.ImageView imageView = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment.D(httpsFilteringFragment);
            if (imageView == null) {
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment httpsFilteringFragment2 = this.e;
                Q item2 = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment.C(httpsFilteringFragment2);
                if (item2 == null) {
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment httpsFilteringFragment3 = this.e;
                    android.view.View view = this.i;
                    int value = f.U7;
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$b$a item3 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$b$a(holder, httpsFilteringFragment3);
                    Q item4 = K.c(view, value, (T) null, (kotlin.jvm.functions.Function1) item3, 4, (Object) null);
                    com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment.F(httpsFilteringFragment3, item4);
                    h5.a item5 = h5.a.a;
                    com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.j;
                    kotlin.jvm.internal.p.f((Object) animationView, "$preloader");
                    com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.k;
                    androidx.recyclerview.widget.RecyclerView recyclerView = this.l;
                    android.view.View[] array = new android.view.View[2];
                    array[0] = collapsingView;
                    array[1] = recyclerView;
                    h5.a.q(item5, (android.view.View) animationView, array, (t7.a) null, 4, (Object) null);
                    return;
                }
                item2.a();
                return;
            }
            a item6 = item.a();
            X4.b.g(imageView, item6);
            com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment httpsFilteringFragment4 = this.e;
            Q item7 = com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment.C(httpsFilteringFragment4);
            if (item7 == null) {
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment httpsFilteringFragment5 = this.e;
                android.view.View view2 = this.i;
                int value2 = f.U7;
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$b$a item8 = new com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment$b$a(holder, httpsFilteringFragment5);
                Q item9 = K.c(view2, value2, (T) null, (kotlin.jvm.functions.Function1) item8, 4, (Object) null);
                com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteringFragment.F(httpsFilteringFragment5, item9);
                h5.a item10 = h5.a.a;
                com.adguard.mobile.multikit.common.ui.view.AnimationView animationView2 = this.j;
                kotlin.jvm.internal.p.f((Object) animationView2, "$preloader");
                com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.k;
                androidx.recyclerview.widget.RecyclerView recyclerView2 = this.l;
                android.view.View[] array2 = new android.view.View[2];
                array2[0] = collapsingView2;
                array2[1] = recyclerView2;
                h5.a.q(item10, (android.view.View) animationView2, array2, (t7.a) null, 4, (Object) null);
                return;
            }
            item7.a();
            return;
        }
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
