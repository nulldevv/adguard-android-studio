package com.adguard.android.ui.fragment.preferences;
import e7.E;
import e.f;
import I2.P$a;

/** PreferencesFragment.kt */
public final class PreferencesFragment$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;
    public final android.view.View i;

    public PreferencesFragment$o(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment, android.view.View view) {
        super(1);
        this.e = preferencesFragment;
        this.i = view;
    }

    public final void a(P$a configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        android.view.View view = this.i;
        int value = f.i7;
        android.view.View view2 = view.findViewById(value);
        com.adguard.android.ui.fragment.preferences.PreferencesFragment.J(preferencesFragment, view2, configuration);
    }

    public Object invoke(Object object) {
        P$a item = (P$a) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
