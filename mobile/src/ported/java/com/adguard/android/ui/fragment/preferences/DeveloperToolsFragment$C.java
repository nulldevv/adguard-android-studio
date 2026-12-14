package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$C extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment e;

    public DeveloperToolsFragment$C(com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(2);
        this.e = developerToolsFragment;
    }

    public final void a(android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.e;
        I2.s item = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(developerToolsFragment);
        item.x(flag);
    }

    public Object invoke(Object object, Object object2) {
        android.view.View view = (android.view.View) object;
        Boolean item = (Boolean) object2;
        boolean flag = item.booleanValue();
        this.a(view, flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
