package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$g extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;

    public BrowserViewModel$g(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
        super(0);
        this.e = browserViewModel;
    }

    public final Boolean invokeTyped() {
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        O0.a item = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.t(browserViewModel);
        boolean flag = item.A2();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
