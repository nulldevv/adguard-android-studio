package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBootstrapUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.DnsBootstrapUpstreamsType e;

    public LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$b(com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType) {
        super(1);
        this.e = dnsBootstrapUpstreamsType;
    }

    public final Boolean a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.e;
        com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType2 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a.i(it);
        if (dnsBootstrapUpstreamsType != dnsBootstrapUpstreamsType2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item = (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
