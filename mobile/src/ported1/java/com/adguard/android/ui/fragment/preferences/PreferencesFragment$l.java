package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$l extends kotlin.jvm.internal.a implements kotlin.jvm.functions.Function1 {
    public PreferencesFragment$l(Object object) {
        super(1, object, com.adguard.android.ui.fragment.preferences.PreferencesFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
    }

    public final void a(int value) {
        Object object = this.e;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = (com.adguard.android.ui.fragment.preferences.PreferencesFragment) object;
        Z4.k.p((Z4.k) preferencesFragment, value, (android.os.Bundle) null, 2, (Object) null);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        e7.E item = e7.E.a;
        return item;
    }
}
