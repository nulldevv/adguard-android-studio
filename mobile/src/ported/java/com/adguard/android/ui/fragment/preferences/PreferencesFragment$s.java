package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;

    public PreferencesFragment$s(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment) {
        super(1);
        this.e = preferencesFragment;
    }

    public final void a(O2.j state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        boolean flag = state.b();
        if (!flag) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment.G(preferencesFragment);
    }

    public Object invoke(Object object) {
        O2.j item = (O2.j) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
