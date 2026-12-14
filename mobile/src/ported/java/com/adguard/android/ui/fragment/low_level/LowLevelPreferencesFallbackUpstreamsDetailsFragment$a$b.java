package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFallbackUpstreamsDetailsFragment.kt */
public final class LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.DnsFallbackUpstreamsType e;

    public LowLevelPreferencesFallbackUpstreamsDetailsFragment$a$b(com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType) {
        super(1);
        this.e = dnsFallbackUpstreamsType;
    }

    public final Boolean a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType = this.e;
        com.adguard.android.storage.DnsFallbackUpstreamsType dnsFallbackUpstreamsType2 = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a.j(it);
        if (dnsFallbackUpstreamsType != dnsFallbackUpstreamsType2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a item = (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFallbackUpstreamsDetailsFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
