package com.adguard.android.ui.fragment.preferences.network;

/** NetworkSettingsFragment.kt */
public final class NetworkSettingsFragment$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public NetworkSettingsFragment$a(Object object) {
        super(2, object, com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
    }

    public final void b(int value, android.os.Bundle bundle) {
        Object object = this.receiver;
        com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment networkSettingsFragment = (com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment) object;
        com.adguard.android.ui.fragment.preferences.network.NetworkSettingsFragment.D(networkSettingsFragment, value, bundle);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.b(value, bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
