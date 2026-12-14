package com.adguard.android.ui.fragment.preferences;

/** DeveloperToolsFragment.kt */
public final class DeveloperToolsFragment$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final I2.s$b e;
    public final com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment i;
    public final androidx.fragment.app.FragmentActivity j;

    public DeveloperToolsFragment$g(I2.s$b item, com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(2);
        this.e = item;
        this.i = developerToolsFragment;
        this.j = fragmentActivity;
    }

    public final void a(android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        if (!flag) {
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment = this.i;
            I2.s item = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(developerToolsFragment);
            item.p(flag);
            return;
        }
        I2.s$b item2 = this.e;
        java.util.List list = item2.b();
        boolean flag2 = list.isEmpty();
        if (!flag2) {
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment2 = this.i;
            androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
            C5.c item3 = new C5.c((Object) fragmentActivity);
            I2.s$b item4 = this.e;
            java.util.List list2 = item4.b();
            I2.s$b item5 = this.e;
            String text = item5.h();
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment3 = this.i;
            p0.a item6 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.D(developerToolsFragment3);
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$a item7 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$a.e;
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment4 = this.i;
            I2.s$b item8 = this.e;
            com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b item9 = new com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b(developerToolsFragment4, item8, flag);
            u2.g.f((u2.f) developerToolsFragment2, item3, list2, text, item6, view, (t7.a) item7, (t7.a) null, (t7.a) item9, 64, (Object) null);
            return;
        }
        com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment developerToolsFragment5 = this.i;
        I2.s item10 = com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment.G(developerToolsFragment5);
        item10.p(flag);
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
