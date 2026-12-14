package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$h$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.HomeFragment e;

    public HomeFragment$h$d(com.adguard.android.ui.fragment.HomeFragment homeFragment) {
        super(0);
        this.e = homeFragment;
    }

    public final android.content.Context a() {
        com.adguard.android.ui.fragment.HomeFragment homeFragment = this.e;
        android.content.Context context = ((androidx.fragment.app.Fragment) homeFragment).getContext();
        if (context == null) {
            return null;
        }
        b2.a item = b2.a.a;
        item.a(context);
        return context;
    }

    public Object invoke() {
        android.content.Context context = this.a();
        return context;
    }
}
