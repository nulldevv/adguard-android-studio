package com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt */
public final class AppLanguageFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppLanguageFragment e;
    public final J2.a$a i;

    public AppLanguageFragment$e(com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment, J2.a$a item) {
        super(1);
        this.e = appLanguageFragment;
        this.i = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        J2.a$a item2 = this.i;
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment = this.e;
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a item3 = new com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$a(item2, appLanguageFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment2 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.preferences.AppLanguageFragment.G(appLanguageFragment2);
        if (constructLEIT == null) {
            return;
        }
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment appLanguageFragment3 = this.e;
        com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$b item4 = new com.adguard.android.ui.fragment.preferences.AppLanguageFragment$e$b(appLanguageFragment3);
        ((N4.a) item).z(constructLEIT, (kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
