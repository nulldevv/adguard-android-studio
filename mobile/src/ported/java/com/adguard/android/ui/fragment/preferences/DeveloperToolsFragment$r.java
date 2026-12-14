package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$r extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final I2.s$b e;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment i;

    public DeveloperToolsFragment$r(I2.s$b item, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment) {
        super(2);
        this.e = item;
        this.i = developerToolsFragment;
    }

    public final void a(android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.g((Object) view, "<anonymous parameter 0>");
        I2.s$b item = this.e;
        boolean flag2 = item.j();
        if (flag2) {
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.i;
            I2.s item2 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(developerToolsFragment);
            item2.y(flag);
            return;
        }
        g5.k item3 = g5.k.a;
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment2 = this.i;
        android.content.Context context = ((androidx.fragment.app.Fragment) developerToolsFragment2).getContext();
        Class type = com.adguard.android.ui.activity.PromoActivity.class;
        g5.k.x(item3, context, type, (android.os.Bundle) null, (android.content.Intent) null, (android.net.Uri) null, 0, 60, (Object) null);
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
