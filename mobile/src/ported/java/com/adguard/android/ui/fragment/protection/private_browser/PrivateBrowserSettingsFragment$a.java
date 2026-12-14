package com.adguard.android.ui.fragment.protection.private_browser;

/** PrivateBrowserSettingsFragment.kt */
public final class PrivateBrowserSettingsFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS i;
    public final android.view.View j;
    public final android.view.View k;
    public final com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment l;

    public PrivateBrowserSettingsFragment$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS, android.view.View view, android.view.View view2, com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment privateBrowserSettingsFragment) {
        super(1);
        this.e = constructITI;
        this.i = constructITS;
        this.j = view;
        this.k = view2;
        this.l = privateBrowserSettingsFragment;
    }

    public final void a(I2.S$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = this.e;
        com.adguard.android.model.private_browser.SearchEngine searchEngine = it.b();
        String text = ((Enum) searchEngine).name();
        constructITI.setMiddleSummary(text);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS constructITS = this.i;
        boolean flag = it.a();
        com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment privateBrowserSettingsFragment = this.l;
        com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a$a item = new com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a$a(privateBrowserSettingsFragment);
        constructITS.w(flag, (kotlin.jvm.functions.Function1) item);
        h5.a item2 = h5.a.a;
        android.view.View view = this.j;
        kotlin.jvm.internal.p.f((Object) view, "$preloader");
        android.view.View view2 = this.k;
        kotlin.jvm.internal.p.f((Object) view2, "$content");
        android.view.View view3 = this.k;
        com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a$b item3 = new com.adguard.android.ui.fragment.protection.private_browser.PrivateBrowserSettingsFragment$a$b(view3);
        item2.m(view, view2, (t7.a) item3);
    }

    public Object invoke(Object object) {
        I2.S$a item = (I2.S$a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
