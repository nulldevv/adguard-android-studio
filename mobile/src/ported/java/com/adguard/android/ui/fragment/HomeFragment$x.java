package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment e;

    public HomeFragment$x(com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(1);
        this.e = homeFragment;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.activity.HttpsCaActivationActivity$a item = com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        com.adguard.android.ui.activity.HttpsCaActivationActivity$a.d(item, (androidx.fragment.app.Fragment) homeFragment, false, (J.q) null, 6, (Object) null);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
