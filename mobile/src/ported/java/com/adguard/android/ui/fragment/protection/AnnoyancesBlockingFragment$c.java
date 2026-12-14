package com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt */
public final class AnnoyancesBlockingFragment$c extends N4.v {
    public final java.util.List g;
    public final X4.a h;
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment i;

    public AnnoyancesBlockingFragment$c(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment, java.util.List enabledFilters, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c$a(colorStrategy, annoyancesBlockingFragment, enabledFilters), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c$c(enabledFilters, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) enabledFilters, "enabledFilters");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.i = annoyancesBlockingFragment;
        this.g = enabledFilters;
        this.h = colorStrategy;
    }

    public static final java.util.List i(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c item) {
        return item.g;
    }

    public final X4.a j() {
        return this.h;
    }
}
