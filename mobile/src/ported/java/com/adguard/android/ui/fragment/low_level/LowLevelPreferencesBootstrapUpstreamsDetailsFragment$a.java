package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBootstrapUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a extends N4.y {
    public final com.adguard.android.storage.DnsBootstrapUpstreamsType g;
    public final boolean h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment j;

    public LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment lowLevelPreferencesBootstrapUpstreamsDetailsFragment, int value, com.adguard.android.storage.DnsBootstrapUpstreamsType bootstrapUpstream, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$a(value, flag, lowLevelPreferencesBootstrapUpstreamsDetailsFragment, colorStrategy, bootstrapUpstream), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$b(bootstrapUpstream), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) bootstrapUpstream, "bootstrapUpstream");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.j = lowLevelPreferencesBootstrapUpstreamsDetailsFragment;
        this.g = bootstrapUpstream;
        this.h = flag;
        this.i = colorStrategy;
    }

    public static final com.adguard.android.storage.DnsBootstrapUpstreamsType i(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item) {
        return item.g;
    }

    public static final X4.a j(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item) {
        return item.i;
    }

    public static final boolean k(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBootstrapUpstreamsDetailsFragment$a item) {
        return item.h;
    }
}
