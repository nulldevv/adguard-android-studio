package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
public final class LowLevelPreferencesFilterSecureDnsDetailsFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment e;
    public final com.adguard.android.storage.FilterSecureDnsType i;

    public LowLevelPreferencesFilterSecureDnsDetailsFragment$c(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment lowLevelPreferencesFilterSecureDnsDetailsFragment, com.adguard.android.storage.FilterSecureDnsType filterSecureDnsType) {
        super(1);
        this.e = lowLevelPreferencesFilterSecureDnsDetailsFragment;
        this.i = filterSecureDnsType;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment lowLevelPreferencesFilterSecureDnsDetailsFragment = this.e;
        P2.d item = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment.C(lowLevelPreferencesFilterSecureDnsDetailsFragment);
        com.adguard.android.storage.FilterSecureDnsType filterSecureDnsType = this.i;
        item.k(filterSecureDnsType);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
