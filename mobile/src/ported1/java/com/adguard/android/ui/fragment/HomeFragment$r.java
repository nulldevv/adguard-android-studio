package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;
    public final androidx.recyclerview.widget.RecyclerView i;
    public final android.view.View j;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView k;

    public HomeFragment$r(com.adguard.android.ui.fragment.HomeFragment homeFragment, androidx.recyclerview.widget.RecyclerView recyclerView, android.view.View view, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        super(1);
        this.e = homeFragment;
        this.i = recyclerView;
        this.j = view;
        this.k = animationView;
    }

    public final void a(C5.a holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.HomeFragment.A(homeFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.HomeFragment homeFragment2 = this.e;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.i;
            android.view.View view = this.j;
            N4.Q item2 = com.adguard.android.ui.fragment.HomeFragment.U(homeFragment2, recyclerView, view, holder);
            com.adguard.android.ui.fragment.HomeFragment.S(homeFragment2, item2);
            h5.a item3 = h5.a.a;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.k;
            android.view.View[] array = new android.view.View[1];
            array[0] = animationView;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.i;
            android.view.View[] array2 = new android.view.View[1];
            array2[0] = recyclerView2;
            h5.a.r(item3, array, false, array2, false, (t7.a) null, 26, (Object) null);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        C5.a item = (C5.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
