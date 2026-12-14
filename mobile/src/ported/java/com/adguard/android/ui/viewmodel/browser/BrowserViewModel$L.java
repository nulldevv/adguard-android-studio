package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$L extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;
    public final String i;

    public BrowserViewModel$L(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text) {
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
        java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel);
        String text = this.i;
        Object object = hashMap.get((Object) text);
        K2.g item = (K2.g) object;
        if (item != null) {
            item.M();
            return;
        }
        C3.a item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to get tab assistant for session=");
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        item2.debug(text3);
    }
}
