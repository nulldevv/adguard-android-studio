package com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt */
public final class AppsManagementFragment$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.preferences.AppsManagementFragment e;
    public final C5.b i;

    public AppsManagementFragment$p(com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment, C5.b item) {
        super(1);
        this.e = appsManagementFragment;
        this.i = item;
    }

    public final void a(N4.J item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$linearRecycler");
        C5.b item2 = this.i;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a item3 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a(item2, appsManagementFragment);
        ((N4.a) item).r((kotlin.jvm.functions.Function1) item3);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment2 = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = com.adguard.android.ui.fragment.preferences.AppsManagementFragment.P(appsManagementFragment2);
        if (constructLEIT == null) {
            com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$c item4 = com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$c.e;
            ((N4.a) item).p((kotlin.jvm.functions.Function1) item4);
            return;
        }
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment appsManagementFragment3 = this.e;
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b item5 = new com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b(appsManagementFragment3);
        ((N4.a) item).z(constructLEIT, (kotlin.jvm.functions.Function1) item5);
        com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$c item6 = com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$c.e;
        ((N4.a) item).p((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        N4.J item = (N4.J) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
