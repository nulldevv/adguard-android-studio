package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$V extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;
    public final String i;
    public final kotlin.jvm.functions.Function1 j;
    public final v2.l k;

    public BrowserViewModel$V(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text, kotlin.jvm.functions.Function1 function1, v2.l item) {
        super(0);
        this.e = browserViewModel;
        this.i = text;
        this.j = function1;
        this.k = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        v2.c item = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.i(browserViewModel);
        String text = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        v2.l item2 = this.k;
        item.m(text, function1, item2);
    }
}
