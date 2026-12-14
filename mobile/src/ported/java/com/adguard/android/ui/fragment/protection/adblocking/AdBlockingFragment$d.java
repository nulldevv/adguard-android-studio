package com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$d extends N4.v {
    public final java.util.List g;
    public final X4.a h;
    public final com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment i;

    public AdBlockingFragment$d(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment, java.util.List enabledFilters, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d$a(colorStrategy, adBlockingFragment, enabledFilters), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d$c(enabledFilters, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) enabledFilters, "enabledFilters");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.i = adBlockingFragment;
        this.g = enabledFilters;
        this.h = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d item) {
        return item.h;
    }

    public static final java.util.List j(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$d item) {
        return item.g;
    }
}
