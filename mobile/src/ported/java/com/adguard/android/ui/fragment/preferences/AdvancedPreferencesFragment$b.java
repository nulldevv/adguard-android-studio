package com.adguard.android.ui.fragment.preferences;

/** AdvancedPreferencesFragment.kt */
public final class AdvancedPreferencesFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView j;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView k;

    public AdvancedPreferencesFragment$b(com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment advancedPreferencesFragment, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = advancedPreferencesFragment;
        this.i = recyclerView;
        this.j = animationView;
        this.k = collapsingView;
    }

    public final void a(C5.b rowsHolder) {
        kotlin.jvm.internal.p.g((Object) rowsHolder, "rowsHolder");
        com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment advancedPreferencesFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment.C(advancedPreferencesFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment advancedPreferencesFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
            com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment advancedPreferencesFragment3 = this.e;
            com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment$b$a item2 = new com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment$b$a(rowsHolder, advancedPreferencesFragment3);
            N4.Q item3 = N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item2, 2, (Object) null);
            com.adguard.android.ui.fragment.preferences.AdvancedPreferencesFragment.E(advancedPreferencesFragment2, item3);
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
