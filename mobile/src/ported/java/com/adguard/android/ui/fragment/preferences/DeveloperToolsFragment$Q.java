package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$Q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment e;

    public DeveloperToolsFragment$Q(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(1);
        this.e = developerToolsFragment;
    }

    public final void a(O2.j state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        boolean flag = state.b();
        if (!flag) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.e;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.I(developerToolsFragment);
    }

    public Object invoke(Object object) {
        O2.j item = (O2.j) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
