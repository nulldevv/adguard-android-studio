package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.model.Card e;

    public HomeFragment$g$b(com.adguard.android.model.Card card) {
        super(1);
        this.e = card;
    }

    public final Boolean a(com.adguard.android.ui.fragment.HomeFragment$g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.model.Card card = com.adguard.android.ui.fragment.HomeFragment$g.i(it);
        com.adguard.android.model.Card card2 = this.e;
        if (card != card2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.HomeFragment$g item = (com.adguard.android.ui.fragment.HomeFragment$g) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
