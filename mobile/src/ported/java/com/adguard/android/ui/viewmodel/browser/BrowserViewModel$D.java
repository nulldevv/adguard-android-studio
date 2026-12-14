package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$D extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;

    public BrowserViewModel$D(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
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
        item.debug("Request \'open tabs\' received");
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.h(browserViewModel);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.e;
        C5.b item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel2);
        com.adguard.android.ui.viewmodel.browser.a$k item3 = com.adguard.android.ui.viewmodel.browser.a$k.a;
        item2.e((Object) item3);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.e;
        g5.l item4 = browserViewModel3.i0();
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel4 = this.e;
        C5.b item5 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel4);
        ((androidx.lifecycle.MutableLiveData) item4).postValue((Object) item5);
        C3.a item6 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        item6.debug("Request \'open tabs\' processed");
    }
}
