package com.adguard.android.ui.fragment.protection.private_browser;

/** DefaultSearchEngineFragment.kt */
public final class DefaultSearchEngineFragment$a$a extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.model.private_browser.SearchEngine e;
    public final C5.a i;
    public final com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment j;

    public DefaultSearchEngineFragment$a$a(com.adguard.android.model.private_browser.SearchEngine searchEngine, C5.a item, com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment defaultSearchEngineFragment) {
        super(3);
        this.e = searchEngine;
        this.i = item;
        this.j = defaultSearchEngineFragment;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        com.adguard.android.model.private_browser.SearchEngine searchEngine = this.e;
        String text = ((Enum) searchEngine).name();
        view.setMiddleTitle(text);
        C5.a item3 = this.i;
        Object object = item3.a();
        Boolean item4 = (Boolean) object;
        boolean flag = item4.booleanValue();
        C5.a item5 = this.i;
        com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment defaultSearchEngineFragment = this.j;
        com.adguard.android.model.private_browser.SearchEngine searchEngine2 = this.e;
        com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$a$a item6 = new com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$a$a(item5, defaultSearchEngineFragment, searchEngine2);
        view.v(flag, (kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructRTI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
