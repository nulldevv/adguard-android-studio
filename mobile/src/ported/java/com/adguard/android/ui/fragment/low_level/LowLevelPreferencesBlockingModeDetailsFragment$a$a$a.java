package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt */
public final class LowLevelPreferencesBlockingModeDetailsFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment e;
    public final com.adguard.android.ui.preferences.catalog.BlockingModeType i;
    public final com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode j;

    public LowLevelPreferencesBlockingModeDetailsFragment$a$a$a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment, com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType, com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode) {
        super(1);
        this.e = lowLevelPreferencesBlockingModeDetailsFragment;
        this.i = blockingModeType;
        this.j = blockingMode;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment lowLevelPreferencesBlockingModeDetailsFragment = this.e;
        P2.a item = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.I(lowLevelPreferencesBlockingModeDetailsFragment);
        com.adguard.android.ui.preferences.catalog.BlockingModeType blockingModeType = this.i;
        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = this.j;
        item.m(blockingModeType, blockingMode);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
