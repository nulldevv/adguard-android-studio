package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBootstrapUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment e;
    public final com.adguard.android.storage.DnsBootstrapUpstreamsType i;

    public LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$a$a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment, com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType) {
        super(1);
        this.e = lowLevelPreferencesBootstrapUpstreamsDetailsFragment;
        this.i = dnsBootstrapUpstreamsType;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment = this.e;
        P2.b item = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment.E(lowLevelPreferencesBootstrapUpstreamsDetailsFragment);
        com.adguard.android.storage.DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = this.i;
        item.l(dnsBootstrapUpstreamsType);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
