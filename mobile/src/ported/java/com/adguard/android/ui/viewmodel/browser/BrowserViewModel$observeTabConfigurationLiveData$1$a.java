package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$observeTabConfigurationLiveData$1$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;
    public final String i;

    public BrowserViewModel$observeTabConfigurationLiveData$1$a(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text) {
        super(0);
        this.e = browserViewModel;
        this.i = text;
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
        item.b(text);
    }
}
