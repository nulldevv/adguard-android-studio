package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$K extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;
    public final String j;

    public BrowserViewModel$K(String text, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text2) {
        super(0);
        this.e = text;
        this.i = browserViewModel;
        this.j = text2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        String text = this.e;
        if (text != null) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
            java.util.HashMap hashMap = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.y(browserViewModel);
            String text2 = this.e;
            Object object = hashMap.get((Object) text2);
            K2.g item = (K2.g) object;
            if (item == null) {
                return;
            }
            String text3 = this.j;
            ((K2.d) item).j(text3);
            return;
        }
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
        K2.c item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.n(browserViewModel2);
        String text4 = this.j;
        ((K2.d) item2).j(text4);
    }
}
