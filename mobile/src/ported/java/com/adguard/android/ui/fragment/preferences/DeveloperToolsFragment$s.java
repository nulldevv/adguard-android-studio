package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment e;
    public final androidx.fragment.app.FragmentActivity i;
    public final I2.s$b j;

    public DeveloperToolsFragment$s(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment, androidx.fragment.app.FragmentActivity fragmentActivity, I2.s$b item) {
        super(1);
        this.e = developerToolsFragment;
        this.i = fragmentActivity;
        this.j = item;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.i;
        I2.s$b item = this.j;
        com.adguard.android.storage.LogLevel logLevel = item.k();
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment2 = this.e;
        I2.s item2 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(developerToolsFragment2);
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$s$a item3 = new com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$s$a((Object) item2);
        b2.l0.b((b2.k0) developerToolsFragment, (android.app.Activity) fragmentActivity, logLevel, (kotlin.jvm.functions.Function1) item3, it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
