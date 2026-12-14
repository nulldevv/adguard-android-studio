package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$z extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;

    public BrowserViewModel$z(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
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
        item.debug("Request \'open current tab or home screen\' received");
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.h(browserViewModel);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.e;
        s1.d item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.v(browserViewModel2);
        if (item2 == null) {
            if (0 == 0) {
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.e;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel.z0(browserViewModel3, (String) null, 1, (Object) null);
                C3.a item3 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
                item3.debug("Request \'open current tab or home screen\' processed");
                return;
            }
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel4 = this.e;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.E(browserViewModel4, (String) null, (String) null);
            C3.a item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            item4.debug("Request \'open current tab or home screen\' processed");
            return;
        }
        String text = item2.g();
        if (text == null) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel5 = this.e;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.z0(browserViewModel5, (String) null, 1, (Object) null);
            C3.a item5 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
            item5.debug("Request \'open current tab or home screen\' processed");
            return;
        }
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel6 = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.E(browserViewModel6, text, (String) null);
        C3.a item6 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        item6.debug("Request \'open current tab or home screen\' processed");
    }
}
