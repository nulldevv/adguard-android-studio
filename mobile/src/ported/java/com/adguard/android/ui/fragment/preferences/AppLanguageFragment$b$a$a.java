package com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt */
public final class AppLanguageFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final J2.a$a i;
    public final com.adguard.android.ui.fragment.preferences.AppLanguageFragment j;

    public AppLanguageFragment$b$a$a(String text, J2.a$a item, com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment) {
        super(1);
        this.e = text;
        this.i = item;
        this.j = appLanguageFragment;
    }

    public final void a(boolean flag) {
        String text = this.e;
        J2.a$a item = this.i;
        String text2 = item.c();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag2) {
            com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment = this.j;
            J2.a item2 = com.adguard.android.ui.fragment.preferences.AppLanguageFragment.H(appLanguageFragment);
            String text3 = this.e;
            item2.p(text3);
            return;
        }
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
