package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment$b e;

    public PreferencesFragment$q(com.adguard.android.ui.fragment.preferences.PreferencesFragment$b item) {
        super(2);
        this.e = item;
    }

    public final void a(double value, int value2) {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment$b item = this.e;
        item.a(value);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        double value = number.doubleValue();
        Number number2 = (Number) object2;
        int value2 = number2.intValue();
        this.a(value, value2);
        e7.E item = e7.E.a;
        return item;
    }
}
