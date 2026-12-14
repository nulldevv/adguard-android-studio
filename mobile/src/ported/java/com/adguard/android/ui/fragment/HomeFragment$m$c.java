package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class HomeFragment$m$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public HomeFragment$m$c(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(com.adguard.android.ui.fragment.HomeFragment$m it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = com.adguard.android.ui.fragment.HomeFragment$m.i(it);
        int value2 = this.e;
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.HomeFragment$m item = (com.adguard.android.ui.fragment.HomeFragment$m) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
