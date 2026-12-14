package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$s extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;
    public final String i;

    public BrowserViewModel$s(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text) {
        super(0);
        this.e = browserViewModel;
        this.i = text;
    }

    public final C5.b a() {
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel);
        String text = this.i;
        Object object = hashMap.get((Object) text);
        return new C5.b(object);
    }

    public Object invoke() {
        C5.b item = this.a();
        return item;
    }
}
