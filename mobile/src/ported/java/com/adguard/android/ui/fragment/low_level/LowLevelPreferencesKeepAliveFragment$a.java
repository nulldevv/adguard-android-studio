package com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesKeepAliveFragment.kt */
public final class LowLevelPreferencesKeepAliveFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment e;

    public LowLevelPreferencesKeepAliveFragment$a(com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment lowLevelPreferencesKeepAliveFragment) {
        super(1);
        this.e = lowLevelPreferencesKeepAliveFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment lowLevelPreferencesKeepAliveFragment = this.e;
        Y0.c item = com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment.B(lowLevelPreferencesKeepAliveFragment);
        item.T3(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
