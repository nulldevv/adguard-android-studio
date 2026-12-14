package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$u extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment e;

    public DeveloperToolsFragment$u(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(1);
        this.e = developerToolsFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.e;
        I2.s item = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(developerToolsFragment);
        item.z(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
