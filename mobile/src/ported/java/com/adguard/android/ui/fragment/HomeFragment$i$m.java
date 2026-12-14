package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$i$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.HomeFragment$i e;

    public HomeFragment$i$m(com.adguard.android.ui.fragment.HomeFragment$i item) {
        super(1);
        this.e = item;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object it) {
        kotlin.jvm.internal.p.g(it, "it");
        com.adguard.android.ui.fragment.HomeFragment$i item = this.e;
        item.w();
        com.adguard.android.ui.fragment.HomeFragment$i item2 = this.e;
        com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch animatedSwitch = item2.n();
        ((android.view.View) animatedSwitch).setAlpha(0.0f);
        com.adguard.android.ui.fragment.HomeFragment$i item3 = this.e;
        android.widget.TextView textView = com.adguard.android.ui.fragment.HomeFragment$i.h(item3);
        ((android.view.View) textView).setAlpha(0.0f);
        com.adguard.android.ui.fragment.HomeFragment$i item4 = this.e;
        android.widget.TextView textView2 = com.adguard.android.ui.fragment.HomeFragment$i.g(item4);
        ((android.view.View) textView2).setAlpha(0.0f);
    }
}
