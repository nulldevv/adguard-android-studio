package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$q extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;
    public final String i;
    public final String j;

    public BrowserViewModel$q(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text, String text2) {
        super(0);
        this.e = browserViewModel;
        this.i = text;
        this.j = text2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel);
        String text = this.i;
        Object object = hashMap.get((Object) text);
        K2.g item = (K2.g) object;
        if (item == null) {
            return;
        }
        String text2 = this.j;
        item.G(text2);
    }
}
