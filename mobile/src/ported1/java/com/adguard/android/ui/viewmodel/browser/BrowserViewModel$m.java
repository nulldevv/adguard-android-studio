package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$m extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;

    public BrowserViewModel$m(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
        super(0);
        this.e = browserViewModel;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        C5.b item = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel);
        com.adguard.android.ui.viewmodel.browser.a$d item2 = com.adguard.android.ui.viewmodel.browser.a$d.a;
        item.e((Object) item2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.e;
        g5.l item3 = browserViewModel2.i0();
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.e;
        C5.b item4 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.j(browserViewModel3);
        ((androidx.lifecycle.MutableLiveData) item3).postValue((Object) item4);
        C3.a item5 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        item5.debug("Published \'close splash screen and open home tab\' state\'");
    }
}
