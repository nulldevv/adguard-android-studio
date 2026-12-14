package com.adguard.android.ui.fragment.protection.private_browser;

/** DefaultSearchEngineFragment.kt */
public final class DefaultSearchEngineFragment$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.model.private_browser.SearchEngine e;

    public DefaultSearchEngineFragment$a$b(com.adguard.android.model.private_browser.SearchEngine searchEngine) {
        super(1);
        this.e = searchEngine;
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.model.private_browser.SearchEngine searchEngine = this.e;
        com.adguard.android.model.private_browser.SearchEngine searchEngine2 = com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a.i(it);
        if (searchEngine != searchEngine2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a item = (com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
