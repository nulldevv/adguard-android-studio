package com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt */
public final class PreferencesFragment$x$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;

    public PreferencesFragment$x$c$a(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment) {
        super(0);
        this.e = preferencesFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        I2.P item = com.adguard.android.ui.fragment.preferences.PreferencesFragment.E(preferencesFragment);
        String text = item.N();
        g5.k item2 = g5.k.a;
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment2 = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) preferencesFragment2).requireActivity();
        kotlin.jvm.internal.p.f((Object) fragmentActivity, "requireActivity(...)");
        item2.r((android.content.Context) fragmentActivity, text);
    }
}
