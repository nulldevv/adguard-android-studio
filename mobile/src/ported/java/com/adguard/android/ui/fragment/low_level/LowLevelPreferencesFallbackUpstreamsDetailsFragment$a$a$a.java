package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment e;
    public final com.adguard.android.storage.DnsFallbackUpstreamsType i;

    public LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$a$a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment, com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType) {
        super(1);
        this.e = lowLevelPreferencesFallbackUpstreamsDetailsFragment;
        this.i = dnsFallbackUpstreamsType;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment lowLevelPreferencesFallbackUpstreamsDetailsFragment = this.e;
        P2.c item = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment.F(lowLevelPreferencesFallbackUpstreamsDetailsFragment);
        com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType = this.i;
        item.p(dnsFallbackUpstreamsType);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
