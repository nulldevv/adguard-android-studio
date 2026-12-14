package com.adguard.android.ui.fragment.protection.private_browser;

/** PrivateBrowserSettingsFragment.kt */
public final class PrivateBrowserSettingsFragment$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment e;

    public PrivateBrowserSettingsFragment$a$a(com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment privateBrowserSettingsFragment) {
        super(1);
        this.e = privateBrowserSettingsFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment privateBrowserSettingsFragment = this.e;
        I2.S item = com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment.C(privateBrowserSettingsFragment);
        item.h(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
