package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$B extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;

    public BrowserViewModel$B(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
        super(0);
        this.e = browserViewModel;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.a item = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        item.debug("Request \'open home screen\' received");
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.h(browserViewModel);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.e(browserViewModel2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.z0(browserViewModel3, (String) null, 1, (Object) null);
        C3.a item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        item2.debug("Request \'open home screen\' processed");
    }
}
