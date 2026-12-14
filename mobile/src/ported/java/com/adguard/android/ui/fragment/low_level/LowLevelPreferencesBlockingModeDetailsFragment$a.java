package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt */
public final class LowLevelPreferencesBlockingModeDetailsFragment$a extends N4.y {
    public final com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode g;
    public final com.adguard.android.ui.preferences.catalog.BlockingModeType h;
    public final boolean i;
    public final X4.a j;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment k;

    public LowLevelPreferencesBlockingModeDetailsFragment$a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment, CharSequence title, com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode, com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a(title, blockingMode, flag, lowLevelPreferencesBlockingModeDetailsFragment, colorStrategy, blockingModeType), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$b(blockingMode), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) title, "title");
        kotlin.jvm.internal.p.g((Object) blockingMode, "blockingMode");
        kotlin.jvm.internal.p.g((Object) blockingModeType, "blockingModeType");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.k = lowLevelPreferencesBlockingModeDetailsFragment;
        this.g = blockingMode;
        this.h = blockingModeType;
        this.i = flag;
        this.j = colorStrategy;
    }

    public static final com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode i(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item) {
        return item.g;
    }

    public static final X4.a j(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item) {
        return item.j;
    }

    public static final boolean k(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item) {
        return item.i;
    }
}
