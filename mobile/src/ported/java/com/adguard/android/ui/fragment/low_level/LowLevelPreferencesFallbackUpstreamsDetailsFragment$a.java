package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$a extends N4.y {
    public final com.adguard.android.storage.DnsFallbackUpstreamsType g;
    public final boolean h;
    public final X4.a i;
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment j;

    public LowLevelPreferencesFallbackUpstreamsDetailsFragment$a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment, int value, com.adguard.android.storage.DnsFallbackUpstreamsType fallbackUpstream, boolean flag, X4.a colorStrategy) {
        super((t7.o) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$a(value, flag, colorStrategy, lowLevelPreferencesFallbackUpstreamsDetailsFragment, fallbackUpstream), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$b(fallbackUpstream), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$c(flag, colorStrategy), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) fallbackUpstream, "fallbackUpstream");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.j = lowLevelPreferencesFallbackUpstreamsDetailsFragment;
        this.g = fallbackUpstream;
        this.h = flag;
        this.i = colorStrategy;
    }

    public static final X4.a i(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a item) {
        return item.i;
    }

    public static final com.adguard.android.storage.DnsFallbackUpstreamsType j(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a item) {
        return item.g;
    }

    public static final boolean k(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a item) {
        return item.h;
    }
}
