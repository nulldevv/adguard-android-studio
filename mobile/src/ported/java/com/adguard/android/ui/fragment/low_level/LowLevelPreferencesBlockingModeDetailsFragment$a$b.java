package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt */
public final class LowLevelPreferencesBlockingModeDetailsFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode e;

    public LowLevelPreferencesBlockingModeDetailsFragment$a$b(com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode) {
        super(1);
        this.e = blockingMode;
    }

    public final Boolean a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = this.e;
        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode2 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a.i(it);
        if (blockingMode != blockingMode2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a item = (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
