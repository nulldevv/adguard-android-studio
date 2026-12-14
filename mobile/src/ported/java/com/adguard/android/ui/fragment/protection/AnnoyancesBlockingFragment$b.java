package com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt */
public final class AnnoyancesBlockingFragment$b extends N4.x {
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a g;
    public final C5.a h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment j;

    public AnnoyancesBlockingFragment$b(com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment annoyancesBlockingFragment, com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a annoyancesFilterConfiguration, C5.a enabledHolder, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$a(annoyancesFilterConfiguration, colorStrategy, enabledHolder, annoyancesBlockingFragment), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$b(annoyancesFilterConfiguration), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b$c(enabledHolder, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) annoyancesFilterConfiguration, "annoyancesFilterConfiguration");
        kotlin.jvm.internal.p.g((Object) enabledHolder, "enabledHolder");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.j = annoyancesBlockingFragment;
        this.g = annoyancesFilterConfiguration;
        this.h = enabledHolder;
        this.i = colorStrategy;
    }

    public final com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a i() {
        return this.g;
    }

    public final X4.a j() {
        return this.i;
    }

    public final C5.a k() {
        return this.h;
    }
}
