package com.adguard.android.ui.fragment.preferences;

/** AboutAppFragment.kt */
public final class AboutAppFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AboutAppFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView j;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView k;

    public AboutAppFragment$e(com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = aboutAppFragment;
        this.i = recyclerView;
        this.j = animationView;
        this.k = collapsingView;
    }

    public final void a(C5.b holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.preferences.AboutAppFragment.B(aboutAppFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
            com.adguard.android.ui.fragment.preferences.AboutAppFragment aboutAppFragment3 = this.e;
            com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a item2 = new com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a(holder, aboutAppFragment3);
            N4.Q item3 = N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item2, 2, (Object) null);
            com.adguard.android.ui.fragment.preferences.AboutAppFragment.G(aboutAppFragment2, item3);
            h5.a item4 = h5.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.j;
            kotlin.jvm.internal.p.f((Object) animationView, "$preloader");
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.k;
            android.view.View[] array = new android.view.View[2];
            array[0] = recyclerView2;
            array[1] = collapsingView;
            h5.a.q(item4, (android.view.View) animationView, array, (t7.a) null, 4, (Object) null);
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
