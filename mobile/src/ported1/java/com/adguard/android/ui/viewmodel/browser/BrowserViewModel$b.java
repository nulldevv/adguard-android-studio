package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public BrowserViewModel$b(Object object) {
        super(1, object, com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
    }

    public final void b(N0.l p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = (com.adguard.android.ui.viewmodel.browser.BrowserViewModel) object;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.H(browserViewModel, p0);
    }

    public Object invoke(Object object) {
        N0.l item = (N0.l) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
