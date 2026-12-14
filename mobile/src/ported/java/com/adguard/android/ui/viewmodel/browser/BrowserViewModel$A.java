package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$A extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;

    public BrowserViewModel$A(String text, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
        super(0);
        this.e = text;
        this.i = browserViewModel;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.a item = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'open tab for session ");
        stringBuilder.append(text);
        stringBuilder.append("\' received");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.h(browserViewModel);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
        String text3 = this.e;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel.E(browserViewModel2, text3, (String) null);
        C3.a item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.o();
        String text4 = this.e;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Request \'open tab for session ");
        stringBuilder2.append(text4);
        stringBuilder2.append("\' processed");
        String text5 = stringBuilder2.toString();
        item2.debug(text5);
    }
}
