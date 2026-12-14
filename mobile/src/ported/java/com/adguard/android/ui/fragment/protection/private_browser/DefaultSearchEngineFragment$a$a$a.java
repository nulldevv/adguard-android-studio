package com.adguard.android.ui.fragment.protection.private_browser;

/** DefaultSearchEngineFragment.kt */
public final class DefaultSearchEngineFragment$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.a e;
    public final com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment i;
    public final com.adguard.android.model.private_browser.SearchEngine j;

    public DefaultSearchEngineFragment$a$a$a(C5.a item, com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment defaultSearchEngineFragment, com.adguard.android.model.private_browser.SearchEngine searchEngine) {
        super(1);
        this.e = item;
        this.i = defaultSearchEngineFragment;
        this.j = searchEngine;
    }

    public final void a(boolean flag) {
        C5.a item = this.e;
        Boolean item2 = Boolean.valueOf(flag);
        item.b((Object) item2);
        com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment defaultSearchEngineFragment = this.i;
        I2.r item3 = com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment.C(defaultSearchEngineFragment);
        com.adguard.android.model.private_browser.SearchEngine searchEngine = this.j;
        item3.f(searchEngine);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
