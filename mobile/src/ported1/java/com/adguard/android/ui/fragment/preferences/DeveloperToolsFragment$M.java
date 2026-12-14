package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$M extends kotlin.jvm.internal.a implements kotlin.jvm.functions.Function1 {
    public DeveloperToolsFragment$M(Object object) {
        super(1, object, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
    }

    public final void a(int value) {
        Object object = this.e;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = (com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment) object;
        Z4.k.p((Z4.k) developerToolsFragment, value, (android.os.Bundle) null, 2, (Object) null);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        e7.E item = e7.E.a;
        return item;
    }
}
