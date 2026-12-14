package com.adguard.android.ui.fragment.protection.private_browser;

/** DefaultSearchEngineFragment.kt */
public final class DefaultSearchEngineFragment$a extends N4.y {
    public final com.adguard.android.model.private_browser.SearchEngine g;
    public final C5.a h;
    public final com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment i;

    public DefaultSearchEngineFragment$a(com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment defaultSearchEngineFragment, com.adguard.android.model.private_browser.SearchEngine searchEngine, C5.a selected) {
        super((t7.o) new com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$a(searchEngine, selected, defaultSearchEngineFragment), (t7.a) null, (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$b(searchEngine), (kotlin.jvm.functions.Function1) new com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$c(selected), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) searchEngine, "searchEngine");
        kotlin.jvm.internal.p.g((Object) selected, "selected");
        this.i = defaultSearchEngineFragment;
        this.g = searchEngine;
        this.h = selected;
    }

    public static final com.adguard.android.model.private_browser.SearchEngine i(com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a item) {
        return item.g;
    }

    public static final C5.a j(com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a item) {
        return item.h;
    }
}
