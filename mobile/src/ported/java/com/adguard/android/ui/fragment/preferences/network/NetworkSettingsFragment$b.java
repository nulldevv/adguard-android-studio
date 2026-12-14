package com.adguard.android.ui.fragment.preferences.network;

/** NetworkSettingsFragment.kt */
public final class NetworkSettingsFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView j;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView k;

    public NetworkSettingsFragment$b(com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment networkSettingsFragment, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(1);
        this.e = networkSettingsFragment;
        this.i = recyclerView;
        this.j = animationView;
        this.k = collapsingView;
    }

    public final void a(C5.b rowsHolder) {
        kotlin.jvm.internal.p.g((Object) rowsHolder, "rowsHolder");
        com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment networkSettingsFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment.C(networkSettingsFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment networkSettingsFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
            kotlin.jvm.internal.p.f((Object) recyclerView, "$recyclerView");
            com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment networkSettingsFragment3 = this.e;
            com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$b$a item2 = new com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment$b$a(rowsHolder, networkSettingsFragment3);
            N4.Q item3 = N4.K.d(recyclerView, (N4.T) null, (kotlin.jvm.functions.Function1) item2, 2, (Object) null);
            com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment.E(networkSettingsFragment2, item3);
            h5.a item4 = h5.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.j;
            android.view.View[] array = new android.view.View[1];
            array[0] = animationView;
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.k;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
            android.view.View[] array2 = new android.view.View[2];
            array2[0] = collapsingView;
            array2[1] = recyclerView2;
            h5.a.r(item4, array, false, array2, false, (t7.a) null, 26, (Object) null);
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
