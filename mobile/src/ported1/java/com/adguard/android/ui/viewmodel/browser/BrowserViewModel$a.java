package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public BrowserViewModel$a(Object object) {
        super(1, object, com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
    }

    public final void b(e4.b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = (com.adguard.android.ui.viewmodel.browser.BrowserViewModel) object;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.J(browserViewModel, p0);
    }

    public Object invoke(Object object) {
        e4.b item = (e4.b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
