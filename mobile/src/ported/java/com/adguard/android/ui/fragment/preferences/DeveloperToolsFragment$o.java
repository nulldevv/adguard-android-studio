package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final I2.s$b e;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment i;

    public DeveloperToolsFragment$o(I2.s$b item, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(2);
        this.e = item;
        this.i = developerToolsFragment;
    }

    public final void a(android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        I2.s$b item = this.e;
        boolean flag2 = item.o();
        if (flag2) {
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.i;
            I2.s item2 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(developerToolsFragment);
            item2.t(flag);
            return;
        }
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment2 = this.i;
        I2.s$b item3 = this.e;
        String text = item3.l();
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.L(developerToolsFragment2, text, view);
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
