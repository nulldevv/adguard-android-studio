package com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt */
public final class AdBlockingFragment$c extends N4.q {
    public final boolean g;
    public final X4.a h;
    public final com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment i;

    public AdBlockingFragment$c(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment adBlockingFragment, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$a(colorStrategy, flag, adBlockingFragment), (t7.a) null, (kotlin.jvm.functions.Function1) com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$b.e, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.i = adBlockingFragment;
        this.g = flag;
        this.h = colorStrategy;
    }

    public static final boolean i(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c item) {
        return item.g;
    }

    public static final X4.a j(com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$c item) {
        return item.h;
    }
}
