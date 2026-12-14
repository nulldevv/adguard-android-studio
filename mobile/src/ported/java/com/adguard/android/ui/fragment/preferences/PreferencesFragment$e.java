package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;

    public PreferencesFragment$e(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment) {
        super(2);
        this.e = preferencesFragment;
    }

    public final void a(int value, android.os.Bundle bundle) {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        androidx.navigation.NavController navController = com.adguard.mobile.multikit.common.ui.extension.i.c((androidx.fragment.app.Fragment) preferencesFragment);
        if (navController == null) {
            com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment2 = this.e;
            com.adguard.android.ui.fragment.preferences.PreferencesFragment.F(preferencesFragment2, value, bundle);
            return;
        }
        androidx.navigation.NavDestination navDestination = navController.getCurrentDestination();
        if (navDestination == null) {
            com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment3 = this.e;
            com.adguard.android.ui.fragment.preferences.PreferencesFragment.F(preferencesFragment3, value, bundle);
            return;
        }
        int value2 = navDestination.getId();
        if (value2 != value) {
            com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment4 = this.e;
            com.adguard.android.ui.fragment.preferences.PreferencesFragment.F(preferencesFragment4, value, bundle);
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        android.os.Bundle bundle = (android.os.Bundle) object2;
        this.a(value, bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
