package com.adguard.android.ui.fragment.protection.private_browser;

/** DefaultSearchEngineFragment.kt */
public final class DefaultSearchEngineFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment e;
    public final android.view.View i;
    public final android.view.View j;
    public final android.view.View k;

    public DefaultSearchEngineFragment$b(com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment defaultSearchEngineFragment, android.view.View view, android.view.View view2, android.view.View view3) {
        super(1);
        this.e = defaultSearchEngineFragment;
        this.i = view;
        this.j = view2;
        this.k = view3;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment defaultSearchEngineFragment = this.e;
        N4.Q item = com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment.B(defaultSearchEngineFragment);
        if (item == null) {
            com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment defaultSearchEngineFragment2 = this.e;
            android.view.View view = this.i;
            N4.Q item2 = com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment.E(defaultSearchEngineFragment2, view, it);
            com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment.D(defaultSearchEngineFragment2, item2);
            h5.a item3 = h5.a.a;
            android.view.View view2 = this.j;
            kotlin.jvm.internal.p.f((Object) view2, "$preloader");
            android.view.View view3 = this.k;
            kotlin.jvm.internal.p.f((Object) view3, "$recycler");
            h5.a.p(item3, view2, view3, (t7.a) null, 4, (Object) null);
            return;
        }
        item.a();
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
